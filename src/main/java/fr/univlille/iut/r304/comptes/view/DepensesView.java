package fr.univlille.iut.r304.comptes.view;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;


public class DepensesView extends VBox {

    final ComboBox<String> choixNom;
    final TextField priceField;
    final TextArea posteArea;
    final TextArea partArea;
    final ComboBox<String> choixPoste;
    final Label totalFrais;
    final Button addButton;

    public DepensesView() {
        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(25, 25, 25, 25));

        choixNom = new ComboBox<>();

        grid.add(new Label("Participant : "), 0, 0);
        grid.add(choixNom, 0, 1);

        choixPoste = new ComboBox<>();

        grid.add(new Label("Poste : "), 1, 0);
        grid.add(choixPoste, 1, 1);

        priceField = new TextField("");
        priceField.setMinSize(10, 30);
        grid.add(new Label("Montant : "), 2, 0);
        grid.add(priceField, 2, 1);

        addButton = new Button("Ajouter");
        grid.add(addButton, 3, 1);

        posteArea = new TextArea();
        posteArea.setPrefSize(350, 100);
        posteArea.setEditable(false);

        partArea = new TextArea();
        partArea.setPrefSize(350, 100);
        partArea.setEditable(false);

        totalFrais = new Label("Total des frais : 0€");
        this.getChildren().addAll(grid, new HBox(posteArea, partArea), totalFrais);
    }


    public void setComboboxParticipant(String[] liste) {
        choixNom.getItems().addAll(liste);
    }

    public String getParticipant() {
        return choixNom.getValue();
    }

    public void setComboboxPoste(String[] liste) {
        choixPoste.getItems().addAll(liste);
    }

    public String getCategorie() {
        return choixPoste.getValue();
    }

    public void setTotalFrais(double montant) {
        totalFrais.setText("Total des frais : " + String.format("%.2f", montant) + "€");
    }


    public void setActionAjouterDepense(EventHandler<ActionEvent> action) {
        addButton.setOnAction(action);
        priceField.setOnAction(action);
    }

    public double getMontantValue() {
        return Double.parseDouble(priceField.getText());
    }

    public void clearPriceField() {
        priceField.clear();
    }

    public void setTextAreaCategorie(String text) {
        posteArea.setText(text);
    }

    public void setTextAreaPart(String text) {
        partArea.setText(text);
    }
}
