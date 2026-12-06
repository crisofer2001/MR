#!/bin/bash
# Genera el war sin Maven. Uso: bash construir.sh [ruta-de-Tomcat]
# Ejemplo: bash construir.sh /c/tomcat/apache-tomcat-10.1.62
TOMCAT="${1:-/c/tomcat/apache-tomcat-10.1.62}"
cd "$(dirname "$0")" || exit 1

rm -rf target/war target/motomr-web.war
mkdir -p target/war/WEB-INF/classes target/war/WEB-INF/lib

javac -encoding UTF-8 -cp "$TOMCAT/lib/servlet-api.jar" -d target/war/WEB-INF/classes \
    $(find src/main/java -name "*.java") || { echo "Error al compilar"; exit 1; }
cp -r src/main/webapp/* target/war/
cp -r src/main/resources/* target/war/WEB-INF/classes/
cp ../MotoMR-JDBC/lib/mysql-connector-j-8.4.0.jar target/war/WEB-INF/lib/ \
    || { echo "Falta el conector en ../MotoMR-JDBC/lib"; exit 1; }
(cd target/war && jar cf ../motomr-web.war *)

mkdir -p dist
cp target/motomr-web.war dist/motomr-web.war
cp target/motomr-web.war "$TOMCAT/webapps/"
echo "Listo: dist/motomr-web.war (copiado tambien a $TOMCAT/webapps)"
