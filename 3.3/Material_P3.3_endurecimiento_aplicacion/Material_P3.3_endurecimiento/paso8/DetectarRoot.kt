package es.uma.seguridad.appbase

/*
 * ===========================================================================
 *  PASO 8 - MEDIDA 2 DE 3: detectar un entorno con privilegios totales
 * ===========================================================================
 *
 *  Destino:  app/src/main/java/es/uma/seguridad/appbase/Resiliencia.kt
 *            (se copia con ESE nombre, no con el de este fichero)
 *
 *  ELEGID UNA SOLA de las tres medidas. La linea que se anade en
 *  MainActivity es la misma para las tres:
 *
 *          Resiliencia.comprobar(this)
 *
 *  ---------------------------------------------------------------------------
 *  CONTRA QUE ADVERSARIO PROTEGE
 *  ---------------------------------------------------------------------------
 *  Contra el "usuario con privilegios totales" de la sesion 3.1, que es la
 *  cuarta fila de la tabla de P3.2. En un dispositivo asi, el aislamiento
 *  entre aplicaciones desaparece: cualquier proceso puede leer vuestra
 *  carpeta privada y el almacen de claves pierde parte de su garantia.
 *
 *  Y una cosa importante, que es la que se evalua: esta medida NO protege
 *  nada. Solo informa. Quien tiene privilegios totales puede hacer que esta
 *  comprobacion diga lo que quiera.
 *
 *  ---------------------------------------------------------------------------
 *  COMO SE ELUDE
 *  ---------------------------------------------------------------------------
 *  Es la mas facil de las tres. Hay modulos de Magisk hechos precisamente
 *  para eso: ocultan el binario su, limpian las propiedades del sistema y
 *  la comprobacion pasa. No hace falta tocar vuestro artefacto.
 *  Es una carrera que la aplicacion no puede ganar, porque el adversario
 *  juega en una capa por debajo.
 *
 *  ---------------------------------------------------------------------------
 *  CUANTO CUESTA ELUDIRLA - rellenadlo vosotros
 *  ---------------------------------------------------------------------------
 *  Instalar un modulo de ocultacion: ________ minutos, y no requiere
 *  ninguna habilidad de analisis.
 *
 *  ---------------------------------------------------------------------------
 *  QUE PASA SI ALGUIEN LA ELUDE
 *  ---------------------------------------------------------------------------
 *  La aplicacion funciona igual. Por eso la decision razonable casi nunca es
 *  bloquear: es registrar, avisar al usuario, o limitar una operacion
 *  concreta. Bloquear deja fuera a usuarios legitimos con el terminal
 *  modificado y no deja fuera a ningun atacante.
 * ===========================================================================
 */

import android.content.Context
import android.os.Build
import android.util.Log
import java.io.File

object Resiliencia {

    private const val ETIQUETA = "RESILIENCIA"

    /** Sitios donde suele estar el binario que da privilegios totales. */
    private val RUTAS_SU = listOf(
        "/sbin/su",
        "/system/bin/su",
        "/system/xbin/su",
        "/system/sd/xbin/su",
        "/data/local/su",
        "/data/local/bin/su",
        "/data/local/xbin/su",
        "/su/bin/su"
    )

    /** Aplicaciones de gestion de privilegios mas habituales. */
    private val PAQUETES = listOf(
        "com.topjohnwu.magisk",
        "eu.chainfire.supersu",
        "com.koushikdutta.superuser"
    )

    fun comprobar(contexto: Context) {
        val indicios = mutableListOf<String>()

        // 1. El binario su, en los sitios de siempre.
        RUTAS_SU.filter { File(it).exists() }
            .forEach { indicios += "existe $it" }

        // 2. La imagen del sistema esta firmada con claves de prueba, lo
        //    que delata una compilacion que no es de fabrica. Es el caso
        //    de casi todas las imagenes de emulador.
        if (Build.TAGS?.contains("test-keys") == true) {
            indicios += "Build.TAGS contiene test-keys"
        }

        // 3. Alguna aplicacion de gestion de privilegios instalada.
        PAQUETES.filter { paqueteInstalado(contexto, it) }
            .forEach { indicios += "instalado $it" }

        if (indicios.isEmpty()) {
            Log.w(ETIQUETA, "Sin indicios de privilegios totales")
        } else {
            Log.w(ETIQUETA, "INDICIOS DE PRIVILEGIOS TOTALES (${indicios.size}):")
            indicios.forEach { Log.w(ETIQUETA, "  - $it") }

            // Que hacer aqui es una DECISION que hay que justificar.
            // No cerramos la aplicacion: ver la cabecera de este fichero.
        }
    }

    private fun paqueteInstalado(contexto: Context, paquete: String) = try {
        contexto.packageManager.getPackageInfo(paquete, 0)
        true
    } catch (e: Exception) {
        false
    }
}

/*
 * ---------------------------------------------------------------------------
 *  COMO COMPROBAR QUE FUNCIONA, Y EL FALSO POSITIVO QUE VAIS A VER
 * ---------------------------------------------------------------------------
 *
 *      adb logcat -c
 *      (abrid la aplicacion)
 *      adb logcat -d -s RESILIENCIA
 *
 *  En un emulador normal es MUY probable que salga
 *
 *      INDICIOS DE PRIVILEGIOS TOTALES (1):
 *        - Build.TAGS contiene test-keys
 *
 *  Eso es un FALSO POSITIVO y es el hallazgo mas valioso de este paso.
 *  Las imagenes de emulador se compilan con claves de prueba, y tambien
 *  muchas versiones de fabricantes pequenos y casi todas las ROM de la
 *  comunidad. Si la aplicacion bloqueara al detectar esto, dejaria fuera a
 *  usuarios legitimos.
 *
 *  La reaccion correcta NO es quitar la comprobacion para que no moleste.
 *  Es escribir en el documento de diseno: "esta comprobacion da positivo en
 *  emuladores y en imagenes no oficiales; por eso no bloquea, solo registra".
 *  Esa frase vale mas que la medida.
 *
 *  Si teneis un emulador con Google Play (los que llevan el icono de la
 *  Play Store en el gestor de dispositivos) probad tambien ahi: esas
 *  imagenes no son rooteables y suelen dar negativo. Comparar los dos es
 *  una buena captura para el cuaderno.
 */
