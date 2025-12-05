package fr.univlille.iut.r304.comptes.model;

public enum Postes {
    TRANSPORT(0.0),
    LOISIRS(0.0),
    HEBERGEMENT(0.0),
    RESTAURATION(0.0),
    AUTRES(0.0);

    private Double value;

    Postes(double value) {
        this.value = value;
    }

    public void setValue(double value) {
        this.value = value;
    }

    public Double getValue() {
        return value;
    }
}
