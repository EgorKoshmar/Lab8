package L84;

import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;

public class AnimationPanel extends JPanel {
    private BufferedImage[] frames;
    private int currentFrame = 0;

    public AnimationPanel(String imagePath, int frameCount) {
        frames = new BufferedImage[frameCount];
        try {
            BufferedImage spriteSheet = ImageIO.read(new File(imagePath));

            int frameWidth = spriteSheet.getWidth() / frameCount; // предполагаем равные размеры кадров
            int frameHeight = spriteSheet.getHeight();

            for (int i = 0; i < frameCount; i++) {
                frames[i] = spriteSheet.getSubimage(i * frameWidth, 0, frameWidth, frameHeight);
            }
        } catch (IOException e) {
            e.printStackTrace();
            System.exit(1);
        }

        // Запускаем таймер для анимации
        Timer timer = new Timer(100, e -> {
            currentFrame = (currentFrame + 1) % frameCount; // переключаем кадр
            repaint(); // перерисовываем панель
        });
        timer.start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (frames.length > 0) {
            g.drawImage(frames[currentFrame], 0, 0, getWidth(), getHeight(), null);
        }
    }
}
