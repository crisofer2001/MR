@echo off
rem Compila y ejecuta la interfaz de Moto MR (Windows). Requiere JDK 11 o superior.
cd /d "%~dp0"
if not exist bin mkdir bin
javac -encoding UTF-8 -d bin src\com\motomr\conexion\*.java src\com\motomr\modelo\*.java src\com\motomr\dao\*.java src\com\motomr\vista\*.java src\com\motomr\principal\*.java
if errorlevel 1 (
    echo Error al compilar. Verifique que el JDK este instalado.
    pause
    exit /b 1
)
java -cp "bin;lib\*" com.motomr.principal.Main
pause
