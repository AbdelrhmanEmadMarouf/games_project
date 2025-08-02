
import java.awt.Color;
import java.util.Arrays;
import java.util.Random;

import javax.swing.ImageIcon;


public class Mange_abdo_game {
    Random rand = new Random();
    int []freq_easy_general_arabic_question = new int [297];
    int []freq_medium_general_arabic_question = new int [308];
    int []freq_hard_general_arabic_question = new int [113];
    int []freq_very_hard_general_arabic_question = new int [94];

    int []freq_easy_Islamic_arabic_question = new int [Read_from_file.Arabic_Islamic_EASY_arraylist.size()];
    int []freq_medium_Islamic_arabic_question = new int [Read_from_file.Arabic_Islamic_Medium_arraylist.size()];
    int []freq_hard_Islamic_arabic_question = new int [Read_from_file.Arabic_Islamic_Hard_arraylist.size()];



       int question_number; 
    Message_for_close_game_or_retry message_for_close_game_or_retry ;
    Set_questions_and_answers set_questions_and_answers = new Set_questions_and_answers();
    static int SCORE =0;
    volatile static int time_counter =60;
    static boolean ok_count=false;
    
   
  static  ImageIcon green_counter_image = new ImageIcon("green_counter.png");
  static  ImageIcon red_counter_image = new ImageIcon("red_counter.png");
  static  ImageIcon orange_counter_image = new ImageIcon("Orange_counter.png");

  static int type_of_questions ;
  Abdo_Game_model abdo_Game_model ;

     public  Mange_abdo_game(){

          
     Arrays.fill(this.freq_easy_general_arabic_question,0);  
     Arrays.fill(this.freq_medium_general_arabic_question,0);  
     Arrays.fill(this.freq_hard_general_arabic_question,0);  
     Arrays.fill(this.freq_very_hard_general_arabic_question,0); 
     
     Arrays.fill(this.freq_easy_Islamic_arabic_question,0);  
     Arrays.fill(this.freq_medium_Islamic_arabic_question,0);  
     Arrays.fill(this.freq_hard_Islamic_arabic_question,0);  
    

     SCORE=0;
     question_number=0;
     time_counter=60;
     Abdo_Game_model.left_wrong.setVisible(false);
     Abdo_Game_model.medium_wrong.setVisible(false);
     Abdo_Game_model.right_wrong.setVisible(false);
     Abdo_Game_model.call_friend_wrong.setVisible(false);
     this.get_Set_questions_and_answers_object(set_questions_and_answers);   
     this.generate_questions(true);
     Abdo_Game_model.remove_two_choices_availabe = true;
     Abdo_Game_model.audience_help_available = true;
     Abdo_Game_model.Skip_question_available = true;
     Abdo_Game_model.call_friend_available=true;

          
     
      Abdo_Game_model.reset_progressbar_scale_to_white();
     
     }
     
     /* 
     public void satrt_new_game(){
          Arrays.fill(this.freq_easy_general_arabic_question,0);  
          Arrays.fill(this.freq_medium_general_arabic_question,0);  
          Arrays.fill(this.freq_hard_general_arabic_question,0);  
          Arrays.fill(this.freq_very_hard_general_arabic_question,0);  
          
          Arrays.fill(this.freq_easy_Islamic_arabic_question,0);  
          Arrays.fill(this.freq_medium_Islamic_arabic_question,0);  
          Arrays.fill(this.freq_hard_Islamic_arabic_question,0);  
          
          question_number=0;
          time_counter=60;
          Abdo_Game_model.left_wrong.setVisible(false);
          Abdo_Game_model.medium_wrong.setVisible(false);
          Abdo_Game_model.right_wrong.setVisible(false);
          this.get_Set_questions_and_answers_object(set_questions_and_answers);
          this.generate_questions(true);
          Abdo_Game_model.remove_two_choices_availabe = true;
          Abdo_Game_model.audience_help_available = true;
          Abdo_Game_model.Skip_question_available = true;
     }
     */
     
      public void get_abdo_game_model_object(Abdo_Game_model abdo_Game_model ){
          this.abdo_Game_model = abdo_Game_model ;
      }

      public void get_Set_questions_and_answers_object(Set_questions_and_answers set_questions_and_answers){
         this.set_questions_and_answers = set_questions_and_answers ;
    }

      private  void  create_easy_general_arabic_question(){
        int cnt = rand.nextInt(297);  
        while (freq_easy_general_arabic_question[cnt]!=0) {
             cnt = rand.nextInt(297);        
        }
         
        freq_easy_general_arabic_question[cnt]++;
        this.set_questions_and_answers.Translate_file_information(Read_from_file.arabic_easy_general[cnt]);
        
      }

      private  void  create_medium_general_arabic_question(){

        int cnt = rand.nextInt(308);  
        while (freq_medium_general_arabic_question[cnt]!=0) {
             cnt = rand.nextInt(308);        
        }
         

        freq_medium_general_arabic_question[cnt]++;
        this.set_questions_and_answers.Translate_file_information(Read_from_file.arabic_medium_general[cnt]);
        
      }

      private  void  create_hard_general_arabic_question(){
        int cnt = rand.nextInt(113);  
        while (freq_hard_general_arabic_question[cnt]!=0) {
             cnt = rand.nextInt(113);        
        }
         

        freq_hard_general_arabic_question[cnt]++;
        this.set_questions_and_answers.Translate_file_information(Read_from_file.arabic_hard_general[cnt]);
        
      }

      private  void  create_very_hard_general_arabic_question(){
        int cnt = rand.nextInt(94);  
        while (freq_very_hard_general_arabic_question[cnt]!=0) {
             cnt = rand.nextInt(94);        
        }
         
        freq_very_hard_general_arabic_question[cnt]++;
        this.set_questions_and_answers.Translate_file_information(Read_from_file.arabic_very_hard_general[cnt]);
        
      }
 
      private  void  create_easy_Islamic_arabic_question(){
                  int cnt = rand.nextInt(Read_from_file.Arabic_Islamic_EASY_arraylist.size());  
        while (freq_easy_Islamic_arabic_question[cnt]!=0) {
             cnt = rand.nextInt(Read_from_file.Arabic_Islamic_EASY_arraylist.size());        
        }
         
        freq_easy_Islamic_arabic_question[cnt]++;
        this.set_questions_and_answers.Translate_file_information(Read_from_file.Arabic_Islamic_EASY_arraylist.get(cnt));
        
      }
  
      private  void  create_medium_Islamic_arabic_question(){
                 int cnt = rand.nextInt(Read_from_file.Arabic_Islamic_Medium_arraylist.size());  
        while (freq_medium_Islamic_arabic_question[cnt]!=0) {
             cnt = rand.nextInt(Read_from_file.Arabic_Islamic_Medium_arraylist.size());        
        }
         

        freq_medium_Islamic_arabic_question[cnt]++;
        this.set_questions_and_answers.Translate_file_information(Read_from_file.Arabic_Islamic_Medium_arraylist.get(cnt));
           
      }

      private  void  create_hard_Islamic_arabic_question(){
                           int cnt = rand.nextInt(Read_from_file.Arabic_Islamic_Hard_arraylist.size());  
        while (freq_hard_Islamic_arabic_question[cnt]!=0) {
             cnt = rand.nextInt(Read_from_file.Arabic_Islamic_Hard_arraylist.size());        
        }
         

        freq_hard_Islamic_arabic_question[cnt]++;
        this.set_questions_and_answers.Translate_file_information(Read_from_file.Arabic_Islamic_Hard_arraylist.get(cnt));
          
      }

     private void Create_Question(int question_number){ 
      
          this.prepare_question_number_in_frame();  
       if(type_of_questions==1){
       if(question_number>=0 && question_number<9 ){
        this.create_easy_general_arabic_question();
       }else if(question_number>=9 && question_number<20 ){
         this.create_medium_general_arabic_question();
       }else if(question_number>=20 && question_number<28 ){
         this.create_hard_general_arabic_question();
       }else if(question_number>=28 && question_number<31 ){
         this.create_very_hard_general_arabic_question();
       }
     }else if(type_of_questions==2){
         if(question_number>=0 && question_number<9 ){
        this.create_easy_Islamic_arabic_question();
       }else if(question_number>=9 && question_number<20 ){
         this.create_medium_Islamic_arabic_question();
       }else if(question_number>=20 && question_number<31 ){
         this.create_hard_Islamic_arabic_question();
       }
     }
     }
        
     public void generate_questions(boolean question_ans ){  
                    new Thread(()->{
               try {
                    time_counter=-1;
                    
                    Thread.sleep(1000);
                    
                   
                    this.action_performed_when_generate_question(question_ans);
                    

                } catch (InterruptedException e1) {
                    e1.printStackTrace();
               }
          }).start();
           

     }
    
     public void action_performed_when_generate_question(boolean question_ans){

             if(question_number==30){
           //  this.performation_if_wrong_answer();
             }
             if(question_ans){ 
               this.time_progressbar_control();
               this.progressbar_control();
               this.Create_Question(question_number);
               this.question_number++;                  
          }else{
              //  this.performation_if_wrong_answer();
           }
       }



    public void prepare_question_number_in_frame(){
     String question_name = null;
              
            if(question_number>=21 && question_number<30){
                Abdo_Game_model.question_number_label.setBounds(440,117,250,100);
            }else{
               Abdo_Game_model.question_number_label.setBounds(498,117,200,100);
            }
          
           switch (this.question_number) {
            case 0: question_name="السؤال الأول";
               break;

           case 1:  question_name="السؤال الثاني";
               break; 
 
           case 2:  question_name="السؤال الثالث";
               break;                
               
          case 3:   question_name="السؤال الرابع";
               break; 
          
          case 4:   question_name="السؤال الخامس";
               break; 
          
          case 5:   question_name="السؤال السادس";
               break;      
    
          case 6:   question_name="السؤال السابع";
               break;   
          
          case 7:   question_name="السؤال الثامن";
               break;
 
          case 8:   question_name="السؤال التاسع";
               break; 
 
          case 9:  question_name="السؤال العاشر";
               break;                
               
          case 10:  question_name="السؤال الحادي عشر";
               break; 
          
          case 11:  question_name="السؤال الثاني عشر";
               break; 
          
          case 12:  question_name="السؤال الثالث عشر";
               break;      
    
          case 13:  question_name="السؤال االرابع عشر";
               break; 
                 
          case 14:  question_name="السؤال الخامس عشر";
               break;

          case 15:  question_name="السؤال االسادس عشر";
               break; 
 
          case 16:  question_name="السؤال السابع عشر";
               break;                
                
          case 17:  question_name="السؤال االثامن عشر";
               break; 
          
          case 18:  question_name="السؤال التاسع عشر";
               break; 
          
          case 19:  question_name="السؤال العشرون";
               break;      
    
          case 20:  question_name="السؤال الواحد و العشرون";
               break;   
          
          case 21:  question_name="السؤال الثاني و العشرون";
               break;

          case 22:  question_name="السؤال الثالث و العشرون";
               break; 
                
               
          case 23:  question_name="السؤال الرابع و العشرون";
               break; 
          
          case 24:  question_name="السؤال الخامس و العشرون";
               break; 
          
          case 25:  question_name="السؤال السادس و العشرون";
               break;      
    
          case 26:  question_name="السؤال السابع و العشرون"; 
               break;         
          
          case 27:  question_name="السؤال االثامن و العشرون";  
               break;       

          case 28:  question_name="السؤال التاسع و العشرون";
               break;  
               
               
          case 29:  question_name="السؤال الثلاثون"; 
               break;  
               
          case 30:  question_name="السؤال الأخير"; 
               break;       
          }
          
           Abdo_Game_model.question_number_label.setText(question_name);

          }

          /* 
    public void performation_if_wrong_answer(){
         
 //     message_for_close_game_or_retry.setVisible(true);
      Arrays.fill(this.freq_easy_general_arabic_question,0);  
      Arrays.fill(this.freq_medium_general_arabic_question,0);  
      Arrays.fill(this.freq_hard_general_arabic_question,0);  
      Arrays.fill(this.freq_very_hard_general_arabic_question,0); 
      
     Arrays.fill(this.freq_easy_Islamic_arabic_question,0);  
     Arrays.fill(this.freq_medium_Islamic_arabic_question,0);  
     Arrays.fill(this.freq_hard_Islamic_arabic_question,0);  


      Abdo_Game_model.remove_two_choices_availabe = true;
      Abdo_Game_model.audience_help_available = true;
      Abdo_Game_model.Skip_question_available = true;
      Abdo_Game_model.left_wrong.setVisible(false);
      Abdo_Game_model.medium_wrong.setVisible(false);
      Abdo_Game_model.right_wrong.setVisible(false);
      question_number=0;
      SCORE=0;
      Abdo_Game_model.reset_progressbar_scale_to_white();
      }      
      
      */
      
      public void progressbar_control(){
          int val =  Integer.parseInt(Abdo_Game_model.progressbar_scile.get(question_number).getText());
          Abdo_Game_model.SCORE.setText("Score :     "+SCORE);
          SCORE+=val;
          Abdo_Game_model.progressbar.setValue(question_number);
          if(question_number!=0)
          { Abdo_Game_model.progressbar_scile.get(question_number-1).setForeground(Color.GREEN);}
          
          Abdo_Game_model.progressbar_scile.get(question_number).setForeground(Color.yellow);
     } 



         
     public void time_progressbar_control(){     
          time_counter=60;          
       new Thread(()->{
            Abdo_Game_model.question_time_counter_number_label.setBounds(33,0,100,100);
             while (time_counter>0 ) {
                try {
                    if(time_counter==60){
                         Thread.sleep(4000);   
                     }

                   Thread.sleep(1000);
               } catch (InterruptedException e1) {
                    e1.printStackTrace();
               }

               Abdo_Game_model.progressbar_time.setValue(time_counter);
               Abdo_Game_model.question_time_counter_number_label.setText(String.valueOf(time_counter));
               time_counter--;
               
             

               if(time_counter>45){
                    Abdo_Game_model.progressbar_time.setForeground(new Color(0,255,0));
                    Abdo_Game_model.question_time_counter_label.setIcon(green_counter_image);
                    Abdo_Game_model.question_time_counter_number_label.setForeground(new Color(0,255,0));
               }else if(time_counter<=45 && time_counter > 30){
                    Abdo_Game_model.progressbar_time.setForeground(new Color(0,102,0));     
                    Abdo_Game_model.question_time_counter_label.setIcon(green_counter_image);
                    Abdo_Game_model.question_time_counter_number_label.setForeground(new Color(0,255,0));
               }else if(time_counter<=30 && time_counter >15){
                    Abdo_Game_model.progressbar_time.setForeground(new Color(255,128,0));     
                    Abdo_Game_model.question_time_counter_label.setIcon(orange_counter_image);
                    Abdo_Game_model.question_time_counter_number_label.setForeground(new Color(255,128,0));
               }else {
                    Abdo_Game_model.progressbar_time.setForeground(new Color(255,0,0));     
                    Abdo_Game_model.question_time_counter_number_label.setForeground(new Color(255,0,0));
                    Abdo_Game_model.question_time_counter_label.setIcon(red_counter_image);
                     if(time_counter<10){
                    Abdo_Game_model.question_time_counter_number_label.setBounds(42,0,100,100);
                     }
               }
              if(time_counter==0){
            //   this.performation_if_wrong_answer();
                   //  Message_for_close_game_or_retry message_for_close_game_or_retry = new Message_for_close_game_or_retry();
                   //  message_for_close_game_or_retry.get_abdo_game_model_object(abdo_Game_model);
                    abdo_Game_model.return_ans_to_mange(false);
                    abdo_Game_model.return_all_panels_black();
                    abdo_Game_model.hide_audience_choices_and_number_question();
          }
             }
 
          }).start();



         }
      
    public void get_message_object(Message_for_close_game_or_retry message_for_close_game_or_retry){
       this.message_for_close_game_or_retry=message_for_close_game_or_retry;
    }

 

             }

        

         
    

    
 