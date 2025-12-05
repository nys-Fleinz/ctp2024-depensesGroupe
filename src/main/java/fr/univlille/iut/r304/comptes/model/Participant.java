package fr.univlille.iut.r304.comptes.model;

import java.util.List;

public class Participant<E extends Depensable> {
    private final String nom;
    private final List<E> depensesTotales;

    public Participant(String nom) {
        this.nom = nom;
        this.depensesTotales = new java.util.ArrayList<>();
    }

    public void ajouterDepense(E depense) {
        this.depensesTotales.add(depense);
    }

    public String getNom() { return nom; }

    public double getMontantTotal() {
        double total = 0;
        for(E depense : depensesTotales) {
            total += depense.getMontant();
        }
        return total;
    }

    public List<E> getDepensesTotales() {
        return depensesTotales;
    }
}