package es.uma.seguridad.appbase.ui

import android.Manifest
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import es.uma.seguridad.appbase.datos.Ubicacion
import es.uma.seguridad.appbase.modelo.*
import kotlinx.coroutines.launch

/**
 * Listado de fichajes, con el botón de fichar.
 *
 * El permiso de ubicación se pide aquí porque aquí es donde se usa: la regla
 * de la sesión 3.5 es pedir el permiso en el momento en que la función lo
 * necesita, no al arrancar la aplicación. Sin permiso se puede fichar igual;
 * lo que no hay es posición que guardar.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaLista(
    estado: EstadoUi<List<Fichaje>>,
    onRecargar: () -> Unit,
    onFichar: (String, Pair<Double, Double>?) -> Unit,
    onSalir: () -> Unit,
    onAbrir: (Int) -> Unit
) {
    val contexto = LocalContext.current
    val ambito = rememberCoroutineScope()

    var concedido by remember { mutableStateOf(Ubicacion.hayPermiso(contexto)) }
    val lanzador = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestMultiplePermissions()
    ) { resultado ->
        concedido = resultado.values.any { it }
    }

    /*
     * La captura de la posición se hace aquí, antes de avisar al modelo de
     * vista, porque es la pantalla la que tiene el contexto y el permiso. Si
     * no hay permiso se ficha igualmente, con posición nula: decidir no darla
     * es del usuario, no de la aplicación.
     */
    fun fichar(tipo: String) {
        ambito.launch {
            val posicion = if (concedido) Ubicacion.obtenerActual(contexto) else null
            onFichar(tipo, posicion)
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Mis fichajes") },
                actions = {
                    TextButton(onClick = onRecargar) { Text("Recargar") }
                    TextButton(onClick = onSalir) { Text("Salir") }
                }
            )
        }
    ) { relleno ->
        Column(modifier = Modifier.fillMaxSize().padding(relleno)) {

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Button(onClick = { fichar("Entrada") }, modifier = Modifier.weight(1f)) {
                    Text("Fichar entrada")
                }
                Button(onClick = { fichar("Salida") }, modifier = Modifier.weight(1f)) {
                    Text("Fichar salida")
                }
            }

            TextButton(
                onClick = {
                    lanzador.launch(
                        arrayOf(
                            Manifest.permission.ACCESS_FINE_LOCATION,
                            Manifest.permission.ACCESS_COARSE_LOCATION
                        )
                    )
                },
                modifier = Modifier.padding(horizontal = 16.dp)
            ) {
                Text(if (concedido) "Ubicación activada" else "Activar ubicación")
            }

            if (!concedido) {
                Text(
                    "Sin ubicación puedes fichar igual, pero el fichaje no guardará desde dónde.",
                    modifier = Modifier.padding(horizontal = 16.dp),
                    style = MaterialTheme.typography.bodySmall
                )
            }

            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                when (estado) {
                    is EstadoUi.Reposo -> Text("Pulsa Recargar para cargar los datos")
                    is EstadoUi.Cargando -> CircularProgressIndicator()
                    is EstadoUi.Error -> Text("No se han podido cargar los fichajes")
                    is EstadoUi.Exito -> LazyColumn(
                        modifier = Modifier.fillMaxSize().padding(16.dp)
                    ) {
                        items(estado.datos) { fichaje ->
                            Card(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 6.dp)
                                    .clickable { onAbrir(fichaje.id) }
                            ) {
                                Column(Modifier.padding(16.dp)) {
                                    Text(fichaje.tipo, style = MaterialTheme.typography.titleMedium)
                                    Spacer(Modifier.height(4.dp))
                                    Text(fichaje.detalle, style = MaterialTheme.typography.bodyMedium)
                                    Spacer(Modifier.height(4.dp))
                                    Text(fichaje.fecha, style = MaterialTheme.typography.labelSmall)
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
