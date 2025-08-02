import javax.swing.*;

public class startSnake {
    startSnake() {
        JFrame frame = new JFrame("Dual Snake Game");
        SnakeGame gamePanel = new SnakeGame();
        frame.add(gamePanel);
        frame.setDefaultCloseOperation(JFrame.HEIGHT);
        frame.pack();
        frame.setVisible(true);
        frame.setLocationRelativeTo(null);
    }
}
