# Guía del código · Práctica P2.2

La capa de datos **está escrita y funciona**. En P2.2 no hay que implementarla:
hay que leerla, ejecutarla y entender por qué la aplicación que resulta es
insegura. Esto no es un curso de programación; es un curso de seguridad, y lo
que se evalúa es lo que seas capaz de demostrar sobre esta aplicación, no lo
que seas capaz de teclear.

## Orden de lectura

Cada fichero se entiende mejor si se leen en este orden. Son unas 350 líneas en
total, y más de la mitad son comentarios.

| # | Fichero | Qué hace | Teoría |
|---|---|---|---|
| 1 | `modelo/Modelo.kt` | La forma de los datos y los estados de pantalla | 2.4.3 |
| 2 | `datos/SesionLocal.kt` | Guarda el token en un XML, en claro | 2.2.5 |
| 3 | `datos/BaseDatos.kt` | La copia local con Room, sin cifrar | 2.5.5 |
| 4 | `datos/ApiServicio.kt` | Las llamadas al backend y el cliente HTTP | 2.5.5 |
| 5 | `datos/Repositorio.kt` | Une las tres piezas, con corrutinas | 2.4.5 · 2.5.4 |
| 6 | `VistaModelo.kt` | El estado de las pantallas | 2.5.2 |
| 7 | `ui/` y `MainActivity.kt` | La interfaz. Se estudia en 2.5 y se toca en P2.3 | 2.5 |

## Las cinco cosas que hay que localizar

Mientras lees, busca estos cinco puntos concretos. Son los que vas a comprobar
con evidencias en la sección 5 de la práctica.

1. **Dónde se guarda el token** y con qué protección — `SesionLocal.kt`.
2. **La línea que registra el objeto de la respuesta** de acceso, y por qué eso
   imprime el token aunque nadie lo haya pedido — `Repositorio.kt`.
3. **El nivel del interceptor de red**, y qué acaba en logcat por su culpa —
   `ApiServicio.kt`.
4. **Dónde queda la copia local** de los elementos y con qué formato —
   `BaseDatos.kt`.
5. **Qué borra exactamente el cierre de sesión**, y qué no —
   `Repositorio.cerrarSesion()`.

El quinto es el más importante de los cinco. Responde antes de ejecutar nada.

## Preguntas para el cuaderno

Están repartidas por el código con la marca `PARA EL CUADERNO`. Recógelas todas:

- Si añadieras un estado `SesionCaducada` a `EstadoUi`, ¿qué te diría el
  compilador? ¿Y si las pantallas usaran un `else` genérico? *(Modelo.kt)*
- La dirección del backend queda escrita en el artefacto y se recupera
  decompilándolo. ¿Es un problema? ¿Y si fuera una clave? *(ApiServicio.kt)*
- ¿Qué ocurriría si el interceptor de registro llegase a la versión publicada?
  ¿Quién puede leer esos registros y con qué privilegios? *(ApiServicio.kt)*
- ¿Basta el cierre de sesión para que no quede nada del usuario en el
  dispositivo? *(Repositorio.kt y VistaModelo.kt)*

## Lo único que vas a cambiar

Una función, `Repositorio.cerrarSesion()`, y **el código ya está escrito**:
está en la sección 5.6 de la práctica, con la explicación línea por línea. No
vayas a buscarlo antes de tiempo. El orden correcto es éste:

1. En la sección 5.5 compruebas, con la base de datos en la mano, que cerrar
   sesión deja rastros del usuario anterior.
2. En la 5.6 aplicas la corrección y **vuelves a medir** para demostrar que
   ahora no quedan.

Lo que se evalúa no es que sepas teclearlo: es que sepas enseñar la evidencia
de antes y la de después. Y hay un detalle del que conviene darse cuenta al
leerlo: la dificultad no está en *qué* se llama —eso lo encuentras mirando el
DAO— sino en **en qué orden**. Un orden equivocado compila, se ejecuta, parece
correcto y no borra nada; sólo lo delata volver a extraer la base de datos.

La programación "de verdad" llega en la parte de grupo, donde hay que adaptar
este código a vuestro caso de uso.
