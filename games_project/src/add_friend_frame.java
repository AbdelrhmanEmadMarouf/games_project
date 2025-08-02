import java.awt.Color;
import java.awt.Font;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.io.File;
import java.io.IOException;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;

public class add_friend_frame extends JFrame implements MouseListener {
  
      ImageIcon backfround_iamge = new ImageIcon("backfround12.jpg");
      ImageIcon friendIcon = new ImageIcon("usericon.png");
      ImageIcon SorryIcon = new ImageIcon("sorry_icon2.png");
      ImageIcon TrueIcon = new ImageIcon("truecon.png");
      JLabel background ;
      JLabel friendIcon_label ;
      JLabel friendIcon_label_text ;
      JLabel Not_found_message ;
      JLabel Sorry_Label ;
      JLabel True_Label ;
      JLabel warning_label2;
         
      JTextField searchField ;
      JButton Search_button;
      JButton add_button;
      JCheckBox checkBox ;


      static  String student_id_that_wnant_to_add=null;


      /* 
      Display_Data_Frame display_Data_Frame ;
      Friend_frame friend_frame ;
      friend_requests_frame friend_Requests_frame ;
      login loggin;
      New_Acc new_acc;
      Main_Frame main_Frame ;
      */
   
    add_friend_frame(){

         this.setSize(500,400);
         this.setResizable(false);

         //!--------------------------------------------------
         
         background = new JLabel();
         background.setLayout(null);
         background.setIcon(backfround_iamge);
         this.add(background);
         

         //!--------------------------------------------------
         
         
         JLabel titel = new JLabel("Add Friend");
         titel.setBounds(100,10,400,50);
         titel.setForeground(new Color(204,204,0));
         titel.setFont(new Font("Arial",Font.BOLD,50));
         background.add(titel);
         


         //!--------------------------------------------------
         
         
         JLabel titel2 = new JLabel("Enter your friend ID");
         titel2.setBounds(30,80,400,50);
         titel2.setForeground(Color.black);
         titel2.setFont(new Font("Arial",Font.BOLD,30));
         background.add(titel2);
         


         //!--------------------------------------------------
         
         
         searchField = new JTextField();
         searchField.setBounds(30,130,300,30);
         searchField.setFont(new Font("Arial",Font.BOLD,20));
         background.add(searchField);


         //!--------------------------------------------------
         
         
         
         Search_button = new JButton("Search");
         Search_button.addMouseListener(this);
         Search_button.setBounds(350,130,110,30);
         Search_button.setFocusable(false);
         Search_button.setFont(new Font("Arial",Font.BOLD,20));
         background.add(Search_button);
         


         //!--------------------------------------------------
         
         
         
         friendIcon_label = new JLabel();
         friendIcon_label.setIcon(friendIcon);
         friendIcon_label.setBounds(30,200,100,100);
         background.add(friendIcon_label);
         friendIcon_label.setVisible(false);
         
         friendIcon_label_text = new JLabel("Abdelrhman Emad");
         friendIcon_label_text.setForeground(Color.black);
         friendIcon_label_text.setFont(new Font("Arial",Font.BOLD,30));
         friendIcon_label_text.setBounds(150,200,300,100);
         background.add(friendIcon_label_text);
         friendIcon_label_text.setVisible(false);
         


         //!--------------------------------------------------
         
         
         
         warning_label2 = new JLabel("Request is sended");
         warning_label2.setForeground(Color.red);
         warning_label2.setFont(new Font("Arial",Font.BOLD,30));
         warning_label2.setBounds(150,260,350,100);
         background.add(warning_label2);
         warning_label2.setVisible(false);
         


         //!--------------------------------------------------
         
         
         
         add_button = new JButton("Add");
         add_button.addMouseListener(this);
         add_button.setFocusable(false);
         add_button.setFont(new Font("Arial",Font.BOLD,30));
         add_button.setBounds(200,300,120,30);
         background.add(add_button);
         add_button.setVisible(false);
         


         //!--------------------------------------------------
         
         
         
         Not_found_message = new JLabel("ID Isn't Available");
         Not_found_message.setForeground(new Color(255,51,51));
         Not_found_message.setFont(new Font("Arial",Font.BOLD,40));
         Not_found_message.setBounds(150,235,450,40);
         background.add(Not_found_message);
         Not_found_message.setVisible(false);
         


         //!--------------------------------------------------
         
         
         
         Sorry_Label  = new JLabel() ;
         Sorry_Label.setIcon(SorryIcon);
         Sorry_Label.setBounds(30,200,100,100);
         background.add(Sorry_Label);
         Sorry_Label.setVisible(false);
         



         //!--------------------------------------------------
         
         
         
         True_Label  = new JLabel() ;
         True_Label.setIcon(TrueIcon);
         True_Label.setBounds(230,280,70,70);
         background.add(True_Label);
         True_Label.setVisible(false);



         //!--------------------------------------------------
         


         this.setVisible(true);
         this.setLocationRelativeTo(null);
    }


        private int Search_about_friend (int n){


                   for(int i=0 ; i<login.user_dates_arraylist.size() ; i++){

                          if(i==n) {

                                return n;

                               }
                   }

                   return -1;
       }
   
          /* 
       public void get_another_frames( Friend_frame friend_frame , Display_Data_Frame display_Data_Frame ,
                                       Main_Frame main_Frame , friend_requests_frame friend_Requests_frame , login l , New_Acc new_acc ){
         

        this.main_Frame = main_Frame ;
        this.display_Data_Frame = display_Data_Frame ;
        this.friend_frame = friend_frame ;
        this. friend_Requests_frame = friend_Requests_frame ;
        this.new_acc = new_acc ;
        this.loggin=l; ;
   
        }  
           */

    @Override
    public void mouseClicked(MouseEvent e) { 


               if(e.getSource()==Search_button){

            
                if(this.Search_about_friend(Integer.parseInt(searchField.getText()))==-1){
 
                  login.wrong_sounds();
                  this.warning_label2.setVisible(false);
                  
                  Sorry_Label.setVisible(true);
                  Not_found_message.setVisible(true);
                  
                  friendIcon_label.setVisible(false); ;
                  friendIcon_label_text.setVisible(false); 
                  True_Label.setVisible(false);
                  
                  
                }else{
                  
                    Main_Frame.button_sounds();
                    friendIcon_label_text.setText(login.user_dates_arraylist.get(this.Search_about_friend(Integer.parseInt(searchField.getText()))).getName());

                    Sorry_Label.setVisible(false);
                    Not_found_message.setVisible(false);

                    friendIcon_label.setVisible(true); ;
                    friendIcon_label_text.setVisible(true); 
                    True_Label.setVisible(false);
 
                  if(Write_in_file.frequancy_map_of_friend_requestes.containsKey(searchField.getText())) {

                   this.warning_label2.setVisible(true);

                  }else{


                   this.warning_label2.setVisible(false);
                   add_button.setVisible(true);

                  }

             
         }  

           }else if(e.getSource()==add_button){

             Request_sounds();
             Write_in_file.action_from_add_frirnd_frame=true; 

             Sorry_Label.setVisible(false);
            Not_found_message.setVisible(false);

            friendIcon_label.setVisible(true); ;
            friendIcon_label_text.setVisible(true); 

            add_button.setVisible(false);
            True_Label.setVisible(true);    

            student_id_that_wnant_to_add=searchField.getText();

           if(Write_in_file.frequancy_map_of_friend_requestes.containsKey(student_id_that_wnant_to_add)) {
               return;
           }

            String new_line =  Write_in_file.return_Line_to_file_after_added_friend_request(student_id_that_wnant_to_add); /*/ */
            Write_in_file.update_user_data_in_file(new_line,0,false);
                     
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


       public void Request_sounds(){
      File file = new File("request_is_sended.wav");

     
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
