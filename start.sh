#!/bin/bash

# Script para iniciar PracticaExpo en diferentes modos

set -e

echo "╔════════════════════════════════════════════╗"
echo "║       PracticaExpo - Startup Script        ║"
echo "╚════════════════════════════════════════════╝"
echo ""

# Verificar que Java esté instalado
if ! command -v java &> /dev/null; then
    echo "❌ Error: Java no está instalado"
    exit 1
fi

echo "✓ Java encontrado: $(java -version 2>&1 | head -n 1)"

# Verificar Maven
if ! command -v mvn &> /dev/null; then
    echo "❌ Error: Maven no está instalado"
    exit 1
fi

echo "✓ Maven encontrado: $(mvn -v | head -n 1)"
echo ""

# Menú de opciones
echo "Selecciona modo de ejecución:"
echo "1) Desarrollo (dev)"
echo "2) Producción (prod)"
echo "3) Tests"
echo "4) Compilar solo"
echo ""

read -p "Ingresa opción (1-4): " option

case $option in
    1)
        echo "🚀 Iniciando en modo DESARROLLO..."
        mvn clean spring-boot:run -Dspring-boot.run.arguments="--spring.profiles.active=dev"
        ;;
    2)
        echo "🚀 Iniciando en modo PRODUCCIÓN..."
        mvn clean spring-boot:run -Dspring-boot.run.arguments="--spring.profiles.active=prod"
        ;;
    3)
        echo "🧪 Ejecutando TESTS..."
        mvn clean test
        ;;
    4)
        echo "🔨 Compilando proyecto..."
        mvn clean compile
        ;;
    *)
        echo "❌ Opción inválida"
        exit 1
        ;;
esac

echo ""
echo "✓ Listo"

