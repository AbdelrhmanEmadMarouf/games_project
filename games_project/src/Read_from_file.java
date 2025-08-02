import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Scanner;

public class Read_from_file {
  
  static public  String [] arabic_easy_general = new String[296] ;
  static public  String [] arabic_medium_general = new String[307] ;
  static public  String [] arabic_hard_general = new String[112] ;
  static public  String [] arabic_very_hard_general = new String[93] ;

  static public ArrayList<String> Arabic_Islamic_EASY_arraylist  = new ArrayList<>();
  static public ArrayList<String> Arabic_Islamic_Medium_arraylist  = new ArrayList<>();
  static public ArrayList<String> Arabic_Islamic_Hard_arraylist  = new ArrayList<>();

  static public ArrayList<String> lines_of_users_data = new ArrayList<>();
   
    Read_from_file(){
        this.Read_data_from_file("Arabic_general_easy.txt");
        this.Read_data_from_file("Arabic_general_medium.txt");
        this.Read_data_from_file("Arabic_general_hard.txt");
        this.Read_data_from_file("Arabic_general_very_hard.txt");

        this.Read_data_from_file("Arabic_Islamic_EASY.txt");
        this.Read_data_from_file("Arabic_Islamic_medium.txt");
        this.Read_data_from_file("Arabic_Islamic_hard.txt");
        
        String str = read_from_id_file();
        this.fill_arraylist_of_users_data();
        Read_from_file.read_from_User_Data_file(); 
  
         
    }
 
    private void Read_data_from_file (String filename){
         File file = new File(filename);
         BufferedReader reader = null;

         String line = null;
         try{
            reader = new BufferedReader(new InputStreamReader(new FileInputStream(file), "UTF-8"));

          int  counter=0;
         while((line = reader.readLine()) != null){
              if(filename.equals("Arabic_general_easy.txt")){
                 arabic_easy_general[counter]=line;

                }else if(filename.equals("Arabic_general_medium.txt")){
                    arabic_medium_general[counter]=line;
                }else if(filename.equals("Arabic_general_hard.txt")){
                    arabic_hard_general[counter]=line;
                }else if(filename.equals("Arabic_general_very_hard.txt")){
                    arabic_very_hard_general[counter]=line;
                }else if(filename.equals("Arabic_Islamic_EASY.txt")){
                    Arabic_Islamic_EASY_arraylist.add(line);
                }else if(filename.equals("Arabic_Islamic_medium.txt")){
                    Arabic_Islamic_Medium_arraylist.add(line);
                }else if(filename.equals("Arabic_Islamic_hard.txt")){
                    Arabic_Islamic_Hard_arraylist.add(line);
                }counter++;
               }
         reader.close();
        }catch(IOException e){
            System.out.println("Error in file");
        }

    }
    
    private void fill_arraylist_of_users_data(){

           File file = new File("Users_data.txt");          
          try {
            Scanner read = new Scanner(file);
            while(read.hasNextLine()){
                String line = read.nextLine();
                lines_of_users_data.add(line);
            } 

            read.close();
        } catch (FileNotFoundException e) {
            
            e.printStackTrace();
        }
        
    }

    static public String read_from_id_file(){
        String id = null;
        try {
            File file = new File("id_file.txt");
            Scanner read = new Scanner(file);
            id=read.nextLine();
            read.close();
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }

        return id;
    }

    static public void translate_and_add_user_in_arraylist(String line){
            
        String[] parts = line.split("\\|", -1);

       

        String ID = parts[0];
        String name = parts[1];
        String email = parts[2];
        String pass = parts[3];
        String phone = parts[4];
        String country = parts[5];
        String gender = parts[6];
        String day = parts[7];
        String month = parts[8];
        String year = parts[9];
        String photoPath = parts[10];
        String score = parts[11];
        String Friends_id = parts[12];
        String Friends_requestes = parts[13];
        login.user_dates_arraylist.add(new User_Date(ID, name, email, phone, country, gender, day, month, year, phone,score,pass,Friends_id,Friends_requestes));
    }

    static public void read_from_User_Data_file(){
          File file = new File("Users_data.txt");          
          try {
            Scanner read = new Scanner(file);
            while(read.hasNextLine()){
                translate_and_add_user_in_arraylist(read.nextLine()); 
            } 

            read.close();
        } catch (FileNotFoundException e) {
            
            e.printStackTrace();
        }
    }

    static public int translate_and_return_id(String line){
        String[] parts = line.split("\\|",-1);
        String ID = parts[0];
        String name = parts[1];
        String email = parts[2];
        String pass = parts[3];
        String phone = parts[4];
        String country = parts[5];
        String gender = parts[6];
        String day = parts[7];
        String month = parts[8];
        String year = parts[9];
        String photoPath = parts[10];
        String score = parts[11];
        String Friends_id = parts[12];
        String Friends_requestes = parts[13];
        
        int id = Integer.parseInt(ID);
        return id;
    }

    static public String translate_and_return_friend_request_line(String line){
      
        String[] parts = line.split("\\|",-1);

  

        String ID = parts[0];
        String name = parts[1];
        String email = parts[2];
        String pass = parts[3];
        String phone = parts[4];
        String country = parts[5];
        String gender = parts[6];
        String day = parts[7];
        String month = parts[8];
        String year = parts[9];
        String photoPath = parts[10];
        String score = parts[11];
        String Friends_id = parts[12];
        String Friends_requestes = parts[13];

        return Friends_requestes;
    }

    static public String translate_and_return_friends_line(String line){
        String[] parts = line.split("\\|",-1);

               

            
   

        String ID = parts[0];
        String name = parts[1];
        String email = parts[2];
        String pass = parts[3];
        String phone = parts[4];
        String country = parts[5];
        String gender = parts[6];
        String day = parts[7];
        String month = parts[8];
        String year = parts[9];
        String photoPath = parts[10];
        String score = parts[11];
        String Friends_id = parts[12];
        String Friends_requestes = parts[13];

        return Friends_id; 
    }



    static public String  get_data_line_of_student(){
              File file = new File("Users_data.txt");  
              int cnt=0;        
          try {
            Scanner read = new Scanner(file);
            while(read.hasNextLine()){
                String str = read.nextLine() ;
            if(translate_and_return_id(str)==Integer.parseInt(add_friend_frame.student_id_that_wnant_to_add)){
                return str ;    
            }
            } 

            read.close();
        } catch (FileNotFoundException e) {
            
            e.printStackTrace();
        }             

        return "";
    }
     
    static public String  get_data_line_of_current_user(){
           File file = new File("Users_data.txt");  
              int cnt=0;        
           try {
            Scanner read = new Scanner(file);
            while(read.hasNextLine()){
                String str = read.nextLine() ;
            if(translate_and_return_id(str)==login.indx_of_current_account){
                return str ;    
            }
            } 

            read.close();
        } catch (FileNotFoundException e) {
            
            e.printStackTrace();
        }             

        return "";
    }

    static public String  get_data_line_of_any_user(int user_id){

                File file = new File("Users_data.txt");  
              int cnt=0;        
           try {
            Scanner read = new Scanner(file);
            while(read.hasNextLine()){
                String str = read.nextLine() ;
            if(translate_and_return_id(str)==user_id){
                return str ;    
            }
            } 

            read.close();
        } catch (FileNotFoundException e) {
            
            e.printStackTrace();
        }             



        return "";
    }

    static public String translate_and_return_data_line_after_added_new_friend_request( String line , String new_friend_request){


        String[] parts = line.split("\\|",-1);

  
        

        String ID = parts[0];
        String name = parts[1];
        String email = parts[2];
        String pass = parts[3];
        String phone = parts[4];
        String country = parts[5];
        String gender = parts[6];
        String day = parts[7];
        String month = parts[8];
        String year = parts[9];
        String photoPath = parts[10];
        String score = parts[11];
        String Friends_id = parts[12];
        String Friends_requestes = parts[13];


        return ID+"|"+name+"|"+email+"|"+pass+"|"+phone+"|"+country+"|"+gender+"|"+day+"|"+month+"|"+year+"|"+photoPath+"|"+score+"|"+Friends_id+"|"+new_friend_request;
        
    }
  
     static public String translate_and_return_data_line_after_added_new_friend( String line , String new_friend){


        String[] parts = line.split("\\|",-1);

          

        String ID = parts[0];
        String name = parts[1];
        String email = parts[2];
        String pass = parts[3];
        String phone = parts[4];
        String country = parts[5];
        String gender = parts[6];
        String day = parts[7];
        String month = parts[8];
        String year = parts[9];
        String photoPath = parts[10];
        String score = parts[11];
        String Friends_id = parts[12];
        String Friends_requestes = parts[13];
     

        return ID+"|"+name+"|"+email+"|"+pass+"|"+phone+"|"+country+"|"+gender+"|"+day+"|"+month+"|"+year+"|"+photoPath+"|"+score+"|"+new_friend+"|"+Friends_requestes;
        
    }

    static public String translate_and_return_data_line_after_added_new_friend_and_remove_freind_reqest( String line , String new_friend_request , String new_friend ) {
     String[] parts = line.split("\\|",-1);

          

        String ID = parts[0];
        String name = parts[1];
        String email = parts[2];
        String pass = parts[3];
        String phone = parts[4];
        String country = parts[5];
        String gender = parts[6];
        String day = parts[7];
        String month = parts[8];
        String year = parts[9];
        String photoPath = parts[10];
        String score = parts[11];
        String Friends_id = parts[12];
        String Friends_requestes = parts[13];
     

        return ID+"|"+name+"|"+email+"|"+pass+"|"+phone+"|"+country+"|"+gender+"|"+day+"|"+month+"|"+year+"|"+photoPath+"|"+score+"|"+new_friend+"|"+new_friend_request;
    }



}
