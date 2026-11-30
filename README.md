# Distribuidora de Gas El Volcán

Aplicación Full Stack: React (frontend), Spring Boot (backend) y MySQL.

## Requisitos
- Java 21, Node.js 22 o superior, XAMPP (MySQL en el puerto 3306)

## Cómo ejecutar
1. **Base de datos:** abre XAMPP y pulsa *Start* en MySQL. La base `distribuidora_gas`
   se crea sola al iniciar el backend. Opcional: importar `distribuidora_gas.sql`
   desde phpMyAdmin.
2. **Backend:** en la carpeta del backend ejecuta `.\mvnw.cmd spring-boot:run`.
   - API: http://localhost:8080
   - Swagger: http://localhost:8080/swagger-ui.html
3. **Frontend:** en la carpeta del frontend ejecuta `npm install` y luego `npm run dev`.
   - App: http://localhost:5173

## Usuarios de demostración
| Rol | Correo | Contraseña |
|---|---|---|
| ADMIN | admin@elvolcan.cl | volcan2026 |
| USER | cliente@elvolcan.cl | cliente2026 |

## Seguridad
- Autenticación con JWT. En Swagger: `POST /api/auth/login`, copiar el token y pulsar *Authorize*.
- Lectura de productos pública. Crear, editar y eliminar solo ADMIN.
- Clientes y ventas: solo ADMIN (los USER pueden crear ventas).

## Endpoints principales
- `POST /api/auth/login`, `POST /api/auth/registro`, `GET /api/auth/me`
- `GET/POST/PUT/DELETE /api/productos`
- `/api/clientes`, `/api/ventas`

## Autor
Cristóbal Viveros
