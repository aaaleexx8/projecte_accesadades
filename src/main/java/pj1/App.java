package pj1;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import pj1.DAO.ClientDAO;
import pj1.DAO.ComandaDAO;
import pj1.DAO.ConsultesDAO;
import pj1.DAO.DescompteDAO;
import pj1.DAO.ProducteDAO;
import pj1.model.Client;
import pj1.model.Comanda;
import pj1.model.Descompte;
import pj1.model.LiniaComanda;
import pj1.model.Producte;

public class App {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ClientDAO clientDAO = new ClientDAO();
        ProducteDAO producteDAO = new ProducteDAO();
        DescompteDAO descompteDAO = new DescompteDAO();
        ComandaDAO comandaDAO = new ComandaDAO();
        ConsultesDAO consultesDAO = new ConsultesDAO();

        int opcio = -1;

        while (opcio != 0) {
            System.out.println("\n=== GESTIÓ DE LA BOTIGA ===");
            System.out.println("1. Llistar clients");
            System.out.println("2. Afegir nou client");
            System.out.println("3. Llistar productes");
            System.out.println("4. Afegir nou producte");
            System.out.println("5. Actualitzar preu d'un producte");
            System.out.println("6. Eliminar producte");
            System.out.println("7. Registrar nova comanda (Transacció)");
            System.out.println("8. Veure productes amb descompte (JOIN)");
            System.out.println("9. Cercar productes per sota d'un preu");
            System.out.println("10. Veure comandes d'un client");
            System.out.println("0. Sortir");
            System.out.print("Tria una opció: ");

            opcio = sc.nextInt();
            sc.nextLine();

            switch (opcio) {
                case 1:
                    for (Client c : clientDAO.listClients()) {
                        System.out.printf("#%d - %s (%s)%n", c.getId(), c.getNom(), c.getCorreu());
                    }
                    break;

                case 2:
                    System.out.print("Nom del client: ");
                    String nomClient = sc.nextLine();
                    System.out.print("Correu electrònic: ");
                    String correu = sc.nextLine();
                    if (clientDAO.insertClient(new Client(0, nomClient, correu))) {
                        System.out.println("Client inserit correctament.");
                    }
                    break;

                case 3:
                    for (Producte p : producteDAO.listProducts()) {
                        System.out.printf("#%d - %s | %.2f € | Stock: %d%n",
                                p.getId(), p.getNom(), p.getPreu(), p.getStock());
                    }
                    break;

                case 4:
                    System.out.print("Nom del producte: ");
                    String nomProd = sc.nextLine();
                    System.out.print("Preu: ");
                    double preu = sc.nextDouble();
                    System.out.print("Stock inicial: ");
                    int stock = sc.nextInt();
                    sc.nextLine();
                    if (producteDAO.insertProduct(new Producte(0, nomProd, preu, stock))) {
                        System.out.println("Producte afegit correctament.");
                    }
                    break;

                case 5:
                    System.out.print("ID del producte a modificar: ");
                    int idAct = sc.nextInt();
                    System.out.print("Nou preu: ");
                    double nouPreu = sc.nextDouble();
                    sc.nextLine();
                    if (producteDAO.updateProduct(idAct, nouPreu)) {
                        System.out.println("Preu actualitzat.");
                    } else {
                        System.out.println("No s'ha trobat el producte.");
                    }
                    break;

                case 6:
                    System.out.print("ID del producte a eliminar: ");
                    int idDel = sc.nextInt();
                    sc.nextLine();
                    if (producteDAO.deleteProduct(idDel)) {
                        System.out.println("Producte eliminat.");
                    } else {
                        System.out.println("No s'ha trobat el producte.");
                    }
                    break;

                case 7:
                    System.out.print("ID del client que compra: ");
                    int clientId = sc.nextInt();
                    System.out.print("Quants productes diferents vol comprar? ");
                    int numLinies = sc.nextInt();

                    List<LiniaComanda> linies = new ArrayList<>();
                    double total = 0.0;

                    for (int i = 0; i < numLinies; i++) {
                        System.out.print("ID del producte #" + (i + 1) + ": ");
                        int prodId = sc.nextInt();
                        System.out.print("Quantitat: ");
                        int quantitat = sc.nextInt();
                        System.out.print("Preu unitari: ");
                        double preuUnitari = sc.nextDouble();

                        // Comprovem si el producte té descompte actiu
                        Descompte desc = descompteDAO.findDiscountByProduct(prodId);
                        if (desc != null) {
                            if ("%".equals(desc.getTipus())) {
                                preuUnitari = preuUnitari * (1 - desc.getValor() / 100.0);
                            } else if ("€".equals(desc.getTipus())) {
                                preuUnitari = Math.max(0, preuUnitari - desc.getValor());
                            }
                            System.out.printf("Descompte aplicat! Preu final unitari: %.2f €%n", preuUnitari);
                        }

                        linies.add(new LiniaComanda(0, 0, prodId, quantitat, preuUnitari));
                        total += quantitat * preuUnitari;
                    }
                    sc.nextLine();

                    Comanda comanda = new Comanda(0, clientId, null, total);
                    if (comandaDAO.registerOrder(comanda, linies)) {
                        System.out.printf("Comanda confirmada (Total: %.2f €).%n", total);
                    } else {
                        System.out.println("Comanda cancel·lada (rollback). Revisa l'stock o les dades.");
                    }
                    break;

                case 8:
                    consultesDAO.showProductsWithDiscount();
                    break;

                case 9:
                    System.out.print("Preu màxim (€): ");
                    double maxPreu = sc.nextDouble();
                    sc.nextLine();
                    for (Producte p : consultesDAO.getProductsUnderPrice(maxPreu)) {
                        System.out.printf("- %s (%.2f €)%n", p.getNom(), p.getPreu());
                    }
                    break;

                case 10:
                    System.out.print("ID del client: ");
                    int idConsulta = sc.nextInt();
                    sc.nextLine();
                    consultesDAO.showClientOrders(idConsulta);
                    break;

                case 0:
                    System.out.println("Fins aviat!");
                    break;

                default:
                    System.out.println("Opció no vàlida.");
            }
        }

        sc.close();
    }
}