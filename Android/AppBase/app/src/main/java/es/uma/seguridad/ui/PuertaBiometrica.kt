
package es.uma.seguridad.appbase.ui

import androidx.biometric.BiometricPrompt
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import androidx.fragment.app.FragmentActivity
import es.uma.seguridad.appbase.datos.SesionLocal
import javax.crypto.Cipher

/*
 * LA PUERTA BIOMÉTRICA
 *
 * Práctica P3.1 - Cifrar el almacenamiento local.
 *
 * Controla el acceso a la sesión mediante la autenticación
 * biométrica de Android.
 *
 * La seguridad depende de Android Keystore, no simplemente
 * de comprobar una variable dentro de la aplicación.
 *
 * Se gestionan también los errores cuando la clave se
 * invalida o no existe ninguna huella registrada.
 */

@Composable
fun PuertaBiometrica(
    actividad: FragmentActivity,
    sesion: SesionLocal,
    contenido: @Composable () -> Unit
) {
    val estado by sesion.estado.collectAsState()
    var aviso by remember { mutableStateOf<String?>(null) }

    when (estado) {

        // No existe una sesión guardada.
        SesionLocal.Estado.SIN_SESION -> contenido()

        // La sesión ya está desbloqueada en memoria.
        SesionLocal.Estado.ABIERTA -> contenido()

        // Se ha iniciado sesión y falta protegerla con huella.
        SesionLocal.Estado.PENDIENTE_DE_GUARDAR -> PantallaDePuerta(
            titulo = "Proteger tu sesión",
            explicacion = "Confirma con tu huella para guardar la sesión cifrada en este dispositivo.",
            textoBoton = "Confirmar",
            aviso = aviso,
            onPulsar = {

                /*
                 * CORRECCIÓN P3.1:
                 *
                 * Antes se llamaba directamente a
                 * sesion.cifradorParaGuardar().
                 *
                 * Si no había huellas registradas, Android Keystore
                 * lanzaba InvalidAlgorithmParameterException
                 * y la aplicación se cerraba.
                 *
                 * Ahora capturamos esa excepción y mostramos
                 * un aviso sin cerrar la aplicación.
                 */

                val cifrador = try {
                    sesion.cifradorParaGuardar()
                } catch (e: Exception) {
                    aviso = "No se puede proteger la sesión. " +
                            "Configura un PIN y registra una huella " +
                            "en los ajustes del dispositivo."
                    null
                }

                if (cifrador != null) {
                    try {
                        pedirAutenticacion(
                            actividad = actividad,
                            titulo = "Proteger tu sesión",
                            subtitulo = "Tu sesión se guardará cifrada",
                            cifrador = cifrador,
                            onCorrecta = { autorizado ->
                                try {
                                    sesion.completarGuardado(autorizado)
                                    aviso = null
                                } catch (e: Exception) {
                                    aviso = "No se ha podido guardar " +
                                            "la sesión cifrada."
                                }
                            },
                            onFallo = { mensaje ->
                                aviso = mensaje
                            }
                        )
                    } catch (e: Exception) {
                        aviso = "No se ha podido iniciar la " +
                                "autenticación biométrica."
                    }
                }
            }
        )

        // Existe una sesión cifrada que necesita desbloquearse.
        SesionLocal.Estado.BLOQUEADA -> PantallaDePuerta(
            titulo = "Desbloquear tus datos",
            explicacion = "Usa tu huella para abrir la sesión guardada en este dispositivo.",
            textoBoton = "Desbloquear",
            aviso = aviso,
            onPulsar = {

                /*
                 * La clave puede haberse invalidado si:
                 *
                 * - Se registra una huella nueva.
                 * - Se elimina el bloqueo de pantalla.
                 * - Android destruye la clave.
                 *
                 * Si ocurre, descartamos la sesión irrecuperable.
                 */

                val cifrador = try {
                    sesion.cifradorParaAbrir()
                } catch (e: Exception) {
                    sesion.descartarSesionIrrecuperable()
                    aviso = "La sesión guardada ya no se puede " +
                            "recuperar. Vuelve a iniciar sesión."
                    null
                }

                if (cifrador != null) {
                    try {
                        pedirAutenticacion(
                            actividad = actividad,
                            titulo = "Desbloquear tus datos",
                            subtitulo = "Usa tu huella para acceder",
                            cifrador = cifrador,
                            onCorrecta = { autorizado ->
                                try {
                                    if (sesion.completarApertura(autorizado)) {
                                        aviso = null
                                    } else {
                                        aviso = "La sesión guardada ya no " +
                                                "se puede recuperar. " +
                                                "Vuelve a iniciar sesión."
                                    }
                                } catch (e: Exception) {
                                    sesion.descartarSesionIrrecuperable()
                                    aviso = "No se ha podido recuperar " +
                                            "la sesión guardada."
                                }
                            },
                            onFallo = { mensaje ->
                                aviso = mensaje
                            }
                        )
                    } catch (e: Exception) {
                        aviso = "No se ha podido iniciar la " +
                                "autenticación biométrica."
                    }
                }
            }
        )
    }
}

/*
 * Solicita la autenticación biométrica al sistema.
 *
 * El cifrador se entrega a BiometricPrompt mediante CryptoObject.
 * Solo después de una autenticación correcta se recibe
 * un objeto criptográfico autorizado.
 */

private fun pedirAutenticacion(
    actividad: FragmentActivity,
    titulo: String,
    subtitulo: String,
    cifrador: Cipher,
    onCorrecta: (Cipher) -> Unit,
    onFallo: (String) -> Unit
) {
    val ejecutor = ContextCompat.getMainExecutor(actividad)

    val dialogo = BiometricPrompt(
        actividad,
        ejecutor,
        object : BiometricPrompt.AuthenticationCallback() {

            override fun onAuthenticationSucceeded(
                resultado: BiometricPrompt.AuthenticationResult
            ) {
                val autorizado = resultado.cryptoObject?.cipher

                if (autorizado == null) {
                    onFallo(
                        "El sistema no ha devuelto el objeto criptográfico."
                    )
                } else {
                    onCorrecta(autorizado)
                }
            }

            override fun onAuthenticationError(
                codigo: Int,
                mensaje: CharSequence
            ) {
                // Cancelar no debe desbloquear la sesión.
                onFallo("No se ha completado la autenticación.")
            }

            override fun onAuthenticationFailed() {
                // Huella no reconocida.
                // El diálogo permanece abierto para reintentar.
            }
        }
    )

    val info = BiometricPrompt.PromptInfo.Builder()
        .setTitle(titulo)
        .setSubtitle(subtitulo)
        .setNegativeButtonText("Cancelar")
        .build()

    dialogo.authenticate(
        info,
        BiometricPrompt.CryptoObject(cifrador)
    )
}

/*
 * Pantalla que impide acceder al contenido mientras
 * la sesión está pendiente de proteger o desbloquear.
 */

@Composable
private fun PantallaDePuerta(
    titulo: String,
    explicacion: String,
    textoBoton: String,
    aviso: String?,
    onPulsar: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            titulo,
            style = MaterialTheme.typography.headlineSmall
        )

        Spacer(Modifier.height(12.dp))

        Text(
            explicacion,
            style = MaterialTheme.typography.bodyMedium
        )

        Spacer(Modifier.height(24.dp))

        Button(onClick = onPulsar) {
            Text(textoBoton)
        }

        if (aviso != null) {
            Spacer(Modifier.height(16.dp))

            Text(
                aviso,
                color = MaterialTheme.colorScheme.error
            )
        }
    }
}
