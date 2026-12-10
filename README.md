# E-Fashion

### Plataforma de comercio electrónico de prendas de vestir

**Proyecto formativo – SENA**

| Información | Descripción |
|---|---|
| Programa | Tecnología en Análisis y Desarrollo de Software (ADSO) |
| Ficha | 3230489 |
| Empresa cliente | E-Fashion S.A.S. |
| Proyecto | E-Fashion |
| Centro de formación | Centro de Comercio y Servicios – Regional Bolívar |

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
- Spring Boot
- Maven
- Spring Web
- Thymeleaf
- Spring Data JPA
- PostgreSQL
- Flyway Migration
- HTML5
- CSS3
- JavaScript
- Docker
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

Cada integrante será responsable de desarrollar, probar y sustentar el módulo asignado.

| Historia de usuario | Módulo | Responsable |
|---|---|---|
| HU1 | Registro e inicio de sesión | Juan Marcos Hernández Rodríguez |
| HU2 | Catálogo y filtros de prendas | Andrea Rivera López |
| HU3 | Carrito de compras | Juan Ángel Narváez Reyes |
| HU4 | Procesamiento de pagos y envíos | Jefer García Rangel |
| HU5 | Facturación y notas crédito | Jesús Alcalá Hernández |
| HU6 | Panel administrativo y reportes de ventas | Juan Ángel Narváez Reyes |

## 6. Arquitectura del sistema

E-Fashion se desarrollará utilizando Spring Boot bajo una arquitectura por capas.

La aplicación integrará el backend y el frontend dentro de un mismo proyecto, utilizando Thymeleaf para la generación de las vistas.

Las capas principales serán:

- **Modelo:** entidades JPA y enumeraciones.
- **Repositorio:** interfaces para el acceso a la base de datos.
- **Servicio:** implementación de las reglas de negocio.
- **Controlador:** gestión de rutas, solicitudes y navegación.
- **DTO:** objetos para transportar información entre las capas.
- **Config:** configuración general de la aplicación.

Las interfaces se organizarán mediante plantillas Thymeleaf y recursos estáticos CSS, JavaScript e imágenes.

## 7. Estructura del proyecto

```text
E-Fashion/
│
├── .mvn/
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── co/edu/sena/adso/efashion/
│   │   │       ├── modelo/
│   │   │       ├── repositorio/
│   │   │       ├── servicio/
│   │   │       ├── controlador/
│   │   │       ├── dto/
│   │   │       └── config/
│   │   │
│   │   └── resources/
│   │       ├── db/
│   │       │   └── migration/
│   │       ├── templates/
│   │       │   ├── fragmentos.html
│   │       │   ├── usuarios/
│   │       │   ├── productos/
│   │       │   ├── carrito/
│   │       │   ├── envios/
│   │       │   ├── facturas/
│   │       │   └── admin/
│   │       ├── static/
│   │       │   ├── css/
│   │       │   ├── js/
│   │       │   └── images/
│   │       └── application.properties
│   │
│   └── test/
│
├── .gitignore
├── .env.example
├── Dockerfile
├── docker-compose.yml
├── mvnw
├── mvnw.cmd
├── pom.xml
└── README.md
```

## 8. Base de datos

El sistema utilizará PostgreSQL como gestor de base de datos y Spring Data JPA para la persistencia de información.

Flyway será utilizado para administrar las migraciones SQL:

- `V1__esquema.sql`: creación de las tablas y relaciones.
- `V2__datos.sql`: inserción de datos iniciales y registros de prueba.

Los cambios posteriores se realizarán mediante nuevas migraciones, respetando las reglas de trabajo del equipo.

## 9. Control de versiones y metodología de trabajo

El equipo utilizará Git y GitHub para administrar el código fuente y coordinar el desarrollo colaborativo.

La rama principal será `main`, donde se integrarán únicamente los cambios revisados y aprobados.

Se utilizarán ramas independientes para cada actividad:

| Rama | Propósito |
|---|---|
| `main` | Código principal e integrado |
| `chore/proyecto-base` | Configuración inicial del proyecto |
| `feature/HU1-usuarios` | Registro e inicio de sesión |
| `feature/HU2-productos` | Catálogo e inventario |
| `feature/HU3-carrito` | Carrito de compras |
| `feature/HU4-pagos` | Pagos y envíos |
| `feature/HU5-facturas` | Facturación y notas crédito |
| `feature/HU6-reportes` | Administración y reportes |

### Flujo de trabajo

1. Actualizar la rama `main`.
2. Crear una nueva rama para la funcionalidad asignada.
3. Implementar y probar los cambios.
4. Registrar los avances mediante commits.
5. Publicar la rama en GitHub.
6. Crear un Pull Request hacia `main`.
7. Solicitar la revisión y aprobación de otro integrante.
8. Integrar los cambios después de su aprobación.

## 10. Ejecución del proyecto

### Requisitos previos

- Java JDK 21.
- Maven Wrapper incluido en el proyecto.
- PostgreSQL.
- Docker.
- Git.

### Ejecutar la aplicación

Desde la terminal, ubicada en la raíz del proyecto:

```bash
./mvnw spring-boot:run
```

La configuración de conexión a PostgreSQL y el entorno Docker se completarán durante la preparación del proyecto base.

## 11. Estado actual del proyecto

El proyecto se encuentra en la fase de ejecución, orientada a construir la estructura de datos, desarrollar la interfaz de usuario y codificar los módulos funcionales.

Actualmente se está preparando el proyecto base de Spring Boot y la configuración común para permitir el trabajo colaborativo de todos los integrantes.

---

**SENA – Análisis y Desarrollo de Software**

**Ficha 3230489 – Proyecto E-Fashion**