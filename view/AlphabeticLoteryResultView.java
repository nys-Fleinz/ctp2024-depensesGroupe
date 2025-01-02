package lotery.view;

import java.util.ArrayList;
import java.util.List;

import lotery.model.PresentLotery;
import utils.Subject;

public class AlphabeticLoteryResultView extends LoteryResultView{

    private List<String> participants;

    public AlphabeticLoteryResultView(PresentLotery lotery) {
        super(lotery);
        update(lotery);
    }

    @Override
    public void update(Subject subj) {
        if (subj instanceof PresentLotery){
            PresentLotery lotery = (PresentLotery) subj;
            this.clear();
            this.participants = new ArrayList<>(lotery.getParticipants());
            participants.sort( (s1,s2) -> s1.compareTo(s2));
            for (String participant : participants){
                this.appendText(participant + " -> " + lotery.giftReceiverOf(participant) + "\n");
            }
        }
    }

    @Override
    public void update(Subject subj, Object data) {
    }
}
