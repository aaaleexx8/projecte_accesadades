package pj1.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import pj1.model.Client;
import pj1.util.Connexio;

public class ClientDAO {

    public boolean insertClient(Client c) {
        String sql = "INSERT INTO Clients (nom, correu) VALUES (?, ?)";
        try (Connection conn = Connexio.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, c.getNom());
            pstmt.setString(2, c.getCorreu());
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error inserting client: " + e.getMessage());
            return false;
        }
    }

    public List<Client> listClients() {
        List<Client> list = new ArrayList<>();
        String sql = "SELECT * FROM Clients";

        try (Connection conn = Connexio.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                list.add(new Client(
                    rs.getInt("id"),
                    rs.getString("nom"),
                    rs.getString("correu")
                ));
            }
        } catch (SQLException e) {
            System.err.println("Error listing clients: " + e.getMessage());
        }
        return list;
    }

    public boolean updateClient(Client c) {
        String sql = "UPDATE Clients SET nom = ?, correu = ? WHERE id = ?";
        try (Connection conn = Connexio.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, c.getNom());
            pstmt.setString(2, c.getCorreu());
            pstmt.setInt(3, c.getId());
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error updating client: " + e.getMessage());
            return false;
        }
    }

    public boolean deleteClient(int id) {
        String sql = "DELETE FROM Clients WHERE id = ?";
        try (Connection conn = Connexio.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error deleting client: " + e.getMessage());
            return false;
        }
    }
}