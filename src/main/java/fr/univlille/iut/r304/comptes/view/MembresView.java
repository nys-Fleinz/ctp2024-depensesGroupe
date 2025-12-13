package fr.univlille.iut.r304.comptes.view;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;

public class MembresView extends VBox {
    final Button ajoutMembre;
    final Button confirmer;
    final TextField nom;
    final TextArea membres;

    public MembresView() {
        Label label = new Label("Membres");
        nom = new TextField("");
        ajoutMembre = new Button("Ajouter un membre");
        confirmer = new Button("Confirmer");
        membres = new TextArea();
        membres.setEditable(false);

        this.getChildren().addAll(label, nom, ajoutMembre, confirmer, membres);
    }


    public void ajouterMembre(String membre) {
        membres.appendText(membre+"\n");
        clearNom();
    }

    public void setActionAjouter(EventHandler<ActionEvent> action) {
        ajoutMembre.setOnAction(action);
        nom.setOnAction(action);
    }

    public void setActionConfirmer(EventHandler<ActionEvent> action) {
        confirmer.setOnAction(action);
    }

    public String getNom() {
        return nom.getText();
    }

    public void clearNom() {
        nom.clear();
    }
}
