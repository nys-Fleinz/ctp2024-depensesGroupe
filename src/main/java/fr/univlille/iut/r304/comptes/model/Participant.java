package fr.univlille.iut.r304.comptes.model;

import java.util.List;

public class Participant {
    private final String nom;
    private final List<Depense> depensesTotales;

    public Participant(String nom) {
        this.nom = nom;
        this.depensesTotales = new java.util.ArrayList<>();
    }

    public void ajouterDepense(Depense depense) {
        this.depensesTotales.add(depense);
    }

    public String getNom() { return nom; }

    public double getMontantTotal() {
        double total = 0;
        for(Depense depense : depensesTotales) {
            total = total + depense.getMontant();
        }
        return total;
    }

    public List<Depense> getDepensesTotales() {
        return depensesTotales;
    }
}