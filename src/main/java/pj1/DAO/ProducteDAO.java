package pj1.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import pj1.model.Producte;
import pj1.util.Connexio;

public class ProducteDAO {

    public List<Producte> listProducts() {
        List<Producte> list = new ArrayList<>();
        String sql = "SELECT * FROM Productes";

        try (Connection conn = Connexio.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Producte product = new Producte(
                    rs.getInt("id"),
                    rs.getString("nom"),
                    rs.getDouble("preu"),
                    rs.getInt("stock")
                );
                list.add(product);
            }
        } catch (SQLException e) {
            System.err.println("Error listing products: " + e.getMessage());
        }
        return list;
    }

    public boolean insertProduct(Producte p) {
        String sql = "INSERT INTO Productes (nom, preu, stock) VALUES (?, ?, ?)";
        try (Connection conn = Connexio.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, p.getNom());
            pstmt.setDouble(2, p.getPreu());
            pstmt.setInt(3, p.getStock());

            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error inserting product: " + e.getMessage());
            return false;
        }
    }

    public boolean updateProduct(int id, double newPrice) {
        String sql = "UPDATE Productes SET preu = ? WHERE id = ?";
        try (Connection conn = Connexio.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setDouble(1, newPrice);
            pstmt.setInt(2, id);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error updating product: " + e.getMessage());
            return false;
        }
    }

    public boolean deleteProduct(int id) {
        String sql = "DELETE FROM Productes WHERE id = ?";
        try (Connection conn = Connexio.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error deleting product: " + e.getMessage());
            return false;
        }
    }
}