package pj1.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import pj1.model.Producte;
import pj1.util.Connexio;

public class ConsultesDAO {

    public List<Producte> getProductsUnderPrice(double maxPrice) {
        List<Producte> list = new ArrayList<>();
        String sql = "SELECT * FROM Productes WHERE preu < ?";

        try (Connection conn = Connexio.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setDouble(1, maxPrice);

            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    Producte p = new Producte(
                        rs.getInt("id"),
                        rs.getString("nom"),
                        rs.getDouble("preu"),
                        rs.getInt("stock")
                    );
                    list.add(p);
                }
            }
        } catch (SQLException e) {
            System.err.println("Error filtering products by price: " + e.getMessage());
        }
        return list;
    }

    public void showProductsWithDiscount() {
        String sql = "SELECT p.nom, p.preu, d.tipus, d.valor " +
                     "FROM Productes p " +
                     "INNER JOIN Descomptes d ON p.id = d.producte_id";

        try (Connection conn = Connexio.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                String nom = rs.getString("nom");
                double preu = rs.getDouble("preu");
                String tipus = rs.getString("tipus");
                double valor = rs.getDouble("valor");

                System.out.printf("- %s (Base price: %.2f €) -> Discount: %.2f %s%n",
                        nom, preu, valor, tipus);
            }
        } catch (SQLException e) {
            System.err.println("Error querying products with discount: " + e.getMessage());
        }
    }

    public void showClientOrders(int clientId) {
        String sql = "SELECT c.id AS comanda_id, cl.nom AS client_nom, c.data, c.total " +
                     "FROM Comandes c " +
                     "INNER JOIN Clients cl ON c.client_id = cl.id " +
                     "WHERE cl.id = ?";

        try (Connection conn = Connexio.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, clientId);

            try (ResultSet rs = pstmt.executeQuery()) {
                boolean hasOrders = false;

                while (rs.next()) {
                    hasOrders = true;
                    int orderId = rs.getInt("comanda_id");
                    String clientName = rs.getString("client_nom");
                    Timestamp date = rs.getTimestamp("data");
                    double total = rs.getDouble("total");

                    System.out.printf("Order #%d | Client: %s | Date: %s | Total: %.2f €%n",
                            orderId, clientName, date, total);
                }

                if (!hasOrders) {
                    System.out.println("This client has no registered orders yet.");
                }
            }
        } catch (SQLException e) {
            System.err.println("Error querying client orders: " + e.getMessage());
        }
    }

    public double getTotalSpentByClient(int clientId) {
        String sql = "SELECT SUM(total) AS total_spent FROM Comandes WHERE client_id = ?";

        try (Connection conn = Connexio.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, clientId);

            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getDouble("total_spent");
                }
            }
        } catch (SQLException e) {
            System.err.println("Error calculating total spent: " + e.getMessage());
        }
        return 0.0;
    }
}