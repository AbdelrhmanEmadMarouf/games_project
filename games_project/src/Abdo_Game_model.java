import java.awt.Color;
import java.awt.Font;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Random;

import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JProgressBar;
import javax.swing.SwingConstants;
import javax.swing.UIManager;
import javax.sound.sampled.*;  

public class Abdo_Game_model extends ModelFrame implements MouseListener {
      
    //!------------------------------------
     ImageIcon background = new ImageIcon("Mn_Syrbah_frame.jpeg");
     ImageIcon score_image = new ImageIcon("score label.jpeg");
     

    static  JLabel question_Label1 = new JLabel("");
    static  JLabel question_Label2 = new JLabel("");
    static  JLabel question_Label3 = new JLabel("");
    static  JLabel answer1_Label = new JLabel("");
    static  JLabel answer2_Label = new JLabel("");
    static  JLabel answer3_Label = new JLabel("");
    static  JLabel answer4_Label = new JLabel("");
    static  public String correct_ansewr;
    static  JPanel panel_for_answer1 ;
    static  JPanel panel_for_answer2 ;
    static  JPanel panel_for_answer3 ;
    static  JPanel panel_for_answer4 ;
    static JLabel question_number_label;
    static JProgressBar progressbar ;
    static JProgressBar progressbar_time;
    boolean change_panel_color=true;
    static ArrayList<JLabel>progressbar_scile = new ArrayList<>();
    static JLabel SCORE ;
    static JLabel remove_two_choices;
    static JLabel Audience_help;
    static JLabel Skip_question;
    static JLabel left_wrong ;
    static JLabel right_wrong ;
    static JLabel medium_wrong ;
    static JLabel call_friend_wrong ;
     JLabel call_friend ;
    JLabel remove_two_choices_text;
    JLabel Audience_help_text;
    JLabel Skip_question_text;   
    JLabel call_friend_text; 
    static  boolean remove_two_choices_availabe ;
    static  boolean audience_help_available ;
    static  boolean Skip_question_available ;
    static  boolean call_friend_available = true ;
    JLabel audience_choice_for_choice1;
    JLabel audience_choice_for_choice2;
    JLabel audience_choice_for_choice3;
    JLabel audience_choice_for_choice4;
    JLabel  number_of_question1;
    JLabel number_of_question2;
    JLabel number_of_question3;
    JLabel number_of_question4;
    static  JLabel question_time_counter_label;
    static  JLabel question_time_counter_number_label;
    Mange_abdo_game mn_abdo_game ;
    Message_for_close_game_or_retry message_for_close_game_or_retry ;
    login loggin ;
    JLabel username ;

    //!----------------------------
    
    public Abdo_Game_model(){
      super();
      super.backgroundLabel.setIcon(background);


     

         
        panel_for_answer1 = new JPanel() ;
        panel_for_answer1.addMouseListener(this);
        panel_for_answer1.setLayout(null);
        panel_for_answer1.setBounds(100,400,400,100);
        panel_for_answer1.setBackground(Color.black);
        panel_for_answer1.setBorder(BorderFactory.createLineBorder(new Color(102,0,0),5));      
        
        answer1_Label.setBounds(-20,0,400,100);
        answer1_Label.setHorizontalAlignment(SwingConstants.RIGHT);
        answer1_Label.setFont(new Font("Arial",Font.BOLD,35));
        answer1_Label.setForeground(new Color(195,180,180));
        panel_for_answer1.add(answer1_Label);

        backgroundLabel.add(panel_for_answer1);

        panel_for_answer2 = new JPanel() ;
        panel_for_answer2.addMouseListener(this);
        panel_for_answer2.setLayout(null);
        panel_for_answer2.setBounds(100,530,400,100);
        panel_for_answer2.setBackground(Color.black);
        panel_for_answer2.setBorder(BorderFactory.createLineBorder(new Color(102,0,0),5));  
        
        answer2_Label.setBounds(-20,0,400,100);
        answer2_Label.setHorizontalAlignment(SwingConstants.RIGHT);
        answer2_Label.setFont(new Font("Arial",Font.BOLD,35));
        answer2_Label.setForeground(new Color(195,180,180));
        panel_for_answer2.add(answer2_Label);
        
        backgroundLabel.add(panel_for_answer2);

        panel_for_answer3 = new JPanel() ;
        panel_for_answer3.addMouseListener(this);
        panel_for_answer3.setLayout(null);
        panel_for_answer3.setBounds(570,400,400,100);
        panel_for_answer3.setBackground(Color.black);
        panel_for_answer3.setBorder(BorderFactory.createLineBorder(new Color(102,0,0),5));         
        
        answer3_Label.setBounds(-20,0,400,100);
        answer3_Label.setHorizontalAlignment(SwingConstants.RIGHT);
        answer3_Label.setFont(new Font("Arial",Font.BOLD,35));
        answer3_Label.setForeground(new Color(195,180,180));
        panel_for_answer3.add(answer3_Label);
        
        backgroundLabel.add(panel_for_answer3);
 
        panel_for_answer4 = new JPanel() ;
        panel_for_answer4.addMouseListener(this);
        panel_for_answer4.setLayout(null);
        panel_for_answer4.setBounds(570,530,400,100);
        panel_for_answer4.setBackground(Color.black);
        panel_for_answer4.setBorder(BorderFactory.createLineBorder(new Color(102,0,0),5));           
        
        answer4_Label.setBounds(-20,0,400,100);
        answer4_Label.setHorizontalAlignment(SwingConstants.RIGHT);
        answer4_Label.setFont(new Font("Arial",Font.BOLD,35));
        answer4_Label.setForeground(new Color(195,180,180));
        panel_for_answer4.add(answer4_Label);
        
        backgroundLabel.add(panel_for_answer4);

        JPanel panel_for_question = new JPanel() ;
        panel_for_question.setLayout(null);
        panel_for_question.setBounds(135,200,800,180);
        panel_for_question.setBackground(Color.black);
        panel_for_question.setOpaque(false);        

        question_Label1.setBounds(-20,10,800,50);
        question_Label1.setHorizontalAlignment(SwingConstants.RIGHT);
        question_Label1.setFont(new Font("Arial",Font.BOLD,35));
        question_Label1.setForeground(new Color(195,180,180));
        panel_for_question.add(question_Label1);

        question_Label2.setBounds(-20,63,800,50);
        question_Label2.setHorizontalAlignment(SwingConstants.RIGHT);
        question_Label2.setFont(new Font("Arial",Font.BOLD,35));
        question_Label2.setForeground(new Color(195,180,180));
        panel_for_question.add(question_Label2);

        question_Label3.setBounds(-20,120,800,50);
        question_Label3.setHorizontalAlignment(SwingConstants.RIGHT);
        question_Label3.setFont(new Font("Arial",Font.BOLD,35));
        question_Label3.setForeground(new Color(195,180,180));
        panel_for_question.add(question_Label3);

        backgroundLabel.add(panel_for_question);
        
        question_number_label = new JLabel("");
        question_number_label.setForeground(Color.white);
        question_number_label.setFont(new Font("Arial",Font.BOLD,25));
        question_number_label.setBounds(498,117,200,100);
        backgroundLabel.add(question_number_label);
        
   
        UIManager.put("ProgressBar.selectionBackground", Color.white);
        progressbar = new JProgressBar(0,30);
        progressbar.setBounds(1265,210,50,450);
        progressbar.setFont(new Font("Arial",Font.BOLD,30));
        progressbar.setValue(0);
        progressbar.setStringPainted(true); 
        progressbar.setBackground(Color.black);
        progressbar.setForeground(Color.RED);
        progressbar.setOrientation(JProgressBar.VERTICAL);
        backgroundLabel.add(progressbar);
        
        
        progressbar_time = new JProgressBar(0,60);
        progressbar_time.setBackground(Color.black);
        progressbar_time.setBounds(700,770,630,50);
        progressbar_time.setValue(60);
        progressbar_time.setForeground(new Color(0,255,0));
        backgroundLabel.add(progressbar_time);


      make_progressbar_scile("100", 1150, 600);
      make_progressbar_scile("200", 1150, 570);
      make_progressbar_scile("300", 1150, 540);
      make_progressbar_scile("400", 1150, 510);
      make_progressbar_scile("500", 1150, 480);
      make_progressbar_scile("600", 1150, 450);
      make_progressbar_scile("700", 1150, 420);
      make_progressbar_scile("800", 1150, 390);
      make_progressbar_scile("900", 1150, 360);
      make_progressbar_scile("1000", 1150, 330);
      make_progressbar_scile("1100", 1150, 300);
      make_progressbar_scile("1200", 1150, 270);
      make_progressbar_scile("1300", 1150, 240);
      make_progressbar_scile("1400", 1150, 210);
      make_progressbar_scile("1500", 1150, 180);
     
      make_progressbar_scile("1600", 1370, 600);
      make_progressbar_scile("1700", 1370, 570);
      make_progressbar_scile("1800", 1370, 540);
      make_progressbar_scile("1900", 1370, 510);
      make_progressbar_scile("2000", 1370, 480);
      make_progressbar_scile("2100", 1370, 450);
      make_progressbar_scile("2200", 1370, 420);
      make_progressbar_scile("2300", 1370, 390);
      make_progressbar_scile("2400", 1370, 360);
      make_progressbar_scile("2500", 1370, 330);
      make_progressbar_scile("2600", 1370, 300);
      make_progressbar_scile("2700", 1370, 270);
      make_progressbar_scile("2800", 1370, 240);
      make_progressbar_scile("2900", 1370, 210);
      make_progressbar_scile("3000", 1370, 180);
 

        SCORE = new JLabel("Score : ");
        SCORE.setFont(new Font("Arial",Font.BOLD,34));
        SCORE.setForeground(Color.white);
        SCORE.setBounds(1100,30,500,100);
        backgroundLabel.add(SCORE);
        


               
        ImageIcon wrong_icon = new ImageIcon("images-removebg-preview.png");

        left_wrong = new JLabel();
        left_wrong.setIcon(wrong_icon);
        left_wrong.setBounds(40,35,200,100);
        left_wrong.setVisible(false);
        backgroundLabel.add(left_wrong);
        

        medium_wrong = new JLabel();
        medium_wrong.setIcon(wrong_icon);
        medium_wrong.setBounds(300,35,200,100);
        medium_wrong.setVisible(false);
        backgroundLabel.add(medium_wrong);

        right_wrong = new JLabel();
        right_wrong.setIcon(wrong_icon);
        right_wrong.setBounds(560,35,200,100);
        right_wrong.setVisible(false);
        backgroundLabel.add(right_wrong);

        call_friend_wrong = new JLabel();
        call_friend_wrong.setIcon(wrong_icon);
        call_friend_wrong.setBounds(820,35,200,100);
        call_friend_wrong.setVisible(false);
        backgroundLabel.add(call_friend_wrong);

        ImageIcon remove_two_choices_icon = new ImageIcon("left.jpg");
        remove_two_choices = new JLabel();
        remove_two_choices.addMouseListener(this);
        remove_two_choices.setLayout(null);
        remove_two_choices.setIcon(remove_two_choices_icon);
        remove_two_choices.setBounds(20,20,250,120);
        
        remove_two_choices_text = new JLabel(" 50 : 50 ");
        remove_two_choices_text.setFont(new Font("Arial",Font.BOLD,38));
        remove_two_choices_text.setForeground(new Color(200,255,255));
        remove_two_choices_text.setBounds(60,0,250,120);
        remove_two_choices.add(remove_two_choices_text);
        backgroundLabel.add(remove_two_choices);

        ImageIcon Audience_help_icon = new ImageIcon("medium.jpg");
        Audience_help = new JLabel();
        Audience_help.addMouseListener(this);
        Audience_help.setIcon(Audience_help_icon);
        Audience_help.setBounds(280,20,250,120);
        
        Audience_help_text = new JLabel("مساعدة الجمهور");
        Audience_help.addMouseListener(this);
        Audience_help_text.setFont(new Font("Arial",Font.BOLD,28));
        Audience_help_text.setForeground(new Color(200,255,255));
        Audience_help_text.setBounds(50,0,250,120);

        Audience_help.add(Audience_help_text);
        backgroundLabel.add(Audience_help);
        
        ImageIcon Skip_question_icon = new ImageIcon("right.jpg");
        Skip_question = new JLabel();
        Skip_question.addMouseListener(this); 
        Skip_question.setIcon(Skip_question_icon);
        Skip_question.setBounds(540,20,250,120);

        Skip_question_text = new JLabel("تخطي السؤال");
        Skip_question_text.setFont(new Font("Arial",Font.BOLD,28));
        Skip_question_text.setForeground(new Color(200,255,255));
        Skip_question_text.setBounds(65,0,250,120);
        Skip_question.add(Skip_question_text);
        backgroundLabel.add(Skip_question);



       //  ImageIcon Skip_question_icon = new ImageIcon("right.jpg");
        call_friend = new JLabel();
        call_friend.addMouseListener(this); 
        call_friend.setIcon(Skip_question_icon);
        call_friend.setBounds(800,20,250,120);

        call_friend_text = new JLabel("مكالمة صديق");
        call_friend_text.setFont(new Font("Arial",Font.BOLD,28));
        call_friend_text.setForeground(new Color(200,255,255));
        call_friend_text.setBounds(65,0,250,120);
        call_friend.add(call_friend_text);
        backgroundLabel.add(call_friend);
        
        
        JLabel score_label = new JLabel();
        score_label.setIcon(score_image);
        score_label.setBounds(1000,20,600,120);
        backgroundLabel.add(score_label);
        
        
        audience_choice_for_choice1 = new JLabel("1%");
        audience_choice_for_choice1.setFont(new Font("Arial",Font.BOLD,30));
        audience_choice_for_choice1.setBounds(100,330,100,100);
        audience_choice_for_choice1.setForeground(Color.green);
        audience_choice_for_choice1.setVisible(false);
        backgroundLabel.add(audience_choice_for_choice1);

        audience_choice_for_choice3 = new JLabel("3%");
        audience_choice_for_choice3.setFont(new Font("Arial",Font.BOLD,30));
        audience_choice_for_choice3.setBounds(580,330,100,100);
        audience_choice_for_choice3.setForeground(Color.green);
        audience_choice_for_choice3.setVisible(false);
        backgroundLabel.add(audience_choice_for_choice3);

        audience_choice_for_choice4 = new JLabel("4%");
        audience_choice_for_choice4.setFont(new Font("Arial",Font.BOLD,30));
        audience_choice_for_choice4.setBounds(580,465,100,100);
        audience_choice_for_choice4.setForeground(Color.green);
        audience_choice_for_choice4.setVisible(false);
        backgroundLabel.add(audience_choice_for_choice4);
        
        audience_choice_for_choice2 = new JLabel("2%");
        audience_choice_for_choice2.setFont(new Font("Arial",Font.BOLD,30));
        audience_choice_for_choice2.setBounds(100,465,100,100);
        audience_choice_for_choice2.setForeground(Color.green);
        audience_choice_for_choice2.setVisible(false);
        backgroundLabel.add(audience_choice_for_choice2);


        number_of_question1 = new JLabel("1");
        number_of_question1.setFont(new Font("Arial",Font.BOLD,30));
        number_of_question1.setBounds(100,330,100,100);
        number_of_question1.setForeground(Color.white);
        number_of_question1.setVisible(false);
        backgroundLabel.add(number_of_question1);

        number_of_question3 = new JLabel("3");
        number_of_question3.setFont(new Font("Arial",Font.BOLD,30));
        number_of_question3.setBounds(580,330,100,100);
        number_of_question3.setForeground(Color.white);
        number_of_question3.setVisible(false);
        backgroundLabel.add(number_of_question3);

        number_of_question4 = new JLabel("4");
        number_of_question4.setFont(new Font("Arial",Font.BOLD,30));
        number_of_question4.setBounds(580,465,100,100);
        number_of_question4.setForeground(Color.white);
        number_of_question4.setVisible(false);
        backgroundLabel.add(number_of_question4);
        
        number_of_question2 = new JLabel("2");
        number_of_question2.setFont(new Font("Arial",Font.BOLD,30));
        number_of_question2.setBounds(100,465,100,100);
        number_of_question2.setForeground(Color.white);
        number_of_question2.setVisible(false);
        backgroundLabel.add(number_of_question2);


 
        question_time_counter_label = new JLabel();
        question_time_counter_label.setLayout(null);
        question_time_counter_label.setIcon(Mange_abdo_game.green_counter_image);
        question_time_counter_label.setBounds(1350,740,100,100);
        backgroundLabel.add(question_time_counter_label);
        
        question_time_counter_number_label = new JLabel("60");
        question_time_counter_number_label.setBounds(33,0,100,100);
        question_time_counter_number_label.setForeground(new Color(0,255,0));
        question_time_counter_number_label.setFont(new Font("Arial",Font.BOLD,30));
        question_time_counter_label.add(question_time_counter_number_label);
        
        username = new JLabel(login.user_dates_arraylist.get(login.indx_of_current_account).getName());
        username.setFont(new Font("Arial",Font.BOLD,35));
        username.setForeground(Color.white);
        username.setBounds(100,745,400,100);
        backgroundLabel.add(username);
        
         JLabel progress_score = new JLabel("Progress");
        progress_score.setFont(new Font("Arial",Font.BOLD,20));
        progress_score.setForeground(Color.white);
        progress_score.setBounds(1243,114,400,100);
        backgroundLabel.add(progress_score);
        
 
         Mange_abdo_game mange_Abdo_game = new Mange_abdo_game();
         message_for_close_game_or_retry = new Message_for_close_game_or_retry();
         this.get_mange_abdo_game_object(mange_Abdo_game);
         this.message_for_close_game_or_retry.get_mange_abdo_game_object(mange_Abdo_game);
         this.mn_abdo_game.get_message_object(this.message_for_close_game_or_retry);
         mange_Abdo_game.get_abdo_game_model_object(this);
       
        this.repaint();
     
    }


     
     public void get_login_object(login l){
      this.loggin = l;
     }


      public void action_performed_when_remove_two_choices(){
             if(remove_two_choices_availabe){

             int ans = Integer.parseInt(correct_ansewr);
            Random rand = new Random();
            int n1 = rand.nextInt(4)+1;
            int n2 = rand.nextInt(4)+1;

              while( n1==ans || n2==ans || n1==n2 ) {

             n1 = rand.nextInt(4)+1;
             n2 = rand.nextInt(4)+1;

              }

              if(n1==1 || n2==1){
                  answer1_Label.setVisible(false);
              }
              if(n1==2 || n2==2){
                answer2_Label.setVisible(false);
              }
              if(n1==3 || n2==3){
                answer3_Label.setVisible(false);
              }
              if(n1==4 || n2==4){
                answer4_Label.setVisible(false);
              }

              left_wrong.setVisible(true);
            }
      }

      public void action_performed_audience_help(){
      
        if(!audience_help_available) return;
          
         this.audience_choice_for_choice1.setVisible(true);
         this.audience_choice_for_choice2.setVisible(true);
         this.audience_choice_for_choice3.setVisible(true);
         this.audience_choice_for_choice4.setVisible(true);

         Random rand = new Random();
         int q1 = rand.nextInt(100)+1;
         int q2 = rand.nextInt(100)+1;
         int q3 = rand.nextInt(100)+1;
         int q4 = rand.nextInt(100)+1;
           
         if(correct_ansewr.equals("1")){

            while(  !(q1>q2 && q1>q3 && q1>q4) || q1+q2+q3+q4!=100){
               q1 = rand.nextInt(100)+1;
               q2 = rand.nextInt(100)+1;
               q3 = rand.nextInt(100)+1;
               q4 = rand.nextInt(100)+1;
               } 

         }else if(correct_ansewr.equals("2")){

          while(  !(q2>q1 && q2>q3 && q2>q4) || q1+q2+q3+q4!=100){
            q1 = rand.nextInt(100)+1;
            q2 = rand.nextInt(100)+1;
            q3 = rand.nextInt(100)+1;
            q4 = rand.nextInt(100)+1;
            } 
           

         }else if(correct_ansewr.equals("3")){
            
          while(  !(q3>q1 && q3>q2 && q3>q4) || q1+q2+q3+q4!=100){
            q1 = rand.nextInt(100)+1;
            q2 = rand.nextInt(100)+1;
            q3 = rand.nextInt(100)+1;
            q4 = rand.nextInt(100)+1;
            } 

         }else if(correct_ansewr.equals("4")){

          while(  !(q4>q1 && q4>q2 && q4>q3) || q1+q2+q3+q4!=100){
            q1 = rand.nextInt(100)+1;
            q2 = rand.nextInt(100)+1;
            q3 = rand.nextInt(100)+1;
            q4 = rand.nextInt(100)+1;
            }   


         }
    
         audience_choice_for_choice1.setText(String.valueOf(q1)+" %");
         audience_choice_for_choice2.setText(String.valueOf(q2)+" %");
         audience_choice_for_choice3.setText(String.valueOf(q3)+" %");
         audience_choice_for_choice4.setText(String.valueOf(q4)+" %");
         medium_wrong.setVisible(true);
         audience_help_available = false;
        }

      public void action_performed_when_skip_question(){

        if(!Skip_question_available) return;
         Skip_question_available=false;
        right_wrong.setVisible(true);
        change_panel_color =true;
        this.return_all_panels_black();
        this.hide_audience_choices_and_number_question();
        mn_abdo_game.generate_questions(true);

      }

      public void action_performed_when_call_friend(){
      
        if(!call_friend_available) return;
          
         this.number_of_question1 .setVisible(true);
         this.number_of_question2.setVisible(true);
         this.number_of_question3.setVisible(true);
         this.number_of_question4.setVisible(true);

         Random rand = new Random() ;
         int n = rand.nextInt(2)+1;
        
           
         if(correct_ansewr.equals("1")){
          if(n==1)
           Abdo_answer1();
           else
            MO_Ibrahim_answer1();

         }else if(correct_ansewr.equals("2")){

            if(n==1)
           Abdo_answer2();
           else
            MO_Ibrahim_answer2();

         }else if(correct_ansewr.equals("3")){
            
         
           if(n==1)
           Abdo_answer3();
           else
            MO_Ibrahim_answer3();

         }else if(correct_ansewr.equals("4")){

           if(n==1)
           Abdo_answer4();
           else
            MO_Ibrahim_answer4();

         }

        call_friend_wrong.setVisible(true);
        call_friend_available=false;

      } 


      public void hide_audience_choices_and_number_question(){
        this.audience_choice_for_choice1.setVisible(false);
        this.audience_choice_for_choice2.setVisible(false);
        this.audience_choice_for_choice3.setVisible(false);
        this.audience_choice_for_choice4.setVisible(false);

         this.number_of_question1 .setVisible(false);
         this.number_of_question2.setVisible(false);
         this.number_of_question3.setVisible(false);
         this.number_of_question4.setVisible(false);


      }  



      public void appear_all_anserws(){
        answer1_Label.setVisible(true);
        answer2_Label.setVisible(true);
        answer3_Label.setVisible(true);
        answer4_Label.setVisible(true);
      }
  
      static public void reset_progressbar_scale_to_white(){
          for(JLabel label : progressbar_scile){
             label.setForeground(Color.WHITE);
          }
    }
      
     
       public void make_progressbar_scile(String val , int x , int y){
        JLabel bar = new JLabel(val);
        bar.setForeground(Color.white);
        bar.setFont(new Font("Arial",Font.BOLD,25));
        bar.setBounds(x,y,150,100);
        backgroundLabel.add(bar); 
        progressbar_scile.add(bar);
       }
  
   

       public void appear_correct_answer(){
       
        switch (correct_ansewr) {
         case "1":   Abdo_Game_model.panel_for_answer1.setBackground(new Color(0,204,0));
           break;

         case "2":   Abdo_Game_model.panel_for_answer2.setBackground(new Color(0,204,0));
           break;

         case "3":   Abdo_Game_model.panel_for_answer3.setBackground(new Color(0,204,0));
           break;

         case "4":   Abdo_Game_model.panel_for_answer4.setBackground(new Color(0,204,0));
           break;
        }
       
        }

       public void get_mange_abdo_game_object(Mange_abdo_game mn_abdo_game){
          this.mn_abdo_game = mn_abdo_game;
       }

       public void return_all_panels_black(){
        panel_for_answer1.setBackground(Color.black);
        panel_for_answer2.setBackground(Color.black);
        panel_for_answer3.setBackground(Color.black);
        panel_for_answer4.setBackground(Color.black);
        answer1_Label.setForeground(Color.white);
        answer2_Label.setForeground(Color.white);
        answer3_Label.setForeground(Color.white);
        answer4_Label.setForeground(Color.white);
        this.appear_all_anserws();
      }

    public void return_ans_to_mange(boolean answer_case ){
        if (answer_case) {
            new Thread(() -> {
                try {
                    this.right_sound();
                    Thread.sleep(3000); 
                    change_panel_color =true;
                    this.return_all_panels_black();
                    this.hide_audience_choices_and_number_question();
                    mn_abdo_game.generate_questions(true);
                } catch (InterruptedException ex) {
                    ex.printStackTrace();
                }
            }).start();
         } else {
            new Thread(() -> {
                try {
                    this.appear_correct_answer();
                    this.wrong_sound();
                    Thread.sleep(5000); 
                    this.return_all_panels_black();
                    this.hide_audience_choices_and_number_question();
                    change_panel_color =true;
                    Message_for_close_game_or_retry message_for_close_game_or_retry = new Message_for_close_game_or_retry();
                    message_for_close_game_or_retry.get_abdo_game_model_object(this);
                    message_for_close_game_or_retry.setVisible(true);
                    mn_abdo_game.generate_questions(false);
                } catch (InterruptedException ex) {
                    ex.printStackTrace();
                }
            }).start();  
          }

       }
    @Override
    public void mouseClicked(MouseEvent e) {
        if(change_panel_color){

     if(e.getSource()==panel_for_answer1){
        if(correct_ansewr.equals("1")){

            panel_for_answer1.setBackground(new Color(0,204,0));  
            return_ans_to_mange(true);       
            change_panel_color =false;

        }else{

            panel_for_answer1.setBackground(new Color(204,0,0));;
            return_ans_to_mange(false); 
            change_panel_color =false;
            
        }
    }else if(e.getSource()==panel_for_answer2){
;

        if(correct_ansewr.equals("2")){

            return_ans_to_mange(true); 
            change_panel_color =false;
            panel_for_answer2.setBackground(new Color(0,204,0));

        }else{


           panel_for_answer2.setBackground(new Color(204,0,0));
           return_ans_to_mange(false); 
           change_panel_color =false;

        }

    }else if(e.getSource()==panel_for_answer3){

        if(correct_ansewr.equals("3")){
            
            panel_for_answer3.setBackground(new Color(0,204,0));
            return_ans_to_mange(true); 
            change_panel_color =false;


        }else{


            panel_for_answer3.setBackground(new Color(204,0,0));
            return_ans_to_mange(false); 
            change_panel_color =false;


           }   
    }else if(e.getSource()==panel_for_answer4){

        if(correct_ansewr.equals("4")){

            panel_for_answer4.setBackground(new Color(0,204,0));
            return_ans_to_mange(true); 
            change_panel_color =false;

        }else{

            panel_for_answer4.setBackground(new Color(204,0,0));
            return_ans_to_mange(false); 
            change_panel_color =false;

        }
   }else if(e.getSource()==remove_two_choices){

       this.action_performed_when_remove_two_choices();
       remove_two_choices_availabe=false;

   }else if(e.getSource()==Audience_help){

     this.action_performed_audience_help();

   }else if(e.getSource()==Skip_question){

    this.action_performed_when_skip_question();

  }else if(e.getSource()==call_friend){

    this.action_performed_when_call_friend();
    call_friend_available=false;

  }
    
 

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
          if(change_panel_color){
        if(e.getSource()==panel_for_answer1){
             panel_for_answer1.setBackground(new Color(204,204,0));
             answer1_Label.setForeground(Color.black);
            }else if(e.getSource()==panel_for_answer2){
                panel_for_answer2.setBackground(new Color(204,204,0));
                answer2_Label.setForeground(Color.black);
            }else if(e.getSource()==panel_for_answer3){
                panel_for_answer3.setBackground(new Color(204,204,0));
                answer3_Label.setForeground(Color.black);
            }else if(e.getSource()==panel_for_answer4){
                panel_for_answer4.setBackground(new Color(204,204,0));
                answer4_Label.setForeground(Color.black);
        }else if(e.getSource()==remove_two_choices){
          remove_two_choices_text.setForeground(Color.yellow);
        }else if(e.getSource()==Audience_help){
         Audience_help_text.setForeground(Color.yellow);
        }else if(e.getSource()==Skip_question){
         Skip_question_text.setForeground(Color.yellow);
        }else if(e.getSource()==call_friend){
         call_friend_text.setForeground(Color.yellow);
        }
    }
  }  

    @Override
    public void mouseExited(MouseEvent e) {
        if(change_panel_color){
        if(e.getSource()==panel_for_answer1){
            panel_for_answer1.setBackground(Color.black);
            answer1_Label.setForeground(Color.white);
        }else if(e.getSource()==panel_for_answer2){
            panel_for_answer2.setBackground(Color.black);
            answer2_Label.setForeground(Color.white);
        }else if(e.getSource()==panel_for_answer3){
            panel_for_answer3.setBackground(Color.black);
            answer3_Label.setForeground(Color.white);
        }else if(e.getSource()==panel_for_answer4){
            panel_for_answer4.setBackground(Color.black);
            answer4_Label.setForeground(Color.white);
       }else if(e.getSource()==remove_two_choices){
        this.remove_two_choices_text.setForeground(new Color(200,255,255));
      }else if(e.getSource()==Audience_help){
       this.Audience_help_text.setForeground(new Color(200,255,255));
      }else if(e.getSource()==Skip_question){
       this.Skip_question_text.setForeground(new Color(200,255,255));
      }else if(e.getSource()==call_friend){
         call_friend_text.setForeground(Color.white);
        }
    }
}
   
   public void right_sound(){
      File file = new File("مدحت شلبي.wav");

     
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
    
   public void wrong_sound(){
       
      File file = new File("لا فيه غلط الجيار.wav");

     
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

  static public void answer_sound(){
      File file = new File("pop-94319.wav");

     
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

     static public void timeer_sound(){
      File file = new File("timer3.wav");

     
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

    static public void Abdo_answer1(){
      File file = new File("Abdo_answer1.wav");

     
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

    static public void Abdo_answer2(){
      File file = new File("Abdo_anser2.wav");

     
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

    static public void Abdo_answer3(){
      File file = new File("Abdo_anser3.wav");

     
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

   static public void Abdo_answer4(){
      File file = new File("Abdo_answer4.wav");

     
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

    static public void MO_Ibrahim_answer1(){
      File file = new File("Mo_ibrahim_answer1.wav");

     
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
  
    static public void MO_Ibrahim_answer2(){
      File file = new File("Mo_Ibrahim_answer2.wav");

     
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

    static public void MO_Ibrahim_answer3(){
      File file = new File("MO_Ibrahim_answer3.wav");

     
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

    static public void MO_Ibrahim_answer4(){
      File file = new File("MO_Ibrahim_answer4.wav");

     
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
