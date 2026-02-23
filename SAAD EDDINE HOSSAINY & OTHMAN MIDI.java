import java.io.*;
import java.util.*;

public class GestionMagasin {

    String[] noms = new String[20];
    double[] prix = new double[20];
    int[] quantites = new int[20];
    int nbProduits = 0;

    Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        new GestionMagasin().start();
    }

    public void start() {
        chargerStock();

        int choix;
        do {
            afficherMenu();
            choix = saisirEntier("Your choice: ");

            switch (choix) {
                case 1:
                    ajouterProduit();
                    break;
                case 2:
                    afficherStock();
                    break;
                case 3:
                    rechercherProduitInterface();
                    break;
                case 4:
                    effectuerVente();
                    break;
                case 5:
                    etatAlerte();
                    break;
                case 6:
                    sauvegarderStock();
                    break;
                case 7:
                    sauvegarderStock();
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        } while (choix != 7);
    }

    public void afficherMenu() {
        System.out.println("Ajouter");
        System.out.println("Afficher");
        System.out.println("Rechercher");
        System.out.println("Réaliser une vente");
        System.out.println("Afficher les alertes");
        System.out.println("Sauvegarder");
        System.out.println("Quitter");
    }

    public int saisirEntier(String message) {
        System.out.print(message);
        while (!sc.hasNextInt()) {
            System.out.println("Error!");
            sc.next();
        }
        return sc.nextInt();
    }

    public void ajouterProduit() {
        if (nbProduits >= 20) {
            System.out.println("Il est plein");
        } else {
            sc.nextLine();
            System.out.print("Nom: ");
            noms[nbProduits] = sc.nextLine();

            System.out.print("Prix: ");
            prix[nbProduits] = sc.nextDouble();

            System.out.print("Quantité : ");
            quantites[nbProduits] = sc.nextInt();

            nbProduits++;
        }
    }

    public int rechercherProduit(String nom) {
        for (int i = 0; i < nbProduits; i++) {
            if (noms[i] == nom) {
                return i;
            }
        }
        return -1;
    }

    public void rechercherProduitInterface() {
        sc.nextLine();
        System.out.print("Product name: ");
        String nom = sc.nextLine();

        int index = rechercherProduit(nom);

        if (index != -1) {
            System.out.println("Prix: " + prix[index]);
            System.out.println("quantite: " + quantites[index]);
        } else {
            System.out.println("Product not found.");
        }
    }

    public void effectuerVente() {
        sc.nextLine();
        System.out.print("Product name: ");
        String nom = sc.nextLine();

        int index = rechercherProduit(nom);

        if (index == -1) {
            System.out.println("Product not found!");
            return;
        }

        System.out.print("Quantity: ");
        int qte = sc.nextInt();

        if (quantites[index] < qte) {
            System.out.println("Insufficient stock!");
            return;
        }

        double total = prix[index] * qte;

        if (total > 1000) {
            total *= 0.9;
            System.out.println("10% discount applied!");
        }

        quantites[index] -= qte;

        System.out.println("Total: " + total + " DH");
    }

    public void afficherStock() {
        System.out.println("\nNAME | PRICE | QTY | TOTAL VALUE");
        for (int i = 0; i < nbProduits; i++) {
            System.out.println(
                    noms[i] + " | " +
                            prix[i] + " | " +
                            quantites[i] + " | " +
                            (prix[i] * quantites[i]));
        }
    }

    public void etatAlerte() {
        for (int i = 0; i < nbProduits; i++) {
            if (quantites[i] < 5) {
                System.out.println(noms[i]);
            }
        }
    }

    public void sauvegarderStock() {
        try (PrintWriter pw = new PrintWriter(new FileWriter("stock.txt"))) {
            for (int i = 0; i < nbProduits; i++) {
                pw.println(noms[i] + ";" + prix[i] + ";" + quantites[i]);
            }
        } catch (IOException e) {
            System.out.println("Save error!");
        }
    }

    public void chargerStock() throws IOException {
        BufferedReader br = new BufferedReader(new FileReader("stock.txt"));
        String line;
        while ((line = br.readLine()) != null) {
            String[] parts = line.split(";");
            noms[nbProduits] = parts[0];
            prix[nbProduits] = Double.parseDouble(parts[1]);
            quantites[nbProduits] = Integer.parseInt(parts[2]);
            nbProduits++;
        }
        br.close();
    }
}
