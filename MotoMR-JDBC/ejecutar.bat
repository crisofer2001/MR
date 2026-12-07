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
if exist bin\sources.txt del /q bin\sources.txt
for /r src %%f in (*.java) do echo "%%f" >> bin\sources.txt
javac -encoding UTF-8 -d bin @bin\sources.txt
if errorlevel 1 (
    echo Error al compilar. Revise los mensajes anteriores.
    pause
    exit /b 1
)
del /q bin\sources.txt
java -cp "bin;lib\*" com.motomr.principal.Main
pause
