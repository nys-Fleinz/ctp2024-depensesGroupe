package fr.univlille.iut.r304.comptes.view;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;


public class SampleView extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {
        ComboBox<String> choixNom;
        TextField priceField;
        TextArea posteArea;
        TextArea partArea;
        ComboBox<String> choixPoste;
        Label totalFrais;

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(25, 25, 25, 25));

        choixNom = new ComboBox<>();
        choixNom.getItems().addAll("Alice", "Bob", "Camille");
        grid.add(new Label("Participant : "), 0, 0);
        grid.add(choixNom, 0, 1);

        choixPoste = new ComboBox<>();
        choixPoste.getItems().addAll("A", "B", "C");
        grid.add(new Label("Poste : "), 1, 0);
        grid.add(choixPoste, 1, 1);	

        priceField = new TextField("");
        priceField.setMinSize(10, 30);
        grid.add(new Label("Montant : "), 2, 0);
        grid.add(priceField, 2, 1);

        Button addButton = new Button("Ajouter");
        grid.add(addButton, 3, 1);

        posteArea = new TextArea();
        posteArea.setPrefSize(350, 100);
        posteArea.setEditable(false);

        partArea = new TextArea();
        partArea.setPrefSize(350, 100);
        partArea.setEditable(false);

        totalFrais = new Label("Total des frais : " + String.format("%.2f", 123.456));
        VBox mainBox = new VBox(grid, new HBox(posteArea, partArea), totalFrais);
        primaryStage.setScene(new Scene(mainBox));

        primaryStage.setMinHeight(400);
        primaryStage.setMinWidth(400);
        primaryStage.setTitle("Faisons les comptes");
        primaryStage.show();
    }
}
