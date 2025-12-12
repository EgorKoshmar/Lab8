package L84;

public class Main {
    public static void main(String[] args) {
        if (args.length != 2) {
            System.out.println("Usage: java Main <path to sprite sheet> <number of frames>");
            System.exit(1);
        }

        String imagePath = args[0];
        int frameCount = Integer.parseInt(args[1]);

        AnimationWindow window = new AnimationWindow(imagePath, frameCount);
        window.setVisible(true);
    }
}
