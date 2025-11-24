# 📦 Sistema de Gestión de Inventario (API RESTful)

Este proyecto es una API RESTful desarrollada con **Java 17** y **Spring Boot 3** para la gestión de productos, categorías y proveedores. Incluye seguridad avanzada con **JWT**, documentación con **Swagger/OpenAPI** y despliegue contenedorizado con **Docker**.

Nota de Seguridad: El archivo application.yml contiene placeholders para la contraseña de base de datos. Por favor, actualice la propiedad spring.datasource.password con sus credenciales locales antes de ejecutar la aplicación fuera de Docker.


---

## 🚀 Tecnologías Utilizadas

* **Lenguaje:** Java 17
* **Framework:** Spring Boot 3.5.x
* **Base de Datos:** MySQL 8.0
* **Seguridad:** Spring Security + JWT (JSON Web Tokens)
* **Documentación:** SpringDoc OpenAPI (Swagger UI)
* **Testing:** JUnit 5 + Mockito
* **Despliegue:** Docker & Docker Compose

---

## ⚙️ Requisitos Previos

* Java JDK 17 o superior.
* Maven 3.6+.
* MySQL Server 8.0 (si se ejecuta localmente).
* Docker (opcional, para despliegue rápido).

---

## 🛠️ Configuración y Ejecución

### Opción A: Ejecución Local (IDE / Consola)

1.  **Base de Datos:**
    Asegúrate de tener MySQL corriendo y ejecuta:
    ```sql
    CREATE DATABASE inventory_db CHARACTER SET utf8mb4;
    CREATE USER 'inventory_user'@'localhost' IDENTIFIED BY '123456';
    GRANT ALL PRIVILEGES ON inventory_db.* TO 'inventory_user'@'localhost';
    FLUSH PRIVILEGES;
    ```

2.  **Configuración:**
    El archivo `src/main/resources/application.yml` ya está configurado para conectar con estas credenciales.

3.  **Ejecutar:**
    ```bash
    mvn clean spring-boot:run
    ```

### Opción B: Ejecución con Docker (Recomendado)

Si tienes Docker instalado, no necesitas configurar Java ni MySQL manualmente.

1.  Generar el artefacto JAR:
    ```bash
    mvn clean package -DskipTests
    ```
2.  Levantar los servicios:
    ```bash
    docker-compose up --build
    ```
    *Esto iniciará la App en el puerto 8080 y una base de datos MySQL aislada en el puerto 3307.*

---

## 📖 Documentación de la API (Swagger)

Una vez iniciada la aplicación, accede a la documentación interactiva:

👉 **[http://localhost:8080/swagger-ui/index.html](http://localhost:8080/swagger-ui/index.html)**

Desde aquí puedes probar todos los endpoints directamente.

---

## 🔐 Seguridad y Pruebas

La API está protegida. Sigue estos pasos para probarla:

1.  **Registrar un Usuario:**
    * POST `/api/auth/register`
    * Body: `{"email": "admin@test.com", "password": "123"}`
2.  **Iniciar Sesión:**
    * POST `/api/auth/login` con las mismas credenciales.
    * Copia el **Token** que devuelve la respuesta.
3.  **Autorizar:**
    * En Swagger, botón verde **"Authorize"**.
    * Pega el token (sin prefijo Bearer, Swagger lo añade).
4.  **Probar Endpoints:**
    * Intenta crear una Categoría o Producto (Requiere rol ADMIN).
    * *Nota:* Los usuarios nuevos nacen con `ROLE_USER`. Para probar permisos de administrador, actualiza el rol manualmente en la base de datos:
        ```sql
        UPDATE usuarios SET role = 'ROLE_ADMIN' WHERE email = 'admin@test.com';
        ```

---

## 🧪 Testing

El proyecto incluye pruebas unitarias para la capa de Servicio usando JUnit y Mockito. Para ejecutarlas:

```bash
mvn test


