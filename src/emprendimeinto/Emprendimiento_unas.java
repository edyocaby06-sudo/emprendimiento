package emprendimeinto;

import java.sql.*;
import java.util.Scanner;

public class Emprendimiento_unas {

    // Aquí guardo mis datos de conexión a la base de datos
    static String usuario = "root";
    static String contrasena = "";
    static String url = "jdbc:mysql://localhost:3306/emprendimiento_unas";

    public static void main(String[] args) {

        // Creo el Scanner para ingresar datos por la terminal
        Scanner sc = new Scanner(System.in);

        try {
            // Cargo el driver JDBC de MySQL
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Me conecto a la base de datos
            Connection conexion = DriverManager.getConnection(url, usuario, contrasena);

            int opcion;

            // Creo el menú CRUD para gestionar las citas
            do {
                System.out.println("\n=== EMPRENDIMIENTO DE UÑAS - GESTION DE CITAS ===");
                System.out.println("1. Crear cita");
                System.out.println("2. Listar citas");
                System.out.println("3. Actualizar cita");
                System.out.println("4. Eliminar cita");
                System.out.println("5. Salir");
                System.out.print("Seleccione una opcion: ");
                opcion = sc.nextInt();
                sc.nextLine(); // limpio buffer

                Statement sentencia = conexion.createStatement();

                switch (opcion) {

                    case 1:
                        // Aquí ingreso los datos de la nueva cita
                        System.out.print("Nombre de la cliente: ");
                        String nombre = sc.nextLine();

                        System.out.print("Telefono: ");
                        String telefono = sc.nextLine();

                        System.out.print("Fecha (YYYY-MM-DD): ");
                        String fecha = sc.nextLine();

                        System.out.print("Hora (HH:MM:SS): ");
                        String hora = sc.nextLine();

                        // Construyo la consulta SQL usando concatenación
                        String insert = "INSERT INTO citas(nombre, telefono, fecha, hora) VALUES ('"
                                + nombre + "','" + telefono + "','" + fecha + "','" + hora + "')";

                        // Ejecuto la inserción
                        sentencia.executeUpdate(insert);

                        System.out.println("He creado la cita correctamente");
                        break;

                    case 2:
                        // Consulto todas las citas registradas
                        ResultSet rs = sentencia.executeQuery("SELECT * FROM citas");

                        System.out.println("\n--- LISTA DE CITAS ---");

                        // Recorro cada registro encontrado
                        while (rs.next()) {
                            System.out.println("ID: " + rs.getInt("id") +
                                    " | Nombre: " + rs.getString("nombre") +
                                    " | Telefono: " + rs.getString("telefono") +
                                    " | Fecha: " + rs.getDate("fecha") +
                                    " | Hora: " + rs.getTime("hora"));
                        }
                        break;

                    case 3:
                        // Pido el ID de la cita que deseo actualizar
                        System.out.print("ID de la cita a actualizar: ");
                        int idActualizar = sc.nextInt();
                        sc.nextLine();

                        // Solicito los nuevos datos
                        System.out.print("Nuevo nombre: ");
                        String nuevoNombre = sc.nextLine();

                        System.out.print("Nuevo telefono: ");
                        String nuevoTelefono = sc.nextLine();

                        // Creo la consulta UPDATE con concatenación
                        String update = "UPDATE citas SET nombre='"
                                + nuevoNombre + "', telefono='" + nuevoTelefono
                                + "' WHERE id=" + idActualizar;

                        // Ejecuto la actualización
                        sentencia.executeUpdate(update);

                        System.out.println("He actualizado la cita correctamente");
                        break;

                    case 4:
                        // Solicito el ID de la cita que deseo eliminar
                        System.out.print("ID de la cita a eliminar: ");
                        int idEliminar = sc.nextInt();

                        // Construyo la consulta DELETE
                        String delete = "DELETE FROM citas WHERE id=" + idEliminar;

                        // Ejecuto la eliminación
                        sentencia.executeUpdate(delete);

                        System.out.println("He eliminado la cita correctamente");
                        break;

                    case 5:
                        // Finalizo el programa
                        System.out.println("Estoy saliendo del sistema de citas...");
                        break;

                    default:
                        // Mensaje si elijo una opción incorrecta
                        System.out.println("He seleccionado una opcion no valida");
                }

            } while (opcion != 5);

        } catch (Exception e) {
            // Si ocurre un error lo muestro en consola
            e.printStackTrace();
        }
    }
}