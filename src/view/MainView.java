package view;

import entity.Livre;
import java.util.List;
import java.util.Scanner;
import service.LivreService;

public class MainView {

    private LivreService livreService;
    private Scanner scanner;

    public MainView() {
        this.livreService = new LivreService();
        this.scanner = new Scanner(System.in);
    }

    public void demarrer() {
        boolean continuer = true;

        while (continuer) {
            afficherMenu();
            int choix = lireEntier("Votre choix : ");

            switch (choix) {
                case 1:
                    ajouterLivre();
                    break;
                case 2:
                    afficherTousLesLivres();
                    break;
                case 3:
                    afficherLivresLesPlusAnciens();
                    break;
                case 4:
                    afficherValeurTotale();
                    break;
                case 5:
                    continuer = false;
                    System.out.println("Au revoir !");
                    break;
                default:
                    System.out.println("Choix invalide, veuillez reessayer.");
            }

            System.out.println();
        }

        scanner.close();
    }

    private void afficherMenu() {
        System.out.println("Que souhaitez-vous faire ?");
        System.out.println("1. Ajouter un livre");
        System.out.println("2. Afficher tous les livres");
        System.out.println("3. Afficher le(s) livre(s) le(s) plus ancien(s)");
        System.out.println("4. Afficher la valeur totale de la collection");
        System.out.println("5. Quitter");
    }

    private void ajouterLivre() {
        System.out.print("Titre : ");
        String titre = scanner.nextLine();

        System.out.print("Auteur : ");
        String auteur = scanner.nextLine();

        int annee = lireEntier("Annee de publication : ");
        double prix = lireDouble("Prix : ");

        String message = livreService.ajouterLivre(titre, auteur, annee, prix);
        System.out.println(message);
    }

    private void afficherTousLesLivres() {
        List<Livre> livres = livreService.getTousLesLivres();

        if (livres.isEmpty()) {
            System.out.println("La bibliotheque est actuellement vide");
            return;
        }

        for (Livre livre : livres) {
            System.out.println(livre);
        }
    }

    private void afficherLivresLesPlusAnciens() {
        List<Livre> livres = livreService.getLivresLesPlusAnciens();

        if (livres.isEmpty()) {
            System.out.println("La bibliotheque est actuellement vide");
            return;
        }

        System.out.println("Livre(s) le(s) plus ancien(s) :");
        for (Livre livre : livres) {
            System.out.println(livre);
        }
    }

    private void afficherValeurTotale() {
        double total = livreService.getValeurTotale();
        System.out.println("Valeur totale : " + total + " EUR");
    }

    private int lireEntier(String message) {
        System.out.print(message);
        while (!scanner.hasNextInt()) {
            System.out.print("Veuillez saisir un nombre entier valide : ");
            scanner.next();
        }
        int valeur = scanner.nextInt();
        scanner.nextLine();
        return valeur;
    }

    private double lireDouble(String message) {
        System.out.print(message);
        while (!scanner.hasNextDouble()) {
            System.out.print("Veuillez saisir un nombre valide : ");
            scanner.next();
        }
        double valeur = scanner.nextDouble();
        scanner.nextLine();
        return valeur;
    }
}
