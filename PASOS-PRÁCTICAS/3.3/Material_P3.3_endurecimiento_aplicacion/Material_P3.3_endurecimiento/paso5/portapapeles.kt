/*
 * PASO 5d - El portapapeles
 *
 * Esto es OPCIONAL y solo hace falta si vuestra aplicacion copia algo al
 * portapapeles: un boton de "copiar" en la pantalla de detalle, por
 * ejemplo. Si no copia nada, este punto de la lista de verificacion se
 * marca como "no aplica" y se escribe por que. Eso tambien es trabajo.
 *
 * No se copia como fichero: se pega donde hagais la copia.
 */

import android.content.ClipData
import android.content.ClipDescription
import android.content.ClipboardManager
import android.content.Context
import android.os.Build
import android.os.PersistableBundle

fun copiarAlPortapapeles(contexto: Context, etiqueta: String, texto: String) {

    val recorte = ClipData.newPlainText(etiqueta, texto)

    // Desde Android 13 (API 33) se puede marcar el contenido como sensible.
    // El sistema entonces NO muestra el texto en el aviso que aparece al
    // copiar, ni en la vista previa del portapapeles.
    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
        recorte.description.extras = PersistableBundle().apply {
            putBoolean(ClipDescription.EXTRA_IS_SENSITIVE, true)
        }
    }

    val gestor = contexto.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
    gestor.setPrimaryClip(recorte)
}

/*
 * ---------------------------------------------------------------------------
 * Lo que esta bandera hace y lo que no
 * ---------------------------------------------------------------------------
 *
 * HACE: que el contenido no se vea en el aviso del sistema al copiar, ni en
 * la vista previa del portapapeles, ni en el historial del teclado.
 *
 * NO HACE: impedir que otra aplicacion lea el portapapeles. Cualquier
 * aplicacion en primer plano puede leerlo entero, con bandera o sin ella.
 * La bandera reduce la exposicion accidental, no la deliberada.
 *
 * Desde Android 10 solo la aplicacion en primer plano puede leer el
 * portapapeles, lo que estrecha bastante la ventana. Pero sigue siendo
 * una ventana.
 *
 * La conclusion de la sesion 3.6 es la que hay que escribir en el
 * documento: un secreto que se puede copiar al portapapeles es un secreto
 * que sale de la aplicacion. Si de verdad importa, no se ofrece el boton
 * de copiar.
 */
