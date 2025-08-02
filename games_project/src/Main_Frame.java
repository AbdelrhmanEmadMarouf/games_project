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
import javax.swing.JLabel;
import javax.swing.JPanel;





public class Main_Frame extends ModelFrame implements MouseListener {

//!---------------------------------
JLabel maintitel ;
//*  the label that we will write on it  the titel

 JPanel game1_panel ;
 //* the panel that will responsible for game1
 JPanel game2_panel ;
 //* the panel that will responsible for game2
 JPanel game3_panel ;
 //* the panel that will responsible for game3
 JPanel game4_panel ;
 //* the panel that will responsible for game4
 JPanel game5_panel ;
 //* the panel that will responsible for game5


 ImageIcon button_image = new ImageIcon("buttom_design.jpg");
 ImageIcon button_image2 = new ImageIcon("button_design2.jpg");
 

 ImageIcon accountIcon = new ImageIcon("account_icon.png");
 JLabel accountIconLabel ;
 JLabel accountIcon_text_Label ;

 JLabel button_image_label1 ;
 JLabel button_image_label2 ;
 JLabel button_image_label3 ;
 JLabel button_image_label4 ;
 JLabel button_image_label5 ;
 JLabel button_image_label6 ;
 JLabel button_image_label7 ;

 JLabel general_label ;
 JLabel Islamic_label ;

 JLabel Text_on_Game1 ;
 JLabel Text_on_Game2 ;
 JLabel Text_on_Game3 ;
 JLabel Text_on_Game4 ;
 JLabel Text_on_Game5 ;
 JLabel Text_on_Game6 ;
 JLabel Text_on_Game7 ;
 JLabel general_text ;
 JLabel Islamic_text ;

 JLabel right_arrow;
 JLabel left_arrow;
 ImageIcon right_arrow_image = new ImageIcon("arrow-removebg-preview.png");
 ImageIcon left_arrow_image = new ImageIcon("left_arrow.png");




  add_friend_frame add_Friend_frame ;
  Display_Data_Frame display_Data_Frame ;
  Friend_frame friend_frame ;
  friend_requests_frame friend_Requests_frame ;
  login loggin;
  
 
  

 //* the label that will we add image on it then add label on the panel
//!---------------------------------


Main_Frame(){
//!-------------------------------------------------------------         
       super(); //*  Call ModelFrame Constructor

//!-------------------------------------------------------------  
//*                 Main Titel

  maintitel = new JLabel("الصفحة الرئيسية");
  maintitel.setBounds(575,35,550,100);
  maintitel.setForeground(Color.WHITE);
  maintitel.setFont(new Font ("Amiri",Font.BOLD,90));
  super.backgroundLabel.add(maintitel);
  //!-------------------------------------------------------------         
  //*                 Button image label 
  
  button_image_label1 = new JLabel();
  button_image_label1.addMouseListener(this);
  button_image_label1.setBounds(1000,150,500,130);
  button_image_label1.setIcon(button_image);
  button_image_label1.setLayout(null);
  
  
  //*                 Button image labe2 
  
    button_image_label2 = new JLabel();
    button_image_label2.addMouseListener(this);
    button_image_label2.setBounds(1000,285,500,130);
    button_image_label2.setIcon(button_image);
    button_image_label2.setLayout(null);
    super.backgroundLabel.add(button_image_label2);
    
    //*                 Button image labe3 
    
    button_image_label3 = new JLabel();
    button_image_label3.addMouseListener(this);
    button_image_label3.setBounds(1000,420,500,130);
    button_image_label3.setIcon(button_image);
    button_image_label3.setLayout(null);
    super.backgroundLabel.add(button_image_label3);
    
    //*                 Button image labe4 
    
    button_image_label4 = new JLabel();
    button_image_label4.addMouseListener(this);
    button_image_label4.setBounds(1000,560,500,130);
    button_image_label4.setIcon(button_image);
    button_image_label4.setLayout(null);
    super.backgroundLabel.add(button_image_label4);
    
    //*                 Button image labe5 
    
    button_image_label5 = new JLabel();
    button_image_label5.addMouseListener(this);
    button_image_label5.setBounds(1000,700,500,130);
    button_image_label5.setIcon(button_image);
    button_image_label5.setLayout(null);
    super.backgroundLabel.add(button_image_label5);
    
    
    button_image_label6 = new JLabel();
    button_image_label6.addMouseListener(this);
    button_image_label6.setBounds(1000,150,500,130);
    button_image_label6.setIcon(button_image);
    button_image_label6.setLayout(null);
    super.backgroundLabel.add(button_image_label6);


    button_image_label7 = new JLabel();
    button_image_label7.addMouseListener(this);
    button_image_label7.setBounds(1000,285,500,130);
    button_image_label7.setIcon(button_image);
    button_image_label7.setLayout(null);
    super.backgroundLabel.add(button_image_label7);


  
  general_label = new JLabel();
  general_label.addMouseListener(this);
  general_label.setBounds(500,150,500,130);
  general_label.setIcon(button_image2);
  general_label.setLayout(null);
  general_label.setVisible(false);
  super.backgroundLabel.add(general_label);

  Islamic_label = new JLabel();
  Islamic_label.addMouseListener(this);
  Islamic_label.setBounds(500,300,500,130);
  Islamic_label.setIcon(button_image2);
  Islamic_label.setLayout(null);
  Islamic_label.setVisible(false);
  super.backgroundLabel.add(Islamic_label);
   
  Text_on_Game1 = new JLabel(" من سيربح المليون");
  Text_on_Game1.setBounds(78,0,450,120);
  Text_on_Game1.setForeground(Color.white);
  Text_on_Game1.setFont(new Font ("Arial",Font.BOLD,52));
  button_image_label1.add(Text_on_Game1);
  super.backgroundLabel.add(button_image_label1);


  Text_on_Game2 = new JLabel("لعبة الطائر");
  Text_on_Game2.setBounds(120,0,450,120);
  Text_on_Game2.setForeground(Color.white);
  Text_on_Game2.setFont(new Font ("Arial",Font.BOLD,52));
  button_image_label2.add(Text_on_Game2);
  super.backgroundLabel.add(button_image_label2);


  Text_on_Game3 = new JLabel("لعبة تكسير الطوب");
  Text_on_Game3.setBounds(100,0,450,120);
  Text_on_Game3.setForeground(Color.white);
  Text_on_Game3.setFont(new Font ("Arial",Font.BOLD,52));
  button_image_label3.add(Text_on_Game3);
  super.backgroundLabel.add(button_image_label3);

  Text_on_Game4 = new JLabel("لعبة الثعبان");
  Text_on_Game4.setBounds(120,0,450,120);
  Text_on_Game4.setForeground(Color.white);
  Text_on_Game4.setFont(new Font ("Arial",Font.BOLD,52));
  button_image_label4.add(Text_on_Game4);
  super.backgroundLabel.add(button_image_label4);

  Text_on_Game5 = new JLabel("لعية الشطرنج");
  Text_on_Game5.setBounds(120,0,450,120);
  Text_on_Game5.setForeground(Color.white);
  Text_on_Game5.setFont(new Font ("Arial",Font.BOLD,52));
  button_image_label5.add(Text_on_Game5);
  super.backgroundLabel.add(button_image_label5);


  Text_on_Game6 = new JLabel("باك مان");
  Text_on_Game6.setBounds(120,0,450,120);
  Text_on_Game6.setForeground(Color.white);
  Text_on_Game6.setFont(new Font ("Arial",Font.BOLD,52));
  button_image_label6.add(Text_on_Game6);
  super.backgroundLabel.add(button_image_label6);


  Text_on_Game7 = new JLabel(" X -  O  ");
  Text_on_Game7.setBounds(120,0,450,120);
  Text_on_Game7.setForeground(Color.white);
  Text_on_Game7.setFont(new Font ("Arial",Font.BOLD,52));
  button_image_label7.add(Text_on_Game7);
  super.backgroundLabel.add(button_image_label7);


  general_text = new JLabel("معلومات عامة");
  general_text.setBounds(78,0,450,120);
  general_text.setForeground(Color.white);
  general_text.setFont(new Font ("Arial",Font.BOLD,52));
  general_label.add(general_text);
  super.backgroundLabel.add(general_label);


  Islamic_text = new JLabel("معلومات دينية");
  Islamic_text.setBounds(78,0,450,120);
  Islamic_text.setForeground(Color.white);
  Islamic_text.setFont(new Font ("Arial",Font.BOLD,52));
  Islamic_label.add(Islamic_text);
  super.backgroundLabel.add(Islamic_label);

  
  right_arrow = new JLabel();
  right_arrow.setIcon(right_arrow_image);
  right_arrow.addMouseListener(this);
  right_arrow.setBounds(1200,50,200,70);
  right_arrow.setLayout(null);
  right_arrow.setVisible(true);
  super.backgroundLabel.add(right_arrow);


  left_arrow = new JLabel();
  left_arrow.setIcon(left_arrow_image);
  left_arrow.addMouseListener(this);
  left_arrow.setBounds(1200,50,200,70);
  left_arrow.setLayout(null);
  left_arrow.setVisible(false);
  super.backgroundLabel.add(left_arrow);
  
       //!-------------------------------------------------------------  
        accountIconLabel  = new JLabel();
        accountIconLabel.setIcon(accountIcon);
        accountIconLabel.addMouseListener(this);
        accountIconLabel.setBounds(30,50,100,100);
        super.backgroundLabel.add(accountIconLabel); 
        
        String name = login.user_dates_arraylist.get(login.indx_of_current_account).getName();
        accountIcon_text_Label = new JLabel(name);
        accountIcon_text_Label.setFont(new Font("Arial",Font.BOLD,30));
        accountIcon_text_Label.addMouseListener(this);
        accountIcon_text_Label.setForeground(new Color(204,204,0));
        accountIcon_text_Label.setBounds(150,50,500,100);
        super.backgroundLabel.add(accountIcon_text_Label); 
        


       //!-------------------------------------------------------------  
    super.setVisible(true);
    super.backgroundLabel.revalidate();
    super.backgroundLabel.repaint();
    //*  this code tell java to update the frame after edit anything
  //!-------------------------------------------------------------         
  

      }

      /* 

       public void get_another_frames( add_friend_frame add_Friend_frame , Display_Data_Frame display_Data_Frame ,
                                       Friend_frame friend_frame , friend_requests_frame friend_Requests_frame , login l , New_Acc new_acc ){
         

        this.add_Friend_frame = add_Friend_frame ;
        this.display_Data_Frame = display_Data_Frame ;
        this.friend_frame = friend_frame ;
        this. friend_Requests_frame = friend_Requests_frame ;
        this.new_acc = new_acc ;
        this.loggin=l; ;
   
        }  

        /* 

       public void get_display_data_object(Display_Data_Frame display_Data_Frame ){
        this.display_Data_Frame = display_Data_Frame ;
       } 

        /* 
      public void set_account_name(){

        
        String name = login.user_dates_arraylist.get(login.indx_of_current_account).getName();
        accountIcon_text_Label = new JLabel(name);
        accountIcon_text_Label.setFont(new Font("Arial",Font.BOLD,30));
        accountIcon_text_Label.addMouseListener(this);
        accountIcon_text_Label.setForeground(new Color(204,204,0));
        accountIcon_text_Label.setBounds(150,50,500,100);
        super.backgroundLabel.add(accountIcon_text_Label); 

      }
       */
    public void   get_display_data_object(Display_Data_Frame display_Data_Frame){
           this.display_Data_Frame = display_Data_Frame ;
      }

      @Override
      public void mouseClicked(MouseEvent e) { 

          if(e.getSource()==button_image_label1){
                   button_sounds();
                   general_label.setVisible(true);
                   Islamic_label.setVisible(true);
      
            }else if(e.getSource()==button_image_label2){
                             
                              button_sounds();
                              start started =new start();
      
            } else if(e.getSource()==button_image_label3){
                   this.setVisible(false);          
                  // Loading_Page load = new Loading_Page() ;
                  button_sounds();
                   new MainPage();
                             
      
            } else if(e.getSource()==button_image_label4){
                              button_sounds();
                              startSnake ss = new startSnake();
                             
            }else if(e.getSource()==button_image_label5){
                    button_sounds();
                     new MyFrame();
                     

            }else if(e.getSource()==button_image_label6){

                     button_sounds();
                    start_Pac pac = new start_Pac();

            }else if(e.getSource()==button_image_label7){
                    button_sounds();
                    new framxo() ;
                   

            }else if(e.getSource()==right_arrow){
                button_sounds();
                button_image_label1.setVisible(false);
                button_image_label2.setVisible(false);
                button_image_label3.setVisible(false);
                button_image_label4.setVisible(false);
                button_image_label5.setVisible(false);

                button_image_label6.setVisible(true);
                button_image_label7.setVisible(true);

                left_arrow.setVisible(true);
                right_arrow.setVisible(false);
                     
  
            }else if(e.getSource()==left_arrow){
                   button_sounds();
                button_image_label1.setVisible(true);
                button_image_label2.setVisible(true);
                button_image_label3.setVisible(true);
                button_image_label4.setVisible(true);
                button_image_label5.setVisible(true);

                button_image_label6.setVisible(false);
                button_image_label7.setVisible(false);

                left_arrow.setVisible(false);
                right_arrow.setVisible(true);
                     
  
            }else if(e.getSource()==accountIconLabel || e.getSource()==accountIcon_text_Label ){
                         button_sounds();
                        display_Data_Frame.setVisible(true); 


                   }else if(e.getSource()==general_label){

                       //     Mange_abdo_game mange_abdo_game = new Mange_abdo_game();
                       //     mange_abdo_game.get_abdo_game_model_object(abdo_Game_model);
                       Mange_abdo_game.type_of_questions=1;
                       Abdo_Game_model abdo_Game_model = new Abdo_Game_model();
                        this.dispose();
                        general_label.setVisible(false);
                        Islamic_label.setVisible(false);  

                    //    abdo_Game_model.get_login_object(loggin);
      


                   }else if(e.getSource()==Islamic_label){
                        button_sounds();
                        Mange_abdo_game.type_of_questions=2;
                        Abdo_Game_model abdo_Game_model = new Abdo_Game_model();

                        
                        this.dispose();
                        general_label.setVisible(false);
                        Islamic_label.setVisible(false);  

                     //   abdo_Game_model.get_login_object(loggin);
    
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


                if(e.getSource()==accountIconLabel || e.getSource()==accountIcon_text_Label ){

                      accountIcon_text_Label .setForeground(Color.red);

                 }else if(e.getSource()==button_image_label1){

                     Text_on_Game1.setForeground(Color.yellow);

                 }else if(e.getSource()==button_image_label2){

                     Text_on_Game2.setForeground(Color.yellow);

                 }else if(e.getSource()==button_image_label3){

                     Text_on_Game3.setForeground(Color.yellow);

                 }else if(e.getSource()==button_image_label4){

                     Text_on_Game4.setForeground(Color.yellow);

                 }else if(e.getSource()==button_image_label5){

                     Text_on_Game5.setForeground(Color.yellow);

                 }else if(e.getSource()==button_image_label6){

                     Text_on_Game6.setForeground(Color.yellow);

                 }else if(e.getSource()==button_image_label7){

                     Text_on_Game7.setForeground(Color.yellow);

                 }else if(e.getSource()==general_label){

                     general_text.setForeground(Color.yellow);


                }else if(e.getSource()==Islamic_label){

                    Islamic_text.setForeground(Color.yellow);
                }


              } 

    @Override
    public void mouseExited(MouseEvent e) {
        if(e.getSource()==accountIconLabel || e.getSource()==accountIcon_text_Label ){

              accountIcon_text_Label .setForeground(new Color(204,204,0));

        }else if(e.getSource()==button_image_label1){

              Text_on_Game1.setForeground(Color.white);

       }else if(e.getSource()==button_image_label2){

                     Text_on_Game2.setForeground(Color.white);

       }else if(e.getSource()==button_image_label3){

                     Text_on_Game3.setForeground(Color.white);

      }else if(e.getSource()==button_image_label4){

                     Text_on_Game4.setForeground(Color.white);

      }else if(e.getSource()==button_image_label5){

                     Text_on_Game5.setForeground(Color.white);

      }else if(e.getSource()==button_image_label6){

                     Text_on_Game6.setForeground(Color.white);

                 }else if(e.getSource()==button_image_label7){

                     Text_on_Game7.setForeground(Color.white);

                 }else if(e.getSource()==general_label){

              general_text.setForeground(Color.white);


      }else if(e.getSource()==Islamic_label){

             Islamic_text.setForeground(Color.white);

     }
}

        static  public void button_sounds(){
      File file = new File("button-305770.wav");

     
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
  