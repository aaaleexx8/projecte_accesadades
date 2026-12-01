package pj1.DAO;

import java.sql.*;
import pj1.util.Connexio;
import pj1.model.Producte;
import java.util.ArrayList;
import java.util.List;

public class ProducteDAO {
    public void inserir(Producte p) throws SQLException { 
    
try (Connection conn = Connexio.getConnection()) {
    
}
    }
    
public List<Producte> llistar() throws SQLException { //
//TODO: SELECT * FROM productes
return new ArrayList<>();
}


public void actualitzar(Producte p) throws SQLException { //
// TODO: UPDATE productes SET ...
}
public void eliminar(int id) throws SQLException { //

// TODO: DELETE FROM productes WHERE id=?

}

}