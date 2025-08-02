import javax.swing.*;
import java.awt.*;

public class Model_Frame extends JFrame {

    //!-----------------------------------------------------
     ImageIcon logo =new ImageIcon("Brick Crushing.png");
     JFrame frame = new JFrame();
     ImageIcon img = new ImageIcon("Background2.jpg");
     JLabel Back_ground = new JLabel();
    //!-----------------------------------------------------

    //! Constructor
    Model_Frame(){
        //!-----------------------------------------------------
        this.setTitle(" Brick Crushing ");
        this.setIconImage(logo.getImage());
       // Back_ground.setBounds(0,0,1540,864);
       /* Image scaledImage = img.getImage().getScaledInstance(1540, 864, Image.SCALE_SMOOTH);
        ImageIcon scaledIcon = new ImageIcon(scaledImage);
        Back_ground.setIcon(scaledIcon);
        Back_ground.setLayout(null);
        this.add(Back_ground); */
        this.getContentPane().setBackground(new Color(164, 103, 218));
        //!-----------------------------------------------------
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setResizable(false);
        this.setLayout(null);
        this.setSize(1540, 864);
        //!-----------------------------------------------------
        this.setVisible(true);
        //!-----------------------------------------------------

    }
}
