package L82;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class ShapePanel extends JPanel {
    private List<Shape> shapes;

    public ShapePanel() {
        shapes = new ArrayList<>();
        Random random = new Random();

        for (int i = 0; i < 20; i++) {
            Color color = new Color(random.nextInt(256), random.nextInt(256), random.nextInt(256));
            int x = random.nextInt(800);
            int y = random.nextInt(600);

            if (random.nextBoolean()) {
                // Создаем круг с случайным радиусом
                int radius = random.nextInt(50) + 10;
                shapes.add(new Circle(color, x, y, radius));
            } else {
                // Создаем прямоугольник с случайными размерами
                int width = random.nextInt(100) + 20;
                int height = random.nextInt(50) + 20;
                shapes.add(new Rectangle(color, x, y, width, height));
            }
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        for (Shape shape : shapes) {
            shape.draw(g);
        }
    }
}


