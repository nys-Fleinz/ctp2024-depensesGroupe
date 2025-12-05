package fr.univlille.iut.r304.comptes.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class GestionComptes<E extends Depensable> {
    private List<Participant<E>> participants;

    public GestionComptes() {
        this.participants = new ArrayList<>();
    }

    public boolean ajouterParticipant(String nom) {
        if (nom == null || nom.trim().isEmpty()) return false;
        
        participants.add(new Participant<E>(nom));
        return true;
    }

    public List<Participant<E>> getParticipants() {
        return Collections.unmodifiableList(participants);
    }

    public void ajouterMembre(String nom) {
        participants.add(new Participant<E>(nom));
    }

    public void ajouterMembre(ArrayList<String> liste) {
        for(String s: liste) {
            participants.add(new Participant<E>(s));
        }
    }

    public void enleverMembre(String nom) {
        participants.removeIf(p -> p.getNom().equals(nom));
    }
}