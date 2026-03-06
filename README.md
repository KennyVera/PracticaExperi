# 🚀 PracticaExpo API - Spring Boot REST Service

API REST profesional desarrollada con Spring Boot 4.0.3, PostgreSQL, OAuth2 y SOAP WebServices.

## 📋 Características Principales

✅ **REST API** - CRUD completo con paginación  
✅ **OAuth2** - Autenticación con Google y Facebook  
✅ **SOAP WebServices** - Integración con WSDL  
✅ **PostgreSQL** - Base de datos relacional  
✅ **Swagger/OpenAPI** - Documentación interactiva  
✅ **Cache** - Mejora de rendimiento  
✅ **Logging** - Trazabilidad completa  
✅ **Tests** - Unitarios e integración  
✅ **CORS** - Configuración segura  
✅ **Profiles** - Dev, Test, Prod  

---

## 🏗️ Arquitectura

```
src/
├── main/
│   ├── java/com/example/practicaexpo/
│   │   ├── config/              # Configuraciones (Security, Swagger, Cache)
│   │   ├── controller/          # REST Controllers
│   │   ├── dto/                 # Data Transfer Objects
│   │   │   └── mapper/          # MapStruct Mappers
│   │   ├── entity/              # JPA Entities
│   │   ├── exception/           # Exception Handlers
│   │   ├── repository/          # Spring Data Repositories
│   │   ├── service/             # Business Logic
│   │   └── soap/                # SOAP WebServices
│   └── resources/
│       ├── application.properties
│       ├── application-dev.properties
│       ├── application-prod.properties
│       ├── application-test.properties
│       └── tax-service.xsd
└── test/
    └── java/                    # Unit & Integration Tests
```

---

## 📦 Dependencias Principales

```xml
<!-- Core -->
spring-boot-starter-web
spring-boot-starter-data-jpa

<!-- Database -->
postgresql
spring-boot-starter-test (H2 para tests)

<!-- Security & OAuth2 -->
spring-boot-starter-security
spring-boot-starter-security-oauth2-client

<!-- API Documentation -->
springdoc-openapi-starter-webmvc-ui (v2.0.2)

<!-- Mapeo de objetos -->
mapstruct (v1.5.5)

<!-- Logging -->
spring-boot-starter-logging
logstash-logback-encoder

<!-- Monitoreo -->
spring-boot-starter-actuator
micrometer-core

<!-- SOAP -->
spring-boot-starter-webservices
wsdl4j

<!-- Testing -->
spring-boot-starter-test
spring-boot-starter-security-test
io.rest-assured
```

---

## 🚀 Instalación y Configuración

### Requisitos
- **Java 17+**
- **Maven 3.6+**
- **PostgreSQL 12+**

### 1. Clonar repositorio
```bash
git clone https://github.com/tu-usuario/PracticaExpo.git
cd PracticaExpo
```

### 2. Configurar base de datos
```bash
# Crear base de datos PostgreSQL
createdb -U postgres webservices_db
```

### 3. Actualizar variables de entorno
Editar `src/main/resources/application.properties`:
```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/webservices_db
spring.datasource.username=postgres
spring.datasource.password=tu_contraseña
```

### 4. Compilar y ejecutar
```bash
# Compilar
mvn clean compile

# Ejecutar en desarrollo
mvn spring-boot:run -Dspring-boot.run.arguments="--spring.profiles.active=dev"

# Ejecutar en producción
mvn spring-boot:run -Dspring-boot.run.arguments="--spring.profiles.active=prod"

# Tests
mvn test
```

---

## 🔑 Endpoints Principales

### Usuarios
```
GET    /api/usuarios                    # Listar con paginación
GET    /api/usuarios/{id}               # Obtener por ID
POST   /api/usuarios                    # Crear nuevo
PUT    /api/usuarios/{id}               # Actualizar
DELETE /api/usuarios/{id}               # Eliminar (soft delete)
```

### Productos
```
GET    /api/productos                   # Listar con paginación
GET    /api/productos/{id}              # Obtener por ID
POST   /api/productos                   # Crear nuevo
PUT    /api/productos/{id}              # Actualizar
DELETE /api/productos/{id}              # Eliminar
```

### SOAP WebServices
```
GET    /ws/tax-service.wsdl             # Obtener WSDL
```

### Documentación
```
GET    /swagger-ui.html                 # Swagger UI
GET    /v3/api-docs                     # OpenAPI JSON
```

### Salud y Métricas
```
GET    /actuator/health                 # Health check
GET    /actuator/metrics                # Métricas
GET    /actuator/info                   # Información
```

---

## 🔒 Autenticación y Autorización

### OAuth2 (Google y Facebook)
1. El usuario es redirigido a `/oauth2/authorization/google` o Facebook
2. Se autentica con sus credenciales
3. Recibe un token JWT (implícito en sesión)
4. Puede acceder a endpoints autenticados

### Configuración de Orígenes CORS
```java
// Permitidos en desarrollo
http://localhost:3000
http://localhost:4200

// Permitidos en producción
https://www.practicaexpo.com
```

---

## 🗂️ Perfiles (Profiles)

### Desarrollo (dev)
```bash
mvn spring-boot:run -Dspring.profiles.active=dev
```
- DDL: `create-drop` (recrea BD en cada inicio)
- SQL: Visible en consola
- Logging: DEBUG
- Swagger: Habilitado
- Cache: Deshabilitado
- Actuator: Todos los endpoints

### Producción (prod)
```bash
mvn spring-boot:run -Dspring.profiles.active=prod
```
- DDL: `validate` (no modifica esquema)
- SQL: Oculto
- Logging: WARN
- Swagger: Deshabilitado
- Cache: Habilitado
- Actuator: Solo health y metrics

### Testing (test)
```bash
mvn test
```
- BD: H2 en memoria
- DDL: `create-drop`
- Logging: WARN (DEBUG en logs de la app)
- Cache: Deshabilitado

---

## 📊 Logging

Los logs se escriben en:
- **Consola**: Para desarrollo
- **Archivo**: `logs/application.log` (rotación automática)

### Niveles por módulo
```properties
# Root
logging.level.root=INFO

# Aplicación (más detallado)
logging.level.com.example.practicaexpo=DEBUG

# Spring Web
logging.level.org.springframework.web=INFO

# Spring Security
logging.level.org.springframework.security=INFO
```

### Formato
```
2024-03-05 10:30:45 [http-nio-8080-exec-1] DEBUG com.example.practicaexpo.service.UsuarioService - Obteniendo usuario con ID: 1
```

---

## 🧪 Testing

### Ejecutar todos los tests
```bash
mvn test
```

### Ejecutar test específico
```bash
mvn test -Dtest=UsuarioServiceTest
```

### Tests incluidos
- `UsuarioServiceTest` - Tests unitarios del servicio
- `UsuarioControllerTest` - Tests de integración del controlador

### Ejemplo de test unitario
```java
@Test
@DisplayName("Debe listar usuarios con paginación")
void testListarUsuarios() {
    Page<Usuario> page = new PageImpl<>(List.of(usuario));
    when(usuarioRepository.findByActivoTrue(any())).thenReturn(page);

    Page<Usuario> resultado = usuarioService.listarUsuarios(0, 10, "id");

    assertNotNull(resultado);
    assertEquals(1, resultado.getTotalElements());
}
```

---

## 📋 Validación de Datos

### Anotaciones JPA
```java
@NotBlank(message = "El nombre es obligatorio")
@Size(min = 2, max = 100)
@Email(message = "Formato de email inválido")
@Min(value = 0, message = "El precio debe ser positivo")
```

### Respuesta de error
```json
{
  "timestamp": "2024-03-05T10:30:45",
  "status": 400,
  "error": "Validación fallida",
  "message": "Los datos proporcionados no son válidos",
  "validationErrors": {
    "nombre": "El nombre es obligatorio",
    "email": "Formato de email inválido"
  },
  "path": "/api/usuarios"
}
```

---

## 💾 Caché

Utiliza Spring Cache abstraction con implementación simple.

### Operaciones cacheadas
```java
@Cacheable(key = "#id")
public Usuario obtenerPorId(Long id) { ... }

@CacheEvict(allEntries = true)
public void crearUsuario(Usuario usuario) { ... }
```

### Limpiar caché
```bash
curl -X POST http://localhost:8080/actuator/caches
```

---

## 🔄 MapStruct (DTO Mapping)

Convierte automáticamente entre entidades y DTOs:

```java
// Antes (mapeo manual)
UsuarioDTO dto = new UsuarioDTO();
dto.setId(usuario.getId());
dto.setNombre(usuario.getNombre());

// Después (MapStruct)
UsuarioDTO dto = usuarioMapper.toDTO(usuario);
```

---

## 🌐 CORS

Configuración segura de CORS:

```java
configuration.setAllowedOrigins(Arrays.asList(
    "http://localhost:3000",  // React local
    "http://localhost:4200",  // Angular local
    "https://www.practicaexpo.com"  // Producción
));
configuration.setAllowedMethods(Arrays.asList("GET", "POST", "PUT", "DELETE"));
configuration.setMaxAge(3600L);  // 1 hora
```

---

## 🐳 Docker (Opcional)

### Crear Dockerfile
```dockerfile
FROM openjdk:17-jdk-slim
COPY target/PracticaExpo-0.0.1-SNAPSHOT.jar app.jar
ENTRYPOINT ["java", "-Dspring.profiles.active=prod", "-jar", "app.jar"]
```

### Construir imagen
```bash
mvn clean package
docker build -t practicaexpo:latest .
docker run -p 8080:8080 practicaexpo:latest
```

---

## 📱 OAuth2 Configuration

### Google
1. Ir a [Google Cloud Console](https://console.cloud.google.com)
2. Crear OAuth 2.0 Client ID
3. Copiar Client ID y Secret
4. Pegar en `application.properties`

### Facebook
1. Ir a [Facebook Developers](https://developers.facebook.com)
2. Crear aplicación
3. Obtener App ID y Secret
4. Pegar en `application.properties`

---

## 🐛 Troubleshooting

### Error: "No PostgreSQL driver found"
```bash
mvn clean install
```

### Puerto 8080 en uso
```bash
# Cambiar en application.properties
server.port=8081
```

### Tests fallan con "H2 not found"
```bash
mvn clean test
```

### Swagger no se muestra
- Verificar: `springdoc-openapi-starter-webmvc-ui` está en `pom.xml`
- Acceder a: `http://localhost:8080/swagger-ui.html`

---

## 📞 Contacto y Soporte

- **Email**: soporte@practicaexpo.com
- **Web**: https://www.practicaexpo.com
- **Issues**: [GitHub Issues](https://github.com/tu-usuario/PracticaExpo/issues)

---

## 📄 Licencia

Este proyecto está bajo la licencia **Apache 2.0**.

---

**Última actualización**: Marzo 2024  
**Versión**: 1.0.0

