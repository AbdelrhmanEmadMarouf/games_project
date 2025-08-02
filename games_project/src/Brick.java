import java.awt.*;
import java.util.ArrayList;
import java.util.Random;

//!-----------------------------------------------------
    public class Brick {

//!-----------------------------------------------------

        int x , y , w , h , score ;
        Color c ;

//!-----------------------------------------------------

//! Constructor
    Brick(int x, int y , int w ,int h ,int score , Color c){

//!-----------------------------------------------------

       this.x=x;
       this.y=y;
       this.w=w;
       this.h=h;
       this.c=c;
       this.score=score;

//!-----------------------------------------------------

    }

//!-----------------------------------------------------

    public void Draw(Graphics g ) {

//!-----------------------------------------------------

       g.setColor(c);
       g.fill3DRect(x, y, w, h, true);
       g.setColor(Color.BLACK);
       g.draw3DRect(x, y, w, h, true);
       g.setColor(Color.WHITE);
       g.setFont(new Font("MV Boli", Font.BOLD, 15));
       FontMetrics fm = g.getFontMetrics();
       String text = String.valueOf(score);
       int textX = x + (w - fm.stringWidth(text)) / 2;
       int textY = y + ((h - fm.getHeight()) / 2) + fm.getAscent();
       g.drawString(text, textX, textY);

//!-----------------------------------------------------

  }
}

