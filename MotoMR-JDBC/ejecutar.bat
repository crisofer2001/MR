@echo off
rem Compila y ejecuta la interfaz de Moto MR (Windows). Requiere JDK 11 o superior.
cd /d "%~dp0"
if not exist bin mkdir bin
where javac >nul 2>&1
if errorlevel 1 (
    echo No se encontro javac. Instale un JDK 11 o superior y agregue su carpeta bin al PATH.
    pause
    exit /b 1
)
javac -encoding UTF-8 -sourcepath src -d bin src\com\motomr\principal\Main.java src\com\motomr\principal\MainConsola.java
if errorlevel 1 (
    echo Error al compilar. Revise los mensajes anteriores.
    pause
    exit /b 1
)
java -cp "bin;lib\*" com.motomr.principal.Main
pause
