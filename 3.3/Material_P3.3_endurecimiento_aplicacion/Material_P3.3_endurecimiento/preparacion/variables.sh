# ===========================================================================
#  Variables de la practica P3.3  ·  Linux y macOS
#
#  DESTINO: la raiz del proyecto, al lado de settings.gradle.kts
#
#  HAY QUE VOLVER A CARGARLO EN CADA TERMINAL NUEVO, asi:
#
#      cd ~/ruta/a/vuestro/AppBase
#      source ./variables.sh
#
#  Con "source" (o con un punto: ". ./variables.sh") las variables se quedan
#  en vuestra sesion. Si lo lanzais como un guion normal, se definen dentro y
#  se pierden al terminar, y las ordenes de la guia fallan como si no
#  hubieseis escrito nada.
# ===========================================================================


# ----- LO UNICO QUE HAY QUE CAMBIAR ---------------------------------------
PROYECTO=~/AndroidStudioProjects/AppBase
MATERIAL=~/Descargas/Material_P3.3_endurecimiento
PAQUETE=es.uma.seguridad.appbase

# jadx: la ruta al ejecutable DENTRO de la carpeta donde lo descomprimisteis
# en P2.1. Ningun guion puede adivinarla, asi que se escribe a mano. Si lo
# teneis en el PATH, dejadla vacia y se busca sola.
#
#   Ejemplo:  JADX=~/Herramientas/jadx/bin/jadx
#
# Sirve en el paso 6. Si no la poneis, ese paso falla con un mensaje que
# habla de un fichero que no existe, no de una variable mal puesta.
JADX=""
# --------------------------------------------------------------------------


# El SDK de Android: en Linux y en macOS esta en sitios distintos.
SDK=~/Android/Sdk
[ -d "$SDK" ] || SDK=~/Library/Android/sdk

# build-tools: la version mas reciente instalada.
BT=""
if [ -d "$SDK/build-tools" ]; then
    BT="$SDK/build-tools/$(ls "$SDK/build-tools" | sort -V | tail -1)"
fi

KEYTOOL=$(command -v keytool 2>/dev/null)
# Si arriba se dejo vacia, se intenta el PATH. No se inventa ninguna ruta
# por omision: una variable que apunta a un sitio donde no hay nada es peor
# que una vacia, porque el error que da luego no dice la verdad.
[ -n "$JADX" ] || JADX=$(command -v jadx 2>/dev/null)

# El artefacto que se audita durante toda la practica. No existe hasta que
# lo construyais en el paso 1.
APK="$PROYECTO/app/build/outputs/apk/release/app-release.apk"

export PROYECTO MATERIAL PAQUETE SDK BT KEYTOOL JADX APK


# ----- COMPROBACION -------------------------------------------------------
mostrar() {   # $1 nombre   $2 valor   $3 "ruta" si hay que comprobarla
    if [ -z "$2" ]; then
        printf ' !! %-9s= \n' "$1"
    elif [ "$3" = "ruta" ] && [ ! -e "$2" ]; then
        printf '  ? %-9s= %s\n' "$1" "$2"
    else
        printf '    %-9s= %s\n' "$1" "$2"
    fi
}

echo
mostrar proyecto "$PROYECTO" ruta
mostrar material "$MATERIAL" ruta
mostrar paquete  "$PAQUETE"
mostrar sdk      "$SDK"      ruta
mostrar bt       "$BT"       ruta
mostrar keytool  "$KEYTOOL"  ruta
mostrar jadx     "$JADX"     ruta
mostrar apk      "$APK"
echo
echo ' !!  vacia: hay que arreglarla antes de seguir.'
echo '  ?  definida, pero esa ruta no existe: hay que arreglarla, sin'
echo '     excepciones. Una ruta que no existe da luego un error que'
echo '     habla del fichero y no de la variable, y se pierde un rato'
echo '     largo buscando donde no es.'
echo
