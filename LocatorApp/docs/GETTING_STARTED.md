# Guía de primeros pasos (LocatorApp)

Guía para desarrolladores que se incorporan al proyecto: clonar el repositorio, configurar el entorno, ejecutar la aplicación y las pruebas, y hacer un primer cambio.

## 1. Clonar el repositorio

```bash
git clone <url-del-repositorio>
cd LocatorApp
```

La raíz del proyecto es el directorio que contiene `pom.xml`, `mvnw`, `mvnw.cmd` y la carpeta `src/`.

## 2. Configurar el entorno de desarrollo

### Requisitos

- **JDK 25** (o la versión definida en `pom.xml` bajo `java.version`). Comprobar: `java -version`.
- **MySQL 8** (o compatible) en ejecución en `localhost:3306`, con un usuario y contraseña que usarás en la aplicación.
- **Maven** (opcional): el proyecto incluye Maven Wrapper (`mvnw` / `mvnw.cmd`), por lo que no es obligatorio tener Maven instalado.

### Configuración de la base de datos

1. Asegúrate de que MySQL está en marcha.
2. Edita `src/main/resources/application.properties`:
   - `spring.datasource.username`: usuario de MySQL (por defecto `root`).
   - `spring.datasource.password`: contraseña. Puedes usar la variable de entorno `MYSQL_PASSWORD` (por ejemplo `set MYSQL_PASSWORD=tu_password` en Windows o `export MYSQL_PASSWORD=tu_password` en Linux/macOS).
3. La base de datos `locator_app` se crea automáticamente al arrancar si la URL incluye `createDatabaseIfNotExist=true` (ya configurado).

No hace falta ejecutar scripts SQL a mano; Hibernate crea o actualiza las tablas `users` y `restaurants` al iniciar la aplicación.

## 3. Ejecutar la aplicación en local

Desde la raíz del proyecto (donde está `pom.xml`):

**Windows (PowerShell o CMD):**
```cmd
.\mvnw.cmd spring-boot:run
```

**Linux / macOS:**
```bash
./mvnw spring-boot:run
```

Si tienes Maven instalado:
```bash
mvn spring-boot:run
```

Cuando arranque correctamente verás en consola algo como `Started LocatorAppApplication` y la API estará disponible en **http://localhost:8080**.

- Registro: `POST http://localhost:8080/api/auth/register`
- Login: `POST http://localhost:8080/api/auth/login`
- Restaurantes: `GET http://localhost:8080/api/restaurants`

Puedes probar con Postman, curl o cualquier cliente HTTP. La API no requiere autenticación (no hay JWT ni cabeceras de autorización); todos los endpoints son públicos.

La especificación completa de la API está en [docs/openapi.yaml](openapi.yaml).

## 4. Ejecutar las pruebas

Desde la raíz del proyecto:

**Windows:**
```cmd
.\mvnw.cmd test
```

**Linux / macOS:**
```bash
./mvnw test
```

El test por defecto (`LocatorAppApplicationTests`) carga el contexto de Spring. Para que pase, MySQL debe estar accesible con la configuración de `application.properties`, o deberás configurar un perfil de test (por ejemplo con H2) si quieres tests sin dependencia de MySQL.

## 5. Hacer un primer cambio

### Ejemplo: añadir un endpoint de salud

1. Crear un controlador simple en `src/main/java/com/example/LocatorApp/controller/`:

   - Clase: `HealthController.java`.
   - Mapear `GET /api/health` y devolver un JSON, por ejemplo `{"status":"UP"}`.

2. Reiniciar la aplicación y llamar a `GET http://localhost:8080/api/health` para comprobar el cambio.

### Detalles a tener en cuenta

- **Paquetes:** el código de la aplicación está bajo `com.example.LocatorApp`. Respeta esa estructura (controller, service, repository, dto, entity, config, exception).
- **Convenciones:** código en CamelCase; base de datos en snake_case y nombres en inglés (ver [README](../README.md)).
- **API:** los controladores REST usan el prefijo `/api`. Las respuestas de error son JSON (ver [openapi.yaml](openapi.yaml)).
- **CORS:** si desarrollas un frontend en otro puerto (por ejemplo 5173), los orígenes por defecto ya están permitidos en `WebConfig`; para otros orígenes configura `locator.cors.allowed-origins` en `application.properties`.

## Documentación de la API

- Contratos de todos los endpoints, cuerpos de petición, esquemas de respuesta y códigos de error: [docs/openapi.yaml](openapi.yaml).
- Resumen del proyecto, arquitectura y configuración: [README](../README.md).
