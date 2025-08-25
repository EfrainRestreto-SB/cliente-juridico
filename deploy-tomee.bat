@echo off
REM Script de deployment para Cliente Juridico en Apache TomEE
REM Autor: Equipo de Desarrollo Davivienda
REM Fecha: 2025-08-11

echo =========================================
echo  Cliente Juridico - TomEE Deployment
echo =========================================

REM Verificar que existe TOMEE_HOME
if "%TOMEE_HOME%"=="" (
    echo ERROR: Variable TOMEE_HOME no esta definida
    echo Por favor, configurar TOMEE_HOME apuntando al directorio de TomEE
    pause
    exit /b 1
)

echo TOMEE_HOME: %TOMEE_HOME%

REM Verificar que existe el directorio webapps
if not exist "%TOMEE_HOME%\webapps" (
    echo ERROR: Directorio %TOMEE_HOME%\webapps no existe
    echo Verificar que TOMEE_HOME apunta a una instalacion valida de TomEE
    pause
    exit /b 1
)

REM Compilar el proyecto
echo.
echo [1/5] Compilando proyecto...
call mvnw.cmd clean package
if errorlevel 1 (
    echo ERROR: Error al compilar el proyecto
    pause
    exit /b 1
)

REM Verificar que existe el WAR
if not exist "target\cliente-juridico.war" (
    echo ERROR: No se encontro el archivo cliente-juridico.war
    echo Verificar que la compilacion fue exitosa
    pause
    exit /b 1
)

REM Parar TomEE si esta ejecutandose
echo.
echo [2/5] Parando TomEE...
if exist "%TOMEE_HOME%\bin\shutdown.bat" (
    call "%TOMEE_HOME%\bin\shutdown.bat"
    timeout /t 5 /nobreak > nul
) else (
    echo WARNING: No se encontro shutdown.bat, continuando...
)

REM Eliminar version anterior si existe
echo.
echo [3/5] Eliminando version anterior...
if exist "%TOMEE_HOME%\webapps\cliente-juridico.war" (
    del "%TOMEE_HOME%\webapps\cliente-juridico.war"
    echo Archivo WAR anterior eliminado
)
if exist "%TOMEE_HOME%\webapps\cliente-juridico" (
    rmdir /s /q "%TOMEE_HOME%\webapps\cliente-juridico"
    echo Directorio de aplicacion anterior eliminado
)

REM Copiar nuevo WAR
echo.
echo [4/5] Desplegando nuevo WAR...
copy "target\cliente-juridico.war" "%TOMEE_HOME%\webapps\"
if errorlevel 1 (
    echo ERROR: Error al copiar el archivo WAR
    pause
    exit /b 1
)
echo WAR copiado exitosamente

REM Iniciar TomEE
echo.
echo [5/5] Iniciando TomEE...
if exist "%TOMEE_HOME%\bin\startup.bat" (
    start "TomEE" "%TOMEE_HOME%\bin\startup.bat"
    echo TomEE iniciado
) else (
    echo ERROR: No se encontro startup.bat
    pause
    exit /b 1
)

echo.
echo =========================================
echo  Deployment completado exitosamente!
echo =========================================
echo.
echo La aplicacion estara disponible en:
echo   http://localhost:8080/cliente-juridico/
echo.
echo Endpoints disponibles:
echo   POST http://localhost:8080/cliente-juridico/accounts
echo   GET  http://localhost:8080/cliente-juridico/accounts/health
echo.
echo Para verificar logs: %TOMEE_HOME%\logs\catalina.out
echo.
pause
