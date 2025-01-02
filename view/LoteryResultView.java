package lotery.view;

import javafx.scene.control.TextArea;
import lotery.model.PresentLotery;
import utils.Observer;

public abstract class LoteryResultView extends TextArea implements Observer{

    public LoteryResultView(PresentLotery lotery){
        lotery.attach(this);
        setPrefSize(250,100);
        this.setEditable(false);
    }

}
