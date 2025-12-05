package fr.univlille.iut.r304.comptes.view;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class MembresView extends VBox {
    Button ajoutMembre;
    Button confirmer;
    TextField nom;
    TextArea membres;

    public MembresView() {
        Label label = new Label("Membres");
        nom = new TextField("");
        ajoutMembre = new Button("Ajouter un membre");
        confirmer = new Button("Confirmer");
        membres = new TextArea();
        membres.setEditable(false);
        this.setPrefSize(350, 400);
        this.getChildren().addAll(label, nom, ajoutMembre, confirmer, membres);
    }

    public String getAreaMembresContent() {
        return membres.getText();
    }

    public void setAreaMembresContent(String content) {
        membres.setText(content);
    }

    public void ajouterMembre(String membre) {
        membres.appendText(membre+"\n");
    }

    public void setActionAjouter(EventHandler<ActionEvent> action) {
        ajoutMembre.setOnAction(action);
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
