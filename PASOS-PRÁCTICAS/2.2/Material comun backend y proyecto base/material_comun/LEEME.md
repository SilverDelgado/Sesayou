# Material común del proyecto

Este paquete acompaña al proyecto de la asignatura desde el Bloque II hasta el
final del Bloque III. No es material de una sola práctica: se entrega una vez y
se usa a lo largo de todo el curso.

## Contenido

    backend/          API REST de la asignatura, con modo HTTP y modo TLS.
                      Se entrega escrita dos veces, en Python y en Java:
                      los dos programas son equivalentes.
    proyecto_base/    Esqueleto de la aplicación Android, con la interfaz hecha

## Dónde se usa cada cosa

| Práctica | Qué se usa | Para qué |
|---|---|---|
| P2.2 | `proyecto_base/` y `backend/` en modo HTTP | Construir la lógica de la aplicación y consumir la API |
| P2.3 | `backend/` en modo HTTP | Comprobar que el servidor no verifica la autorización |
| P3.1 | `backend/` en modo HTTP | Punto de partida para cifrar el almacenamiento local |
| P3.2 | `backend/` en modo TLS y `generar_certificado.sh` | Interceptar el tráfico, cerrarlo y aplicar anclaje |

El backend arranca sin cifrar por defecto, que es el punto de partida deliberado
del curso. A partir de la práctica P3.2 se arranca en modo TLS. Conviene
conservar los dos modos: buena parte del valor didáctico está en comparar uno
con otro.

## Puesta en marcha rápida

    cd backend
    python3 servidor.py                       # modo sin cifrar, con Python
    java Servidor.java                        # lo mismo, con Java (utilizar uno de los dos)
    curl http://localhost:8080/api/salud

En Windows, `py servidor.py` y `curl.exe` en lugar de `curl`. Elige la versión
que prefieras: las dos hacen exactamente lo mismo, y para Java basta el JDK que
ya viene con Android Studio.

    ./generar_certificado.sh                  # a partir de P3.2
    PUERTO=8443 CERT=cert.pem CLAVE=clave.pem python3 servidor.py

Cada carpeta tiene su propio LEEME con los detalles: endpoints, usuarios de
prueba, dependencias del proyecto Android y la lista de tareas de P2.2.

## Advertencia

Tanto el servidor como la aplicación base contienen debilidades intencionadas,
documentadas en `backend/LEEME.md`. Son material de estudio para los Bloques III
y IV. No deben usarse fuera del aula ni exponerse a Internet.
