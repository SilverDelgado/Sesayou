# Material de la práctica P3.1 · Cifrar el almacenamiento local

Este paquete **no sustituye** al material de P2.2 ni al de P2.3: los amplía.
Necesitas tu proyecto de P2.2 montado y funcionando contra el backend, que es
el mismo de siempre y no cambia en esta práctica.

## Qué contiene

    datos/Cripto.kt            La clave y las operaciones. Fichero nuevo.
    datos/SesionLocal.kt       SUSTITUYE al de P2.2. Cifra antes de escribir.

    paso4/SesionLocal.kt       SUSTITUYE al anterior, pero SÓLO en el paso 4.
    paso4/PuertaBiometrica.kt  Fichero nuevo del paso 4.
    paso4/MainActivity.kt      SUSTITUYE al de P2.2, también en el paso 4.

Los dos primeros van en `app/src/main/java/es/uma/seguridad/appbase/datos/`.
Los de `paso4/` **no se copian al empezar**: el enunciado te dice cuándo, y por
qué no antes. Cuando llegue el momento:

    paso4/SesionLocal.kt       →  datos/      (sustituye)
    paso4/PuertaBiometrica.kt  →  ui/         (nuevo)
    paso4/MainActivity.kt      →  la raíz     (sustituye)

`MainActivity.kt` va donde ya estaba, junto a `VistaModelo.kt`. Sus comentarios
explican los tres cambios respecto al de P2.2: léelos antes de pegar, porque en
el paso 7 se pregunta por uno de ellos.

**Sustituir un fichero se hace abriéndolo, `Ctrl+A`, y pegando encima.** Nunca
colocando el cursor y pegando debajo. En P2.2 esto costó una hora a más de uno.

## Por qué te lo damos escrito

Por la misma razón que en P2.2 y P2.3: lo que se evalúa aquí no es tu destreza
con las APIs criptográficas de Android, sino que entiendas **qué protege cada
decisión y qué deja fuera**. Escribir a mano una llamada a `Cipher.getInstance`
no te enseña nada sobre seguridad; entender por qué el nonce va junto al dato y
por qué el cifrador se le entrega al diálogo, sí.

Pero **léelos**. Los comentarios de `Cripto.kt` y de `paso4/SesionLocal.kt` son
la mitad de la práctica, y las preguntas del cuaderno se contestan desde ahí.

## El orden importa

La práctica está dividida en dos mitades, y la frontera es el paso 4:

| | Clave | La aplicación | Qué demuestra |
|---|---|---|---|
| Pasos 1 a 3 | Sin autenticación | Funciona igual que antes | Los datos en disco dejan de ser legibles |
| Paso 4 | Con autenticación | Pide la huella al abrir | Ni un adversario con privilegios totales descifra sin la persona |

Entre las dos mitades hay que borrar los datos de la aplicación:

    adb shell pm clear <tu.paquete>

No es opcional. La clave del paso 1 ya existe en el almacén y **no cambia de
condiciones por editar el código**: las condiciones se fijan al crearla. Si no
la borras, seguirás usando la clave antigua y el paso 4 no hará nada visible.

## Advertencia

La aplicación del Bloque II es deliberadamente insegura y esta práctica cierra
sólo una de sus vías, la del dato en reposo. Sigue hablando por HTTP y sigue
teniendo componentes expuestos: eso es P3.2 y P3.3. No debe usarse fuera del
aula ni exponerse a Internet.
