package L81;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MatchController implements ActionListener {
    private final MatchFrame matchFrame;
    private final boolean isMilan;

    public MatchController(MatchFrame matchFrame, boolean isMilan) {
        this.matchFrame = matchFrame;
        this.isMilan = isMilan;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        matchFrame.updateScore(isMilan);
    }
}

