/*
 * PASO 4 - Validar lo que entra, cuando el tipo no lo hace por vosotros
 *
 * ESTE FICHERO ES OPCIONAL. Solo hace falta si vuestra ruta recibe cadenas
 * en lugar de enteros, es decir, si en P2.3 declarasteis el argumento como
 * NavType.StringType o si lo leeis con getString().
 *
 * Si usasteis NavType.IntType, el sistema ya descarta lo que no es un
 * entero y aqui solo falta la comprobacion de rango, que es el takeIf.
 *
 * No se copia como fichero: se pega donde leeis el argumento, en
 * ui/Navegacion.kt.
 */

// ---------------------------------------------------------------------------
// Antes: lo que llega se usa tal cual
// ---------------------------------------------------------------------------

val id = entrada.arguments?.getString("id")!!.toInt()
// Tres problemas en una linea:
//   - el !! revienta si no viene el argumento
//   - toInt() lanza excepcion si no es un numero
//   - y si es un numero, nadie comprueba que este en un rango razonable


// ---------------------------------------------------------------------------
// Despues: cada paso descarta un caso, y el ultimo decide que hacer
// ---------------------------------------------------------------------------

private const val ID_MAXIMO = 10_000

val id = entrada.arguments?.getString("id")   // puede no venir
    ?.toIntOrNull()                           // puede no ser un numero
    ?.takeIf { it in 1..ID_MAXIMO }           // puede estar fuera de rango

if (id == null) {
    // Y aqui la parte que se olvida siempre: que hace la aplicacion
    // cuando la entrada no vale. No se ignora en silencio.
    Registro.d("Navegacion", "Enlace profundo con identificador no valido")
    navController.navigate("lista") {
        popUpTo("lista") { inclusive = true }
    }
    return@composable
}

PantallaDetalle(
    estado = estadoDetalle,
    onCargar = { vistaModelo.cargarDetalle(id) }
)


/*
 * ---------------------------------------------------------------------------
 * Lo que esta validacion NO arregla
 * ---------------------------------------------------------------------------
 *
 * Que el identificador este entre 1 y 10.000 no dice nada de a quien
 * pertenece ese elemento. Si el backend devuelve el elemento 2 a cualquiera
 * que pregunte con un token valido, el enlace profundo sigue siendo una
 * forma comoda de leer datos ajenos.
 *
 * Es el hallazgo de P2.3 paso 5. No es un problema de validacion de
 * entrada: es de autorizacion, y vive en el servidor. Va al apartado 5 del
 * documento de diseno, riesgos asumidos, escrito con estas palabras.
 */
