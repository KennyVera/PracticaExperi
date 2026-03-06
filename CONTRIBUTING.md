# Guía de Contribución - PracticaExpo

Gracias por tu interés en contribuir a PracticaExpo. Este documento proporciona guías y pautas para contribuir al proyecto.

## 🚀 Primeros Pasos

1. **Fork** el repositorio
2. **Clonar** tu fork localmente:
   ```bash
   git clone https://github.com/tu-usuario/PracticaExpo.git
   cd PracticaExpo
   ```
3. **Crear una rama** para tu feature:
   ```bash
   git checkout -b feature/tu-feature
   ```

## 📋 Flujo de Desarrollo

### 1. Configurar ambiente local
```bash
# Copiar variables de entorno
cp .env.example .env

# Editar .env con tus valores
nano .env

# Instalar dependencias
mvn clean install

# Ejecutar en desarrollo
./start.sh  # Linux/Mac
# o
start.bat   # Windows
```

### 2. Crear tu feature/bugfix

**Nombrar ramas según:**
- Feature: `feature/descripcion-breve`
- Bugfix: `bugfix/descripcion-breve`
- Hotfix: `hotfix/descripcion-breve`

**Commit messages:**
```
<tipo>: <descripción breve>

<descripción detallada (opcional)>

Closes #<número-issue>
```

**Tipos válidos:**
- `feat`: Nueva característica
- `fix`: Corrección de bug
- `docs`: Cambios de documentación
- `style`: Cambios de formato (sin cambios de lógica)
- `refactor`: Refactorización de código
- `test`: Agregar o actualizar tests
- `chore`: Cambios en build, dependencias, etc.

**Ejemplo:**
```
feat: agregar autenticación JWT

Se implementó soporte para JWT tokens permitiendo
autenticación sin sesión. Incluye refresh tokens
y expiración automática.

Closes #42
```

### 3. Escribir Tests

**Requisitos:**
- Mínimo 80% de cobertura de código
- Tests unitarios para lógica de negocio
- Tests de integración para controllers
- Tests parametrizados para múltiples casos

**Ejemplo de test:**
```java
@Test
@DisplayName("Debe validar email único")
void testEmailUnicoValidation() {
    // Given
    Usuario usuario1 = Usuario.builder()
        .email("test@example.com")
        .build();
    
    // When
    usuarioRepository.save(usuario1);
    
    // Then
    assertThrows(DataIntegrityViolationException.class, () -> {
        Usuario usuario2 = Usuario.builder()
            .email("test@example.com")
            .build();
        usuarioRepository.save(usuario2);
    });
}
```

### 4. Mantener calidad de código

**Antes de commit:**
```bash
# Compilar
mvn clean compile

# Tests
mvn test

# Análisis de código (opcional)
mvn sonar:sonar -Dsonar.login=TU_TOKEN
```

## 📝 Estándares de Código

### Java
- **Naming:** camelCase para variables/métodos, PascalCase para clases
- **Métodos:** Máximo 30 líneas
- **Clases:** Máximo 300 líneas
- **Imports:** Organizados alfabéticamente

```java
// ✓ Bien
public class UsuarioService {
    public Usuario crearUsuario(String nombre, String email) {
        validarEmail(email);
        Usuario usuario = new Usuario(nombre, email);
        return usuarioRepository.save(usuario);
    }
}

// ✗ Mal
public class UsuarioService {
    public Usuario crearUsuario(String n, String e) {
        if(!e.contains("@")) throw new RuntimeException("Invalid");
        if(e.length()<5) throw new RuntimeException("Too short");
        // 50 líneas más...
    }
}
```

### Anotaciones obligatorias
```java
@Entity
@Table(name = "usuarios")
@Data
@Builder
public class Usuario {
    // ...
}

@Service
@RequiredArgsConstructor
@Slf4j
public class UsuarioService {
    private final UsuarioRepository usuarioRepository;
    
    // ...
}
```

### Documentación
```java
/**
 * Crea un nuevo usuario en el sistema.
 *
 * @param usuario datos del usuario a crear
 * @return usuario creado con ID asignado
 * @throws BusinessException si el email ya existe
 */
public Usuario crearUsuario(Usuario usuario) {
    // ...
}
```

## 🔒 Seguridad

- ❌ NO incluir secrets en commits
- ✓ Usar `.env.example` para plantillas
- ✓ Validar todas las entradas
- ✓ Usar @Valid en @RequestBody
- ✓ Implementar autorización con @PreAuthorize

## 📚 Estructura de carpetas

```
src/main/java/com/example/practicaexpo/
├── config/          # Configuraciones
├── controller/      # REST Controllers
├── dto/
│   └── mapper/      # Mappers
├── entity/          # JPA Entities
├── exception/       # Exception Handlers
├── repository/      # Data Repositories
├── service/         # Business Logic
└── soap/            # SOAP WebServices
```

## 🧪 Testing

**Cobertura mínima por paquete:**
- service: 90%
- controller: 80%
- repository: 70%

```bash
# Ver reporte de cobertura
mvn jacoco:report
open target/site/jacoco/index.html  # Mac
xdg-open target/site/jacoco/index.html  # Linux
```

## 🔄 Pull Request

1. **Actualizar main:**
   ```bash
   git fetch origin
   git rebase origin/main
   ```

2. **Push a tu fork:**
   ```bash
   git push origin feature/tu-feature
   ```

3. **Crear PR** en GitHub con:
   - ✓ Descripción clara del cambio
   - ✓ Referencia a issues relacionados
   - ✓ Screenshots si es UI
   - ✓ Tests incluidos
   - ✓ Ningún conflicto con main

**Checklist del PR:**
- [ ] Código sigue estándares
- [ ] Tests pasan
- [ ] Documentación actualizada
- [ ] Commits tienen mensajes claros
- [ ] Sin secretos o datos sensibles
- [ ] Cobertura de tests ≥ 80%

## 📞 Contacto

- **Issues:** [GitHub Issues](https://github.com/tu-usuario/PracticaExpo/issues)
- **Discussions:** [GitHub Discussions](https://github.com/tu-usuario/PracticaExpo/discussions)
- **Email:** soporte@practicaexpo.com

## 📄 Licencia

Al contribuir, aceptas que tu código será licenciado bajo Apache 2.0.

---

**¡Gracias por contribuir a PracticaExpo! 🎉**

