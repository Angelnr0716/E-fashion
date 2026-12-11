# E-Fashion

### Plataforma de comercio electrónico de prendas de vestir

**Proyecto formativo – SENA**

| Información | Descripción |
|---|---|
| Programa | Tecnología en Análisis y Desarrollo de Software (ADSO – 228118) |
| Ficha | 3230489 |
| Empresa cliente | E-Fashion S.A.S. |
| Proyecto | E-Fashion |
| Centro de formación | Centro de Comercio y Servicios – Regional Bolívar |
| Instructor | Juan Carlos Ceballos Mendoza |

---

## 1. Descripción del proyecto

E-Fashion es una plataforma de comercio electrónico enfocada en la comercialización de prendas de vestir.

El proyecto busca ofrecer una experiencia de compra moderna y atractiva, mediante un catálogo de productos que se mantenga actualizado según las tendencias de moda y los intereses de los consumidores.

La plataforma permitirá a los clientes explorar prendas, consultar sus características, gestionar el carrito de compras, realizar pedidos y consultar sus facturas. Asimismo, contará con un módulo administrativo para gestionar productos, inventario, usuarios y reportes de ventas.

## 2. Objetivo general

Desarrollar una plataforma de comercio electrónico enfocada en la venta de prendas de vestir modernas, donde el administrador gestione y mantenga actualizado el catálogo según las últimas tendencias de moda, con el propósito de mejorar la experiencia de compra de los usuarios.

## 3. Tecnologías del proyecto

Las tecnologías previstas para el desarrollo son:

- Java 21
- Spring Boot 4.2.0
- Maven (Wrapper incluido)
- Spring Web (MVC)
- Thymeleaf
- Spring Data JPA
- Jakarta Validation
- PostgreSQL 16
- Flyway Migration
- HTML5, CSS3 y JavaScript
- Docker y Docker Compose
- Git y GitHub

## 4. Equipo de desarrollo

| Integrante | Rol asignado |
|---|---|
| Juan Ángel Narváez Reyes | Project Manager / Desarrollador |
| Juan Marcos Hernández Rodríguez | Desarrollador / Analista |
| Jesús Alcalá Hernández | Tester / Desarrollador |
| Andrea Rivera López | Diseñadora UI / Desarrolladora |
| Jefer García Rangel | Arquitecto de software / Analista |

## 5. Distribución de módulos

Cada integrante es dueño de su módulo: lo diseña en detalle, lo programa, lo prueba y lo sustenta. Los archivos comunes son administrados por el líder técnico y revisados por el equipo.

| Módulo | Dueño | RF que cubre | Tablas que usa | Pantallas del prototipo | Depende de |
|---|---|---|---|---|---|
| Común: proyecto base, plantilla, menú y despliegue | Juan Ángel Narváez Reyes (Líder técnico) | — | — | Plantilla base (`fragmentos.html`) | — |
| Usuarios y acceso | Juan Marcos Hernández Rodríguez | `RF1` (`RF1.1`–`RF1.5`) | Por definir en sesión V1 (E2) | Por definir según prototipo (E3) | Común |
| Catálogo e inventario de prendas | Andrea Rivera López | `RF2` (`RF2.1`–`RF2.4.3`) | Por definir en sesión V1 (E2) | Por definir según prototipo (E3) | Usuarios y acceso |
| Carrito de compras | Juan Ángel Narváez Reyes | `RF3` (`RF3.1`–`RF3.3`) | Por definir en sesión V1 (E2) | Por definir según prototipo (E3) | Usuarios y acceso, Catálogo e inventario |
| Pagos y envíos | Jefer García Rangel | `RF4` (`RF4.1`–`RF4.1.2`), `RF5` (`RF5.1`–`RF5.3`) | Por definir en sesión V1 (E2) | Por definir según prototipo (E3) | Carrito de compras |
| Facturación y notas crédito | Jesús Alcalá Hernández | `RF6` (`RF6.1`–`RF6.2.1`) | Por definir en sesión V1 (E2) | Por definir según prototipo (E3) | Pagos y envíos |
| Panel administrativo y reportes de ventas | Juan Ángel Narváez Reyes | `RF7` (`RF7.1`) | Por definir en sesión V1 (E2) | Por definir según prototipo (E3) | Catálogo e inventario, Facturación |

> **Nota:** Las columnas *Tablas que usa* y *Pantallas del prototipo* se completarán una vez el equipo apruebe el diagrama entidad-relación normalizado, el diccionario de datos (`V1__esquema.sql`) y los prototipos navegables (`E3`).

## 6. Arquitectura del sistema

E-Fashion se desarrolla utilizando Spring Boot bajo una arquitectura por capas, integrando backend y frontend dentro de un mismo proyecto con Thymeleaf.

Las capas principales son:

- **Modelo (`modelo/`):** entidades JPA y enumeraciones.
- **Repositorio (`repositorio/`):** interfaces Spring Data JPA para el acceso a la base de datos.
- **Servicio (`servicio/`):** implementación de las reglas de negocio y transacciones (`@Transactional`).
- **Controlador (`controlador/`):** gestión de rutas web, solicitudes y navegación.
- **DTO (`dto/`):** objetos para transportar datos entre vistas, controladores y servicios.
- **Config (`config/`):** configuración general y de seguridad (Spring Security se incorporará al iniciar el módulo de usuarios).

Las dependencias entre capas van en un solo sentido (`controlador → servicio → repositorio`). Un controlador no debe invocar directamente el repositorio de otro módulo; debe pasar por el servicio correspondiente.

## 7. Estructura del proyecto

```text
E-Fashion/
│
├── .github/
│   └── pull_request_template.md
├── .mvn/
│   └── wrapper/
│       └── maven-wrapper.properties
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── co/edu/sena/adso/efashion/
│   │   │       ├── EFashionApplication.java
│   │   │       ├── modelo/
│   │   │       ├── repositorio/
│   │   │       ├── servicio/
│   │   │       ├── controlador/
│   │   │       ├── dto/
│   │   │       └── config/
│   │   │
│   │   └── resources/
│   │       ├── db/
│   │       │   └── migration/        # V1__esquema.sql, V2__datos.sql, ...
│   │       ├── templates/
│   │       │   ├── fragmentos.html   # encabezado, menú y pie comunes
│   │       │   └── <modulo>/         # carpeta independiente por módulo
│   │       ├── static/
│   │       │   └── css/
│   │       │       └── estilos.css
│   │       └── application.properties
│   │
│   └── test/
│       └── java/
│           └── co/edu/sena/adso/efashion/
│               └── EFashionApplicationTests.java
│
├── .dockerignore
├── .env.example
├── .gitattributes
├── .gitignore
├── Dockerfile
├── docker-compose.yml
├── mvnw
├── mvnw.cmd
├── pom.xml
└── README.md
```

## 8. Base de datos y reglas de migración

El sistema utiliza **PostgreSQL 16** como gestor de base de datos, **Spring Data JPA** (`spring.jpa.hibernate.ddl-auto=validate`) y **Flyway** para versionar el esquema SQL en `src/main/resources/db/migration/`:

- `V1__esquema.sql`: creación de todas las tablas, llaves y restricciones a partir del diccionario de datos aprobado.
- `V2__datos.sql`: inserción de datos iniciales y registros de prueba realistas.

### Reglas del equipo para migraciones posteriores

1. `V1__esquema.sql` y `V2__datos.sql` **no se editan** una vez fusionadas en `main`; todo ajuste posterior debe ir en una migración nueva.
2. Antes de crear una migración nueva, actualizar `main` (`git switch main && git pull`) y tomar el siguiente número libre (`V3`, `V4`, ...).
3. Si al abrir un Pull Request otro compañero ya fusionó ese número en `main`, renombrar el archivo propio al siguiente número disponible antes de fusionar.
4. Cada migración modifica únicamente las tablas del módulo de quien la crea. Si necesita alterar una tabla de otro módulo, debe acordarse previamente con su dueño en el issue.
5. El nombre del archivo debe indicar el módulo y el cambio realizado (por ejemplo: `V3__productos_agregar_imagen.sql`).

## 9. Control de versiones y metodología de trabajo

El repositorio se administra en GitHub con `main` protegida mediante el ruleset `proteger-main` (sin borrado, sin *force-push* y con **Pull Request obligatorio con al menos 1 aprobación**).

| Rama | Propósito |
|---|---|
| `main` | Código principal estable e integrado por Pull Request |
| `chore/proyecto-base` | Configuración inicial del proyecto base |
| `feature/RF-xxx-descripcion` | Desarrollo de cada requisito funcional en su issue (ej. `feature/RF-1.1-registrar-usuario`) |

### Convenciones y flujo de trabajo

- **Commits:** `tipo(modulo): RF-xxx descripción` (por ejemplo: `feat(productos): RF-2.1 formulario de producto`, `fix(carrito): RF-3.2 recalcular total`, `docs(readme): actualizar tabla de módulos`).
- **Pull Requests:** incluir en el título el `RF` correspondiente, enlazar el issue con `Closes #N` y marcar la lista de verificación de la plantilla de PR.

Pasos para cada issue:

1. Actualizar `main`: `git switch main && git pull`.
2. Crear la rama desde `main`: `git switch -c feature/RF-xxx-descripcion`.
3. Implementar, validar el arranque y ejecutar `./mvnw clean test`.
4. Confirmar cambios (`git add` y `git commit`) y publicar la rama (`git push -u origin ...`).
5. Abrir el Pull Request hacia `main`, solicitar revisión de otro integrante y mover el issue en el tablero tras fusionar.

## 10. Ejecución del proyecto

### Requisitos previos

- Java JDK 21.
- Docker y Docker Compose v2.
- Git.

> **Importante:** No incluir credenciales reales en el repositorio. El archivo `.env` está excluido en `.gitignore` y `.dockerignore`. Si en tu máquina tienes un servicio local de PostgreSQL escuchando en el puerto `5432`, detén ese servicio antes de levantar Docker para evitar conflictos de puerto.

### Configuración inicial

Desde la raíz del proyecto:

```bash
cp .env.example .env
```

Edita `.env` y asigna la misma contraseña local a `POSTGRES_PASSWORD` y `DB_PASSWORD`.

### Opción A: Levantar base de datos y aplicación con Docker Compose (recomendado)

```bash
docker compose up --build -d
```

- Aplicación web: `http://localhost:8080`
- PostgreSQL 16 (`efashion-db`): `localhost:5432`

Para verificar los contenedores y registros:

```bash
docker compose ps
docker compose logs -f app
```

Para probar una reconstrucción limpia de la base desde cero (borra el volumen local `efashion_data`):

```bash
docker compose down -v
docker compose up --build
```

### Opción B: Ejecutar pruebas y aplicación en local con Maven Wrapper

Con el contenedor `db` encendido y saludable (`docker compose up -d db`):

```bash
./mvnw clean test
./mvnw spring-boot:run
```

## 11. Estado actual del proyecto

El proyecto base de Spring Boot, Docker y PostgreSQL se encuentra configurado y validado en la rama `chore/proyecto-base`, listo para su revisión mediante Pull Request hacia `main`. Los siguientes hitos son aprobar el diseño E-R/diccionario de datos corregido, crear las migraciones `V1`/`V2` en equipo e iniciar el desarrollo de los módulos funcionales.

---

**SENA – Análisis y Desarrollo de Software**

**Ficha 3230489 – Proyecto E-Fashion**
