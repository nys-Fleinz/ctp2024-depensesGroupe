package fr.univlille.iut.r304.comptes;

import fr.univlille.iut.r304.comptes.view.MembresView;
import javafx.application.Application;
import javafx.stage.Stage;

public class App extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        MembresView membresView = new MembresView();

        stage.setTitle("Ajout des membres");
        stage.setScene(new javafx.scene.Scene(membresView));
        stage.show();
    }
}
