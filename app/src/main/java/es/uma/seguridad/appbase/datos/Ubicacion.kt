package es.uma.seguridad.appbase.datos

import android.Manifest
import android.annotation.SuppressLint
import android.content.Context
import android.content.pm.PackageManager
import android.location.Location
import android.location.LocationListener
import android.location.LocationManager
import android.os.Bundle
import android.os.Looper
import androidx.core.content.ContextCompat
import kotlinx.coroutines.suspendCancellableCoroutine
import kotlinx.coroutines.withTimeoutOrNull
import kotlin.coroutines.resume

/* ==========================================================================
   LA UBICACIÓN DEL FICHAJE
   Teoría: sesión 3.5 (permisos peligrosos) y la consolidación del bloque 3.

   El permiso de ubicación se pidió en P2.3 y en P3.3 se eliminó del manifiesto
   porque nada lo usaba: un permiso peligroso declarado y sin usar es de los
   primeros hallazgos de cualquier auditoría. La decisión de grupo fue la otra
   salida que daba el guion: darle un uso real, que es el que el dominio
   prometía desde el principio. El fichaje guarda desde dónde se hizo.

   Dos decisiones que conviene conocer antes de leer el código:

   1. Se usa LocationManager, del propio framework, y no la librería de Google.
      Motivo: no añade ni una dependencia al inventario que se cerró en el
      paso 7 de P3.3, y para una lectura puntual sobra.

   2. La posición se entrega al Repositorio y de ahí NO sale hacia la red.
      Se guarda cifrada en la copia local y ahí se queda. El porqué está en
      Modelo.kt, junto al campo.
   ========================================================================== */

object Ubicacion {

    /** true si el usuario ha concedido al menos el permiso aproximado. */
    fun hayPermiso(contexto: Context): Boolean =
        ContextCompat.checkSelfPermission(
            contexto,
            Manifest.permission.ACCESS_COARSE_LOCATION
        ) == PackageManager.PERMISSION_GRANTED

    /**
     * La posición actual como par (latitud, longitud), o null si no hay
     * permiso, no hay proveedor encendido o no se consigue a tiempo.
     *
     * Devolver null no es un fallo: el fichaje se registra igualmente, sólo
     * que sin posición. Quien decide si concede el permiso es el usuario, y
     * la aplicación funciona en los dos casos.
     */
    suspend fun obtenerActual(contexto: Context): Pair<Double, Double>? {
        if (!hayPermiso(contexto)) return null
        val gestor = contexto.getSystemService(Context.LOCATION_SERVICE) as LocationManager

        // Primero la última conocida: es inmediata y no enciende el GPS
        val ultima = ultimaConocida(gestor)
        if (ultima != null) return ultima

        // Si no hay, se pide una lectura nueva con un plazo máximo
        return withTimeoutOrNull(PLAZO_MS) { pedirUnaLectura(gestor) }
    }

    @SuppressLint("MissingPermission") // el permiso se comprueba en obtenerActual
    private fun ultimaConocida(gestor: LocationManager): Pair<Double, Double>? {
        val proveedores = listOf(LocationManager.GPS_PROVIDER, LocationManager.NETWORK_PROVIDER)
            .filter { gestor.isProviderEnabled(it) }
        return proveedores
            .mapNotNull { gestor.getLastKnownLocation(it) }
            .maxByOrNull { it.time }
            ?.let { Pair(it.latitude, it.longitude) }
    }

    @SuppressLint("MissingPermission") // el permiso se comprueba en obtenerActual
    private suspend fun pedirUnaLectura(gestor: LocationManager): Pair<Double, Double>? =
        suspendCancellableCoroutine { continuacion ->
            val proveedor = listOf(LocationManager.GPS_PROVIDER, LocationManager.NETWORK_PROVIDER)
                .firstOrNull { gestor.isProviderEnabled(it) }
            if (proveedor == null) {
                continuacion.resume(null)
                return@suspendCancellableCoroutine
            }

            val oyente = object : LocationListener {
                override fun onLocationChanged(posicion: Location) {
                    gestor.removeUpdates(this)
                    if (continuacion.isActive) {
                        continuacion.resume(Pair(posicion.latitude, posicion.longitude))
                    }
                }

                // Obligatorios en dispositivos anteriores a la API 29, donde
                // la interfaz no les daba implementación por defecto.
                override fun onProviderEnabled(proveedor: String) {}
                override fun onProviderDisabled(proveedor: String) {}

                @Suppress("DEPRECATION", "OVERRIDE_DEPRECATION")
                override fun onStatusChanged(proveedor: String?, estado: Int, extras: Bundle?) {}
            }

            // Si la corrutina se cancela (plazo agotado, pantalla cerrada),
            // el oyente se retira: no quedan escuchas vivas sin dueño.
            continuacion.invokeOnCancellation { gestor.removeUpdates(oyente) }

            /*
             * requestSingleUpdate está marcada como obsoleta desde la API 30,
             * donde el framework ofrece getCurrentLocation con un Consumer.
             * Se usa ésta a propósito: vale para todos los niveles que
             * soportamos (desde 26) y el patrón oyente-callback es el mismo.
             * La alternativa moderna exigiría duplicar el código por versión.
             */
            @Suppress("DEPRECATION")
            gestor.requestSingleUpdate(proveedor, oyente, Looper.getMainLooper())
        }

    /** Plazo máximo para una lectura nueva. Pasado esto, se ficha sin posición. */
    private const val PLAZO_MS = 10_000L
}
