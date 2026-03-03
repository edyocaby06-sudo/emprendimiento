
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package emprendimeinto;

import java.sql.*;

/**
 *
 * @author jhorm
 */
public class EjemploDeConexion {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // Tipo(String o Integer,etc) el nombre de la variable
        String usuario = "root";
        String contrasena = "";
        String url = "jdbc:mysql://localhost:3306/adsi_unas";
        Connection conexion;
        Statement sentencia;
        ResultSet res;

        try {
            // TODO code application logic here
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException ex) {
            System.getLogger(EjemploDeConexion.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }

        try {
            conexion = DriverManager.getConnection(url, usuario, contrasena);
            sentencia = conexion.createStatement();
            sentencia.executeUpdate("INSERT INTO `usuario`(`nombre`, `edad`) VALUES ('Kreisler','25')");
            sentencia.executeUpdate("INSERT INTO `usuario`(`nombre`, `edad`) VALUES ('Edith','40')");
            res = sentencia.executeQuery("SELECT * FROM `usuario`");
            res.next();

            do {
                String nombre = res.getString("nombre");
                Integer edad = res.getInt("edad");
                System.out.println("me llamo " + nombre + " y tengo " + edad);
                
            } while (res.next());

        } catch (SQLException ex) {
            System.getLogger(EjemploDeConexion.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }

}
