package pj1.DAO;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import pj1.model.Producte;
import pj1.util.Connexio;

public class ConsultesDAO {
    
    public List<Producte> llistarTots() {
        List<Producte> llista = new ArrayList<>();
        String sql = "SELECT * FROM productes";

        try(
            Connection conn = Connexio.getConnection();
            Statement stmnt = conn.createStatement();
            ResultSet rs = stmnt.executeQuery(sql)
            ) {
                while (rs.next()) {
                    int id = rs.getInt("id");
                    String nom = rs.getString("nom");
                    double preu = rs.getDouble("preu");
                    int stock = rs.getInt("stock");
                
                Producte product = new Producte(id, nom, preu, stock);
                llista.add(product);
            }
            } catch (SQLException e) {
                e.printStackTrace();
            }
            return llista;
    }
}

