package service;

import entity.Livre;

import java.time.Year;
import java.util.ArrayList;
import java.util.List;

public class LivreService {

    private List<Livre> collection;
    private int prochainId;

    public LivreService() {
        this.collection = new ArrayList<>();
        this.prochainId = 1;
    }

    public String ajouterLivre(String titre, String auteur, int anneePublication, double prix) {
        int anneeActuelle = Year.now().getValue();

        if (anneePublication > anneeActuelle) {
            return "Erreur : l'annee de publication ne peut pas etre dans le futur.";
        }

        if (prix < 0) {
            return "Erreur : le prix doit etre superieur ou egal a zero.";
        }

        Livre livre = new Livre(prochainId, titre, auteur, anneePublication, prix);
        collection.add(livre);
        prochainId++;

        return "Livre ajoute avec succes (id = " + livre.getId() + ").";
    }

    public List<Livre> getTousLesLivres() {
        return collection;
    }

    public List<Livre> getLivresLesPlusAnciens() {
        List<Livre> resultat = new ArrayList<>();

        if (collection.isEmpty()) {
            return resultat;
        }

        int anneeMin = collection.get(0).getAnneePublication();
        for (Livre livre : collection) {
            if (livre.getAnneePublication() < anneeMin) {
                anneeMin = livre.getAnneePublication();
            }
        }

        for (Livre livre : collection) {
            if (livre.getAnneePublication() == anneeMin) {
                resultat.add(livre);
            }
        }

        return resultat;
    }

    public double getValeurTotale() {
        double total = 0;
        for (Livre livre : collection) {
            total += livre.getPrix();
        }
        return total;
    }
}
