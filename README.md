# Despensitu — Control de Inventario y Auditoría de Cambios

Aplicación web full-stack en **Java 17** y **Spring Boot** para la gestión de existencias de un establecimiento gastronómico. Combina una API REST genérica en 4 capas, herencia relacional `JOINED` en JPA y **trazabilidad histórica de datos con Hibernate Envers** (`*_aud` y `REVISION_INFO`).

![Vista principal de Despensitu](docs/screenshot.png)

## Stack Técnico
- **Backend:** Java 17, Spring Boot, Spring Data JPA, Hibernate ORM, **Hibernate Envers**, Jakarta Validation (`Bean Validation`), Gradle.
- **Base de datos:** H2 en memoria (perfil `dev` activo por defecto para demo local y consulta de tablas de auditoría).
- **Frontend:** HTML5, CSS3 y JavaScript (Vanilla ES6) servido como SPA estática por Spring Boot.
- **Testing:** JUnit 5, Spring Boot Test, `MockMvc` y `AuditReader` (Hibernate Envers).

## Qué demuestra este proyecto (Arquitectura y Auditoría)
- **Patrón Genérico en 4 capas (`Base*`):** `Base`, `BaseRepository`, `BaseServiceImpl` y `BaseControllerImpl` para evitar código duplicado en operaciones CRUD.
- **Herencia Relacional (`JOINED`):** modelado normalizado para la jerarquía de `Persona` (`Empleado`, `Gerente`, `Chef`, `Mesero`, `Cliente`) y `Alimento` (`PlatoFuerte`, `Bebida`, `Postres`, `Adicionales`).
- **Trazabilidad con Hibernate Envers:** las entidades críticas están anotadas con `@Audited`, registrando cada inserción, modificación y borrado en tablas espejo (`*_aud`) vinculadas a `REVISION_INFO` (con marca temporal y `REVISION_ACTOR` vía `CustomRevisionListener`).
- **Endurecimiento de seguridad y validaciones:**
  - `contrasenia` protegida con `@JsonProperty(access = WRITE_ONLY)` y `@NotAudited` (no se expone en API ni se replica en tablas de auditoría), y hasheada con `BCryptPasswordEncoder` (`spring-security-crypto`) en el seed de desarrollo (`DataLoader`).
  - Validación en backend con `@Valid`, `@NotBlank`, `@Min(0)` y `@Pattern` en `Ingrediente`.
  - Fix de integridad/IDOR en `BaseServiceImpl.update()` forzando el `id` de la ruta.
  - Manejo centralizado de errores con `GlobalExceptionHandler` (`@RestControllerAdvice`).
  - Mitigación de XSS en `app.js` evitando interpolación insegura en `innerHTML` y `onclick`.
  - *Nota:* al ser una demo local, no implementa autenticación con Spring Security; H2 Console y `DataLoader` están aislados bajo el perfil `dev`.

## Cómo ejecutarlo localmente
```bash
# Ejecutar la aplicación
./gradlew bootRun      # Linux / macOS
.\gradlew.bat bootRun  # Windows
```

- **App web:** `http://localhost:8080/`
- **Consola H2:** `http://localhost:8080/h2-console`
  - **JDBC URL:** `jdbc:h2:mem:menudb`
  - **Usuario:** `sa` | **Contraseña:** *(vacío)*

Para inspeccionar el historial de auditoría después de crear o editar un ingrediente:
```sql
SELECT * FROM REVISION_INFO;
SELECT * FROM INGREDIENTES_AUD;
```

## Tests de integración
```bash
.\gradlew.bat test
```
La suite incluye **6 tests en verde**:
1. Carga de contexto de Spring Boot (`contextLoads`).
2. Creación válida de ingrediente (`201 Created`).
3. Rechazo de datos inválidos (`400 Bad Request` para stock negativo o nombre numérico).
4. Integridad de `PUT /{id}` y respuesta `404` ante registros inexistentes.
5. Verificación de que `GET /api/v1/gerentes` no expone `contrasenia`.
6. Verificación de revisiones históricas en Hibernate Envers (`AuditReader`) al crear y modificar un ingrediente.

## Endpoints principales (API REST)
- `/api/v1/ingredientes` — CRUD completo + `/paged`
- `/api/v1/despensas` — CRUD completo
- `/api/v1/gerentes` — CRUD completo (sin exposición de credenciales)
