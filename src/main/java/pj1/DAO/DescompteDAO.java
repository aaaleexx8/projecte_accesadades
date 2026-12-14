package pj1.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import pj1.model.Descompte;
import pj1.util.Connexio;

public class DescompteDAO {

    public boolean insertDiscount(Descompte d) {
        String sql = "INSERT INTO Descomptes (producte_id, tipus, valor) VALUES (?, ?, ?)";
        try (Connection conn = Connexio.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, d.getProducteId());
            pstmt.setString(2, d.getTipus());
            pstmt.setDouble(3, d.getValor());
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error inserting discount: " + e.getMessage());
            return false;
        }
    }

    public List<Descompte> listDiscounts() {
        List<Descompte> list = new ArrayList<>();
        String sql = "SELECT * FROM Descomptes";

        try (Connection conn = Connexio.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                list.add(new Descompte(
                    rs.getInt("id"),
                    rs.getInt("producte_id"),
                    rs.getString("tipus"),
                    rs.getDouble("valor")
                ));
            }
        } catch (SQLException e) {
            System.err.println("Error listing discounts: " + e.getMessage());
        }
        return list;
    }

    public Descompte findDiscountByProduct(int productId) {
        String sql = "SELECT * FROM Descomptes WHERE producte_id = ?";
        try (Connection conn = Connexio.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, productId);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return new Descompte(
                        rs.getInt("id"),
                        rs.getInt("producte_id"),
                        rs.getString("tipus"),
                        rs.getDouble("valor")
                    );
                }
            }
        } catch (SQLException e) {
            System.err.println("Error finding discount: " + e.getMessage());
        }
        return null;
    }

    public boolean updateDiscount(Descompte d) {
        String sql = "UPDATE Descomptes SET producte_id = ?, tipus = ?, valor = ? WHERE id = ?";
        try (Connection conn = Connexio.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, d.getProducteId());
            pstmt.setString(2, d.getTipus());
            pstmt.setDouble(3, d.getValor());
            pstmt.setInt(4, d.getId());
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error updating discount: " + e.getMessage());
            return false;
        }
    }

    public boolean deleteDiscount(int id) {
        String sql = "DELETE FROM Descomptes WHERE id = ?";
        try (Connection conn = Connexio.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error deleting discount: " + e.getMessage());
            return false;
        }
    }
}