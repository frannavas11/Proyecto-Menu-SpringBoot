# despensitu — Control de Inventario y Auditoría con Spring Boot

Aplicación web en **Spring Boot (Java 17)** orientada al control de inventario de despensa en un establecimiento gastronómico, con trazabilidad histórica de cambios mediante **Hibernate Envers** y una interfaz web estática (HTML/CSS/JS) servida desde el propio backend.

---

## Alcance actual del proyecto

Para mantener total transparencia entre el modelo de datos y la funcionalidad expuesta:

* **Módulos con API REST y/o UI activa:** `Ingrediente` (CRUD completo desde la web y API), `Despensa` y `Gerente` (API REST + carga inicial de desarrollo).
* **Módulos modelados en capa de dominio y persistencia (`entities` + `repositories`):** `Persona`, `Empleado`, `Chef`, `Mesero`, `Cliente`, `Alimento` (`PlatoFuerte`, `Bebida`, `Postres`, `Adicionales`), `Menu`, `Pedido` y `Receta`. Están listos con mapeo JPA, herencia `JOINED` y `@Audited` para extender servicios y controladores siguiendo el patrón `Base*`.

---

## Arquitectura en capas (Patrón `Base*`)

El backend sigue una arquitectura en capas desacoplada con clases base genéricas para evitar código repetitivo en operaciones CRUD:

```text
src/main/java/com/poo/proyectomenunavas/
├── config/
│   ├── CustomRevisionListener.java   # Completa metadatos de auditoría (actor) en cada revisión Envers
│   └── DataLoader.java               # Carga inicial en perfil dev (Gerente, Despensa #1 y 3 ingredientes)
├── controllers/
│   ├── BaseController.java           # Contrato REST genérico con @Valid
│   ├── BaseControllerImpl.java       # Implementación genérica (GET, /paged, /{id}, POST, PUT, DELETE)
│   ├── GlobalExceptionHandler.java   # Manejo centralizado de errores (400, 404, 500)
│   ├── IngredienteController.java
│   ├── DespensaController.java
│   └── GerenteController.java
├── entities/
│   ├── Base.java                     # @MappedSuperclass con ID autoincremental (Long)
│   ├── audit/Revision.java           # Entidad @RevisionEntity mapeada a REVISION_INFO
│   └── ...                           # Entidades de dominio con herencia JOINED y @Audited
├── repositories/
│   ├── BaseRepository.java           # @NoRepositoryBean que extiende JpaRepository
│   └── ...                           # Repositorios Spring Data JPA
└── services/
    ├── BaseService.java / BaseServiceImpl.java
    └── IngredienteService*, DespensaService*, GerenteService*
```

---

## Modelo relacional y herencia (`JOINED`)

El dominio utiliza `@Inheritance(strategy = InheritanceType.JOINED)` en dos jerarquías principales para preservar la normalización relacional y evitar tablas con columnas nulas:

* **Personas:** `Persona` → `Empleado` (`Chef`, `Mesero`), `Gerente`, `Cliente`.
* **Alimentos:** `Alimento` → `PlatoFuerte`, `Bebida`, `Postres`, `Adicionales`.

<img width="1336" height="842" alt="Diagrama UML del modelo de datos" src="https://github.com/user-attachments/assets/c62ca8c0-4dfa-4539-8f9d-b6f4ed167369" />

---

## Trazabilidad y auditoría (Hibernate Envers)

Todas las entidades del dominio están anotadas con `@Audited`. Cada inserción, modificación o borrado transaccional genera:

1. Una entrada en las tablas espejo `*_aud` (por ejemplo, `ingredientes_aud`, `despensa_aud`, `personas_aud`).
2. Una revisión en `REVISION_INFO` (`Revision.java`) con número de revisión, marca temporal (`REVISION_DATE`) y actor (`REVISION_ACTOR`, completado por `CustomRevisionListener`).
3. **Protección de datos sensibles:** el campo `contrasenia` en `Persona` está marcado con `@NotAudited` (no se persiste en `personas_aud`) y `@JsonProperty(access = WRITE_ONLY)` (nunca se serializa en respuestas REST).

---

## Validaciones y seguridad básica

* **Bean Validation en backend:** `Ingrediente` valida `@NotBlank`, `@Size(max = 100)`, `@Pattern` (impide nombres puramente numéricos) y `@Min(0)` en `stock`, activado vía `@Valid` en `BaseControllerImpl` y respuestas estructuradas en `GlobalExceptionHandler`.
* **Reglas de negocio en servicio:** `IngredienteServiceImpl` normaliza nombres, impide duplicados (case-insensitive) y `BaseServiceImpl.update()` fuerza el `id` recibido en la URL.
* **CORS configurable:** restringido por defecto a `http://localhost:8080` mediante `app.cors.allowed-origins` (`CORS_ALLOWED_ORIGINS`).
* **Frontend seguro contra XSS:** `app.js` renderiza los datos de la tabla mediante `textContent` y listeners DOM en lugar de interpolar strings en `innerHTML`.
* **Nota:** este proyecto no incluye autenticación/autorización (Spring Security) por tratarse de una aplicación académica/local de demostración.

---

## Endpoints REST (`/api/v1`)

Los 3 controladores activos extienden `BaseControllerImpl` y exponen el conjunto estándar de operaciones CRUD:

| Recurso | Ruta base | Métodos disponibles |
| :--- | :--- | :--- |
| **Ingredientes** | `/api/v1/ingredientes` | `GET`, `GET /paged`, `GET /{id}`, `POST`, `PUT /{id}`, `DELETE /{id}` |
| **Despensas** | `/api/v1/despensas` | `GET`, `GET /paged`, `GET /{id}`, `POST`, `PUT /{id}`, `DELETE /{id}` |
| **Gerentes** | `/api/v1/gerentes` | `GET`, `GET /paged`, `GET /{id}`, `POST`, `PUT /{id}`, `DELETE /{id}` |

---

## Stack técnico

* **Java 17** (Gradle Toolchain) + **Spring Boot 4.0.6**
* **Spring Data JPA** + **Hibernate ORM / Hibernate Envers**
* **Jakarta Bean Validation** (`spring-boot-starter-validation`)
* **H2 Database** (en memoria) + **Lombok**
* **Frontend estático:** HTML5, CSS3 y JavaScript (Vanilla ES6 + Fetch API) en `src/main/resources/static/`

---

## Ejecución local y pruebas

### Requisitos
* JDK 17 o superior.
* Opcional: copiar `.env.example` a `.env` si deseás sobreescribir variables (`SPRING_PROFILES_ACTIVE`, `DB_URL`, `SERVER_PORT`, `CORS_ALLOWED_ORIGINS`).

### Levantar la aplicación
```powershell
# Windows (PowerShell / CMD)
.\gradlew.bat bootRun
```
```bash
# Linux / macOS
./gradlew bootRun
```

El perfil `dev` está activo por defecto (`application.properties` + `application-dev.properties`), lo que ejecuta `DataLoader` y habilita la consola H2 para inspeccionar tablas y auditoría:

* **Aplicación web:** `http://localhost:8080/`
* **Consola H2:** `http://localhost:8080/h2-console`
  * **JDBC URL:** `jdbc:h2:mem:menudb;DB_CLOSE_ON_EXIT=FALSE`
  * **Usuario:** `sa` | **Contraseña:** *(vacía)*

### Ejecutar la suite de tests
```powershell
.\gradlew.bat test
```

Incluye tests de carga de contexto, endpoints REST con `MockMvc` (creación, validaciones `400`, integridad de `PUT /{id}` / `404`, no exposición de `contrasenia`) y verificación de revisiones históricas con `AuditReader` de Hibernate Envers.
