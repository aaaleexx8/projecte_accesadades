package pj1.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import pj1.model.Producte;
import pj1.util.Connexio;

public class ProducteDAO {

private static final String URL = "jdbc:mysql://localhost:3306/pj1";
    private static final String USER = "root";
    private static final String PASSWORD = "";

    public boolean inserir (Producte p) {
        
        String sqlInsert = "INSERT INTO productes (String nom, double preu, int stock) VALUES (?, ?, ?)";
        try (
            Connection conn = Connexio.getConnection();
            PreparedStatement pstmt = conn.prepareStatement(sqlInsert)
            ) {
                pstmt.setString(1, p.getNom());
                pstmt.setDouble(2, p.getPreu());
                pstmt.setInt(3, p.getStock());

                int filesAfectades = pstmt.executeUpdate();
                return filesAfectades > 0;
                
            } catch (SQLException e) {
                System.err.println("Error al inserir el producte " + e.getMessage());
                return false;
            }
    }

}