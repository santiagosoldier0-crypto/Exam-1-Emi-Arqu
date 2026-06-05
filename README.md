# Biblioteca (Exam-1-Emi)

Proyecto de ejemplo para la materia Arquitectura de Software (UCE) — examen 1.
Implementa una pequeña aplicación de gestión de biblioteca enfocada en Domain-Driven Design (DDD)
y arquitectura hexagonal (puertos/adaptadores). El objetivo es mostrar una separación
clara entre dominio, casos de uso y adaptadores de infraestructura, y proporcionar
una UI mínima para probar los flujos de préstamos.

**Contenido y propósito**

- **Dominio (core)**: contiene las entidades y lógica de negocio (reglas de préstamo, estado).
- **Aplicación (use-cases)**: servicios que implementan casos de uso (registrar, prestar, devolver).
- **Adaptadores / Infraestructura**: persistencia JPA, controladores REST, mapeadores DTO.
- **UI estática**: `src/main/resources/static/index.html` con botones para crear usuarios/libros y gestionar préstamos.

**Estructura del proyecto (resumen)**

- `src/main/java/com/biblioteca` — paquetes organizados según la arquitectura hexagonal:
  - `domain` — entidades y lógica de negocio.
  - `application` — comandos, DTOs, mappers, y servicios de caso de uso (use-cases).
  - `adapter.in.rest` — controladores REST que exponen los casos de uso.
  - `adapter.out.persistence` — adaptadores JPA, entidades JPA y repositorios.
  - `infrastructure.config` — configuración y wiring de beans.

Decisiones de diseño

- Enfoque DDD: el modelo y las invariantes principales (por ejemplo, cambio de estado al prestar/devolver)
  residen en el paquete de dominio. Las operaciones del sistema se expresan como casos de uso
  (servicios de aplicación) que orquestan validaciones y llamadas a adaptadores.
- Arquitectura hexagonal: los controladores y la persistencia son adaptadores que llaman a puertos
  (interfaces de caso de uso o adaptadores de salida). Esto permite reemplazar infraestructuras
  (p. ej. H2 → Postgres) sin tocar el dominio ni los use-cases.

Cómo correr la aplicación (desarrollo)

1. Construir:

   mvn -DskipTests package

2. Ejecutar en modo desarrollo (Spring Boot):

   mvn spring-boot:run

3. La aplicación levanta un servidor embebido Tomcat en el puerto `8081` por defecto.
   - Página principal (UI): http://localhost:8081/
   - Consola H2: http://localhost:8081/h2-console (JDBC URL: `jdbc:h2:mem:biblioteca`, user `SA`)

Configuración relevante

- `src/main/resources/application.properties` contiene la configuración de desarrollo:
  - `spring.datasource` apuntando a H2 en memoria
  - `spring.jpa.hibernate.ddl-auto=create-drop` (para desarrollo y pruebas rápidas)
  - `server.port=8081`

Endpoints principales (resumen)

- `POST /usuarios` — crear usuario. Body JSON: `{ "nombre": "Juan" }` → devuelve `UsuarioResponse` con `id`.
- `POST /libros` — crear libro. Body JSON: `{ "titulo": "X", "isbn": "..." }` → devuelve `LibroResponse` con `id`.
- `POST /prestamos` — prestar libro. Body JSON: `{ "libroId": "<uuid>", "usuarioId": "<uuid>" }` → crea `Prestamo` y marca libro como no disponible.
- `PUT /prestamos/devolver` — devolver préstamo. Body JSON: `{ "prestamoId": "<uuid>" }` → actualiza estado y libro.
- `GET /prestamos/activos` — listar préstamos activos.

Ejemplos con curl

- Crear usuario:

  curl -s -X POST http://localhost:8081/usuarios -H "Content-Type: application/json" -d '{"nombre":"Juan Perez"}'

- Crear libro:

  curl -s -X POST http://localhost:8081/libros -H "Content-Type: application/json" -d '{"titulo":"Programación Java","isbn":"978-1"}'

- Prestar / Devolver (usar los UUID devueltos por las llamadas anteriores):

  curl -s -X POST http://localhost:8081/prestamos -H "Content-Type: application/json" -d '{"libroId":"<LIBRO_UUID>","usuarioId":"<USUARIO_UUID>"}'
  curl -s -X PUT http://localhost:8081/prestamos/devolver -H "Content-Type: application/json" -d '{"prestamoId":"<PRESTAMO_UUID>"}'

Notas operativas y recomendaciones

- H2 se usa solo para desarrollo y demostración: en producción reemplace con Postgres u otra base y use
  migraciones controladas (Flyway/Liquibase) en vez de `hibernate.ddl-auto=update`.
- La capa de dominio mantiene invariantes; al adaptar o migrar la persistencia, pruebe los casos de uso
  para validar que las reglas de negocio siguen siendo respetadas.
- Para pruebas automáticas, recomendamos añadir tests de integración que arranquen Spring Boot
  con H2 y verifiquen los flujos registrar → prestar → devolver.

Dónde mirar en el código

- Punto de arranque: `src/main/java/com/biblioteca/BibliotecaApplication.java`.
- Controladores REST (puerto de entrada): `src/main/java/com/biblioteca/adapter/in/rest`.
- Casos de uso / servicios de aplicación: `src/main/java/com/biblioteca/application/service` (o paquete similar `application`).
- Entidades JPA y adaptadores de persistencia: `src/main/java/com/biblioteca/adapter/out/persistence`.
- UI estática: `src/main/resources/static/index.html` — interfaz simple con botones para probar flujos.

Si quieres, puedo:

- añadir ejemplos de integración (tests) que verifiquen los flujos principales;
- documentar con más detalle cada clase y archivo (README por archivo con enlaces).

---

Feito con atención a DDD y arquitectura hexagonal para facilitar entendimiento y evolución.
