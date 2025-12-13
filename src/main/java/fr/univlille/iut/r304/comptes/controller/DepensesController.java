package fr.univlille.iut.r304.comptes.controller;

import fr.univlille.iut.r304.comptes.model.Categorie;
import fr.univlille.iut.r304.comptes.model.Depense;
import fr.univlille.iut.r304.comptes.model.GestionComptes;
import fr.univlille.iut.r304.comptes.model.Participant;
import fr.univlille.iut.r304.comptes.view.DepensesView;


public class DepensesController {
    private final DepensesView depensesView;
    private final GestionComptes model;

    public DepensesController(GestionComptes model, DepensesView depensesView) {
        this.depensesView = depensesView;
        this.model = model;

        depensesView.setActionAjouterDepense(e -> {
            ajouterDepense();
            updatesInterface();
        });

        depensesView.setComboboxPoste(Categorie.getCategories());

        depensesView.setComboboxParticipant(model.getNomsParticipants());
        updatesInterface();
    }

    private void ajouterDepense() {
        try {
            String nom = depensesView.getParticipant();
            double montant = depensesView.getMontantValue();
            Categorie cat = Categorie.valueOf(depensesView.getCategorie());
            Depense depense = new Depense(montant, cat);
            model.ajouterDepense(nom, depense);
            depensesView.clearPriceField();
        } catch (Exception e) {
            System.out.println("Remplissez tous les champs avec des valeurs valides.");
        }
    }

    public void updatesInterface() {
        depensesView.setTotalFrais(model.getMontantTotal());
        updateCategorieArea();

        updateParticipantsArea();
    }

    private void updateParticipantsArea() {
        StringBuilder text = new StringBuilder();
        for (Participant p : model.getParticipants()) {
            text.append(
                    "%s : %.2f€ - SOLDE: %.2f€\n".formatted(
                            p.getNom(),
                            p.getMontantTotal(),
                            model.getSolde(p))
            );
        }
        depensesView.setTextAreaPart(text.toString());
    }

    private void updateCategorieArea() {
        StringBuilder areaCat = new StringBuilder();
        for (Categorie c : Categorie.values()) {
            areaCat.append(
                    "%s : %.0f%%\n".formatted(
                            c.toString(),
                            model.getPourcentageCategorie(c)
                    ));
        }
        depensesView.setTextAreaCategorie(areaCat.toString());
    }


}
