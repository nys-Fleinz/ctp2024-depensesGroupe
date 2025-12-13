package fr.univlille.iut.r304.comptes.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class GestionComptes {
    private final List<Participant> participants;

    public GestionComptes() {
        this.participants = new ArrayList<>();
    }

    public boolean ajouterParticipant(String nom) {
        if (nom == null || nom.trim().isEmpty()) return false;
        for(Participant p: participants) {
            if (p.getNom().equals(nom)) return false;
        }
        participants.add(new Participant(nom));
        return true;
    }

    public List<Participant> getParticipants() {
        return Collections.unmodifiableList(participants);
    }

    public String[] getNomsParticipants() {
        String[] noms = new String[participants.size()];
        for(int i = 0; i < participants.size(); i++) {
            noms[i] = participants.get(i).getNom();
        }
        return noms;
    }

    public void enleverMembre(String nom) {
        participants.removeIf(p -> p.getNom().equals(nom));
    }

    public void ajouterDepense(String nom, Depense depense) {
        for(Participant p: participants) {
            if (p.getNom().equals(nom)) {
                p.ajouterDepense(depense);
                break;
            }
        }
    }

    public double getPourcentageCategorie(Categorie categorie) {
        if(getMontantTotal() == 0) return 0;

        double sum = 0.0;
        for(Participant p: participants) {
            for(Depense d: p.getDepensesTotales()) {
                if (d.getCategorie().equals(categorie)) sum += d.getMontant();
            }
        }
        return sum / getMontantTotal() * 100;
    }

    public double getMontantTotal() {
        double total = 0;
        for(Participant p: participants) {
            total += p.getMontantTotal();
        }
        return total;
    }

    public double getSolde(Participant p) {
        return p.getMontantTotal() - (getMontantTotal()/getParticipants().size());
    }
}