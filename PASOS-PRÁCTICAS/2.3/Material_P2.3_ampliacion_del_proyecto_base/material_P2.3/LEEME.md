# Material de la práctica P2.3 · Ampliación del proyecto base

Este paquete **no sustituye** al material de P2.2: lo amplía. Para usarlo
necesitas el proyecto de P2.2 montado y funcionando contra el backend, que es
el mismo de siempre y no cambia en esta práctica.

Si todavía no has hecho P2.2, hazla primero con su propio paquete
(`Material_comun_backend_y_proyecto_base.zip`) y vuelve aquí después.

## Qué contiene

    ui/PantallaDetalle.kt     Pantalla nueva: muestra un elemento concreto

Un solo fichero. Cópialo a:

    app/src/main/java/es/uma/seguridad/appbase/ui/

junto a `PantallaLogin.kt`, `PantallaLista.kt` y `Navegacion.kt`. No sustituye
a ninguno de los que ya tienes: es un fichero nuevo que se suma a ellos.

El backend no cambia. Sigue usando el que ya tienes, con el mismo comando de
arranque de P2.2.

## Por qué te la damos escrita

Por la misma razón que en P2.2: lo que se evalúa en esta asignatura no es tu
destreza con Compose, sino lo que seas capaz de demostrar sobre la aplicación.
Construir una pantalla más no te enseñaría nada nuevo sobre seguridad.

Pero **léela**, porque tiene una ausencia deliberada: no comprueba la sesión
por ningún lado. No pregunta si hay token, ni si el elemento es tuyo, ni si
deberías estar viendo esto. Eso no es una simplificación didáctica —es como se
escriben las pantallas en un proyecto real, y es correcto que sea así—, y es
exactamente el objeto del paso 4 de la práctica.

## Lo que cambias tú

El fichero nuevo por sí solo no hace nada: hay que conectarlo. Son cinco
cambios pequeños en ficheros que ya tienes, y los haces tú, uno por capa.

| Fichero | Qué se añade |
|---|---|
| `datos/ApiServicio.kt` | La llamada al endpoint de un elemento por su identificador |
| `datos/Repositorio.kt` | La función que la invoca y decide qué pasa sin token |
| `VistaModelo.kt` | El estado de la pantalla nueva, y su limpieza al cerrar sesión |
| `ui/PantallaLista.kt` | Hacer pulsables las tarjetas del listado |
| `ui/Navegacion.kt` | La ruta `detalle/{id}` con su argumento |

**El código exacto de cada uno, y la razón de seguridad de cada uno, están en
el paso 1 de la guía de la práctica** (apartados 1b a 1f). No los copies de
memoria: cada cambio toca una capa distinta, y entender cómo encajan las seis
piezas es la mitad de la sesión 2.5.

Un recordatorio que en P2.2 costó tiempo a más de uno: cuando sustituyas o
amplíes un fichero, ábrelo y edita dentro. Pegar un bloque debajo del que ya
estaba deja dos declaraciones con el mismo nombre, y los errores que salen no
señalan la causa.

## Comprobación

Al terminar el paso 1, pulsar una tarjeta del listado abre la pantalla de
detalle con los datos correctos, y el botón Volver regresa al listado. A partir
de ahí empieza lo interesante: abrir esa misma pantalla **desde fuera de la
aplicación**, sin haber iniciado sesión, y averiguar qué te detiene.

## Advertencia

La aplicación que se construye en el Bloque II es **deliberadamente insegura**.
Esta práctica le añade además un componente exportado y un enlace profundo sin
ninguna comprobación. No debe usarse fuera del aula ni exponerse a Internet. En
el Bloque III se cierra cada una de esas vías.
