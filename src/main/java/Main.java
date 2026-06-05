
import java.sql.*;
import java.util.Scanner;

public class Main {

    static String URL =
            "jdbc:postgresql://localhost:5432/biblioteca";

    static String USER = "postgres";

    static String PASSWORD = "caldito5555";

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n=== BIBLIOTECA ===");
            System.out.println("1. Ver libros");
            System.out.println("2. Prestar libro");
            System.out.println("3. Devolver libro");
            System.out.println("4. Ver prestamos");
            System.out.println("0. Salir");

            int op = sc.nextInt();

            try {

                Connection conn =
                        DriverManager.getConnection(
                                URL,
                                USER,
                                PASSWORD
                        );

                if (op == 1) {

                    Statement st =
                            conn.createStatement();

                    ResultSet rs =
                            st.executeQuery(
                                    "SELECT * FROM libros"
                            );

                    while (rs.next()) {

                        System.out.println(
                                rs.getInt("id")
                                + " - "
                                + rs.getString("titulo")
                                + " - "
                                + rs.getBoolean("disponible")
                        );

                    }

                }

                else if (op == 2) {

                    System.out.print(
                            "Usuario ID: "
                    );

                    int usuarioId =
                            sc.nextInt();

                    System.out.print(
                            "Libro ID: "
                    );

                    int libroId =
                            sc.nextInt();

                    PreparedStatement verificar =
                            conn.prepareStatement(
                                    """
                                    SELECT disponible
                                    FROM libros
                                    WHERE id = ?
                                    """
                            );

                    verificar.setInt(
                            1,
                            libroId
                    );

                    ResultSet rs =
                            verificar.executeQuery();

                    if (rs.next()) {

                        if (!rs.getBoolean(
                                "disponible"
                        )) {

                            System.out.println(
                                    "Libro no disponible"
                            );

                        } else {

                            PreparedStatement prestamo =
                                    conn.prepareStatement(
                                            """
                                            INSERT INTO prestamos
                                            (usuario_id,
                                             libro_id,
                                             fecha_prestamo)
                                            VALUES (?, ?, CURRENT_DATE)
                                            """
                                    );

                            prestamo.setInt(
                                    1,
                                    usuarioId
                            );

                            prestamo.setInt(
                                    2,
                                    libroId
                            );

                            prestamo.executeUpdate();

                            PreparedStatement actualizar =
                                    conn.prepareStatement(
                                            """
                                            UPDATE libros
                                            SET disponible = false
                                            WHERE id = ?
                                            """
                                    );

                            actualizar.setInt(
                                    1,
                                    libroId
                            );

                            actualizar.executeUpdate();

                            System.out.println(
                                    "Prestamo realizado"
                            );

                        }

                    }

                }

                else if (op == 3) {

                    System.out.print(
                            "Libro ID: "
                    );

                    int libroId =
                            sc.nextInt();

                    PreparedStatement devolver =
                            conn.prepareStatement(
                                    """
                                    UPDATE libros
                                    SET disponible = true
                                    WHERE id = ?
                                    """
                            );

                    devolver.setInt(
                            1,
                            libroId
                    );

                    devolver.executeUpdate();

                    System.out.println(
                            "Libro devuelto"
                    );

                }

                else if (op == 4) {

                    Statement st =
                            conn.createStatement();

                    ResultSet rs =
                            st.executeQuery(
                                    """
                                    SELECT p.id,
                                           u.nombre,
                                           l.titulo,
                                           p.fecha_prestamo
                                    FROM prestamos p
                                    JOIN usuarios u
                                    ON p.usuario_id=u.id
                                    JOIN libros l
                                    ON p.libro_id=l.id
                                    """
                            );

                    while (rs.next()) {

                        System.out.println(
                                rs.getInt("id")
                                + " | "
                                + rs.getString("nombre")
                                + " | "
                                + rs.getString("titulo")
                                + " | "
                                + rs.getDate(
                                        "fecha_prestamo"
                                )
                        );

                    }

                }

                else if (op == 0) {

                    System.exit(0);

                }

                conn.close();

            } catch (Exception e) {

                e.printStackTrace();

            }

        }

    }

}