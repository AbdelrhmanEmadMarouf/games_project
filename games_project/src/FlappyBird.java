import java.util.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;//علشان هتخزن المواسير فيها
import java.util.Random;//علسشان تحط المواسير في مكان عشوائي
import java.util.Timer;

public class FlappyBird extends JPanel implements ActionListener, KeyListener {

    int boardWidth = 360;
    int boardHeight = 640;
    // images
    Image background;
    Image flappyBird;
    Image toppipImg;
    Image bottompipImg;
    // bird
    int birdx = boardWidth / 8;
    int birdy = boardHeight / 2;
    int birdwidth = 34;
    int birdheight = 24;

    /* class علشان تتحكم في كل خصتئص الطائر و لو عايز تغيرها */
    class bird {
        int x = birdx;
        int y = birdy;
        int width = birdwidth;
        int height = birdheight;
        Image img;

        bird(Image img) {
            this.img = img;

        }

    }

    // pip
    int pipx = boardWidth;
    int pipy = 0;
    int pipWidth = 64; // scale 1/6
    int pipHeight = 512;

    class pip {
        int x = pipx;
        int y = pipy;
        int width = pipWidth;
        int height = pipHeight;
        boolean passed = false;// علشان ال score
        Image img;

        pip(Image img) {
            this.img = img;

        }
    }

    // game logic
    bird bird;
    int vilocity = 0;
    int gravity = +1;
    int vilocityx = -4;
    javax.swing.Timer gameloop;//// علشان هتستخدمه في الفريمات
    javax.swing.Timer placePiptimer;
    ArrayList<pip> pips;
    Random rand = new Random();
    boolean gameover = false;
    double score = 0;

    FlappyBird() {
        // loiad images
        background = new ImageIcon(getClass().getResource("flappybirdbg.png")).getImage();
        flappyBird = new ImageIcon(getClass().getResource("flappybird.png")).getImage();
        toppipImg = new ImageIcon(getClass().getResource("toppipe.png")).getImage();
        bottompipImg = new ImageIcon(getClass().getResource("bottompipe.png")).getImage();
        this.setPreferredSize(new Dimension(boardWidth, boardHeight));// اعمل ابعاد البانل ب الرقام اللي فوق
        bird = new bird(flappyBird);
        pips = new ArrayList<>();
        setFocusable(true);
        addKeyListener(this);
        // game timer
        gameloop = new javax.swing.Timer(1000 / 90, this);/*
                                                           * 1000/90==90fps
                                                           * /*timer->actionlistner->repaint->paintComponent
                                                           */
        placePiptimer = new javax.swing.Timer(1500, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                placepipes();
            }
        });
        placePiptimer.start();
        gameloop.start();

    }

    public void placepipes() {
        // math random ->0,1
        // (0,256)
        int randomPipY = (int) (pipy - pipHeight / 4 - Math.random() * pipHeight / 2);
        int openingSpace = boardHeight / 4;
        pip toppip = new pip(toppipImg);
        toppip.y = randomPipY;

        pips.add(toppip);
        pip bottompip = new pip(bottompipImg);
        bottompip.y = toppip.y + openingSpace + pipHeight;
        pips.add(bottompip);
    }

    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        System.out.println("drawing bird");
        draw(g);
    }

    public void draw(Graphics g) {
        // Back Ground
        g.drawImage(background, 0, 0, boardWidth, boardHeight, null);
        // bird
        g.drawImage(flappyBird, bird.x, bird.y, birdwidth, birdheight, null);
        for (int i = 0; i < pips.size(); i++) {
            pip pip = pips.get(i);
            g.drawImage(pip.img, pip.x, pip.y, pipWidth, pipHeight, null);
        }
        // score
        g.setColor(Color.white);
        g.setFont(new Font("Arial", Font.PLAIN, 20));
        if (gameover) {
            g.drawString("Game Over and your score is : " + String.valueOf((int) score), 20, 35);
        } else {
            g.drawString("Score: " + String.valueOf(score), 20, 35);
        }
    }

    public void move() {
        // bird
        vilocity += gravity;
        bird.y += vilocity;
        bird.y = Math.max(bird.y, 0);// علشان ميخرجش بره الفريمه من فوق

        // pipes
        for (int i = 0; i < pips.size(); i++) {
            pip pip = pips.get(i);
            pip.x += vilocityx;
            if (!pip.passed && bird.x > pip.x + pipWidth) {
                pip.passed = true;
                score += 0.5;

            }
            if (collision(bird, pip)) {
                gameover = true;

            }
        }

        if (bird.y > boardHeight) {
            gameover = true;
        }
        if (gameover) {
            placePiptimer.stop();
            gameloop.stop();
        }

    }

    public boolean collision(bird a, pip b) {
        return a.x < b.x + b.width && a.x + a.width > b.x && a.y < b.y + b.height && a.y + a.height > b.y;

    }

    @Override
    public void actionPerformed(ActionEvent e) {
        move();
        repaint();
    }

    @Override
    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_SPACE) {
            vilocity = -9;

            if (gameover) {
                // restart the game
                bird.y = birdy;
                vilocity = 0;
                pips.clear();
                gameover = false;
                gameloop.start();
                placePiptimer.start();
                score = 0;
            }
        }
    }

    @Override
    public void keyTyped(KeyEvent e) {

    }

    @Override
    public void keyReleased(KeyEvent e) {

    }
}
