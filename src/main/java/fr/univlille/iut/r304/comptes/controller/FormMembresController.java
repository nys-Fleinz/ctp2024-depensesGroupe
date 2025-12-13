package fr.univlille.iut.r304.comptes.controller;

import fr.univlille.iut.r304.comptes.model.GestionComptes;
import fr.univlille.iut.r304.comptes.view.MembresView;

public class FormMembresController {
    public FormMembresController(GestionComptes model, MembresView membresView, NavigationFormMembres navigationFormMembres) {

        membresView.setActionConfirmer(e -> {
            if (model.getParticipants().size() >= 2) {
                navigationFormMembres.allerVersDepenses();
            }
        });

        membresView.setActionAjouter(e -> {
            if (model.ajouterParticipant(membresView.getNom())) {
                membresView.ajouterMembre(membresView.getNom());
            }
            membresView.clearNom();
        });
    }
}
