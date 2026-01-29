# Restaurant Locator Backend

API REST para localizar restaurantes cercanos a un punto en el mapa. Incluye registro e inicio de sesión de usuarios, CRUD de restaurantes y búsqueda por radio (fórmula de Haversine) para integrar con un frontend con mapa (por ejemplo Leaflet + Vue).

[![Java](https://img.shields.io/badge/Java-25-ED8B00?logo=openjdk)](https://openjdk.org/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.0.2-6DB33F?logo=springboot)](https://spring.io/projects/spring-boot)
[![MySQL](https://img.shields.io/badge/MySQL-8+-4479A1?logo=mysql)](https://www.mysql.com/)

---

## Tabla de contenidos

- [Características](#características)
- [Tecnologías](#tecnologías)
- [Arquitectura](#arquitectura)
- [Requisitos](#requisitos)
- [Instalación](#instalación)
- [Configuración](#configuración)
- [Uso](#uso)
- [API](#api)
- [Estructura del proyecto](#estructura-del-proyecto)
- [Documentación](#documentación)

---

## Características

- **Autenticación:** Registro y login de usuarios con contraseñas hasheadas (BCrypt).
- **Restaurantes:** CRUD completo (nombre, coordenadas, dirección, descripción).
- **Búsqueda por proximidad:** Restaurantes en un radio dado (km) desde lat/long usando la fórmula de Haversine en MySQL.
- **API pública:** Endpoints bajo `/api/**` sin JWT (ideal para desarrollo e integración con frontend).

---

## Tecnologías

| Tecnología        | Uso                    |
|-------------------|------------------------|
| Java 25           | Lenguaje               |
| Spring Boot 4     | Framework              |
| Spring Data JPA   | Persistencia           |
| Spring Security   | PasswordEncoder, CORS  |
| MySQL 8           | Base de datos          |
| Bean Validation   | Validación de DTOs     |

---

## Arquitectura

```
Controller (REST)  →  Service  →  Repository (JPA)  →  MySQL
        ↑                  ↑
       DTOs           Entidades (User, Restaurant)
```

- **Controladores:** `/api/auth` (register, login) y `/api/restaurants` (CRUD + nearby).
- **Servicios:** Lógica de negocio y transformación entidad ↔ DTO.
- **Repositorios:** Spring Data JPA; búsqueda cercana con consulta nativa Haversine.
- **Base de datos:** Tablas `users` y `restaurants` (snake_case, inglés). Hibernate `ddl-auto=update` en desarrollo.

---

## Requisitos

- **JDK 25** (o la versión indicada en `pom.xml`).
- **MySQL 8** (o compatible) en ejecución.
- **Maven** opcional; el proyecto incluye Maven Wrapper (`mvnw` / `mvnw.cmd`).

---

## Instalación

1. Clona el repositorio:

   ```bash
   git clone https://github.com/jose22uwu/RestaurantLocatorBackEnd.git
   cd RestaurantLocatorBackEnd
   ```

2. Crea la base de datos (opcional): MySQL puede crearla al arrancar si la URL incluye `createDatabaseIfNotExist=true` (ya configurado para `locator_app`).

3. Ajusta `src/main/resources/application.properties`:
   - `spring.datasource.username` y `spring.datasource.password`, o usa la variable de entorno `MYSQL_PASSWORD`.

4. Ejecuta la aplicación:

   **Windows (PowerShell o CMD):**
   ```cmd
   .\mvnw.cmd spring-boot:run
   ```

   **Linux / macOS:**
   ```bash
   ./mvnw spring-boot:run
   ```

   O con Maven instalado:
   ```bash
   mvn spring-boot:run
   ```

La API quedará disponible en **http://localhost:8080**.

---

## Configuración

| Propiedad                      | Descripción                          | Por defecto |
|--------------------------------|--------------------------------------|-------------|
| `server.port`                  | Puerto HTTP                          | `8080`      |
| `spring.datasource.url`       | JDBC URL de MySQL                    | `jdbc:mysql://localhost:3306/locator_app?createDatabaseIfNotExist=true&...` |
| `spring.datasource.username`  | Usuario MySQL                        | `root`      |
| `spring.datasource.password`  | Contraseña (o `MYSQL_PASSWORD`)      | `12345678`  |
| `spring.jpa.hibernate.ddl-auto`| Esquema al arrancar                  | `update`    |
| `locator.cors.allowed-origins`| Orígenes CORS (separados por coma)  | `http://localhost:3000`, `http://localhost:5173`, ... |

En producción: usar `ddl-auto=validate` o migraciones (Flyway/Liquibase) y cambiar contraseña y CORS según el despliegue.

---

## Uso

- **Registro:** `POST /api/auth/register` con `{ "emailAddress": "...", "password": "..." }`.
- **Login:** `POST /api/auth/login` con el mismo cuerpo.
- **Listar restaurantes:** `GET /api/restaurants`.
- **Restaurantes cercanos:** `GET /api/restaurants/nearby?latitude=40.4&longitude=-3.7&radiusKm=5`.
- **Documentación OpenAPI:** [docs/openapi.yaml](docs/openapi.yaml).

---

## API

| Método | Ruta                          | Descripción              |
|--------|-------------------------------|---------------------------|
| POST   | `/api/auth/register`          | Registrar usuario         |
| POST   | `/api/auth/login`             | Iniciar sesión            |
| GET    | `/api/restaurants`            | Listar restaurantes       |
| POST   | `/api/restaurants`            | Crear restaurante         |
| GET    | `/api/restaurants/nearby`     | Cercanos (lat, long, km)  |
| GET    | `/api/restaurants/{id}`       | Obtener por ID            |
| PUT    | `/api/restaurants/{id}`       | Actualizar                |
| DELETE | `/api/restaurants/{id}`       | Eliminar                  |

Respuestas de error en JSON (`ErrorResponse`, `ValidationErrorResponse`). Especificación completa en [docs/openapi.yaml](docs/openapi.yaml).

---

## Estructura del proyecto

```
src/main/java/com/example/LocatorApp/
├── config/          # SecurityConfig (BCrypt, permitAll /api/**), WebConfig (CORS)
├── controller/      # AuthController, RestaurantController
├── dto/             # Request/Response (Register, Login, User, Restaurant, Error)
├── entity/          # User, Restaurant (JPA, tablas snake_case)
├── exception/       # GlobalExceptionHandler, ResourceNotFoundException
├── repository/     # UserRepository, RestaurantRepository (Haversine)
└── service/         # AuthService, RestaurantService
```

---

## Documentación

- [Guía de primeros pasos](docs/GETTING_STARTED.md): clonar, configurar entorno, ejecutar y hacer un primer cambio.
- [OpenAPI (YAML)](docs/openapi.yaml): contratos de todos los endpoints, esquemas y códigos de error.

---

## Convenciones

- **Código:** CamelCase (clases, métodos, variables).
- **Base de datos:** snake_case, palabras completas en inglés (tablas y columnas).

---

## Licencia

Este proyecto es de código abierto para uso educativo y personal.
