package es.uma.seguridad.appbase.ui

/*
 * ===========================================================================
 *  PASO 3 - PantallaLista.kt sin el permiso peligroso de P2.3
 * ===========================================================================
 *
 *  Destino:  app/src/main/java/es/uma/seguridad/appbase/ui/PantallaLista.kt
 *
 *  Es el fichero del proyecto base con lo que anadio el paso 6 de P2.3 ya
 *  retirado: los imports del permiso, el estado "concedido" con su lanzador,
 *  y el boton que lo solicitaba junto al texto de debajo.
 *
 *  ---------------------------------------------------------------------------
 *  ANTES DE COPIARLO ENCIMA DEL VUESTRO, COMPROBAD DOS COSAS
 *  ---------------------------------------------------------------------------
 *
 *  1. Que vuestro grupo eligio la CAMARA como permiso peligroso. P2.3 pedia
 *     uno coherente con vuestro dominio, y pudo ser la ubicacion o el
 *     microfono. Si fue otro, el codigo a retirar es el mismo pero con otra
 *     constante: hacedlo a mano siguiendo los cuatro puntos de la guia.
 *
 *  2. Que no habeis anadido nada mas a esta pantalla despues de P2.3. Si la
 *     habeis tocado para otra cosa, copiar este fichero encima se lleva por
 *     delante vuestro trabajo. En ese caso, a mano.
 *
 *  Si teneis dudas, comparad los dos ficheros antes de sustituir: en Android
 *  Studio, boton derecho sobre el fichero > Compare With...
 *
 *  ---------------------------------------------------------------------------
 *  QUE SE HA QUITADO, PARA QUE SE VEA
 *  ---------------------------------------------------------------------------
 *
 *    - import android.Manifest
 *    - import android.content.pm.PackageManager
 *    - import androidx.activity.compose.rememberLauncherForActivityResult
 *    - import androidx.activity.result.contract.ActivityResultContracts
 *    - import androidx.compose.runtime.*          (vuelve runtime.Composable)
 *    - import androidx.compose.ui.platform.LocalContext
 *    - import androidx.core.content.ContextCompat
 *    - val contexto / var concedido / val lanzador
 *    - el Button "Conceder permiso" y el Text condicional de debajo
 *
 *  El Column exterior se ha dejado aunque ahora solo contenga el Box: no
 *  estorba, y asi el cambio se limita a lo del permiso.
 * ===========================================================================
 */

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import es.uma.seguridad.appbase.modelo.*

/**
 * Listado de elementos.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaLista(
    estado: EstadoUi<List<Elemento>>,
    onRecargar: () -> Unit,
    onSalir: () -> Unit,
    onAbrir: (Int) -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Mis elementos") },
                actions = {
                    TextButton(onClick = onRecargar) { Text("Recargar") }
                    TextButton(onClick = onSalir) { Text("Salir") }
                }
            )
        }
    ) { relleno ->
        Column(modifier = Modifier.fillMaxSize().padding(relleno)) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                when (estado) {
                    is EstadoUi.Reposo -> Text("Pulsa Recargar para cargar los datos")
                    is EstadoUi.Cargando -> CircularProgressIndicator()
                    is EstadoUi.Error -> Text("No se han podido cargar los elementos")
                    is EstadoUi.Exito -> LazyColumn(
                        modifier = Modifier.fillMaxSize().padding(16.dp)
                    ) {
                        items(estado.datos) { elemento ->
                            Card(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 6.dp)
                                    .clickable { onAbrir(elemento.id) }
                            ) {
                                Column(Modifier.padding(16.dp)) {
                                    Text(
                                        elemento.titulo,
                                        style = MaterialTheme.typography.titleMedium
                                    )
                                    Spacer(Modifier.height(4.dp))
                                    Text(
                                        elemento.contenido,
                                        style = MaterialTheme.typography.bodyMedium
                                    )
                                    Spacer(Modifier.height(4.dp))
                                    Text(
                                        elemento.fecha,
                                        style = MaterialTheme.typography.labelSmall
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
