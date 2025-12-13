package fr.univlille.iut.r304.comptes;

import fr.univlille.iut.r304.comptes.controller.DepensesController;
import fr.univlille.iut.r304.comptes.controller.FormMembresController;
import fr.univlille.iut.r304.comptes.controller.NavigationFormMembres;
import fr.univlille.iut.r304.comptes.model.GestionComptes;
import fr.univlille.iut.r304.comptes.view.MembresView;
import fr.univlille.iut.r304.comptes.view.DepensesView;
import javafx.application.Application;
import javafx.stage.Stage;


public class App extends Application {
    private Stage stage;
    private GestionComptes model;

    @Override
    public void start(Stage stage) {
        this.stage = stage;
        this.model = new GestionComptes();
        afficherFormMembers();
    }

    public static void main(String[] args) {
        launch(args);
    }

    private void afficherFormMembers() {
        NavigationFormMembres nav = new NavigationFormMembres() {
            @Override
            public void allerVersDepenses() {
                afficherVueDepense();
            }
        };

        MembresView membresView = new MembresView();
        FormMembresController controller = new FormMembresController(model, membresView, nav);

        stage.setTitle("Ajout des membres");
        stage.setScene(new javafx.scene.Scene(membresView));
        stage.setWidth(400);
        stage.setHeight(400);
        stage.show();
    }

    private void afficherVueDepense() {
        DepensesView depenseView = new DepensesView();
        DepensesController controller = new DepensesController(model, depenseView);


        stage.setTitle("Suivi des dépenses");
        stage.setWidth(700);
        stage.setHeight(500);
        stage.setScene(new javafx.scene.Scene(depenseView));
        stage.show();
    }
}
