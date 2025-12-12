package L84;

import javax.swing.*;

public class AnimationWindow extends JFrame {
    public AnimationWindow(String imagePath, int frameCount) {
        setTitle("Animation Example");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        AnimationPanel animationPanel = new AnimationPanel(imagePath, frameCount);
        add(animationPanel);
    }
}
