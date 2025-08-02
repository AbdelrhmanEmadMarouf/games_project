

import java.awt.Color;
import java.awt.Font;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;
import javax.swing.JRadioButton;
import javax.swing.JTextField;
import javax.swing.SwingConstants;

public class login extends JFrame implements MouseListener {


        ImageIcon background = new ImageIcon("gamin_background3.png");
        JTextField email ;
        JPasswordField Pass ;
        JRadioButton new_account;
        String username , password ; 
        JButton Submit ;
        JLabel Exit;
        
        static  ArrayList <User_Date> user_dates_arraylist = new ArrayList<>();
        static int indx_of_current_account =0;
        
        /* 
        add_friend_frame add_Friend_frame ;
        Display_Data_Frame display_Data_Frame ;
        Friend_frame friend_frame ;
        friend_requests_frame friend_Requests_frame ;
        Main_Frame main_Frame ;
        New_Acc new_acc;
        */       

        login(){
      
         Read_from_file f = new Read_from_file();
      
         //!-----------------------------------------------


        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLayout(null);
        this.setExtendedState(JFrame.MAXIMIZED_BOTH);
        this.setUndecorated(true);


        //!-----------------------------------------------
        
        JLabel label_background = new JLabel();
        label_background.setIcon(background);
        label_background.setBounds(0,0,800,600);   
        label_background.setLayout(null);     
        this.setContentPane(label_background);
        
        //!-----------------------------------------------
        
        Exit = new JLabel("Exit");
        Exit.addMouseListener(this);
        Exit.setBounds(30,50,300,100);
        Exit.setFont(new Font("Arial",Font.BOLD,100));
        Exit.setForeground(Color.yellow);
        label_background.add(Exit);
        
        //!-----------------------------------------------
        
        JLabel Titel = new JLabel("تسجيل الدخول");
        Titel.setBounds(580,50,500,100);
        Titel.setFont(new Font("Arial",Font.BOLD,100));
        Titel.setForeground(Color.yellow);
        label_background.add(Titel);
        
        
        //!-----------------------------------------------


        JLabel email_JLabel = new JLabel("Email");
        email_JLabel.setFont(new Font("Arial",Font.BOLD,60));
        email_JLabel.setForeground(Color.yellow);
        email_JLabel.setBounds(100,255,420,140);
        label_background.add(email_JLabel);


        //!-----------------------------------------------
        
        email = new JTextField();
        email.setBounds(370,300,500,50);
        email.setFont(new Font("Arial",Font.BOLD,30));
        label_background.add(email);
        
        
        //!-----------------------------------------------
        
        
        JLabel Pass_JLabel = new JLabel("Password");
        Pass_JLabel.setFont(new Font("Arial",Font.BOLD,52));
        Pass_JLabel.setForeground(Color.yellow);
        Pass_JLabel.setBounds(100,335,400,140);
        label_background.add(Pass_JLabel);


        //!-----------------------------------------------
        
        Pass = new JPasswordField();
        Pass.setBounds(370,380,500,50);
        Pass.setFont(new Font("Arial",Font.BOLD,30));
        label_background.add(Pass);

        
        //!-----------------------------------------------
        
        new_account = new JRadioButton("New Account");
        new_account.setBounds(640,440,300,40);
        new_account.setFont(new Font("Arial",Font.BOLD,30));
        new_account.setForeground(Color.yellow);
        new_account.setOpaque(false);
        new_account.setFocusable(false);
        new_account.setHorizontalTextPosition(SwingConstants.LEFT);
        new_account.addMouseListener(this);
        label_background.add(new_account);
        
        
        //!-----------------------------------------------
        
        
        Submit = new JButton("Submit");
        Submit.setBounds(470,500,300,50);
        Submit.setFont(new Font("Arial",Font.BOLD,35));
        Submit.addMouseListener(this);
        Submit.setFocusable(false);
        label_background.add(Submit);
        
        //!-----------------------------------------------

        this.setLocationRelativeTo(null);
        this.setVisible(true);
    }


        private int check_email(String email){

              for(int i=0 ; i<user_dates_arraylist.size() ; i++){

                     if(email.equals(user_dates_arraylist.get(i).getEmail())){

                               return i;
                }

              }

              return -1;
           }

           /* 
        public void get_another_frames( add_friend_frame add_Friend_frame , Display_Data_Frame display_Data_Frame ,
                                       Friend_frame friend_frame , friend_requests_frame friend_Requests_frame , Main_Frame main_Frame  , New_Acc new_acc ){
         

        this.add_Friend_frame = add_Friend_frame ;
        this.display_Data_Frame = display_Data_Frame ;
        this.friend_frame = friend_frame ;
        this. friend_Requests_frame = friend_Requests_frame ;
        this.main_Frame = main_Frame ;
        this.new_acc = new_acc ;
   
        }   
        */

    @Override
    public void mouseClicked(MouseEvent e) {


              if(e.getSource()==new_account){
           this.dispose();
           New_Acc new_Acc = new New_Acc();    
                                    
          //   new_acc.setVisible(true);
          //   New_Acc new_Acc = new New_Acc();
          //   new_Acc.get_login_object(this);
             }else if(e.getSource()==Submit){

                       if(this.check_email(this.email.getText())!=-1){
            
              
             if(user_dates_arraylist.get(this.check_email(this.email.getText())).getPassword().equals(Pass.getText())){
             welcom_sounds();
           indx_of_current_account=this.check_email(this.email.getText());
           this.dispose();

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
           

               //      Main_Frame main_Frame = new Main_Frame();
               //      main_Frame.get_login_object(this);
                  //   this.setVisible(false);
                       
                                       }else{
                                                   wrong_sounds();
                                                  JOptionPane.showOptionDialog(
                                                  null,
                                                  "Wrong Password",
                                                  null,
                                                  JOptionPane.DEFAULT_OPTION,
                                                  JOptionPane.ERROR_MESSAGE,
                                                  null,
                                                  null,
                                                  0);
                                       }
                
                
                                  }else{
                                         wrong_sounds();
                                         JOptionPane.showOptionDialog(
                                         null,
                                         "This E-mail Is Not Avilable ",
                                         null,
                                         JOptionPane.DEFAULT_OPTION,
                                         JOptionPane.ERROR_MESSAGE,
                                         null,
                                         null,
                                         0);
                                     }


                     }else if(e.getSource()==Exit){
                           System.exit(0);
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
       if(e.getSource()==Exit){
         Exit.setForeground(Color.red);
       }
    }


    @Override
    public void mouseExited(MouseEvent e) {
      if(e.getSource()==Exit){
         Exit.setForeground(Color.yellow);
       }
    }


     static  public void correct_sounds(){
      File file = new File("correct_sound.wav");

     
        AudioInputStream audioStream = null;
        try {
          audioStream = AudioSystem.getAudioInputStream(file);
        } catch (UnsupportedAudioFileException | IOException e) {
          e.printStackTrace();
        }
     
   
      
        Clip clip = null;
        try {
          clip = AudioSystem.getClip();
        } catch (LineUnavailableException e) {
          e.printStackTrace();
        }
   

         try {
          clip.open(audioStream);
        } catch (LineUnavailableException | IOException e) {
          e.printStackTrace();
        }

        clip.start();

   }

        static  public void wrong_sounds(){
      File file = new File("wrong-47985.wav");

     
        AudioInputStream audioStream = null;
        try {
          audioStream = AudioSystem.getAudioInputStream(file);
        } catch (UnsupportedAudioFileException | IOException e) {
          e.printStackTrace();
        }
     
   
      
        Clip clip = null;
        try {
          clip = AudioSystem.getClip();
        } catch (LineUnavailableException e) {
          e.printStackTrace();
        }
   

         try {
          clip.open(audioStream);
        } catch (LineUnavailableException | IOException e) {
          e.printStackTrace();
        }

        clip.start();

   }

    static  public void welcom_sounds(){
      File file = new File("welcom.wav");

     
        AudioInputStream audioStream = null;
        try {
          audioStream = AudioSystem.getAudioInputStream(file);
        } catch (UnsupportedAudioFileException | IOException e) {
          e.printStackTrace();
        }
     
   
      
        Clip clip = null;
        try {
          clip = AudioSystem.getClip();
        } catch (LineUnavailableException e) {
          e.printStackTrace();
        }
   

         try {
          clip.open(audioStream);
        } catch (LineUnavailableException | IOException e) {
          e.printStackTrace();
        }

        clip.start();

   }

}



