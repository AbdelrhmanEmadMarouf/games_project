

  public class Set_questions_and_answers  {
 
  
    
    

    private void set_question(String str){
        String str1,str2,str3;
        Abdo_Game_model.question_Label1.setText("");
        Abdo_Game_model.question_Label2.setText("");
        Abdo_Game_model.question_Label3.setText("");
        
         if(str.length()<=62){

            Abdo_Game_model.question_Label1.setText(str);
             
            }else if(str.length()>62 && str.length()<=124){
                
                
                int last_digit=0 ;
                
              
                for(int i=0; i<62 ; i++){
                    if(str.charAt(i)==' '){
                        if(i>0 && str.charAt(i-1)!=' ') {
                            last_digit=i;
                        }
                    }
                }
                str1=str.substring(0,last_digit);
                Abdo_Game_model.question_Label1.setText(str1);
              
             int start=-1;
             for(int i=last_digit ; i<str.length() ; i++ ){
                 if(str.charAt(i)==' ' && str.charAt(i-1)!=' '){
                    start=i+1;
                    break;
                 }
             }
             
             for(int i=start; i<str.length() ; i++){
                if(str.charAt(i)==' '){
                      if(i>0 && str.charAt(i-1)!=' ') {
                         last_digit=i;
                        }
                }
             }
             str2=str.substring(start,last_digit);
             Abdo_Game_model.question_Label2.setText(str2);

             
         }
         else if(str.length()>124 && str.length()<=186){
    
            int last_digit=0 ;
            
           
            for(int i=0; i<62 ; i++){
                if(str.charAt(i)==' '){
                    if(i>0 && str.charAt(i-1)!=' ') {
                        last_digit=i;
                    }
                }
            }
            str1=str.substring(0,last_digit);
            Abdo_Game_model.question_Label1.setText(str1);
          
         int start=-1;
         for(int i=last_digit ; i<124 ; i++ ){
             if(str.charAt(i)==' ' && str.charAt(i-1)!=' '){
                start=i+1;
                break;
             }
         }
         
         for(int i=start; i<124 ; i++){
            if(str.charAt(i)==' '){
                  if(i>0 && str.charAt(i-1)!=' ') {
                     last_digit=i;
                    }
            }
         }
         str2=str.substring(start,last_digit);
         Abdo_Game_model.question_Label2.setText(str2);

          
         for(int i=last_digit ; i<str.length() ; i++ ){
             if(str.charAt(i)==' ' && str.charAt(i-1)!=' '){
                start=i+1;
                break;
             }
         }
         

         for(int i=start; i<str.length() ; i++){
            if(str.charAt(i)==' '){
                  if(i>0 && str.charAt(i-1)!=' ') {
                     last_digit=i;
                    }
            }
         }

         str3=str.substring(start,last_digit);
         Abdo_Game_model.question_Label3.setText(str3);
         
     }
  }
      
    private void set_answers(String ans1 , String ans2 , String ans3, String ans4 , String correct_answer){

                Mange_abdo_game.ok_count=false;
                
                Abdo_Game_model.answer1_Label.setText("");
                Abdo_Game_model.answer2_Label.setText("");
                Abdo_Game_model.answer3_Label.setText("");
                Abdo_Game_model.answer4_Label.setText("");
                
                
                new Thread(()->{
                    try {
                        Thread.sleep(1500);
                        Abdo_Game_model.answer_sound();
                        Abdo_Game_model.answer3_Label.setText(ans3);
                        Thread.sleep(1500);
                        Abdo_Game_model.answer_sound();
                        Abdo_Game_model.answer1_Label.setText(ans1);
                        Thread.sleep(1500); 
                        Abdo_Game_model.answer_sound();
                        Abdo_Game_model.answer4_Label.setText(ans4);
                        Thread.sleep(1500);
                        Abdo_Game_model.answer_sound();
                        Abdo_Game_model.answer2_Label.setText(ans2);
                        
                        
                        
                    } catch (InterruptedException e1) {
                        e1.printStackTrace();
                    }
                }).start();
                
                Mange_abdo_game.ok_count=false;



        Abdo_Game_model.correct_ansewr=correct_answer;
    }
      
    public  void Translate_file_information(String str) {
     
        String question, choose1, choose2, choose3, choose4, ans;
        String[] parts = str.split("\\|");

                  
            question = parts[0].trim();  
            choose1 = parts[1].trim();   
            choose2 = parts[2].trim();   
            choose3 = parts[3].trim();   
            choose4 = parts[4].trim();   
            ans = parts[5].trim();    
            

            this.set_question(question);
            this.set_answers(choose1, choose2, choose3, choose4 , ans);

            
    }





    } 
