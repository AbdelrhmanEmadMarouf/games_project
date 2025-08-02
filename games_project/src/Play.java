import javax.swing.*;

    public class Play extends Model_Frame {
//!-----------------------------------------------------

    ImageIcon logo =new ImageIcon("Brick Crushing.png");
    JFrame frames = new JFrame();

//!-----------------------------------------------------

//! Constructor
    Play(){

//!-----------------------------------------------------

        GD gd =new GD();
        gd.setBounds(0,0,1540,864);
        this.add(gd);
        this.setLayout(null);
        

//!-----------------------------------------------------

    }
}
