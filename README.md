# Exam-1-Emi-Arqu

First Exam of Architecture of Systems UCE - 7th semester

Descripción breve

- **Proyecto:** Aplicación de ejemplo de una biblioteca desarrollada con Spring Boot.
- **Objetivo:** Mostrar una implementación sencilla usando arquitectura por capas (layered architecture).

Arquitectura por capas

- **Presentación / Controller:** Gestiona las solicitudes HTTP y devuelve vistas o JSON. Clases clave: `HomeController`, `LibroController`, `PrestamoController`, `UsuarioController`.
- **Servicio / Service:** Contiene la lógica de negocio y orquesta llamadas a los repositorios. Clases: `LibroService`, `PrestamoService`, `UsuarioService`.
- **Persistencia / Repository:** Acceso a datos mediante Spring Data JPA. Repositorios: `LibroRepository`, `PrestamoRepository`, `UsuarioRepository`.
- **Modelo / Model:** Entidades que representan la información principal: `Libro`, `Prestamo`, `Usuario`.
- **DTOs:** Objetos de transferencia para solicitudes/respuestas: `PrestamoRequest`, `PrestamoResponse`.

Estructura de paquetes (resumen)

- **`com.biblioteca.layered.controller`**: Controladores HTTP y puntos de entrada.
- **`com.biblioteca.layered.service`**: Servicios con la lógica de negocio.
- **`com.biblioteca.layered.repository`**: Interfaces de acceso a datos (Spring Data JPA).
- **`com.biblioteca.layered.model`**: Entidades JPA que modelan la base de datos.
- **`com.biblioteca.layered.dto`**: Clases para solicitudes y respuestas específicas.

Puntos importantes del código

- `HomeController`: Página principal (sirve `static/index.html`).
- `LibroController`, `UsuarioController`, `PrestamoController`: Exponen las operaciones CRUD / de negocio sobre libros, usuarios y préstamos.
- Servicios: Encapsulan reglas de negocio y validaciones antes de persistir o consultar datos.
- Repositorios: Extienden interfaces de Spring Data para operaciones básicas (save, find, delete).

Cómo ejecutar

- Usando el wrapper de Maven (Linux/Mac):

  ```bash
  ./mvnw spring-boot:run
  ```

- En Windows PowerShell:

  ```powershell
  .\mvnw.cmd spring-boot:run
  ```

- Al iniciar, la aplicación sirve la página estática en `src/main/resources/static/index.html` y expone los controladores REST.

Qué revisar si quieres profundizar

- Ver `src/main/java/com/biblioteca/layered/controller` para los endpoints.
- Ver `src/main/java/com/biblioteca/layered/service` para entender la lógica de negocio.
- Ver `src/main/java/com/biblioteca/layered/repository` para cómo se accede a los datos.

Contacto

- Si quieres que documente endpoints concretos o añada ejemplos de peticiones `curl`/Postman, dímelo y lo agrego.
