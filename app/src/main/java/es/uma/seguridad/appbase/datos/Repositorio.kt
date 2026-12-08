package es.uma.seguridad.appbase.datos

import es.uma.seguridad.appbase.modelo.*
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import retrofit2.HttpException
import java.io.IOException

/* ==========================================================================
   EL REPOSITORIO
   Teoría: sesión 2.5.4 (arquitectura por capas) y 2.4.5 (corrutinas).

   Es la ÚNICA puerta de acceso a los datos. La interfaz no sabe si la
   información viene de la red o de la base de datos local, y no debe saberlo.
   Cuando en el Bloque III se añada cifrado o anclaje de certificados se hará
   aquí y en el cliente de red, nunca en las pantallas.

   Fíjate en que todo el trabajo va dentro de withContext(Dispatchers.IO): es
   la regla de la sesión 2.4.5, nada de red ni de disco en el hilo principal.
   ========================================================================== */

class Repositorio(
    private val api: ApiServicio,
    private val sesion: SesionLocal,
    private val dao: FichajeDao
) {

    /**
     * Inicia sesión contra el backend y guarda el token si todo va bien.
     *
     * Devuelve un EstadoUi en lugar de lanzar excepciones: el fallo es un
     * estado más del flujo normal, como se vio en la sesión 2.4.5.
     */
    suspend fun iniciarSesion(usuario: String, clave: String): EstadoUi<RespuestaLogin> =
        withContext(Dispatchers.IO) {
            try {
                val respuesta = api.login(PeticionLogin(usuario, clave))

                /* ----------------------------------------------------------
                   EL REGISTRO DELIBERADO

                   Esta línea es el ejemplo de la sesión 2.4.3 puesto en una
                   aplicación de verdad. RespuestaLogin es una clase de datos,
                   así que su toString() lo genera el compilador e incluye
                   TODOS los campos... incluido el token.

                   Nadie ha escrito «imprime el token»: han escrito «imprime
                   el objeto». El resultado es el mismo.

                   En la sección 5.1 lo verás en logcat. Después prueba a
                   comentar esta línea, vuelve a ejecutar y comprueba que el
                   token desaparece: así demuestras la causa en lugar de
                   suponerla.
                   ---------------------------------------------------------- */
                Registro.d("Repositorio", "Login correcto")

                sesion.guardarSesion(respuesta.token, respuesta.usuario)
                EstadoUi.Exito(respuesta)

            } catch (e: HttpException) {
                /*
                 * El servidor ha respondido, pero con un código de error.
                 * 401 es contraseña incorrecta y 404 usuario inexistente: los
                 * tratamos IGUAL a propósito, para no confirmar qué cuentas
                 * existen. Es la idea de la sesión 2.4.5 sobre los mensajes
                 * que cuentan de más.
                 */
                when (e.code()) {
                    401, 404 -> EstadoUi.Error(MotivoError.CredencialesNoValidas)
                    else -> EstadoUi.Error(MotivoError.Desconocido)
                }
            } catch (e: IOException) {
                // No ha habido respuesta: red caída, backend apagado, dirección mal puesta
                EstadoUi.Error(MotivoError.SinConexion)
            } catch (e: Exception) {
                /*
                 * Cualquier otra cosa. Fíjate en lo que NO se hace: no se
                 * devuelve e.message a la interfaz. Esos mensajes llevan rutas,
                 * consultas y direcciones de servidor.
                 */
                // En P3.1 se imprimió también e.message para ver el fallo del paso 4a.
                // Se deja sólo el tipo: el mensaje puede llevar datos de la respuesta.
                Registro.w("Repositorio", "Fallo: ${e.javaClass.simpleName} / causa: ${e.cause?.javaClass?.simpleName}")
                EstadoUi.Error(MotivoError.Desconocido)
            }
        }

    /**
     * Descarga los fichajes del usuario, guarda una copia local y los devuelve.
     * Si la red falla, devuelve la copia local en lugar de un error.
     */
    suspend fun obtenerFichajes(): EstadoUi<List<Fichaje>> =
        withContext(Dispatchers.IO) {

            /*
             * El operador ?: de la sesión 2.4.2 en su uso más típico: si no hay
             * token se sale de la función con un estado de error. No hay !!, no
             * hay comprobación que se pueda olvidar, y el compilador no deja
             * continuar con un valor que podría faltar.
             */
            val token = sesion.obtenerToken()
                ?: return@withContext EstadoUi.Error(MotivoError.SesionCaducada)
            val propietario = sesion.obtenerUsuario() ?: ""

            try {
                val respuesta = api.fichajes("Bearer $token")

                /*
                 * Copia local, marcada con su propietario. Ojo con la posición:
                 * el servidor no la conoce, así que al refrescar se conserva la
                 * que ya tenía cada fila. Sin este paso, cada Recargar borraría
                 * las coordenadas de todos los fichajes.
                 */
                val locales = dao.obtenerDe(propietario).associateBy { it.id }
                dao.guardar(
                    respuesta.fichajes.map { fichaje ->
                        FichajeEntidad(
                            id = fichaje.id,
                            tipo = fichaje.tipo,
                            detalle = fichaje.detalle,
                            fecha = fichaje.fecha,
                            propietario = propietario,
                            latitud = locales[fichaje.id]?.latitud,
                            longitud = locales[fichaje.id]?.longitud
                        )
                    }
                )
                EstadoUi.Exito(
                    respuesta.fichajes.map { it.conPosicionDe(locales[it.id]) }
                )

            } catch (e: Exception) {
                /*
                 * Si la red falla recurrimos a la copia local. Éste es el
                 * motivo por el que existe la base de datos, y también el
                 * motivo por el que los datos del usuario están en el disco del
                 * dispositivo, sin cifrar, hasta que alguien los borre.
                 */
                val copiaLocal = dao.obtenerDe(propietario)
                if (copiaLocal.isEmpty()) {
                    EstadoUi.Error(MotivoError.SinConexion)
                } else {
                    EstadoUi.Exito(
                        copiaLocal.map { fila ->
                            Fichaje(fila.id, fila.tipo, fila.detalle, fila.fecha)
                                .conPosicionDe(fila)
                        }
                    )
                }
            }
        }

    suspend fun obtenerPerfil(): EstadoUi<Perfil> = withContext(Dispatchers.IO) {
        val token = sesion.obtenerToken()
            ?: return@withContext EstadoUi.Error(MotivoError.SesionCaducada)
        try {
            EstadoUi.Exito(api.perfil("Bearer $token"))
        } catch (e: Exception) {
            EstadoUi.Error(MotivoError.Desconocido)
        }
    }

    suspend fun obtenerFichaje(id: Int): EstadoUi<Fichaje> =
        withContext(Dispatchers.IO) {
            val token = sesion.obtenerToken()
                ?: return@withContext EstadoUi.Error(MotivoError.SesionCaducada)
            try {
                val remoto = api.fichaje("Bearer $token", id)
                val propietario = sesion.obtenerUsuario() ?: ""
                EstadoUi.Exito(remoto.conPosicionDe(dao.obtenerUno(propietario, id)))
            } catch (e: IOException) {
                EstadoUi.Error(MotivoError.SinConexion)
            } catch (e: Exception) {
                EstadoUi.Error(MotivoError.Desconocido)
            }
        }

    /**
     * Registra un fichaje (entrada o salida) con la posición desde la que se hace.
     *
     * El fichaje se crea en el servidor con POST /api/elementos, que comprueba
     * el token: quién puede escribir qué se decide allí, no en la pantalla. La
     * posición NO viaja: se guarda sólo en la copia local, cifrada campo a
     * campo con la clave dedicada de Cripto. El motivo está en Modelo.kt.
     *
     * Sin conexión no se ficha, y es una decisión: un fichaje que sólo existiera
     * en el dispositivo desaparecería al cerrar sesión sin que el servidor se
     * enterara, y un registro de jornada que se pierde en silencio es peor que
     * un error claro.
     */
    suspend fun fichar(tipo: String, posicion: Pair<Double, Double>?): EstadoUi<Fichaje> =
        withContext(Dispatchers.IO) {
            val token = sesion.obtenerToken()
                ?: return@withContext EstadoUi.Error(MotivoError.SesionCaducada)
            val propietario = sesion.obtenerUsuario() ?: ""
            try {
                val creado = api.crearFichaje(
                    "Bearer $token",
                    PeticionFichaje(
                        titulo = tipo,
                        contenido = "Fichaje registrado desde la aplicación"
                    )
                )
                dao.guardar(
                    listOf(
                        FichajeEntidad(
                            id = creado.id,
                            tipo = creado.tipo,
                            detalle = creado.detalle,
                            fecha = creado.fecha,
                            propietario = propietario,
                            latitud = posicion?.first?.let { Cripto.cifrarCampo(it.toString()) },
                            longitud = posicion?.second?.let { Cripto.cifrarCampo(it.toString()) }
                        )
                    )
                )
                EstadoUi.Exito(creado.copy(latitud = posicion?.first, longitud = posicion?.second))
            } catch (e: IOException) {
                EstadoUi.Error(MotivoError.SinConexion)
            } catch (e: Exception) {
                Registro.w("Repositorio", "Fallo al fichar: ${e.javaClass.simpleName}")
                EstadoUi.Error(MotivoError.Desconocido)
            }
        }

    /**
     * Descifra la posición guardada en la fila local, si la hay.
     *
     * Si el dato almacenado fue manipulado (GCM lo detecta) o la clave ya no
     * sirve, el fichaje se muestra sin posición y queda constancia en el
     * registro. Perder la posición es malo; enseñar una posición que alguien
     * escribió a mano en la base de datos sería peor.
     */
    private fun Fichaje.conPosicionDe(fila: FichajeEntidad?): Fichaje {
        if (fila?.latitud == null || fila.longitud == null) return this
        return try {
            copy(
                latitud = Cripto.descifrarCampo(fila.latitud).toDouble(),
                longitud = Cripto.descifrarCampo(fila.longitud).toDouble()
            )
        } catch (e: Exception) {
            Registro.w("Repositorio", "Posición ilegible del fichaje ${fila.id}: ${e.javaClass.simpleName}")
            this
        }
    }

    fun haySesion(): Boolean = sesion.haySesion()

    /**
     * Cierra la sesión.
     *
     * Borra el token y el usuario de las preferencias, que es lo que hace que
     * la aplicación deje de estar autenticada.
     *
     * PARA EL CUADERNO: ¿basta con esto para que no quede nada del usuario en
     * el dispositivo? Escribe tu respuesta ANTES de seguir y compruébala en la
     * sección 5.5 de la práctica. Fíjate en qué funciones ofrece el DAO y en
     * cuáles se están llamando de verdad.
     */
    suspend fun cerrarSesion() {
        withContext(Dispatchers.IO) {
            val propietario = sesion.obtenerUsuario()
            if (propietario != null) {
                dao.borrarDe(propietario)
            }
            sesion.cerrarSesion()
        }
    }
}
