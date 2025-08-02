import java.awt.Color;
import java.awt.Font;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.util.ArrayList;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;


public class friend_requests_frame extends JFrame implements MouseListener {

    private      ImageIcon backfround_iamge = new ImageIcon("backfround12.jpg"); 
    private      ImageIcon person_iamge = new ImageIcon("person_icon-removebg-preview.png"); 
    private      ImageIcon accepted_image= new ImageIcon("Accept_icon.png"); 
    private      ImageIcon rejected_image= new ImageIcon("reject_icon.png"); 
    private      JLabel background ; 
    public       JLabel Back ;
    public       JLabel titel ;

    public      JLabel person_image_label= null  ;
    public      JLabel person_image_label2= null  ;
    public      JLabel person_image_label3 = null ;
    public      JLabel person_image_label4= null  ;

    public      JLabel label_text= null ;
    public      JLabel label2_text = null ;
    public      JLabel label3_text = null ;
    public      JLabel label4_text = null ;

    public     JLabel accepted_label1=null;
    public     JLabel accepted_label2=null;
    public     JLabel accepted_label3=null;
    public     JLabel accepted_label4=null;
 

    public     JLabel rejected_label1=null;
    public     JLabel rejected_label2=null;
    public     JLabel rejected_label3=null;
    public     JLabel rejected_label4=null;


    public static int counter=1;
      
        /* 
        add_friend_frame add_Friend_frame ;
        Friend_frame friend_frame ;
        login loggin ;
        New_Acc new_acc;
        
        */
        Main_Frame main_Frame ;
        Display_Data_Frame display_Data_Frame ;

    public  ArrayList<Integer>oreder_of_idArrayList = new ArrayList<>();

   
    

         friend_requests_frame(){

              
              this.setSize(900,630);
              this.setResizable(false);
              
              background = new JLabel();
              background.setLayout(null);
              background.setIcon(backfround_iamge);
              this.add(background);
              
              Back = new JLabel("Back");
              Back.addMouseListener(this);
              Back.setBounds(10,13,300,50);
              Back.setFont(new Font("Arial",Font.BOLD,50));
              Back.setForeground(new Color(204,204,0));
              background.add(Back);
              
              titel = new JLabel("Friend Requests");
              titel.setBounds(240,10,400,50);
              titel.setForeground(new Color(204,204,0));
              titel.setFont(new Font("Arial",Font.BOLD,50));
              background.add(titel);
              
              person_image_label = new JLabel();
              person_image_label.setBounds(10,100,100,100);
              person_image_label.setIcon(person_iamge);
              background.add(person_image_label);
              
              person_image_label2 = new JLabel();
              person_image_label2.setBounds(10,220,100,100);
              person_image_label2.setIcon(person_iamge);
              background.add(person_image_label2);
              
              person_image_label3 = new JLabel();
              person_image_label3.setBounds(10,340,100,100);
              person_image_label3.setIcon(person_iamge);
              background.add(person_image_label3);
              
              person_image_label4 = new JLabel();
              person_image_label4.setBounds(10,460,100,100);
              person_image_label4.setIcon(person_iamge);
              background.add(person_image_label4);
              
              
              label_text = new JLabel("Abdelrhman Emad Marouf");
              label_text.setBounds(115,135,700,40);
              label_text.setFont(new Font ("Arial",Font.BOLD,35));
              background.add(label_text);
              
              label2_text = new JLabel("Abdelrhman Emad Marouf");
              label2_text.setBounds(115,255,700,40);
              label2_text.setFont(new Font ("Arial",Font.BOLD,35));
              background.add(label2_text);
              
              label3_text = new JLabel("Abdelrhman Emad Marouf");
              label3_text.setBounds(115,375,700,40);
              label3_text.setFont(new Font ("Arial",Font.BOLD,35));
              background.add(label3_text);
              
              label4_text = new JLabel("Abdelrhman Emad Marouf");
              label4_text.setBounds(115,495,700,40);
              label4_text.setFont(new Font ("Arial",Font.BOLD,35));
              background.add(label4_text);
              
              accepted_label1 = new JLabel();
              accepted_label1.addMouseListener(this);
              accepted_label1.setBounds(600,110,100,100);
              accepted_label1.setIcon(accepted_image);
              background.add(accepted_label1);
              
              accepted_label2 = new JLabel();
              accepted_label2.addMouseListener(this);
              accepted_label2.setBounds(600,230,100,100);
              accepted_label2.setIcon(accepted_image);
              background.add(accepted_label2);
              
              accepted_label3 = new JLabel();
              accepted_label3.addMouseListener(this);
              accepted_label3.setBounds(600,350,100,100);
              accepted_label3.setIcon(accepted_image);
              background.add(accepted_label3);
              
              accepted_label4 = new JLabel();
              accepted_label4.addMouseListener(this);
              accepted_label4.setBounds(600,465,100,100);
              accepted_label4.setIcon(accepted_image);
              background.add(accepted_label4);
              
              rejected_label1 = new JLabel();
              rejected_label1.addMouseListener(this);
              rejected_label1.setBounds(720,110,100,100);
              rejected_label1.setIcon(rejected_image);
              background.add(rejected_label1);
              
              rejected_label2 = new JLabel();
              rejected_label2.addMouseListener(this);
              rejected_label2.setBounds(720,230,100,100);
              rejected_label2.setIcon(rejected_image);
              background.add(rejected_label2);
              
              rejected_label3 = new JLabel();
              rejected_label3.addMouseListener(this);
              rejected_label3.setBounds(720,350,100,100);
              rejected_label3.setIcon(rejected_image);
              background.add(rejected_label3);
              
              rejected_label4 = new JLabel();
              rejected_label4.addMouseListener(this);
              rejected_label4.setBounds(720,465,100,100);
              rejected_label4.setIcon(rejected_image);
              background.add(rejected_label4);
              
              add_all_requests_to_frame(Read_from_file.translate_and_return_friend_request_line(Read_from_file.get_data_line_of_current_user()));
              
              this.disappear_all_labels();
              
              this.setVisible(false);
              this.setLocationRelativeTo(null);
          }
          /* 
          public void get_another_frames( add_friend_frame add_Friend_frame , Display_Data_Frame display_Data_Frame ,
          Friend_frame friend_frame , login l , Main_Frame main_Frame  , New_Acc new_acc ){
               
          
          this.add_Friend_frame = add_Friend_frame ;
          this.display_Data_Frame = display_Data_Frame ;
          this.friend_frame = friend_frame ;
        this.loggin = l;
        this.main_Frame = main_Frame ;
        this.new_acc = new_acc ;
   
        }   

        
*/

       public void get_main_frame(Main_Frame main_Frame){
          this.main_Frame = main_Frame ;
       }

        public void get_display_data_frame(Display_Data_Frame display_Data_Frame){
          this.display_Data_Frame= display_Data_Frame;
       }

       

       public void disappear_all_labels(){
    if (accepted_label1 != null) accepted_label1.setVisible(false);
    if (accepted_label2 != null) accepted_label2.setVisible(false);
    if (accepted_label3 != null) accepted_label3.setVisible(false);
    if (accepted_label4 != null) accepted_label4.setVisible(false);

    if (rejected_label1 != null) rejected_label1.setVisible(false);
    if (rejected_label2 != null) rejected_label2.setVisible(false);
    if (rejected_label3 != null) rejected_label3.setVisible(false);
    if (rejected_label4 != null) rejected_label4.setVisible(false);

    if (person_image_label != null) person_image_label.setVisible(false);
    if (person_image_label2 != null) person_image_label2.setVisible(false);
    if (person_image_label3 != null) person_image_label3.setVisible(false);
    if (person_image_label4 != null) person_image_label4.setVisible(false);

    if (label_text != null) label_text.setVisible(false);
    if (label2_text != null) label2_text.setVisible(false);
    if (label3_text != null) label3_text.setVisible(false);
    if (label4_text != null) label4_text.setVisible(false);
}

  
       public void appear_all_labels(){
        this.accepted_label1.setVisible(true);
        this.accepted_label2.setVisible(true);
        this.accepted_label3.setVisible(true);
        this.accepted_label4.setVisible(true);

        this.rejected_label1.setVisible(true);
        this.rejected_label2.setVisible(true);
        this.rejected_label3.setVisible(true);
        this.rejected_label4.setVisible(true);

        this.person_image_label.setVisible(true);
        this.person_image_label2.setVisible(true);
        this.person_image_label3.setVisible(true);
        this.person_image_label4.setVisible(true);

        label_text.setVisible(true);
        label2_text.setVisible(true);
        label3_text.setVisible(true);
        label4_text.setVisible(true);
       }

       public void add_new_request(int friend_id){
        /* 
         if(frequancy_friend_requests.containsKey(String.valueOf(friend_id))){
             return ;
         }else{
             frequancy_friend_requests.put(String.valueOf(friend_id),1);
         }
             */
             
              
            
            switch (counter) {
              case 0:{
                  this.accepted_label1.setVisible(true); 
                  this.rejected_label1.setVisible(true);
                  this.person_image_label.setVisible(true);
                  label_text.setVisible(true);
                  label_text.setText(login.user_dates_arraylist.get(friend_id).getName()); 
                   }
                break;

              case 1:{
                  this.accepted_label2.setVisible(true); 
                  this.rejected_label2.setVisible(true);
                  this.person_image_label2.setVisible(true);
                  label2_text.setVisible(true);
                  label2_text.setText(login.user_dates_arraylist.get(friend_id).getName()); 
                   }
                break;

             case 2:{
                  this.accepted_label3.setVisible(true); 
                  this.rejected_label3.setVisible(true);
                  this.person_image_label3.setVisible(true);
                  label3_text.setVisible(true);
                  label3_text.setText(login.user_dates_arraylist.get(friend_id).getName()); 
                   }
                break;

             case 3:{
                  this.accepted_label4.setVisible(true); 
                  this.rejected_label4.setVisible(true);
                  this.person_image_label4.setVisible(true);
                  label4_text.setVisible(true);
                  label4_text.setText(login.user_dates_arraylist.get(friend_id).getName()); 
                   }
                break;    





            }
      

     }
 
       public void add_all_requests_to_frame(String requesrs_line){
         disappear_all_labels();
         oreder_of_idArrayList.clear();
         counter=0;
         if(requesrs_line.equals("") || requesrs_line.equals(" ") ) return;
         String parts[]=requesrs_line.split("-",-1);
         
         for(String Part : parts){
              if(Part.equals("") || Part.equals(" ") ) continue;
              add_new_request(Integer.parseInt(Part));
              oreder_of_idArrayList.add(Integer.parseInt(Part));
              counter++;
         }

     }
      
       public void reject_request(int friend_id){
        
        

        String requetes_line = Read_from_file.translate_and_return_friend_request_line(Read_from_file.get_data_line_of_current_user());
        System.out.println("Request line "+requetes_line);
        String new_requests_line="";
         String parts[]=requetes_line.split("-",-1);

         for(String Part : parts){
                 if(Part.equals("") || Part.equals(" ") ) continue;

              if(Integer.parseInt(Part)!=friend_id){
                  if(new_requests_line.equals("") || new_requests_line.equals(" ") ){
                     new_requests_line=Part;
                    }else{
                     new_requests_line=new_requests_line+"-"+Part;       
                  }
                  
              }
         }

            String new_data_line=   Read_from_file.translate_and_return_data_line_after_added_new_friend_request(Read_from_file.get_data_line_of_current_user(), new_requests_line);
            Write_in_file.update_user_data_in_file(new_data_line,0,false);
       }

       public void accept_request(int friend_id){
        
        

        String friends_line = Read_from_file.translate_and_return_friends_line(Read_from_file.get_data_line_of_current_user());
        String new_freinds_line="";

                    if(friends_line.equals(" ")){
                     
                      new_freinds_line=String.valueOf(friend_id);
                    }else{
                        
                      new_freinds_line=String.valueOf(friend_id)+"-"+friends_line;       
                    }
          
                    
           
         //     String new_data_line  =   Read_from_file.translate_and_return_data_line_after_added_new_friend(Read_from_file.get_data_line_of_current_user(), new_freinds_line);
         //     Write_in_file.update_user_data_in_file(new_data_line,friend_id,false);
 
            //!--------
            
             String friends_line2 = Read_from_file.translate_and_return_friends_line(Read_from_file.get_data_line_of_any_user(friend_id));
            String new_freinds_line2="";

                    if(friends_line2.equals(" ")){
                     
                      new_freinds_line2=String.valueOf(login.indx_of_current_account);
                    }else{
                        
                      new_freinds_line2=String.valueOf(login.indx_of_current_account)+"-"+friends_line2;       
                    } 

           //*- --------------------------------- */       
           
         String requetes_line = Read_from_file.translate_and_return_friend_request_line(Read_from_file.get_data_line_of_current_user());
        System.out.println("Request line "+requetes_line);
        String new_requests_line="";


         String parts[]=requetes_line.split("-",-1);

         for(String Part : parts){
                 if(Part.equals("") || Part.equals(" ") ) continue;

              if(Integer.parseInt(Part)!=friend_id){
                  if(new_requests_line.equals("") || new_requests_line.equals(" ") ){
                     new_requests_line=Part;
                    }else{
                     new_requests_line=new_requests_line+"-"+Part;       
                  }
                  
              }
         }



           //*- --------------------------------- */         
   

           //* 
     

       //     String new_data_line  =   Read_from_file.translate_and_return_data_line_after_added_new_friend(Read_from_file.get_data_line_of_current_user(), new_freinds_line);
            
       
         String new_line_of_current_user = Read_from_file.translate_and_return_data_line_after_added_new_friend_and_remove_freind_reqest(Read_from_file.get_data_line_of_current_user(), new_requests_line, new_freinds_line);
       
           String new_data_line_of_friend_id =   Read_from_file.translate_and_return_data_line_after_added_new_friend(Read_from_file.get_data_line_of_any_user(friend_id), new_freinds_line2);
     //       String new_data_line_of_friend_id=   Read_from_file.translate_and_return_data_line_after_added_new_friend_request(Read_from_file.get_data_line_of_current_user(), new_requests_line);

            Read_from_file.lines_of_users_data.set(friend_id, new_data_line_of_friend_id);             
            Read_from_file.lines_of_users_data.set(login.indx_of_current_account, new_line_of_current_user);


         //   Write_in_file.update_user_data_in_file(new_data_line2,friend_id,true);
         //   Write_in_file.update_user_data_in_file(new_data_line,friend_id,false);
            Write_in_file.update_user_data_in_file("",0,false);
            //!--------
       }

       public void get_display_data_object(Display_Data_Frame d){
       this.display_Data_Frame = d ;
       }

       


     @Override
     public void mouseClicked(MouseEvent e) {
        if(e.getSource()==Back){

              
           this.setVisible(false);
           display_Data_Frame.setVisible(true);
      //     main_Frame.dispose();
      //     this.display_Data_Frame.dispose();
           
      //     main_Frame = new Main_Frame();
      //     display_Data_Frame = new Display_Data_Frame();
      //     friend_requests_frame Friend_requests_frame = new friend_requests_frame();
      //     Friend_frame friend_frame = new Friend_frame();
            
      //     main_Frame.get_display_data_object(display_Data_Frame);
         
      //     Friend_requests_frame.get_main_frame(main_Frame);
           

      //     friend_frame.get_main_frame(main_Frame);
      //     friend_frame.get_display_data_frame(display_Data_Frame);

  //           display_Data_Frame.get_main_frame(main_Frame);
    //       display_Data_Frame.get_friend_request_frame(Friend_requests_frame);
      //     display_Data_Frame.get_friend_frame(friend_frame);

            display_Data_Frame.setVisible(true);
           
         }else if(e.getSource()==rejected_label1){

              this.reject_request(oreder_of_idArrayList.get(0));

              add_all_requests_to_frame(Read_from_file.translate_and_return_friend_request_line(Read_from_file.get_data_line_of_current_user()));

         }else if(e.getSource()==rejected_label2){

              this.reject_request(oreder_of_idArrayList.get(1));

              add_all_requests_to_frame(Read_from_file.translate_and_return_friend_request_line(Read_from_file.get_data_line_of_current_user()));

         }else if(e.getSource()==rejected_label3){

              this.reject_request(oreder_of_idArrayList.get(2));

              add_all_requests_to_frame(Read_from_file.translate_and_return_friend_request_line(Read_from_file.get_data_line_of_current_user()));

         }else if(e.getSource()==rejected_label4){

              this.reject_request(oreder_of_idArrayList.get(3));

            add_all_requests_to_frame(Read_from_file.translate_and_return_friend_request_line(Read_from_file.get_data_line_of_current_user()));

  
         }else if(e.getSource()==accepted_label1){

           this.accept_request(oreder_of_idArrayList.get(0));

     //      this.reject_request(oreder_of_idArrayList.get(0));

            add_all_requests_to_frame(Read_from_file.translate_and_return_friend_request_line(Read_from_file.get_data_line_of_current_user()));

         }else if(e.getSource()==accepted_label2){
            
              this.accept_request(oreder_of_idArrayList.get(1));

          //    this.reject_request(oreder_of_idArrayList.get(1));

              add_all_requests_to_frame(Read_from_file.translate_and_return_friend_request_line(Read_from_file.get_data_line_of_current_user()));

         }else if(e.getSource()==accepted_label3){

           this.accept_request(oreder_of_idArrayList.get(2));

          //    this.reject_request(oreder_of_idArrayList.get(2));

              add_all_requests_to_frame(Read_from_file.translate_and_return_friend_request_line(Read_from_file.get_data_line_of_current_user()));

         }else if(e.getSource()==accepted_label4){

              this.accept_request(oreder_of_idArrayList.get(3));

           //   this.reject_request(oreder_of_idArrayList.get(3));

             add_all_requests_to_frame(Read_from_file.translate_and_return_friend_request_line(Read_from_file.get_data_line_of_current_user()));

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
         if(e.getSource()==Back){
            Back.setForeground(Color.red);
         }
     }



     @Override
     public void mouseExited(MouseEvent e) {
            if(e.getSource()==Back){
            Back.setForeground(new Color(204,204,0));
         }

     }

     
  
         
     

}
