# despensitu - Libro de Registro, Control de Inventario y Gestión de Restaurante

Este proyecto representa una aplicación web full-stack premium para la administración unificada de un establecimiento gastronómico. Combina el control físico de existencias (despensa e ingredientes), la planificación técnica (chef y recetas), la estructuración del menú comercial (alimentos categorizados) y el flujo operativo de salón (meseros, clientes y pedidos).

La arquitectura del sistema destaca por su alto nivel de desacoplamiento en el backend mediante un patrón genérico de cuatro capas en **Spring Boot**, y una experiencia de usuario vintage inspirada en los almacenes tradicionales ("Viejo Almacén de Ramos Generales") implementada como una **Single Page Application (SPA)** estática en el frontend.

---

## Estructura de Clases y Modelo de Datos (UML)

El diseño orientado a objetos y relacional del sistema se visualiza en el siguiente diagrama de clases de Mermaid, reflejando el uso avanzado de herencia, relaciones de base de datos complejas y persistencia de auditoría:

```mermaid
classDiagram
    class Base {
        <<MappedSuperclass>>
        +Long id
    }

    class Persona {
        <<Entity - Audited>>
        +String cedula
        +String nombre
        +String telefono
        +String correo
        +String usuario
        +String contrasenia
    }

    class Empleado {
        <<Entity>>
        +String fechaVinculacion
        +String horaIngreso
        +String horaSalida
    }

    class Chef {
        <<Entity>>
        +double salario
    }

    class Mesero {
        <<Entity>>
    }

    class Cliente {
        <<Entity>>
    }

    class Gerente {
        <<Entity - Audited>>
    }

    class Despensa {
        <<Entity - Audited>>
    }

    class Ingrediente {
        <<Entity - Audited>>
        +String nombre
        +int stock
    }

    class Receta {
        <<Entity>>
        +String nombreReceta
        +String descripcionProceso
    }

    class Menu {
        <<Entity>>
    }

    class Alimento {
        <<Entity>>
        +String nombre
        +double precio
    }

    class PlatoFuerte {
        <<Entity>>
    }
    class Bebida {
        <<Entity>>
    }
    class Postres {
        <<Entity>>
    }
    class Adicionales {
        <<Entity>>
    }

    class Pedido {
        <<Entity>>
        +double precioTotalPedido
        +boolean estado
    }

    %% Inheritance Connections
    Base <|-- Persona
    Persona <|-- Empleado
    Persona <|-- Cliente
    Persona <|-- Gerente
    Empleado <|-- Chef
    Empleado <|-- Mesero
    Base <|-- Despensa
    Base <|-- Ingrediente
    Base <|-- Receta
    Base <|-- Menu
    Base <|-- Alimento
    Alimento <|-- PlatoFuerte
    Alimento <|-- Bebida
    Alimento <|-- Postres
    Alimento <|-- Adicionales
    Base <|-- Pedido

    %% Relationship Connections
    Gerente "1" -- "1" Despensa : administra / fk_gerente
    Despensa "1" --> "*" Ingrediente : contiene / id_despensa
    Receta "*" --> "1" Chef : escrita por / cedula_chef
    Receta "*" --> "*" Ingrediente : receta_ingrediente (Join Table)
    Menu "1" --> "*" Alimento : posee / id_menu
    Menu "*" --> "1" Gerente : gestionado por / cedula_gerente
    Pedido "*" --> "1" Cliente : asignado a / cedula_cliente
    Pedido "*" --> "1" Mesero : tomado por / cedula_mesero
    Pedido "*" --> "*" Alimento : pedido_alimento (Join Table)
```

---

## Estructura del Repositorio

El proyecto se encuentra organizado en una única estructura integrada donde el backend sirve tanto los endpoints REST como la interfaz web cliente:

```text
Proyecto-Menu-Navas/
├── .env                            # Configuración local de variables de entorno
├── build.gradle                    # Dependencias, plugins y compilación (Spring Boot 4.0.6, Java 17)
├── gradlew / gradlew.bat           # Wrappers de compilación y ejecución de Gradle
├── src/
│   ├── main/
│   │   ├── java/com/poo/proyectomenunavas/
│   │   │   ├── config/             # Carga inicial de datos (DataLoader) e interceptores de auditoría
│   │   │   ├── controllers/        # Controladores REST con arquitectura genérica extensible
│   │   │   ├── entities/           # Modelos JPA, herencias y especificación de auditoría (Hibernate Envers)
│   │   │   ├── repositories/       # Abstracción de acceso a datos con Spring Data JPA
│   │   │   └── services/           # Capa de servicios y lógica transaccional de negocio
│   │   └── resources/
│   │       ├── application.properties # Configuración del framework y motor de BD H2
│   │       └── static/             # Frontend SPA (HTML5, Vanilla JS, CSS3 Vintage)
│   │           ├── css/styles.css  # Diseño visual y sistema de estilos vintage
│   │           ├── js/app.js       # Orquestador del DOM y consumos de API REST (Fetch)
│   │           └── index.html      # Lienzo de la interfaz del Libro de Registro
│   └── test/                       # Suite de pruebas unitarias y de carga de contexto
```

---

## Arquitectura y Tecnologías Utilizadas

### Backend (Capa Servidora)
*   **Lenguaje y JDK:** Java 17 (configurado vía Gradle Toolchain).
*   **Framework Principal:** Spring Boot 4.0.6.
*   **Acceso a Datos y Persistencia:** Spring Data JPA con Hibernate ORM.
*   **Auditoría de Datos:** Hibernate Envers (v7.2.12.Final) para el registro histórico detallado de transacciones sensibles.
*   **Base de Datos:** H2 Database Engine (Configurada en memoria RAM para agilizar pruebas).
*   **Reducción de Boilerplate:** Project Lombok para la generación dinámica de getters, setters y constructores.
*   **Validaciones:** Jakarta Validation (Bean Validation) para la consistencia en el mapeo de cargas.

### Frontend (Capa Cliente)
*   **Estrategia:** Single Page Application (SPA) integrada, servida estáticamente por Tomcat embebido desde el classpath de recursos.
*   **Estructura y Lógica:** HTML5 semántico y JavaScript Moderno (Vanilla ES6) estructurado mediante llamadas asíncronas asiladas.
*   **Estilado y Apariencia:** CSS3 puro con un diseño vintage reminiscente de los antiguos registros contables en papel de almacén.
*   **Tipografías de Diseño:** Carga dinámica desde Google Fonts (*Playfair Display*, *Special Elite*, *Courier Prime*).
*   **Iconografía:** FontAwesome v6 para la señalización visual.
*   **Consumo de red:** Fetch API nativa.

---

## Requisitos del Sistema

Para compilar y ejecutar este proyecto localmente, es necesario contar con:
1.  **Java Development Kit (JDK):** Versión 17 o superior.
2.  **Sistema Operativo:** Windows, macOS o Linux con soporte para terminales de comandos.

---

## Guía de Ejecución Local

Siga los siguientes pasos en su terminal para iniciar la aplicación:

### 1. Iniciar la Aplicación Full-Stack
Sitúese en la raíz del proyecto e inicie el servidor de desarrollo de Spring Boot utilizando el Gradle Wrapper:

**En Windows (PowerShell / CMD):**
```powershell
.\gradlew.bat bootRun
```

**En Linux / macOS:**
```bash
chmod +x gradlew
./gradlew bootRun
```

El servidor integrado Tomcat se iniciará en el puerto **8080** (o el especificado en el archivo `.env`). 

### 2. Acceso a la Plataforma
*   **Panel de Control Web (Frontend):** Ingrese en su navegador a `http://localhost:8080/` para ver e interactuar con el Libro de Registro vintage del almacén.
*   **Consola de Administración de Base de Datos (H2 Console):**
    *   **URL:** `http://localhost:8080/h2-console`
    *   **JDBC URL:** `jdbc:h2:mem:menudb`
    *   **Usuario:** `sa`
    *   **Contraseña:** *(Dejar vacío)*

---

## Endpoints de la API REST

Los controladores heredan de un controlador genérico `BaseControllerImpl`, lo que expone de forma estandarizada los siguientes endpoints bajo la raíz `/api/v1/`:

| Recurso | Método | Ruta | Descripción |
| :--- | :--- | :--- | :--- |
| **Ingredientes** | `GET` | `/api/v1/ingredientes` | Recupera el listado completo de ingredientes registrados. |
| | `GET` | `/api/v1/ingredientes/paged` | Recupera el listado de ingredientes paginado. |
| | `GET` | `/api/v1/ingredientes/{id}` | Recupera los detalles de un ingrediente por su ID único. |
| | `POST` | `/api/v1/ingredientes` | Registra un ingrediente (autoliga a la Despensa #1). |
| | `PUT` | `/api/v1/ingredientes/{id}` | Actualiza datos o peso neto de un ingrediente. |
| | `DELETE` | `/api/v1/ingredientes/{id}` | Remueve de manera permanente el registro del ingrediente. |
| **Gerentes** | `GET` | `/api/v1/gerentes` | Recupera la nómina de administradores del negocio. |
| **Despensas** | `GET` | `/api/v1/despensas` | Recupera el listado de almacenes/despensas físicas. |
| | `POST` | `/api/v1/despensas` | Registra una nueva despensa en el sistema. |

---

## Notas Técnicas y Decisiones de Diseño

### 1. Arquitectura Genérica Reutilizable (Base Pattern)
Con el objetivo de maximizar el principio DRY (*Don't Repeat Yourself*), el backend implementa una estructura hereditaria de base:
*   `Base`: `@MappedSuperclass` que unifica los identificadores de tipo `Long`.
*   `BaseRepository<E, ID>`: Repositorio intermedio que hereda de `JpaRepository`.
*   `BaseServiceImpl<E, ID>`: Implementación abstracta que provee la lógica transaccional genérica de CRUD.
*   `BaseControllerImpl<E, S, ID>`: Controlador REST abstracto que mapea automáticamente los verbos HTTP a las acciones de servicio.

Esto permite que añadir nuevos módulos del dominio (como recetas o pedidos) solo requiera crear las clases y extender las bases correspondientes, reduciendo el código repetitivo en más de un 70%.

### 2. Mapeo de Herencia en Base de Datos (Joined Strategy)
Para modelar las jerarquías de clases en la base de datos relacional, se empleó la estrategia `@Inheritance(strategy = InheritanceType.JOINED)` en:
*   **Persona / Empleado / Gerente / Chef / Mesero / Cliente:** Se genera una tabla física para cada clase. Las tablas hijas comparten la clave primaria con la tabla padre `personas` mediante una llave foránea restrictiva, preservando la normalización y optimizando el espacio al evitar columnas nulas.
*   **Alimento / PlatoFuerte / Bebida / Postres / Adicionales:** Permite mantener un catálogo unificado de oferta gastronómica comercial en la tabla `alimento` a la par de guardar las especificidades de cada subclase en su respectiva tabla relacional.

### 3. Registro Histórico de Auditoría (Hibernate Envers)
Las entidades críticas (`Persona`, `Gerente`, `Despensa`, `Ingrediente`) están marcadas con `@Audited`. Hibernate Envers intercepta cada inserción, actualización o borrado físico y guarda de forma indeleble una captura del estado en tablas espejo de auditoría (ej: `ingredientes_aud`), vinculándolas con la transacción mapeada en la tabla `REVISION_INFO` mediante un `CustomRevisionListener` que añade marcas temporales precisas.

### 4. Flujo Automatizado de Inicialización (DataLoader)
Al levantar el sistema por primera vez, el componente `DataLoader` (que implementa `CommandLineRunner`) evalúa la base de datos H2 en memoria. Si está vacía, procede a poblarla automáticamente creando:
1.  Un **Gerente administrativo** por defecto: `"Juan Pérez"` (usuario `juan` / contraseña `1234`).
2.  Una **Despensa principal** vinculada a dicho gerente.
3.  Un inventario base de **3 Ingredientes iniciales**: `"Sal"` (10 kg), `"Pimienta"` (5 kg), y `"Aceite de Oliva"` (8 kg).

Esto garantiza que la aplicación web funcione de inmediato al ser clonada.

### 5. Validaciones Robustas en Capa Cliente
El frontend incluye reglas estrictas de lógica para impedir inconsistencias antes de despachar peticiones de red al servidor:
*   **Prevención de Duplicados:** Almacena un caché de nombres cargados y rechaza registros repetidos (ignora mayúsculas y minúsculas).
*   **Filtros Sintácticos:** Valida que el nombre de un ingrediente no consista exclusivamente en números, permitiendo nombres descriptivos con números (ej: *"Harina 0000"*).
*   **Integridad de Stock:** Excluye de forma activa cualquier símbolo o carácter no numérico del campo de stock, asegurando que solo se despachen enteros positivos al backend.
