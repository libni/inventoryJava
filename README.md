# Sistema de Inventario

Este es un sistema de inventario básico construido con Spring Boot, JPA y H2 database.

## Características

- Gestión de productos, categorías y proveedores
- Operaciones CRUD completas
- Gestión de stock (entradas/salidas)
- Búsqueda de productos por nombre
- Reportes de inventario (valor total, resumen, valor por categoría)
- Autenticación JWT y autorización
- Interfaz web con Thymeleaf y Bootstrap
- Pruebas unitarias con JUnit y Mockito
- Base de datos H2 en memoria

## Endpoints API

### Autenticación
- `POST /api/auth/signin` - Iniciar sesión (devuelve JWT token)
- `POST /api/auth/signup` - Registrar nuevo usuario

**Nota**: Todos los endpoints requieren autenticación JWT en el header: `Authorization: Bearer {token}`

### Productos
- `GET /api/products` - Listar todos los productos
- `POST /api/products` - Crear producto
- `PUT /api/products/{id}` - Actualizar producto
- `DELETE /api/products/{id}` - Eliminar producto
- `GET /api/products/search?name={name}` - Buscar por nombre
- `GET /api/products/low-stock?threshold=10` - Productos con stock bajo

### Categorías
- `GET /api/categories` - Listar categorías
- `POST /api/categories` - Crear categoría
- `PUT /api/categories/{id}` - Actualizar categoría
- `DELETE /api/categories/{id}` - Eliminar categoría

### Proveedores
- `GET /api/suppliers` - Listar proveedores
- `POST /api/suppliers` - Crear proveedor
- `PUT /api/suppliers/{id}` - Actualizar proveedor
- `DELETE /api/suppliers/{id}` - Eliminar proveedor

### Reportes
- `GET /api/reports/total-value` - Valor total del inventario
- `GET /api/reports/summary` - Resumen del inventario
- `GET /api/reports/value-by-category` - Valor por categoría

### Exportación de Reportes
- `GET /api/export/pdf` - Exportar inventario a PDF
- `GET /api/export/excel` - Exportar inventario a Excel
- `GET /api/export/csv` - Exportar inventario a CSV

### Notificaciones
- `GET /api/notifications/low-stock` - Obtener alertas de stock bajo
- `GET /api/notifications/check` - Ejecutar verificación manual de alertas

### Auditoría
- `GET /api/audit/logs` - Obtener todos los logs de auditoría
- `GET /api/audit/logs/entity/{entityName}` - Logs para un tipo de entidad
- `GET /api/audit/logs/entity/{entityName}/{entityId}` - Logs para una instancia específica
- `GET /api/audit/logs/user/{username}` - Logs por usuario

### Gestión de Stock
- `POST /api/stock/add` - Agregar stock a un producto
- `POST /api/stock/remove` - Remover stock de un producto
- `GET /api/stock/movements` - Historial de movimientos de stock
- `GET /api/stock/movements/product/{id}` - Movimientos de un producto específico
- `GET /api/stock/movements/incoming` - Movimientos de entrada
- `GET /api/stock/movements/outgoing` - Movimientos de salida

## Cómo ejecutar

1. Asegúrate de tener Java 8+ y Maven instalados
2. Ejecuta `mvn spring-boot:run` para iniciar la aplicación
3. La aplicación estará disponible en `http://localhost:8080`
4. La consola H2 estará en `http://localhost:8080/h2-console`

## Datos de ejemplo

La aplicación carga automáticamente datos de ejemplo al iniciar, incluyendo:
- 2 categorías (Electronics, Clothing)
- 3 proveedores (Apple, Samsung, Nike)
- 5 productos de ejemplo

## Tecnologías utilizadas

- Spring Boot 3.2.0
- Spring Data JPA
- H2 Database
- Maven