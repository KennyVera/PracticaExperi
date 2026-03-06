@echo off
REM Script para iniciar PracticaExpo en Windows

echo.
echo ============================================
echo   PracticaExpo - Startup Script (Windows)
echo ============================================
echo.

REM Verificar que Java esté instalado
java -version >nul 2>&1
if errorlevel 1 (
    echo Error: Java no esta instalado
    pause
    exit /b 1
)

echo OK - Java encontrado
echo OK - Maven encontrado
echo.

echo Selecciona modo de ejecucion:
echo 1) Desarrollo (dev)
echo 2) Produccion (prod)
echo 3) Tests
echo 4) Compilar solo
echo.

set /p option="Ingresa opcion (1-4): "

if "%option%"=="1" (
    echo.
    echo Iniciando en modo DESARROLLO...
    call mvn clean spring-boot:run -Dspring-boot.run.arguments="--spring.profiles.active=dev"
) else if "%option%"=="2" (
    echo.
    echo Iniciando en modo PRODUCCION...
    call mvn clean spring-boot:run -Dspring-boot.run.arguments="--spring.profiles.active=prod"
) else if "%option%"=="3" (
    echo.
    echo Ejecutando TESTS...
    call mvn clean test
) else if "%option%"=="4" (
    echo.
    echo Compilando proyecto...
    call mvn clean compile
) else (
    echo Error: Opcion invalida
    pause
    exit /b 1
)

echo.
echo Listo
pause

