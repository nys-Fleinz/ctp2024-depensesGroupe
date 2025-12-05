package fr.univlille.iut.r304.comptes.model;

import java.util.ArrayList;
import java.util.List;

public class Membres {
    private final List<String> liste;

    public Membres(){
        liste = new ArrayList<>();
    }

    public void ajouterMembre(String nom) {
        liste.add(nom);
    }

    public void enleverMembre(String nom) {
        liste.remove(nom);
    }

    public List<String> getListe() {
        return new ArrayList<>(liste);
    }
}
