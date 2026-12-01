package pj1.model;

public class LiniaComanda{
private int id;
private String nom;
private double preu;
private int stock;

public LiniaComanda(int id, String nom, double preu, int stock) {
    this.id = id;
    this.nom = nom;
    this.preu = preu;
    this.stock = stock;
}

public int getId() {
    return id;
}

public String getNom() {
    return nom;
}

public double getPreu() {
    return preu;
}

public int getStock() {
    return stock;
}

public void setId(int id) {
    this.id = id;
}

public void setNom(String nom) {
    this.nom = nom;
}

public void setPreu(double preu) {
    this.preu = preu;
}

public void setStock(int stock) {
    this.stock = stock;
}

}