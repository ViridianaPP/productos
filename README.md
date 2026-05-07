# Productos — CRUD (Spring Boot + Vue)

Aplicación full-stack para gestionar un catálogo de productos con operaciones CRUD (crear, listar, editar y eliminar). Incluye un **backend REST** en Spring Boot conectado a **MySQL** y un **frontend** en Vue 3 (Vite) con una interfaz de tabla + modal.

## Contenido

- [Nombre del proyecto](#nombre-del-proyecto)
- [Descripción](#descripción)
- [Tecnologías utilizadas](#tecnologías-utilizadas)
- [Funcionalidades](#funcionalidades)
- [Ejecución del proyecto](#ejecución-del-proyecto)
- [Uso de IA](#uso-de-ia)

## Nombre del proyecto

**Productos — CRUD (Spring Boot + Vue)**

## Descripción

Este proyecto implementa un CRUD de productos con:

- **API REST** en Spring Boot con endpoints en `/api/products`.
- **Persistencia** con Spring Data JPA y MySQL.
- **UI web** en Vue 3 para administrar productos desde una tabla y un formulario en modal.

### Estructura del repositorio

- `productos/` → Backend (Spring Boot)
- `front-productos/` → Frontend (Vue 3 + Vite)

## Tecnologías utilizadas

### Backend

- Java 21
- Spring Boot 4.x
- Spring Web MVC
- Spring Data JPA
- Validación (Bean Validation)
- MySQL Connector/J
- Lombok
- Maven Wrapper (`mvnw` / `mvnw.cmd`)

### Frontend

- Vue 3
- Vite
- Axios
- SweetAlert2
- PrimeIcons

## Funcionalidades

### CRUD de productos

- Listar productos
- Crear producto
- Editar producto
- Eliminar producto

### Campos de Producto

- `name` (nombre)
- `description` (descripción)
- `price` (precio)
- `content` (contenido)
- `unitOfMeasure` (unidad): `GR`, `KG`, `ML`, `L`, `KL`

### Endpoints principales (API)

Base: `http://localhost:8080/api/products`

- `GET /api/products` → lista
- `GET /api/products/{id}` → detalle
- `POST /api/products` → crear
- `PUT /api/products/{id}` → actualizar
- `DELETE /api/products/{id}` → eliminar

> Nota: El backend habilita CORS para el frontend en `http://localhost:5173`.

## Ejecución del proyecto

### Requisitos

- **MySQL** en ejecución
- **Java 21**
- **Node.js** (recomendado 18+)

### 1) Configurar base de datos (MySQL)

Por seguridad, **no se versiona** la configuración real.

1) Copia el archivo de ejemplo:

```bash
copy productos\src\main\resources\application.properties.example productos\src\main\resources\application.properties
```

2) Edita `application.properties` y reemplaza los placeholders con tus valores locales (host, puerto, nombre de base, usuario y contraseña).

### 2) Ejecutar backend (Spring Boot)

Desde la raíz del repo:

```bash
cd productos
```

En Windows (PowerShell/CMD):

```bash
.\mvnw.cmd spring-boot:run
```

En macOS/Linux:

```bash
./mvnw spring-boot:run
```

El backend levanta por defecto en:

- `http://localhost:8080`

(la API queda en `http://localhost:8080/api/products`).

### 3) Ejecutar frontend (Vue + Vite)

Desde la raíz del repo:

```bash
cd front-productos
npm install
```

#### Configurar URL del backend (recomendado)

Por seguridad, **no se versiona** el archivo `.env` real.

1) Copia el archivo de ejemplo:

```bash
copy front-productos\.env.example front-productos\.env
```

2) Edita `front-productos/.env` y define `VITE_API_BASE_URL` apuntando a tu backend.

#### Iniciar modo desarrollo

```bash
npm run dev
```

Frontend disponible en:

- `http://localhost:5173`

### (Opcional) Build de producción del frontend

```bash
npm run build
npm run preview
```

## Uso de IA

Sí, se utilizó IA como apoyo durante el desarrollo.

> **Asistencia de IA (con supervisión):**
> - Se empleó una herramienta de IA generativa para apoyar en la **construcción del proyecto de extremo a extremo** (backend, frontend y documentación).
> - **No se utilizó de forma automática sin control**: cada sugerencia fue **revisada, ajustada y validada** por la persona desarrolladora, indicando explícitamente a la IA *qué hacer, cómo hacerlo y con qué restricciones*, y corrigiendo lo necesario para que el resultado cumpliera los requisitos del proyecto.

**¿Para qué se usó específicamente?**

- Apoyo para generar/ajustar fragmentos de código **siguiendo indicaciones explícitas** (por ejemplo, validaciones, consumo de API y componentes)
- Sugerencias puntuales para resolver dudas técnicas y revisar consistencia (rutas/endpoints, CORS, comandos de ejecución)
- Revisión de redacción y formato (claridad y ortografía), sin reemplazar la autoría de la persona desarrolladora
