# Inventario de dependencias · Práctica P3.3, paso 7

Grupo: ______________________    Fecha: ____________

Artefacto auditado: `app-release.apk`, versión ________

---

## 1. Los tres números

| Pregunta | Respuesta |
|---|---|
| Dependencias que declarasteis vosotros en `app/build.gradle.kts` | |
| Dependencias distintas que aparecen en `releaseRuntimeClasspath` | |
| Cuántas de ellas no elegisteis conscientemente | |

La diferencia entre la primera y la segunda cifra son las dependencias
transitivas: las que arrastran las que sí elegisteis. Ninguna auditoría
las ignora, porque el código de todas ellas se ejecuta con los permisos
de vuestra aplicación.

---

## 2. Las que declarasteis

Una fila por cada `implementation(...)` de vuestro fichero de construcción.

**Dónde están las versiones.** Si vuestro proyecto usa el catálogo de
versiones, en `app/build.gradle.kts` pone `libs.room.runtime` y el número
no aparece: está en `gradle/libs.versions.toml`. Leed los nombres en el
primero y las versiones en el segundo.

| Nombre | Versión | Fija o abierta | Para qué se usa |
|---|---|---|---|
| androidx.room:room-runtime | 2.6.1 | fija | Base de datos local |
| | | | |
| | | | |
| | | | |
| | | | |
| | | | |
| | | | |
| | | | |
| | | | |
| | | | |

Una versión es **abierta** si lleva `+`, `latest.release`, o un rango.
Una versión abierta significa que dos compilaciones del mismo código
pueden dar artefactos distintos, y que una actualización ajena puede
entrar en vuestra aplicación sin que nadie lo decida.

---

## 3. Las que no elegisteis y conviene mirar

De las transitivas, apuntad las que os llamen la atención: las que
hagan algo con la red, con la publicidad, con la identidad del
dispositivo o con el envío de datos de uso.

| Nombre | Quién la arrastra | Qué hace | Decisión |
|---|---|---|---|
| | | | |
| | | | |
| | | | |

En la columna de decisión: *se queda*, *se puede excluir*, o
*riesgo asumido y escrito en el apartado 5*.

---

## 4. Una frase para el documento de diseño

> La aplicación declara ____ dependencias y en el artefacto de
> publicación se resuelven ____ distintas. Todas con versión fija.
> Las que no elegimos directamente son ____, y la única que
> nos ha hecho mirar dos veces es ____, porque ____.

(Reescribidla con vuestros números. Si alguna versión queda abierta a
propósito, decidlo aquí con el motivo.)
