import java.awt.Font;
import java.awt.event.MouseListener;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import java.awt.event.MouseEvent;



public class Friend_frame extends friend_requests_frame implements MouseListener  {

        ImageIcon person_icon = new ImageIcon("Icon_image.png");
        JLabel Back ;

        /* 
        add_friend_frame add_Friend_frame ;
        Display_Data_Frame display_Data_Frame ;
        login loggin ;
        friend_requests_frame friend_Requests_frame ;
        Main_Frame main_Frame ;
        New_Acc new_acc;
        */
        Main_Frame main_Frame ;
        Display_Data_Frame display_Data_Frame ;

     Friend_frame(){

        super();

        
        
        super.titel.setText("Friends");
        super.titel.setBounds(300,10,400,70);
        super.titel.setFont(new Font("Arial",Font.BOLD,70));
        
        //!----------------------------------------------
        
        this.Back = super.Back;
        this.Back.addMouseListener(this);
        
        //!----------------------------------------------
        
        super.person_image_label.setIcon(person_icon);
        super.person_image_label2.setIcon(person_icon);
        super.person_image_label3.setIcon(person_icon);
        super.person_image_label4.setIcon(person_icon);
        
        
        //!----------------------------------------------
        
        super.person_image_label.setBounds(60,100,100,100);
        super.person_image_label2.setBounds(60,220,100,100);
        super.person_image_label3.setBounds(60,340,100,100);
        super.person_image_label4.setBounds(60,460,100,100);
        
        
        
        //!----------------------------------------------
        
        
        
        super.label_text.setBounds(200,140,700,40);
        super.label2_text.setBounds(200,260,700,40);
        super.label3_text.setBounds(200,380,700,40);
        super.label4_text.setBounds(200,500,700,40);
        
        
        //!----------------------------------------------
        
        
        add_all_Friend_to_frame(Read_from_file.translate_and_return_friends_line(Read_from_file.get_data_line_of_current_user()));
        
        super.setVisible(false);


     }
/* 
      public void get_another_frames( add_friend_frame add_Friend_frame , Display_Data_Frame display_Data_Frame ,
                                       login l , friend_requests_frame friend_Requests_frame , Main_Frame main_Frame  , New_Acc new_acc ){
         

        this.add_Friend_frame = add_Friend_frame ;
        this.display_Data_Frame = display_Data_Frame ;
        this.loggin = l ;
        this. friend_Requests_frame = friend_Requests_frame ;
        this.main_Frame = main_Frame ;
        this.new_acc = new_acc ;
   
        }   
*/

     @Override
     public void appear_all_labels(){
         super.appear_all_labels();
        super.accepted_label1.setVisible(false);
        super.accepted_label2.setVisible(false);
        super.accepted_label3.setVisible(false);
        super.accepted_label4.setVisible(false);

        super.rejected_label1.setVisible(false);
        super.rejected_label2.setVisible(false);
        super.rejected_label3.setVisible(false);
        super.rejected_label4.setVisible(false);

     }

       public void get_main_frame(Main_Frame main_Frame){
          this.main_Frame = main_Frame ;
       }

         public void get_display_data_frame(Display_Data_Frame display_Data_Frame){
          this.display_Data_Frame= display_Data_Frame;
       }

    public void add_new_friend(int friend_id){
        /* 
         if(friend_requests_frame.frequancy_friend_requests.containsKey(String.valueOf(friend_id))){
             return ;
         }else{
             friend_requests_frame.frequancy_friend_requests.put(String.valueOf(friend_id),1);
         }
*/
                       switch (counter) {
              case 0:{
                  this.person_image_label.setVisible(true);
                  label_text.setVisible(true);
                  label_text.setText(login.user_dates_arraylist.get(friend_id).getName()); 
                   }
                break;

              case 1:{
                  this.person_image_label2.setVisible(true);
                  label2_text.setVisible(true);
                  label2_text.setText(login.user_dates_arraylist.get(friend_id).getName()); 
                   }
                break;

             case 2:{
                  this.person_image_label3.setVisible(true);
                  label3_text.setVisible(true);
                  label3_text.setText(login.user_dates_arraylist.get(friend_id).getName()); 
                   }
                break;

             case 3:{
                  this.person_image_label4.setVisible(true);
                  label4_text.setVisible(true);
                  label4_text.setText(login.user_dates_arraylist.get(friend_id).getName()); 
                   }
                break;    





            }
      

    }


     public void add_all_Friend_to_frame(String Friends_line){ //*  1-2-3
               disappear_all_labels();
         oreder_of_idArrayList.clear();
         counter=0;
         if(Friends_line.equals("") || Friends_line.equals(" ")) return;
         String parts[]=Friends_line.split("-",-1);
      
         for(String Part : parts){
              add_new_friend(Integer.parseInt(Part));
              oreder_of_idArrayList.add(Integer.parseInt(Part));
              counter++;
         }

     }


          @Override
     public void mouseClicked(MouseEvent e) {

             if(e.getSource()==super.Back){

           this.setVisible(false);
           display_Data_Frame.setVisible(true);
                /* 
           this.dispose();
           main_Frame.dispose();
           this.display_Data_Frame.dispose();
           
           main_Frame = new Main_Frame();
           display_Data_Frame = new Display_Data_Frame();
           friend_requests_frame Friend_requests_frame = new friend_requests_frame();
           Friend_frame friend_frame = new Friend_frame();
            
           main_Frame.get_display_data_object(display_Data_Frame);
         
           Friend_requests_frame.get_main_frame(main_Frame);
           

           friend_frame.get_main_frame(main_Frame);
           friend_frame.get_display_data_frame(display_Data_Frame);

           display_Data_Frame.get_main_frame(main_Frame);
           display_Data_Frame.get_friend_request_frame(Friend_requests_frame);
           display_Data_Frame.get_friend_frame(friend_frame);

            display_Data_Frame.setVisible(true);
           */
           

              }

      }
     


    }
