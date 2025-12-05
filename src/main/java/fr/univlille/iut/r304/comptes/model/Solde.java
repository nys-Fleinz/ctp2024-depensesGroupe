package fr.univlille.iut.r304.comptes.model;

public class Solde {
    private double solde;

    public Solde(double solde) {
        this.solde = solde;
    }

    public double getSolde() {
        return solde;
    }

    public void setSolde(double solde) {
        this.solde = solde;
    }

    @Override
    public String toString() {
        return ""+solde;
    }
}
