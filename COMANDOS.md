# 🎯 COMANDOS ÚTILES - PracticaExpo

## 🚀 INICIAR LA APLICACIÓN

### Windows
```bash
# Opción 1: Script interactivo
.\start.bat

# Opción 2: Comando directo - Desarrollo
mvn spring-boot:run -Dspring.profiles.active=dev

# Opción 3: Comando directo - Producción
mvn spring-boot:run -Dspring.profiles.active=prod

# Opción 4: Docker
docker-compose up -d
```

### Linux/Mac
```bash
# Opción 1: Script interactivo
./start.sh

# Opción 2: Maven - Desarrollo
mvn spring-boot:run -Dspring-boot.run.arguments="--spring.profiles.active=dev"

# Opción 3: Maven - Producción
mvn spring-boot:run -Dspring-boot.run.arguments="--spring.profiles.active=prod"

# Opción 4: Docker
docker-compose up -d
```

---

## 🔨 COMPILACIÓN Y BUILD

```bash
# Compilar solo (sin tests)
mvn clean compile

# Compilar con tests
mvn clean compile test

# Build del proyecto completo
mvn clean package

# Build sin tests
mvn clean package -DskipTests

# Build con perfil específico
mvn clean package -Dspring.profiles.active=prod

# Build Docker
docker build -t practicaexpo:latest -f Dockerfile.txt .
```

---

## 🧪 TESTING

```bash
# Ejecutar todos los tests
mvn test

# Ejecutar test específico
mvn test -Dtest=UsuarioServiceTest

# Ejecutar test de clase específica
mvn test -Dtest=UsuarioControllerTest

# Ejecutar test específico con nombre de método
mvn test -Dtest=UsuarioServiceTest#testListarUsuarios

# Ver cobertura
mvn jacoco:report

# Ejecutar tests en paralelo
mvn test -T 4

# Debug test
mvn test -Dtest=UsuarioServiceTest -X
```

---

## 📊 ANÁLISIS DE CÓDIGO

```bash
# SonarQube (requiere servidor activo)
mvn sonar:sonar -Dsonar.host.url=http://localhost:9000 -Dsonar.login=tu_token

# Análisis con SpringBoot Actuator
curl http://localhost:8080/actuator/metrics

# Generar reporte de dependencias
mvn dependency:tree

# Validar CVE en dependencias
mvn dependency-check:check
```

---

## 🔍 INSPECCIÓN DE BASE DE DATOS

```bash
# Conectar a PostgreSQL (desde el contenedor Docker)
docker exec -it practicaexpo-db psql -U postgres -d webservices_db

# Comandos SQL útiles dentro de psql:
\dt                          # Listar tablas
\d+ usuarios                 # Detalles tabla usuarios
SELECT * FROM usuarios;      # Ver usuarios
SELECT * FROM productos;     # Ver productos
\q                           # Salir
```

---

## 🐳 DOCKER

```bash
# Iniciar con docker-compose
docker-compose up -d

# Ver logs
docker-compose logs -f practicaexpo
docker-compose logs -f practicaexpo-db

# Detener servicios
docker-compose down

# Detener sin perder datos
docker-compose stop

# Reiniciar servicios
docker-compose restart

# Ejecutar comando dentro del contenedor
docker exec -it practicaexpo-app bash

# Ver estado de contenedores
docker-compose ps

# Eliminar todo (cuidado!)
docker-compose down -v
```

---

## 📝 LOGGING

```bash
# Ver logs en tiempo real
tail -f logs/application.log

# Ver últimas 50 líneas
tail -50 logs/application.log

# Buscar errores
grep ERROR logs/application.log

# Buscar warnings
grep WARN logs/application.log

# Ver logs con patrón específico
grep "UsuarioController" logs/application.log

# Ver logs de hoy
tail -f logs/application-$(date +%Y-%m-%d).log

# Limpiar logs antiguos
rm logs/application-*.log
```

---

## 🔐 SEGURIDAD

```bash
# Verificar dependencias vulnerables
mvn dependency-check:check

# Validar CVE específicas
mvn org.owasp:dependency-check-maven:check

# Verificar headers de seguridad
curl -i http://localhost:8080/swagger-ui.html | grep -i "X-"

# Test CORS
curl -H "Origin: http://localhost:3000" \
     -H "Access-Control-Request-Method: POST" \
     -H "Access-Control-Request-Headers: Content-Type" \
     -X OPTIONS http://localhost:8080/api/usuarios
```

---

## 📡 API TESTING CON CURL

### Usuarios

```bash
# Listar usuarios (con paginación)
curl -X GET "http://localhost:8080/api/usuarios?page=0&size=10" \
     -H "Content-Type: application/json"

# Obtener usuario específico
curl -X GET "http://localhost:8080/api/usuarios/1" \
     -H "Content-Type: application/json"

# Crear usuario (Requiere autenticación)
curl -X POST "http://localhost:8080/api/usuarios" \
     -H "Content-Type: application/json" \
     -d '{
       "nombre": "Juan Pérez",
       "email": "juan@example.com",
       "rol": "USER",
       "activo": true
     }'

# Actualizar usuario
curl -X PUT "http://localhost:8080/api/usuarios/1" \
     -H "Content-Type: application/json" \
     -d '{
       "nombre": "Juan Actualizado",
       "email": "juan.nuevo@example.com",
       "rol": "ADMIN"
     }'

# Eliminar usuario
curl -X DELETE "http://localhost:8080/api/usuarios/1"
```

### Productos

```bash
# Listar productos
curl -X GET "http://localhost:8080/api/productos?page=0&size=10"

# Crear producto
curl -X POST "http://localhost:8080/api/productos" \
     -H "Content-Type: application/json" \
     -d '{
       "nombre": "Laptop",
       "descripcion": "Laptop Dell",
       "precio": 999.99
     }'

# Eliminar producto
curl -X DELETE "http://localhost:8080/api/productos/1"
```

### Health & Metrics

```bash
# Health check
curl http://localhost:8080/actuator/health

# Todas las métricas
curl http://localhost:8080/actuator/metrics

# Métrica específica
curl http://localhost:8080/actuator/metrics/http.server.requests
```

---

## 📚 DOCUMENTACIÓN

```bash
# Swagger UI (en navegador)
http://localhost:8080/swagger-ui.html

# OpenAPI JSON
curl http://localhost:8080/v3/api-docs

# OpenAPI YAML
curl http://localhost:8080/v3/api-docs.yaml
```

---

## 🔧 CONFIGURACIÓN Y VARIABLES

```bash
# Ver variables de entorno activas
curl http://localhost:8080/actuator/env | grep -i "spring"

# Ver configuración activa
curl http://localhost:8080/actuator/configprops

# Ver profile activo
curl http://localhost:8080/actuator/env | grep "spring.profiles.active"
```

---

## 🧹 LIMPIAR Y RESETEAR

```bash
# Limpiar target
mvn clean

# Limpiar completamente
mvn clean -X

# Reconstruir desde cero
mvn clean install

# Reconstruir sin tests
mvn clean install -DskipTests

# Limpiar caché Maven
rm -rf ~/.m2/repository/com/example/

# Resetear BD (si está en contenedor)
docker-compose down -v
docker-compose up -d
```

---

## 🐛 DEBUGGING

```bash
# Ejecutar en modo debug
mvn spring-boot:run -Dspring-boot.run.jvmArguments="-Xdebug -Xrunjdwp:transport=dt_socket,server=y,suspend=y,address=5005"

# Activar logs de Spring Web
mvn spring-boot:run -Dlogging.level.org.springframework.web=DEBUG

# Activar logs de Hibernate
mvn spring-boot:run -Dlogging.level.org.hibernate=DEBUG

# Ver SQL generado
mvn spring-boot:run -Dspring.jpa.properties.hibernate.format_sql=true

# Debug de OAuth2
mvn spring-boot:run -Dlogging.level.org.springframework.security=DEBUG
```

---

## 📦 DEPENDENCIAS

```bash
# Ver árbol de dependencias
mvn dependency:tree

# Ver dependencias nuevas
mvn dependency:tree -Dincludes=org.springframework

# Ver versiones de dependencias
mvn versions:display-dependency-updates

# Actualizar versiones
mvn versions:use-latest-versions

# Ver conflictos
mvn dependency:analyze
```

---

## 🚀 DEPLOYMENT

```bash
# Empaquetar para producción
mvn clean package -Dspring.profiles.active=prod

# Ejecutar JAR en producción
java -jar target/PracticaExpo-0.0.1-SNAPSHOT.jar --spring.profiles.active=prod

# Ejecutar con más memoria
java -Xmx512m -Xms256m -jar target/PracticaExpo-0.0.1-SNAPSHOT.jar

# Ejecutar en background
nohup java -jar target/PracticaExpo-0.0.1-SNAPSHOT.jar > app.log 2>&1 &

# Ver procesos Java
ps aux | grep java

# Matar proceso
kill -9 <PID>
```

---

## 📊 MONITOREO

```bash
# Ver uso de recursos
curl http://localhost:8080/actuator/metrics/jvm.memory.used

# Ver threads activos
curl http://localhost:8080/actuator/metrics/jvm.threads.live

# Ver requests totales
curl http://localhost:8080/actuator/metrics/http.server.requests

# Usar prometheus (si está configurado)
curl http://localhost:8080/actuator/prometheus
```

---

## 💡 TIPS Y ATAJOS

```bash
# Alias útiles (agregar a ~/.bash_profile o ~/.bashrc)
alias cdb='cd ~/proyectos/PracticaExpo'
alias mvndev='mvn spring-boot:run -Dspring.profiles.active=dev'
alias mvntest='mvn clean test'
alias dockerup='docker-compose up -d'
alias dockerlog='docker-compose logs -f'

# Ejecutar desde cualquier ubicación
export PATH="$PATH:~/proyectos/PracticaExpo"

# Script bash para iniciar
#!/bin/bash
cd ~/proyectos/PracticaExpo
./start.sh
```

---

## ⚠️ SOLUCIÓN DE PROBLEMAS

```bash
# Puerto 8080 en uso
lsof -i :8080
kill -9 <PID>

# PostgreSQL no conecta
docker-compose ps
docker-compose logs postgres

# Tests fallando
mvn clean test -X

# Swagger no se muestra
curl http://localhost:8080/v3/api-docs

# CORS error
curl -H "Origin: http://localhost:3000" \
     -H "Access-Control-Request-Method: POST" \
     -X OPTIONS http://localhost:8080/api/usuarios

# Out of memory
export MAVEN_OPTS="-Xmx1024m -Xms512m"
```

---

## 📅 MANTENIMIENTO

```bash
# Ejecutar periodicidad (cron job)
# Cada hora: 0 * * * * cd /path && mvn test
# Cada día: 0 0 * * * cd /path && mvn clean package

# Backup de BD
docker exec practicaexpo-db pg_dump -U postgres webservices_db > backup.sql

# Restaurar BD
docker exec -i practicaexpo-db psql -U postgres webservices_db < backup.sql

# Ver tamaño de BD
docker exec practicaexpo-db psql -U postgres -c "SELECT pg_size_pretty(pg_database_size('webservices_db'));"
```

---

**Pro Tips:** 
- Usa `alias` para comandos frecuentes
- Guarda `.env` en `.gitignore` (nunca commitear)
- Ejecuta tests antes de cada commit
- Revisa logs regularmente
- Mantén dependencias actualizadas

---

*Última actualización: Marzo 2024*

