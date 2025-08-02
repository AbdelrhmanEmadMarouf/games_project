
import java.io.FileWriter;
import java.io.IOException;

import java.io.PrintWriter;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;


public class Write_in_file {

       static boolean action_from_add_frirnd_frame=false;
       static  Map<String, Integer> frequancy_map_of_friend_requestes = new HashMap<>();
     

     static  public void write_user_data
    (String ID,
     String name , 
     String email ,
     String pass,
     String phone ,
     String Country ,
     String gender , 
     String day , 
     String month , 
     String year , 
     String photo_path,
     String Score){
       
      String line_in_file=ID+"|"+name+"|"+email+"|"+pass+"|"+phone+"|"+
      Country+"|"+gender+"|"+day+"|"+month+"|"+year+"|"+
      photo_path+"|"+Score+"|"+" "+"|"+" ";  
      //*  score + friend + friendrequest
        
           
          
      try {
       FileWriter f = new FileWriter("Users_data.txt",true);
       PrintWriter write = new PrintWriter(f);
       write.println(line_in_file);
       write.close();
    } catch (IOException e) {
        e.printStackTrace();
    }


    }
 
     static  public void write_id(String id){
       try {
       FileWriter f = new FileWriter("id_file.txt");
       PrintWriter write = new PrintWriter(f);
       write.println(id);
       write.close();
    } catch (IOException e) {
        e.printStackTrace();
    }
     }

     
     static  public String return_Line_to_file_after_added_friend_request(String friend_id){
       
        frequancy_map_of_friend_requestes.put(friend_id,1);
               
        

         String current_line = Read_from_file.get_data_line_of_student(); 
         String firend_request_line=Read_from_file.translate_and_return_friend_request_line(current_line);
         if(firend_request_line.equals(" ") ||  firend_request_line.equals("") ){
              firend_request_line = String.valueOf(login.indx_of_current_account);
              
             
            }else{
             firend_request_line=firend_request_line+"-"+String.valueOf(login.indx_of_current_account);
          }

           return  Read_from_file.translate_and_return_data_line_after_added_new_friend_request(current_line, firend_request_line);
      
      

        
     }

      

  


     static  public void update_user_data_in_file(String new_line,int friend_id , boolean frined_boolean){
        
      
        if(action_from_add_frirnd_frame){
          Read_from_file.lines_of_users_data.set(Integer.parseInt(add_friend_frame.student_id_that_wnant_to_add), new_line);
           action_from_add_frirnd_frame = false;
      }
      /* 
      else if(frined_boolean){
        Read_from_file.lines_of_users_data.set(friend_id, new_line);       
        Read_from_file.lines_of_users_data.set(login.indx_of_current_account, new_line);       
      }
      else{
        }  
    
        
        */
        try {
          FileWriter fw = new FileWriter("Users_data.txt", false); 
          fw.write(""); 
          fw.close();
        } catch (IOException e) {
          e.printStackTrace();
        }

            for(int i=0 ; i<Read_from_file.lines_of_users_data.size() ; i++){

        try {
        FileWriter f = new FileWriter("Users_data.txt",true);
        PrintWriter write = new PrintWriter(f);
        write.println(Read_from_file.lines_of_users_data.get(i));
        write.close();
        } catch (IOException e) {
        e.printStackTrace();
        } 
                  
            }


  

     }
         
   }
