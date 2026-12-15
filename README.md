# NutriVida - Backend (Spring Boot)

API REST para la plataforma de nutrición NutriVida. Desarrollada con Spring Boot 4, Spring Security (JWT) y MySQL.

---

## Requisitos previos

| Herramienta | Versión mínima |
|-------------|---------------|
| Java JDK    | 21            |
| Maven       | 3.9 (incluido en `mvnw`) |
| XAMPP       | Cualquiera con MySQL/MariaDB |

---

## Configuración de la base de datos

1. Iniciar **XAMPP** y activar el servicio **MySQL**.
2. Abrir **phpMyAdmin** en `http://localhost/phpmyadmin`.
3. Crear la base de datos:
   ```sql
   CREATE DATABASE nutrivida CHARACTER SET utf8mb4 COLLATE utf8mb4_spanish_ci;
   ```
   > La base de datos también se crea automáticamente al arrancar el backend gracias a `createDatabaseIfNotExist=true` en la URL de conexión.

4. Las tablas se crean automáticamente al levantar la aplicación (`ddl-auto=update`).
5. Los datos iniciales (6 planes nutricionales, 3 profesionales, 5 usuarios y 4 fichas de cliente) se insertan automáticamente en el primer arranque.

---

## Ejecutar el backend

Desde la raíz del proyecto (`bd/`):

```bash
# Windows
./mvnw.cmd spring-boot:run

# Linux / Mac
./mvnw spring-boot:run
```

La aplicación queda disponible en `http://localhost:8080`.

---

## Credenciales de prueba

| Usuario | Contraseña | Rol   |
|---------|-----------|-------|
| admin   | admin123  | ADMIN |
| user    | user123   | USER  |
| juan    | juan123   | USER  |
| maria   | maria123  | USER  |
| pedro   | pedro123  | USER  |

---

## Endpoints principales

| Método | Ruta | Descripción | Acceso |
|--------|------|-------------|--------|
| POST | `/auth/login` | Iniciar sesión, devuelve JWT | Público |
| POST | `/auth/registro` | Registrar nuevo usuario | Público |
| POST | `/auth/refresh` | Renovar token JWT vigente | USER / ADMIN |
| GET | `/servicios` | Listar planes nutricionales | Público |
| POST | `/servicios` | Crear plan | ADMIN |
| PUT | `/servicios/{id}` | Actualizar plan | ADMIN |
| DELETE | `/servicios/{id}` | Eliminar plan | ADMIN |
| GET | `/clientes` | Listar clientes | ADMIN |
| GET | `/clientes/mi-perfil` | Ver mi perfil de cliente | USER / ADMIN |
| PUT | `/clientes/mi-perfil` | Editar mi perfil de cliente | USER / ADMIN |
| POST | `/clientes` | Crear cliente | ADMIN |
| PUT | `/clientes/{id}` | Actualizar cliente | ADMIN |
| DELETE | `/clientes/{id}` | Eliminar cliente | ADMIN |
| GET | `/profesionales` | Listar profesionales | USER / ADMIN |
| POST | `/profesionales` | Crear profesional | ADMIN |
| PUT | `/profesionales/{id}` | Actualizar profesional | ADMIN |
| DELETE | `/profesionales/{id}` | Eliminar profesional | ADMIN |
| POST | `/ordenes` | Crear orden (carrito) | USER / ADMIN |
| GET | `/ordenes/mias` | Ver mis órdenes | USER / ADMIN |

---

## Documentación Swagger

Con el backend corriendo, acceder a:

```
http://localhost:8080/swagger-ui.html
```

Para probar endpoints protegidos:
1. Usar `POST /auth/login` con `{ "username": "admin", "password": "admin123" }`.
2. Copiar el token de la respuesta.
3. Click en el botón **Authorize** (🔒) en Swagger.
4. Pegar **solo el token** (sin escribir `Bearer `, ya que Swagger lo agrega automáticamente).
5. Ya se pueden ejecutar todos los endpoints.

---

## Estructura del proyecto

```
src/main/java/com/NutriVida/bd/
├── config/         # CORS, Swagger, DataSeeder
├── controller/     # AuthController, ServicioController, ClienteController,
│                   # ProfesionalController, OrdenController
├── dto/            # AuthRequest, AuthResponse, OrdenRequest, RegistroRequest
├── model/          # Cliente, Profesional, Servicio, Usuario, Orden, OrdenDetalle
├── repository/     # Interfaces JPA
├── security/       # JwtUtil, JwtAuthenticationFilter, SecurityConfig
└── service/        # Lógica de negocio
```

---

## Variables de configuración (`application.properties`)

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/nutrivida
spring.datasource.username=root
spring.datasource.password=          # vacío en XAMPP por defecto
spring.jpa.hibernate.ddl-auto=update # crea/actualiza tablas sin borrar datos
jwt.expiration=86400000              # token válido por 24 horas
```
