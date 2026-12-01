# ===========================================================================
#  Variables de la practica P3.3  ·  Windows (PowerShell)
#
#  DESTINO: la raiz del proyecto, al lado de settings.gradle.kts
#
#  HAY QUE VOLVER A CARGARLO EN CADA TERMINAL NUEVO, asi:
#
#      cd C:\ruta\a\vuestro\AppBase
#      . .\variables.ps1
#
#  El PUNTO y el ESPACIO del principio son imprescindibles. Sin ellos las
#  variables se definen dentro del guion y se pierden al terminar, y las
#  ordenes de la guia fallan con un mensaje que no dice la verdad:
#
#      The expression after '&' in a pipeline element produced an object
#      that was not valid.
#
#  Eso significa, siempre, que la variable esta vacia.
# ===========================================================================


# ----- LO UNICO QUE HAY QUE CAMBIAR ---------------------------------------
$proyecto = "C:\Users\CAMBIAD_ESTO\AndroidStudioProjects\AppBase"
$material = "C:\Users\CAMBIAD_ESTO\Downloads\Material_P3.3_endurecimiento"
$paquete  = "es.uma.seguridad.appbase"

# jadx: la ruta a jadx.bat DENTRO de la carpeta donde lo descomprimisteis en
# P2.1. Ningun guion puede adivinarla, asi que se escribe a mano. Si lo
# teneis en el PATH, dejadla vacia y se busca sola.
#
#   Ejemplo:  C:\Users\vosotros\Documentos\SEM\Tools\jadx\bin\jadx.bat
#
# Sirve en el paso 6. Si no la poneis, ese paso falla con un mensaje que
# habla de un fichero que no existe, no de una variable mal puesta.
$jadx = ""
# --------------------------------------------------------------------------


# El SDK de Android. Si lo instalasteis en otro sitio, cambiad esta linea:
# la ruta real se ve en Android Studio, en
#     File > Settings > Languages & Frameworks > Android SDK
$sdk = "$env:LOCALAPPDATA\Android\Sdk"

# build-tools: se coge la version mas reciente instalada, para no tener que
# escribir el numero a mano ni acordarse de cual era.
$bt = $null
if (Test-Path "$sdk\build-tools") {
    $bt = (Get-ChildItem "$sdk\build-tools" -Directory |
           Sort-Object Name -Descending | Select-Object -First 1).FullName
}

# keytool viene con el JDK que trae Android Studio. Cambia de sitio segun la
# version, asi que se prueban los tres habituales.
$keytool = $null
foreach ($ruta in @(
        "C:\Program Files\Android\Android Studio\jbr\bin\keytool.exe",
        "C:\Program Files\Android\Android Studio\jre\bin\keytool.exe",
        "$env:JAVA_HOME\bin\keytool.exe")) {
    if ($ruta -and (Test-Path $ruta)) { $keytool = $ruta; break }
}

# jadx: si arriba lo dejasteis vacio, se intenta el PATH. No se inventa
# ninguna ruta por omision: una variable que apunta a un sitio donde no hay
# nada es peor que una vacia, porque el error que da luego no dice la verdad.
if (-not $jadx) { $jadx = (Get-Command jadx -ErrorAction SilentlyContinue).Source }

# El artefacto que se audita durante toda la practica. No existe hasta que
# lo construyais en el paso 1.
$apk = "$proyecto\app\build\outputs\apk\release\app-release.apk"


# ----- COMPROBACION -------------------------------------------------------
function Mostrar($nombre, $valor, $comprobarRuta) {
    $marca = "    "
    if (-not $valor) { $marca = " !! " }
    elseif ($comprobarRuta -and -not (Test-Path $valor)) { $marca = "  ? " }
    "{0}{1,-9}= {2}" -f $marca, $nombre, $valor
}

""
Mostrar "proyecto" $proyecto $true
Mostrar "material" $material $true
Mostrar "paquete"  $paquete  $false
Mostrar "sdk"      $sdk      $true
Mostrar "bt"       $bt       $true
Mostrar "keytool"  $keytool  $true
Mostrar "jadx"     $jadx     $true
Mostrar "apk"      $apk      $false
""
" !!  vacia: hay que arreglarla antes de seguir."
"  ?  definida, pero esa ruta no existe: hay que arreglarla, sin"
"     excepciones. Una ruta que no existe da luego un error que habla"
"     del fichero y no de la variable, y se pierde un rato largo"
"     buscando donde no es."
""
