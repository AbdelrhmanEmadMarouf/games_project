import javax.swing.*;
 //!! The Model Frame is the frame that your frame will extends it.
public class ModelFrame extends JFrame {

     //!-----------------------
       ImageIcon background_image = new ImageIcon("background16.jpg");


       //* the image that will be background
       JLabel backgroundLabel ;
       //* this is the label that will add background image on it
       //?? Important note : when you add any container on the frame --> add it on backgroundLabel 
       //?? not on the frame
       //?? :- EX:- backgroundLabel.add(panel);
     //!-----------------------



      //! Constractor
      ModelFrame(){

        //!-----------------------------------------------------
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setResizable(false);
        this.setLayout(null);
     //   this.setSize(1540,864);
        this.setExtendedState(JFrame.MAXIMIZED_BOTH);
        this.setUndecorated(true);
        //!-----------------------------------------------------
        backgroundLabel = new JLabel();
        backgroundLabel.setIcon(background_image);
        backgroundLabel.setBounds(0,0,1540,864);
        backgroundLabel.setLayout(null);
        this.add(backgroundLabel);
        //!----------------------------------------------------                 



           this.setVisible(true);

      }

}
