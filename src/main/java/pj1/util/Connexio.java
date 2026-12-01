package pj1.util;

import java.sql.Connection;
import java.sql.DriverManager;

public class Connexio {
public static void main (String[] args) {
    String url = "jdbc:mysql://localhost:3306/pj1";
    String user = "root";
    String password = "";

    try (Connection conn = DriverManager.getConnection(url, user, password)) {
        System.out.println("Conexió establerta correctament.");
    } catch (Exception e) {
        System.out.println("Error en establir la connexió: " + e.getMessage());
    }
}    
}
