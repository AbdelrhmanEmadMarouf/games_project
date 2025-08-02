import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;



public class Message_for_close_game_or_retry extends JFrame implements ActionListener {
     Mange_abdo_game mange_abdo_game;
     JButton exit ;
     JButton restart ;
     ImageIcon imageIcon ;
     static boolean first_time=true;

      Abdo_Game_model abdo_Game_model;
      login loggin ;

    public Message_for_close_game_or_retry(){
          this.setSize(650,500);
          this.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
          this.addWindowListener(new WindowAdapter() {
            @Override
            public void windowIconified(WindowEvent e) {
              setState(JFrame.NORMAL); 
            }
          });
          this.setResizable(false);
          this.setLayout(null);
          this.getContentPane().setBackground(new Color(0,153,153)); 
          this.setTitle("هل تود تكملة اللعبة؟؟");

        //  imageIcon = new ImageIcon("صورة الشيك.jpg");
          imageIcon = new ImageIcon("game_over.png");
          JLabel label_icon = new JLabel();
          label_icon.setBounds(0,0,650,350);
          label_icon.setIcon(imageIcon);
          this.add(label_icon);

          exit = new JButton("الخروج");
          exit.setFont(new Font("Arial",Font.BOLD,25));
          exit.setBounds(130,378,150,50);
          exit.setFocusable(false);
          exit.addActionListener(this);
          this.add(exit);
          
          restart = new JButton("اعادة المحاولة");
          restart.setFont(new Font("Arial",Font.BOLD,25));
          restart.setBounds(375,378,160,50);
          restart.setFocusable(false);
          restart.addActionListener(this);
          this.add(restart);
          
          


          this.setLocationRelativeTo(null);
          this.setVisible(false);
    }
   
    public void get_mange_abdo_game_object(Mange_abdo_game mange_abdo_game){
         this.mange_abdo_game=mange_abdo_game;
    }

    public void get_abdo_game_model_object(Abdo_Game_model a){
       this.abdo_Game_model = a;
    }

    public void get_login_object(login l){
       this.loggin = l;
    }
   
    
    @Override
    public void actionPerformed(ActionEvent e) {
       if(e.getSource()==restart){

     //    this.setVisible(false);
     this.dispose();
         this.first_time=false;
         abdo_Game_model.dispose();
         abdo_Game_model = new Abdo_Game_model();
         
    //     Mange_abdo_game m = new Mange_abdo_game();
    //     abdo_Game_model.get_mange_abdo_game_object(mange_abdo_game);
    //     mange_abdo_game.get_abdo_game_model_object(abdo_Game_model);


       }else if(e.getSource()==exit){
        //  this.setVisible(false);
        this.dispose();
        //  Main_Frame main_Frame = new Main_Frame();
          abdo_Game_model.dispose();

           friend_requests_frame Friend_requests_frame = new friend_requests_frame();
           Friend_frame friend_frame = new Friend_frame();
           Display_Data_Frame display_Data_Frame = new Display_Data_Frame();
           Main_Frame main_Frame = new Main_Frame();
            
           main_Frame.get_display_data_object(display_Data_Frame);

           Friend_requests_frame.get_main_frame(main_Frame);
           Friend_requests_frame.get_display_data_frame(display_Data_Frame);

           friend_frame.get_main_frame(main_Frame);
           friend_frame.get_display_data_frame(display_Data_Frame);

           display_Data_Frame.get_main_frame(main_Frame);
           display_Data_Frame.get_friend_request_frame(Friend_requests_frame);
           display_Data_Frame.get_friend_frame(friend_frame);
   
       } 
    }   


}
