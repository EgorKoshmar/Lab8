package L83;

import javax.swing.*;

public class ImageDisplay extends JFrame {
    public ImageDisplay(String imagePath) {
        setTitle("Image Display");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Добавляем панель для отображения изображения
        ImagePanel imagePanel = new ImagePanel(imagePath);
        add(imagePanel);
    }

    public static void main(String[] args) {
        if (args.length != 1) {
            System.out.println("Usage: java ImageDisplay <path to image>");
            System.exit(1);
        }

        String imagePath = args[0];
        ImageDisplay frame = new ImageDisplay(imagePath);
        frame.setVisible(true);
    }
}
