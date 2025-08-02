
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.SQLOutput;
import java.util.Random;
import java.util.HashSet;


public class panelpacman extends JPanel {

    private String[] tileMap = {
            "XXXXXXXXXXXXXXXXXXX",
            "X        X        X",
            "X XX XXX X XXX XX X",
            "X                 X",
            "X XX X XXXXX X XX X",
            "X    X       X    X",
            "XXXX XXXX XXXX XXXX",
            "OOOX X       X XOOO",
            "XXXX X XXrXX X XXXX",
            "O       bpo       O",
            "XXXX X XXXXX X XXXX",
            "OOOX X       X XOOO",
            "XXXX X XXXXX X XXXX",
            "X        X        X",
            "X XX XXX X XXX XX X",
            "X  X     P     X  X",
            "XX X X XXXXX X X XX",
            "X    X   X   X    X",
            "X XXXXXX X XXXXXX X",
            "X                 X",
            "XXXXXXXXXXXXXXXXXXX"
    };
    class Block{
        int x;
        int y;
        int width;
        int height;
        Image image;

        int start_x;
        int start_y;
        Block(Image image,int x,int y,int width,int height){
            this.x=x;
            this.y=y;
            this.image= image;
            this.start_x=x;
            this.start_y=y;
            this.height=height;
            this.width=width;


        }
    }
  private  int row=21;
    private int coloumn=19;
    private int size =32;
    private  int width = coloumn*size;
    private int height =row*size;
    private Image wallimage;
    private Image blueghost;
    private Image orangeghost;
    private Image pinkghost;
    private Image redghost;

    private Image pacmanup;
    private Image pacmandown;
    private Image pacmanleft;
    private Image pacmanright;

    HashSet<Block> walls;
    HashSet<Block> foods;
    HashSet<Block> ghosts;
            Block pacman;
    panelpacman() {

        this.setPreferredSize(new Dimension(width, height));
        setBackground(Color.black);


        // load iamges
        wallimage = new ImageIcon(getClass().getResource("./wall.png")).getImage();
        blueghost = new ImageIcon(getClass().getResource("./blueGhost.png")).getImage();
        orangeghost = new ImageIcon(getClass().getResource("./orangeGhost.png")).getImage();
        pinkghost = new ImageIcon(getClass().getResource("./pinkGhost.png")).getImage();
        redghost = new ImageIcon(getClass().getResource("./redGhost.png")).getImage();

        pacmanup = new ImageIcon(getClass().getResource("./pacmanUp.png")).getImage();
        pacmandown = new ImageIcon(getClass().getResource("./pacmanDown.png")).getImage();
        pacmanleft = new ImageIcon(getClass().getResource("./pacmanLeft.png")).getImage();
        pacmanright = new ImageIcon(getClass().getResource("./pacmanRight.png")).getImage();
        loadMap();
      //  System.out.println(walls.size());
      //  System.out.println(foods.size());
      //  System.out.println(ghosts.size());


    }
     public  void loadMap() {
            walls = new HashSet<Block>();
            foods = new HashSet<Block>();
            ghosts = new HashSet<Block>();

            for (int r = 0; r < row; r++) {
                for (int c = 0; c < coloumn; c++) {
                    String row = tileMap[r];
                    char tileMapChar = row.charAt(c);

                    int x = c*size;
                    int y = r*size;

                    if (tileMapChar == 'X') { //block wall
                        Block wall = new Block(wallimage, x, y, size, size);
                        walls.add(wall);
                    }
                    else if (tileMapChar == 'b') { //blue ghost
                        Block ghost = new Block(blueghost, x, y, size, size);
                        ghosts.add(ghost);
                    }
                    else if (tileMapChar == 'o') { //orange ghost
                        Block ghost = new Block(orangeghost, x, y, size, size);
                        ghosts.add(ghost);
                    }
                    else if (tileMapChar == 'p') { //pink ghost
                        Block ghost = new Block(pinkghost, x, y, size, size);
                        ghosts.add(ghost);
                    }
                    else if (tileMapChar == 'r') { //red ghost
                        Block ghost = new Block(redghost, x, y, size, size);
                        ghosts.add(ghost);
                    }
                    else if (tileMapChar == 'P') { //pacman
                        pacman = new Block(pacmanright, x, y, size, size);
                    }
                    else if (tileMapChar == ' ') { //food
                        Block food = new Block(null, x + 14, y + 14, 4, 4);
                        foods.add(food);
                    }
                }
            }
        }




    }


