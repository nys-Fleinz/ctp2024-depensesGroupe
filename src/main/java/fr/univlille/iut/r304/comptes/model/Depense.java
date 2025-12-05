package fr.univlille.iut.r304.comptes.model;

public class Depense implements Depensable {
    private final double montant;
    private final Categorie categorie;

    public Depense(double montant, Categorie categorie) {
        this.montant = montant;
        this.categorie = categorie;
    }

    public Categorie getCategorie() {
        return categorie;
    }

    public double getMontant() {
        return montant;
    }
}
