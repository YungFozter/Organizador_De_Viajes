@echo off
echo Configurando variables de entorno de Java...

REM Buscar el JDK instalado
set "JAVA_HOME=C:\Program Files\Java\jdk-17"
if not exist "%JAVA_HOME%" set "JAVA_HOME=C:\Program Files\Eclipse Adoptium\jdk-17.0.9.9-hotspot"
if not exist "%JAVA_HOME%" set "JAVA_HOME=C:\Program Files\BellSoft\LibericaJDK-17"

if not exist "%JAVA_HOME%" (
    echo No se encontró el JDK 17 en las ubicaciones comunes.
    echo Por favor, instala el JDK 17 desde https://adoptium.net/
    pause
    exit /b 1
)

echo JAVA_HOME establecido a: %JAVA_HOME%
set "PATH=%JAVA_HOME%\bin;%PATH%"

echo Verificando la versión de Java...
java -version

echo.
echo Configuración completada. Ahora puedes ejecutar: gradlew.bat clean build
pause
