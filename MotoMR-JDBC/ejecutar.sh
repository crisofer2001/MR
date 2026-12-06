#!/bin/bash
# Compila y ejecuta la interfaz de Moto MR (Git Bash, Linux o macOS). Requiere JDK 11 o superior.
cd "$(dirname "$0")" || exit 1
mkdir -p bin
javac -encoding UTF-8 -d bin $(find src -name "*.java") || { echo "Error al compilar"; exit 1; }
JAR=$(ls lib/mysql-connector-j-*.jar 2>/dev/null | head -1)
if [ -z "$JAR" ]; then
    echo "Falta el conector mysql-connector-j en la carpeta lib"
    exit 1
fi
case "$(uname -s)" in
    MINGW*|MSYS*|CYGWIN*) SEPARADOR=";" ;;
    *) SEPARADOR=":" ;;
esac
java -cp "bin${SEPARADOR}${JAR}" com.motomr.principal.Main
