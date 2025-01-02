package lotery.view;

import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import lotery.model.PresentLotery;
import utils.Observer;
import utils.Subject;

public class PresentLotteryInscriptionView extends Stage implements Observer {

    protected VBox participantsBox;
    protected PresentLotery lotery;
    protected TextField field;
    protected LoteryResultView resultView;
    protected LoteryResultView alphabeticResultView;
    protected boolean alphabetic = false;


    public PresentLotteryInscriptionView(PresentLotery presentLottery) {
        presentLottery.attach(this);
        lotery = presentLottery;
        this.setScene(createScene());
        this.show();
    }

    private Scene createScene() {
        this.setMinHeight(400);
        this.setMinWidth(400);
        this.setTitle("Tirage au sort des cadeaux");
        Button addButton = new Button("+");
        addButton.setOnAction(e -> addParticipant());
        field = new TextField("");
        field.setMinSize(10, 30);
        field.setOnAction(e -> addParticipant());
        participantsBox = new VBox(
            new Label("Inscrits : "),
            field, 
            addButton);
        Button lotteryButton = new Button("Nouveau tirage !");
        lotteryButton.setOnAction(e -> lottery());
        resultView = new CircularLoteryResultView(this.lotery);
        alphabeticResultView = new AlphabeticLoteryResultView(this.lotery);
        VBox loteryResultBox = new VBox(
            lotteryButton, 
            new Label("Affichage circulaire"), 
            resultView, 
            new Label("Affichage alphabétique"), 
            alphabeticResultView);
        HBox mainBox = new HBox(participantsBox, loteryResultBox);
        return new Scene(mainBox);
    }

    private void lottery() {
        this.lotery.shuffle();
    }

    private void addParticipant(){
        addParticipant(field.getText());
        field.clear();
    }

    private void addParticipant(String name) {
        this.lotery.add(name);
    }
    
    @Override
    public void update(Subject subj) {
    }

    @Override
    public void update(Subject subj, Object data) {
        this.participantsBox.getChildren().add(new Label(data.toString()));
        this.show();
    }

}
