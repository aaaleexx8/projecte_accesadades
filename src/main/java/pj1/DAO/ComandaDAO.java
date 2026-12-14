package pj1.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.List;

import pj1.model.Comanda;
import pj1.model.LiniaComanda;
import pj1.util.Connexio;

public class ComandaDAO {

    public boolean registerOrder(Comanda comanda, List<LiniaComanda> linies) {
        String sqlOrder = "INSERT INTO Comandes (client_id, total) VALUES (?, ?)";
        String sqlLine  = "INSERT INTO LiniesComanda (comanda_id, producte_id, quantitat, preuUnitari) VALUES (?, ?, ?, ?)";
        String sqlStock = "UPDATE Productes SET stock = stock - ? WHERE id = ? AND stock >= ?";

        Connection conn = null;
        try {
            conn = Connexio.getConnection();
            conn.setAutoCommit(false);

            int orderId = 0;
            try (PreparedStatement pstmtOrder = conn.prepareStatement(sqlOrder, Statement.RETURN_GENERATED_KEYS)) {
                pstmtOrder.setInt(1, comanda.getClientId());
                pstmtOrder.setDouble(2, comanda.getTotal());
                pstmtOrder.executeUpdate();

                try (ResultSet rsKeys = pstmtOrder.getGeneratedKeys()) {
                    if (rsKeys.next()) {
                        orderId = rsKeys.getInt(1);
                    } else {
                        throw new SQLException("Could not retrieve generated order ID.");
                    }
                }
            }

            try (PreparedStatement pstmtLine = conn.prepareStatement(sqlLine);
                 PreparedStatement pstmtStock = conn.prepareStatement(sqlStock)) {

                for (LiniaComanda linia : linies) {
                    pstmtStock.setInt(1, linia.getQuantitat());
                    pstmtStock.setInt(2, linia.getProducteId());
                    pstmtStock.setInt(3, linia.getQuantitat());

                    int affectedRows = pstmtStock.executeUpdate();
                    if (affectedRows == 0) {
                        throw new SQLException("Insufficient stock for product ID: " + linia.getProducteId());
                    }

                    pstmtLine.setInt(1, orderId);
                    pstmtLine.setInt(2, linia.getProducteId());
                    pstmtLine.setInt(3, linia.getQuantitat());
                    pstmtLine.setDouble(4, linia.getPreuUnitari());
                    pstmtLine.executeUpdate();
                }
            }

            conn.commit();
            return true;

        } catch (SQLException e) {
            System.err.println("Transaction error. Performing rollback: " + e.getMessage());
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            }
            return false;

        } finally {
            if (conn != null) {
                try {
                    conn.setAutoCommit(true);
                    conn.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }
}