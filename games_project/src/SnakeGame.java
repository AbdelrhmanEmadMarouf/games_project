import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;

public class SnakeGame extends JPanel implements ActionListener, KeyListener {
    private final int TILE_SIZE = 25;
    private final int WIDTH = 25;
    private final int HEIGHT = 25;
    private final int GAME_UNITS = WIDTH * HEIGHT;
    private final int DELAY = 100;

    // تعبان واحد تحكم
    private final int[] x1 = new int[GAME_UNITS];
    private final int[] y1 = new int[GAME_UNITS];
    private int bodyParts1 = 3;
    private char direction1 = 'R';

    // تعبان اتنين تحكم
    private final int[] x2 = new int[GAME_UNITS];
    private final int[] y2 = new int[GAME_UNITS];
    private int bodyParts2 = 3;
    private char direction2 = 'L';

    private int foodX, foodY;
    private boolean running = false;
    private Timer timer;
    private JButton newGameButton;
    private Random random;

    public SnakeGame() {
        this.setPreferredSize(new Dimension(WIDTH * TILE_SIZE, HEIGHT * TILE_SIZE));
        this.setBackground(Color.black);
        this.setFocusable(true);
        this.addKeyListener(this);
        this.setLayout(null);
        random = new Random();

        // button start game
        newGameButton = new JButton("New Game");
        newGameButton.setBounds(WIDTH * TILE_SIZE / 2 - 75, HEIGHT * TILE_SIZE / 2 + 50, 150, 30);
        newGameButton.addActionListener(e -> resetGame());
        newGameButton.setVisible(false);// خفيه و هظهرو لما يجيب game over
        this.add(newGameButton);

        startGame();
    }

    public void startGame() {
        // بداية تعبان واحد ع اليمين
        for (int i = 0; i < bodyParts1; i++) {
            x1[i] = bodyParts1 - i - 1 + WIDTH/2;
            y1[i] = HEIGHT/2;
        }
        direction1 = 'R';

        // بداية تعبان اتنين ع الشمال
        for (int i = 0; i < bodyParts2; i++) {
            x2[i] = WIDTH/2 - bodyParts2 + i;
            y2[i] = HEIGHT/2;
        }
        direction2 = 'L';

        placeFood();
        running = true;
        timer = new Timer(DELAY, this);
        timer.start();
    }

    public void resetGame() {
        bodyParts1 = 3;
        bodyParts2 = 3;
        running = false;
        timer.stop();
        newGameButton.setVisible(false);
        startGame();
    }

    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        draw(g);
    }

    public void draw(Graphics g) {
        if (running) {
           // رسم الاكل
            g.setColor(Color.red);
            g.fillOval(foodX * TILE_SIZE, foodY * TILE_SIZE, TILE_SIZE, TILE_SIZE);

            // عشان ارسم تعبان واحداخضرق)

            for (int i = 0; i < bodyParts1; i++) {
                g.setColor(i == 0 ? Color.green : new Color(45, 180, 0));
                g.fillRect(x1[i] * TILE_SIZE, y1[i] * TILE_SIZE, TILE_SIZE, TILE_SIZE);
            }

            // عشان ارسم تعبان اتنين  (ازرق)
            for (int i = 0; i < bodyParts2; i++) {
                g.setColor(i == 0 ? Color.blue : new Color(0, 0, 180));
                g.fillRect(x2[i] * TILE_SIZE, y2[i] * TILE_SIZE, TILE_SIZE, TILE_SIZE);
            }
        } else {
            gameOver(g);
        }
    }

    public void move() {
        // تحرك تعبان واحد 

        for (int i = bodyParts1; i > 0; i--) {
            x1[i] = x1[i - 1];
            y1[i] = y1[i - 1];
        }
        switch (direction1) {
            case 'U': y1[0]--; break;
            case 'D': y1[0]++; break;
            case 'L': x1[0]--; break;
            case 'R': x1[0]++; break;
        }

        // تحرك تعبان اتنين 
        for (int i = bodyParts2; i > 0; i--) {
            x2[i] = x2[i - 1];
            y2[i] = y2[i - 1];
        }
        switch (direction2) {
            case 'U': y2[0]--; break;
            case 'D': y2[0]++; break;
            case 'L': x2[0]--; break;
            case 'R': x2[0]++; break;
        }
        
        // عشان التعبانين يعرفو يدخلو و يخرجو من الشاشة
        if (x1[0] < 0) x1[0] = WIDTH - 1;
        if (x1[0] >= WIDTH) x1[0] = 0;
        if (y1[0] < 0) y1[0] = HEIGHT - 1;
        if (y1[0] >= HEIGHT) y1[0] = 0;
        
        if (x2[0] < 0) x2[0] = WIDTH - 1;
        if (x2[0] >= WIDTH) x2[0] = 0;
        if (y2[0] < 0) y2[0] = HEIGHT - 1;
        if (y2[0] >= HEIGHT) y2[0] = 0;
    }

    public void placeFood() {
        boolean onSnake;
        do {
            onSnake = false;
            foodX = random.nextInt(WIDTH);
            foodY = random.nextInt(HEIGHT);
            
            // للتاكيد لو تعبان واحد  ظهرلو الاكل

            for (int i = 0; i < bodyParts1; i++) {
                if (foodX == x1[i] && foodY == y1[i]) {
                    onSnake = true;
                    break;
                }
            }
            
            // للتاكيد لو تعبان اتنين ظهرلو الاكل
            if (!onSnake) {
                for (int i = 0; i < bodyParts2; i++) {
                    if (foodX == x2[i] && foodY == y2[i]) {
                        onSnake = true;
                        break;
                    }
                }
            }
        } while (onSnake);
    }

    public void checkFood() {
        // واحد لما ياكل
        if (x1[0] == foodX && y1[0] == foodY) {
            bodyParts1++;
            placeFood();
        }
        // تعبان اتنين زيادة الطول لما ياكل
        if (x2[0] == foodX && y2[0] == foodY) {
            bodyParts2++;
            placeFood();
        }
    }

    public void checkCollision() {
        // لو خبطو بعض
        if (x1[0] == x2[0] && y1[0] == y2[0]) {
            running = false;
        }
        
        // تعبان واحد خبط اتنين 
        for (int i = 0; i < bodyParts2; i++) {
            if (x1[0] == x2[i] && y1[0] == y2[i]) {
                running = false;
            }
        }
        
        // اتاكد لو تعبان اتنين خبط تعبان واحد ولا لا
        for (int i = 0; i < bodyParts1; i++) {
            if (x2[0] == x1[i] && y2[0] == y1[i]) {
                running = false;
            }
        }

        if (!running) {
            timer.stop();
            newGameButton.setVisible(true);
        }
    }

    public void gameOver(Graphics g) {
        String msg = "Game Over";
        g.setColor(Color.red);
        g.setFont(new Font("MV BOLI", Font.BOLD, 40));
        FontMetrics metrics = getFontMetrics(g.getFont());
        g.drawString(msg, (getWidth() - metrics.stringWidth(msg)) / 2, getHeight() / 2);
        newGameButton.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (running) {
            move();
            checkFood();
            checkCollision();
        }
        repaint();
    }

    @Override
    public void keyPressed(KeyEvent e) {
        // تحكم تعبان رقم واحد
        switch (e.getKeyCode()) {
            case KeyEvent.VK_LEFT:
                if (direction1 != 'R') direction1 = 'L'; break;
            case KeyEvent.VK_RIGHT:
                if (direction1 != 'L') direction1 = 'R'; break;
            case KeyEvent.VK_UP:
                if (direction1 != 'D') direction1 = 'U'; break;
            case KeyEvent.VK_DOWN:
                if (direction1 != 'U') direction1 = 'D'; break;
        }

        // تحكم التعبان رقم اتنين (wsad)
        switch (e.getKeyCode()) {
            case KeyEvent.VK_A:
                if (direction2 != 'R') direction2 = 'L'; break;
            case KeyEvent.VK_D:
                if (direction2 != 'L') direction2 = 'R'; break;
            case KeyEvent.VK_W:
                if (direction2 != 'D') direction2 = 'U'; break;
            case KeyEvent.VK_S:
                if (direction2 != 'U') direction2 = 'D'; break;
            case KeyEvent.VK_SPACE:
                if (!running) resetGame(); break;
        }
    }

    @Override public void keyReleased(KeyEvent e) {}
    @Override public void keyTyped(KeyEvent e) {}


}