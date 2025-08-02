import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.Random;
import javax.sound.sampled.*;
import java.io.*;

    public class GD extends JPanel implements MouseMotionListener  , ActionListener {

//!-----------------------------------------------------

        int z1 = 650, z2 = 800, z3 = 200, z4 = 12, a1 = 200, a2 = 500, aa1 = 10,
        aa2 = 10, Speed = 100, a3 = 28 , a4 = 28 ;
        private int score = 0;
        private int timeLeft = 35;
        private boolean isGameOver = false;

        Timer timer = new Timer(1300 / 120, this);
        Timer gameTimer = new Timer(1000, e -> updateTimer());

//!-----------------------------------------------------

        JLabel gameOver = new JLabel(" Game Over ");
        JLabel scoreLabel = new JLabel("Score: 0");
        JLabel timerLabel = new JLabel("Time: 35");
        JButton restart = new JButton("Restart Game");
        JButton exitMode = new JButton("Exit");

//!-----------------------------------------------------

        private ArrayList<Brick> bricks = new ArrayList<>();
        private int rows = 5;
        private int cols = 11;
        private int brickWidth = 100;
        private int brickHeight = 50;
        private int spacing = 8;

//!-----------------------------------------------------

    public void playSound(String soundFile) {
        try {
            AudioInputStream audioInputStream = AudioSystem.getAudioInputStream(new File(soundFile).getAbsoluteFile());
            Clip clip = AudioSystem.getClip();
            clip.open(audioInputStream);
            clip.start();
            } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

//!Constructor

    GD() {

//!-----------------------------------------------------

        this.setLayout(null);
        randomBrick();

//!-----------------------------------------------------

        scoreLabel.setBounds(30, 20, 200, 30);
        scoreLabel.setFont(new Font("MV Boli", Font.BOLD, 20));
        scoreLabel.setForeground(new Color(20, 200, 0));
        add(scoreLabel);

//!-----------------------------------------------------

        timerLabel.setBounds(1350, 20, 200, 30);
        timerLabel.setFont(new Font("MV Boli", Font.BOLD, 20));
        timerLabel.setForeground(new Color(20, 200, 0));
        add(timerLabel);

//!-----------------------------------------------------

        gameOver.setBounds(588, 400, 500, 50);
        gameOver.setFont(new Font("MV Boli", Font.BOLD, 30));
        gameOver.setForeground(new Color(20, 200, 0));
        gameOver.setVisible(false);
        add(gameOver);

//!-----------------------------------------------------

        restart.setBounds(590, 470, 250, 40);
        restart.setForeground(Color.YELLOW);
        restart.setFont(new Font("MV Boli",Font.BOLD,30));
        restart.setBackground(Color.black);
        restart.setFocusable(false);
        restart.setVisible(false);
        restart.addActionListener(this);
        add(restart);

//!-----------------------------------------------------

        exitMode.setBounds(850, 470, 100, 40);
        exitMode.setForeground(Color.YELLOW);
        exitMode.setFont(new Font("MV Boli",Font.BOLD,30));
        exitMode.setBackground(Color.black);
        exitMode.setFocusable(false);
        exitMode.setVisible(false);
        exitMode.addActionListener(this);
        add(exitMode);

//!-----------------------------------------------------

        this.addMouseMotionListener(this);
        this.setFocusable(true);
        gameTimer.start();
    }

//!-----------------------------------------------------

    private void updateTimer() {

//!-----------------------------------------------------

        timeLeft--;
        timerLabel.setText("Time: " + timeLeft);
        if (timeLeft <= 0) {
            gameTimer.stop();
            timer.stop();
            gameOver.setText("Game Over - Score: " + score);
            gameOver.setVisible(true);
            restart.setVisible(true);
            exitMode.setVisible(true);
            isGameOver = true ;
        }
    }

//!-----------------------------------------------------

    public void restartGame() {

//!-----------------------------------------------------

        z1 = 650; a1 = 200; a2 = 500;
        aa1 = 10; aa2 = 10;
        timeLeft = 35;
        score = 0;
        scoreLabel.setText("Score: 0");
        timerLabel.setText("Time: 35");

//!-----------------------------------------------------

        bricks.clear();
        randomBrick();

//!-----------------------------------------------------

        gameOver.setVisible(false);
        restart.setVisible(false);
        exitMode.setVisible(false);

//!-----------------------------------------------------

        timer.start();
        gameTimer.start();
        isGameOver = false;
        requestFocusInWindow();
        repaint();
    }

//!-----------------------------------------------------


    public void generateRandomBrick() {

//!-----------------------------------------------------

        Random rand = new Random();
            for (int i = 0; i < rows; i++) {
                for (int k = 0; k < cols; k++) {
                    int x = 160 + k * (brickWidth + spacing);
                    int y = 110 + i * (brickHeight + spacing);
                    int score = rand.nextInt(100) + 1;

                    int R, G, B;
                    do {
                        R = rand.nextInt(256);
                        G = rand.nextInt(256);
                        B = rand.nextInt(256);
                    } while (R < 50 && G < 50 && B < 50);
                    Color color = new Color(R, G, B);

                    bricks.add(new Brick(x, y, brickWidth, brickHeight, score, color));
                }
            }
    }

//!-----------------------------------------------------

    public void randomBrick() {
        generateRandomBrick();
    }

//!-----------------------------------------------------

@Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        timer.start();

//!-----------------------------------------------------

        g.setColor(new Color(0, 0, 0));
        g.fill3DRect(0, 0, getWidth(), getHeight(), true);
        for (Brick brick : bricks) {
            brick.Draw(g);
        }

//!-----------------------------------------------------

        g.setColor(new Color(253, 249, 0, 255));
        g.fill3DRect(z1, z2, z3, z4, true);

//!-----------------------------------------------------

        g.setColor(new Color(20, 200, 0));
        g.fillOval(a1, a2, a3, a4);

    }

//!-----------------------------------------------------
@Override
    public void mouseDragged(MouseEvent e) {
        }

@Override
    public void mouseMoved(MouseEvent e) {
        if(isGameOver)return;
        if (e.getX() <= z3) {
            z1 = e.getX() + 10;
        } else {
            z1 = e.getX() - z3;
        }

    }

//!-----------------------------------------------------

 @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource()==restart){
          restartGame();
        }
        if(e.getSource()==exitMode){
            
           System.exit(0);
        }
        if (a2  > 864 - z4) {
            timer.stop();
            gameTimer.stop();
            isGameOver = true;
            gameOver.setText("Game Over - Score: " + score);
            gameOver.setVisible(true);
            restart.setVisible(true);
            exitMode.setVisible(true);

        }

        if (a1 < 0 || a1 > this.getWidth() - a3) aa1 = -aa1;
        if (a2 < 0) aa2 = -aa2;

//!-----------------------------------------------------

        Rectangle ball = new Rectangle(a1, a2, a3, a4);
        Rectangle paddle = new Rectangle(z1, z2, z3, z4);
        if (ball.intersects(paddle)) {
            aa2 = -aa2;
        }

//!-----------------------------------------------------

        for (int i = 0; i < bricks.size(); i++) {
            Brick b = bricks.get(i);
            Rectangle brickRect = new Rectangle(b.x, b.y, b.w, b.h);
            if (ball.intersects(brickRect)) {
                playSound("bricks-104933.wav");
                aa2 = -aa2;
                score += b.score;
                scoreLabel.setText("Score: " + score);
                bricks.remove(i);
                break;
            }
        }

//!-----------------------------------------------------

        if (bricks.isEmpty()) {
            timer.stop();
            gameTimer.stop();
            isGameOver = true;
            gameOver.setText("YOU WIN!");
            gameOver.setVisible(true);
            restart.setVisible(true);
            exitMode.setVisible(true);
        }
        a1 += aa1;
        a2 += aa2;
        repaint();
    }
}
