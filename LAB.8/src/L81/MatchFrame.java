package L81;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MatchFrame extends JFrame {
    private JLabel resultLabel;
    private JLabel lastScorerLabel;
    private JLabel winnerLabel;
    private int milanScore = 0;
    private int madridScore = 0;

    public MatchFrame() {
        setTitle("Match Results");
        setSize(300, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        JButton acMilanButton = new JButton("AC Milan");
        JButton realMadridButton = new JButton("Real Madrid");

        resultLabel = new JLabel("Result: 0 X 0");
        lastScorerLabel = new JLabel("Last Scorer: N/A");
        winnerLabel = new JLabel("Winner: DRAW");

        acMilanButton.addActionListener(new MatchController(this, true));
        realMadridButton.addActionListener(new MatchController(this, false));

        add(acMilanButton);
        add(realMadridButton);
        add(resultLabel);
        add(lastScorerLabel);
        add(winnerLabel);
    }

    public void updateScore(boolean isMilan) {
        if (isMilan) {
            milanScore++;
            lastScorerLabel.setText("Last Scorer: AC Milan");
        } else {
            madridScore++;
            lastScorerLabel.setText("Last Scorer: Real Madrid");
        }
        resultLabel.setText("Result: " + milanScore + " X " + madridScore);
        updateWinner();
    }

    private void updateWinner() {
        if (milanScore > madridScore) {
            winnerLabel.setText("Winner: AC Milan");
        } else if (madridScore > milanScore) {
            winnerLabel.setText("Winner: Real Madrid");
        } else {
            winnerLabel.setText("Winner: DRAW");
        }
    }
}

