# Exam-1-Emi-Arqu

Proyecto de examen — Arquitectura de Software (7° semestre)

Descripción

- Aplicación de consola en Java que gestiona una pequeña "biblioteca" usando PostgreSQL.
- Implementa un menú para ver libros, prestar, devolver y listar préstamos.

Estructura principal

- `src/main/java/Main.java`: punto de entrada. Conecta a la base de datos y contiene toda la lógica.
- `pom.xml`: archivo de Maven para compilar el proyecto.

Qué hace el código (`Main.java`)

- Abre un loop de consola mostrando un menú con opciones: ver libros, prestar, devolver, ver préstamos y salir.
- Para cada acción establece una conexión JDBC a la base de datos PostgreSQL y ejecuta sentencias SQL.
- Usa `Statement` y `PreparedStatement` para consultar/actualizar las tablas `libros`, `usuarios` y `prestamos`.

Notas importantes y hallazgos (revisión rápida)

- El código sigue un enfoque de "código espagueti": prácticamente toda la lógica está dentro de `main()`.
- Credenciales de la base de datos están codificadas en el código fuente (no seguro).
- No hay separación de responsabilidades (sin capas, sin métodos reutilizables, sin clases de acceso a datos).
- Recursos JDBC no siempre se manejan con `try-with-resources` (posible fuga de recursos si ocurre excepción antes del `conn.close()`).
- Falta validación de entrada del usuario (por ejemplo, leer `nextInt()` sin manejar entradas inválidas).

Riesgos y recomendaciones (prioritarias)

- Mover las credenciales fuera del código hacia variables de entorno o un fichero de configuración.
- Separar responsabilidades: crear clases / métodos para la conexión, operaciones sobre `libros` y `prestamos`, y la interacción por consola.
- Usar `try-with-resources` para `Connection`, `Statement` y `ResultSet` para asegurar el cierre correcto.
- Validar entradas del usuario y tratar excepciones específicas en lugar de imprimir stacktrace genérico.
- Añadir tests unitarios y/o de integración; parametrizar la URL de la BD para entornos de desarrollo/pruebas.

Esquema mínimo de la base de datos (ejemplo)
-- tabla `libros`
CREATE TABLE libros (
id SERIAL PRIMARY KEY,
titulo TEXT NOT NULL,
disponible BOOLEAN DEFAULT true
);

-- tabla `usuarios`
CREATE TABLE usuarios (
id SERIAL PRIMARY KEY,
nombre TEXT NOT NULL
);

-- tabla `prestamos`
CREATE TABLE prestamos (
id SERIAL PRIMARY KEY,
usuario_id INTEGER REFERENCES usuarios(id),
libro_id INTEGER REFERENCES libros(id),
fecha_prestamo DATE
);

Cómo compilar y ejecutar

- Compilar con Maven:

```
mvn compile
```

- Ejecutar la clase `Main` (si `Main` está en paquete por defecto):

```
java -cp target/classes Main
```

Si quieres, puedo:

- extraer la lógica de `Main` a clases separadas y crear un ejemplo de configuración segura (variables de entorno),
- o implementar las mejoras prioritarias listadas arriba.
