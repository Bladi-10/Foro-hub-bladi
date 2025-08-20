# ForoHub API

API REST para un sistema de foro, desarrollada con Spring Boot 3. Permite a los usuarios registrarse, autenticarse y gestionar tópicos (crear, leer, actualizar, eliminar).

## Características

-   **Framework**: Spring Boot 3
-   **Seguridad**: Autenticación basada en JWT (JSON Web Tokens).
-   **Base de Datos**: MySQL con migraciones automáticas usando Flyway.
-   **Validaciones**: Validación de datos de entrada en los endpoints.
-   **Operaciones CRUD**: Funcionalidad completa para la gestión de tópicos.

---

##  Prerequisites

-   Java 17 o superior.
-   Maven 3.8 o superior.
-   MySQL Server.

---

## Configuración

1.  **Clonar el Repositorio:**
    ```bash
    git clone <URL_DEL_REPOSITORIO>
    cd forohubBladi
    ```

2.  **Configurar la Base de Datos:**
    -   Abre tu cliente de MySQL y crea una nueva base de datos llamada `forohub`.
        ```sql
        CREATE DATABASE forohub;
        ```
    -   El proyecto está configurado para conectarse a la base de datos con las siguientes credenciales (puedes cambiarlas en `src/main/resources/application.properties` si es necesario):
        -   **URL**: `jdbc:mysql://localhost:3306/forohub`
        -   **Usuario**: `root`
        -   **Contraseña**: `root`

3.  **Instalar Dependencias:**
    Maven se encargará de descargar todas las dependencias necesarias automáticamente.

---

## Cómo Ejecutar la Aplicación

1.  **Ejecutar desde la línea de comandos:**
    Utiliza el wrapper de Maven incluido en el proyecto.
    ```bash
    ./mvnw spring-boot:run
    ```
2.  La aplicación se iniciará en el puerto `8080`.
3.  Las migraciones de la base de datos (creación de tablas) se ejecutarán automáticamente la primera vez que inicies la aplicación gracias a Flyway.

---

## Documentación de la API (Endpoints)

Para interactuar con la mayoría de los endpoints, primero necesitas obtener un token de autenticación.

### 1. Autenticación

#### `POST /login`

Obtiene un token JWT para un usuario registrado.

-   **Body (Request):**
    ```json
    {
      "email": "tu_email@dominio.com",
      "contrasena": "tu_contraseña"
    }
    ```

-   **Response (Exitosa `200 OK`):**
    ```json
    {
      "jwtToken": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9..."
    }
    ```

### 2. Tópicos

Para todos los siguientes endpoints, debes incluir el token JWT en los encabezados de la petición:

-   **Header**: `Authorization`
-   **Value**: `Bearer <tu_token_jwt>`

#### `POST /topicos`

Crea un nuevo tópico.

-   **Body (Request):**
    ```json
    {
      "titulo": "Duda sobre Spring Security",
      "mensaje": "¿Cómo puedo implementar autorización basada en roles?",
      "idUsuario": 1,
      "curso": "Spring Boot"
    }
    ```
-   **Response (Exitosa `201 Created`):** Devuelve el tópico recién creado.

#### `GET /topicos`

Obtiene una lista paginada de todos los tópicos.

-   **Response (Exitosa `200 OK`):**
    ```json
    {
      "content": [
        {
          "id": 1,
          "titulo": "Duda sobre Spring Security",
          "mensaje": "¿Cómo puedo implementar autorización basada en roles?",
          "fechaCreacion": "2025-08-19T10:30:00",
          "status": "NO_RESPONDIDO",
          "autor": "Nombre del Autor",
          "curso": "Spring Boot"
        }
      ],
      "pageable": { ... },
      "totalPages": 1,
      "totalElements": 1,
      ...
    }
    ```

#### `GET /topicos/{id}`

Obtiene los detalles de un tópico específico por su ID.

-   **Response (Exitosa `200 OK`):** Devuelve el tópico solicitado.

#### `PUT /topicos`

Actualiza un tópico existente.

-   **Body (Request):**
    ```json
    {
      "id": 1,
      "titulo": "Duda resuelta sobre Spring Security",
      "mensaje": "Ya encontré la solución, gracias.",
      "status": "SOLUCIONADO"
    }
    ```
-   **Response (Exitosa `200 OK`):** Devuelve el tópico actualizado.

#### `DELETE /topicos/{id}`

Elimina un tópico por su ID.

-   **Response (Exitosa `204 No Content`):** No devuelve contenido.
