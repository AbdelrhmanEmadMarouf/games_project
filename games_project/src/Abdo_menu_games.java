import java.awt.Color;
import java.awt.Font;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;


import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;


public class Abdo_menu_games extends ModelFrame implements MouseListener {

    ImageIcon background_image = new ImageIcon("background12.jpg");
    ImageIcon white_brush_image = new ImageIcon("فرشة_بيضاء-removebg-preview.png");
    ImageIcon yellow_brush_image = new ImageIcon("فرشة صفراء.png");

    JLabel first_game_label;

   Abdo_menu_games(){
     super();
     super.backgroundLabel.setIcon(background_image);
     
       this.setExtendedState(JFrame.MAXIMIZED_BOTH);
       this.setUndecorated(true);


     first_game_label = new JLabel();
     first_game_label.setLayout(null);
     first_game_label.setBounds(760,80,1100,400);
     first_game_label.addMouseListener(this);
     first_game_label.setIcon(yellow_brush_image);

     JLabel first_game_text = new JLabel("اللعبة الفردية");
     first_game_text.setForeground(new Color(64,64,64));
     first_game_text.setFont(new Font("Arial",Font.BOLD,60));
     first_game_text.setBounds(360,73,500,200);
     first_game_label.add(first_game_text);

     super.backgroundLabel.add(first_game_label);
     super.repaint();
   }


   



   @Override
   public void mouseClicked(MouseEvent e) {
           if(e.getSource()==first_game_label){
               this.setVisible(false);
               Abdo_Game_model abdo_Game_model = new Abdo_Game_model();
           }
     }

   @Override
   public void mousePressed(MouseEvent e) {

   }

   @Override
   public void mouseReleased(MouseEvent e) {
  
   }

   @Override
   public void mouseEntered(MouseEvent e) {
  
   }

   @Override
   public void mouseExited(MouseEvent e) {

   }

}
