/*
 * PASO 5e - Las notificaciones con la pantalla bloqueada
 *
 * Esto es OPCIONAL. La aplicacion del proyecto base NO manda
 * notificaciones. Si la vuestra tampoco, este punto de la lista de
 * verificacion se marca como "no aplica" y se escribe por que en una
 * frase: "la aplicacion no emite notificaciones". Eso es una respuesta
 * valida y completa.
 *
 * Si vuestro grupo si manda alguna, el criterio es este.
 */

import android.app.Notification
import androidx.core.app.NotificationCompat

fun construirNotificacion(contexto: Context): Notification {

    // La version PUBLICA: es la que se ve en la pantalla de bloqueo.
    // No lleva ningun dato, solo que hay algo que mirar.
    val publica = NotificationCompat.Builder(contexto, CANAL)
        .setSmallIcon(R.drawable.ic_aviso)
        .setContentTitle("Tienes un elemento nuevo")
        .setVisibility(NotificationCompat.VISIBILITY_PUBLIC)
        .build()

    // La version COMPLETA: solo se ve con el terminal desbloqueado.
    return NotificationCompat.Builder(contexto, CANAL)
        .setSmallIcon(R.drawable.ic_aviso)
        .setContentTitle("Contrasena del router")
        .setContentText("wifi-casa: Marzo2019!")
        .setVisibility(NotificationCompat.VISIBILITY_PRIVATE)
        .setPublicVersion(publica)
        .build()
}

/*
 * ---------------------------------------------------------------------------
 * Como se comprueba
 * ---------------------------------------------------------------------------
 *
 * 1. Bloquear el terminal:        adb shell input keyevent KEYCODE_SLEEP
 * 2. Provocar la notificacion.
 * 3. Encender la pantalla:        adb shell input keyevent KEYCODE_WAKEUP
 * 4. Mirar que aparece SIN desbloquear.
 *
 * Y un detalle que se escapa siempre: el ajuste del sistema
 * "mostrar contenido sensible en la pantalla de bloqueo" lo decide el
 * usuario, no la aplicacion. VISIBILITY_PRIVATE respeta esa decision; si
 * el usuario ha pedido ver todo, vera todo. La unica forma de que un dato
 * no aparezca nunca es no ponerlo en la notificacion.
 */
