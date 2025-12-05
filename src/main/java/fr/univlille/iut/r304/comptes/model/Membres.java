package fr.univlille.iut.r304.comptes.model;

import java.util.ArrayList;

public class Membres {
    private ArrayList<String> liste;

    public Membres(){
        liste = new ArrayList<>();
    }

    public void ajouterMembre(String nom) {
        liste.add(nom);
    }

    public ArrayList<String> getListe() {
        return liste;
    }
}
