package lotery.view;

import java.util.Iterator;

import lotery.model.PresentLotery;
import utils.Subject;

public class CircularLoteryResultView extends LoteryResultView {

    public CircularLoteryResultView(PresentLotery lotery) {
        super(lotery);
    }

    @Override
    public void update(Subject subj) {
        if (subj instanceof PresentLotery){
            PresentLotery lotery = (PresentLotery) subj;
            this.clear();
            Iterator<String> nameIterator = lotery.iterator();
            String first = nameIterator.next();
            this.appendText(first);
            String participant = first;
            do{
                participant = lotery.giftReceiverOf(participant);
                this.appendText("\n->" + participant);
            }while (!participant.equals(first));
        }
    }

    @Override
    public void update(Subject subj, Object data) {
    }
}
