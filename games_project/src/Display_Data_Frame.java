import java.awt.Color;
import java.awt.Font;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;


public class Display_Data_Frame extends JFrame implements MouseListener {


    ImageIcon backfround_iamge = new ImageIcon("backfround12.jpg");
    ImageIcon defult_personla_iamge = new ImageIcon("UserIcon.jpg");
    ImageIcon personal_information_icon_image = new ImageIcon("ID_Icon-removebg-preview.png");
    ImageIcon id_icon_image = new ImageIcon("ID ICon.png");
    ImageIcon email_icon_image = new ImageIcon("Email_icon.png");
    ImageIcon add_friend_icon_image = new ImageIcon("add_Friend-removebg-preview.png");
    ImageIcon my_friend_icon_image = new ImageIcon("My Friend icon2.png");
    ImageIcon friend_request_icon_image = new ImageIcon("Friend Request.png");
    ImageIcon Logout_icon_image = new ImageIcon("Logout icon.png");
    
   

    JLabel background;
    JLabel personal_image;
    JLabel ID_label_image ;
    JLabel Personal_Informaion_label_image ;
    JLabel Email_label_image ;
    JLabel Add_friend_label_image ;
    JLabel My_friend_label_image ;
    JLabel friend_request_label_image ;
    JLabel Logout_label_image ;

    JLabel name_text ;
    JLabel rank_text ;
    JLabel ID_text ;
    JLabel Email_text ;
    JLabel Add_friend_label_text ;
    JLabel My_friend_label_text ;
    JLabel friend_request_label_text ;
    JLabel Logout_label_text ;

     
     
     /* 
     login loggin ;
     New_Acc new_acc;
     add_friend_frame add_Friend_frame ;
     */
    
    Main_Frame main_Frame ;
    friend_requests_frame friend_Requests_frame ;
    Friend_frame friend_frame ;

     Display_Data_Frame(){

       
          
         this.setSize(900,630);
         this.setResizable(false);
         
         //!------------------------------------------
         
         background = new JLabel();
         background.setLayout(null);
         background.setIcon(backfround_iamge);
         this.add(background);
         
         //!------------------------------------------
         
         personal_image = new JLabel();
         personal_image.setIcon(defult_personla_iamge);
         personal_image.setBounds(565,30,300,300);
         background.add(personal_image); 
         


         //!------------------------------------------
         
         
         
         String name = login.user_dates_arraylist.get(login.indx_of_current_account).getName();
         name_text = new JLabel(name);
         name_text.setBounds(20,80,440,100);
         name_text.setForeground(new Color(64,64,64));
         name_text.setFont(new Font("Arial",Font.BOLD,33));
         background.add(name_text);
         


         //!------------------------------------------
         
         
         rank_text = new JLabel("noop");
         rank_text.setBounds(20,70,400,50);
         rank_text.setForeground(new Color(64,64,64));
         rank_text.setFont(new Font("Arial",Font.BOLD,33));
         background.add(rank_text);
         
         
         
         //!------------------------------------------
         
         
         Personal_Informaion_label_image = new JLabel();
         Personal_Informaion_label_image.setBounds(20,20,70,50);
         Personal_Informaion_label_image.setIcon(personal_information_icon_image);
         background.add(Personal_Informaion_label_image);
         
         
         //!------------------------------------------
         
         
         ID_label_image = new JLabel();
         ID_label_image.setBounds(20,165,40,40);
         ID_label_image.setIcon(id_icon_image);
         background.add(ID_label_image);
         



         //!------------------------------------------
         
         
         
         String ID = login.user_dates_arraylist.get(login.indx_of_current_account).getID();
         ID_text = new JLabel(ID);
         ID_text.setBounds(100,163,400,50);
         ID_text.setForeground(new Color(204,204,0));
         ID_text.setFont(new Font("Arial",Font.BOLD,33));
         background.add(ID_text);


         //!------------------------------------------
         
         
         Email_label_image = new JLabel();
         Email_label_image.setBounds(18,230,45,45);
         Email_label_image.setIcon(email_icon_image);
         background.add(Email_label_image);
         



         //!------------------------------------------
         
         
         
         
         String email = login.user_dates_arraylist.get(login.indx_of_current_account).getEmail(); 
         Email_text = new JLabel(email);
         Email_text.setBounds(100,230,600,50);
         Email_text.setForeground(new Color(204,204,0));
         Email_text.setFont(new Font("Arial",Font.BOLD,28));
         background.add(Email_text);
         


         //!------------------------------------------
         
         
         
         Add_friend_label_image = new JLabel();
         Add_friend_label_image.addMouseListener(this);
         Add_friend_label_image.setBounds(18,300,50,50);
         Add_friend_label_image.setIcon(add_friend_icon_image);
         background.add(Add_friend_label_image);
         

         
         
         //!------------------------------------------
         
         
         
         
         Add_friend_label_text = new JLabel("Add Friend");
         Add_friend_label_text.addMouseListener(this);
         Add_friend_label_text.setBounds(100,315,190,35);
         Add_friend_label_text.setForeground(new Color(204,204,0));
         Add_friend_label_text.setFont(new Font("Arial",Font.BOLD,35));
         background.add(Add_friend_label_text);
         



         //!------------------------------------------
         
         
         
         My_friend_label_image = new JLabel();
         My_friend_label_image.addMouseListener(this);
         My_friend_label_image.setBounds(18,380,50,50);
         My_friend_label_image.setIcon(my_friend_icon_image);
         background.add(My_friend_label_image);



         
         //!------------------------------------------
         
         
         My_friend_label_text = new JLabel("Friends");
         My_friend_label_text.addMouseListener(this);
         My_friend_label_text.setBounds(100,390,130,35);
         My_friend_label_text.setForeground(new Color(204,204,0));
         My_friend_label_text.setFont(new Font("Arial",Font.BOLD,35));
         background.add(My_friend_label_text);
         


         //!------------------------------------------
         
         
         
         friend_request_label_image = new JLabel();
         friend_request_label_image.addMouseListener(this);
         friend_request_label_image.setBounds(18,450,80,80);
         friend_request_label_image.setIcon(friend_request_icon_image);
         background.add(friend_request_label_image); 
         
         
         //!------------------------------------------
         
         friend_request_label_text = new JLabel("Friend Requests");
         friend_request_label_text.addMouseListener(this);
         friend_request_label_text.setBounds(105,480,280,35);
         friend_request_label_text.setForeground(new Color(204,204,0));
         friend_request_label_text.setFont(new Font("Arial",Font.BOLD,35));
         background.add(friend_request_label_text);
         

         //!------------------------------------------
         
         
         Logout_label_image = new JLabel();
         Logout_label_image.addMouseListener(this);
         Logout_label_image.setBounds(650,510,80,80);
         Logout_label_image.setIcon(Logout_icon_image);
         background.add(Logout_label_image); 
         


         //!------------------------------------------
         
         
         
         Logout_label_text = new JLabel("Logout");
         Logout_label_text.addMouseListener(this);
         Logout_label_text.setBounds(720,533,280,35);
         Logout_label_text.setForeground(new Color(204,204,0));
         Logout_label_text.setFont(new Font("Arial",Font.BOLD,35));
         background.add(Logout_label_text);
         
         
         //!------------------------------------------
      
         this.setVisible(false);
         this.setLocationRelativeTo(null);
     }

    /* 
       public void get_another_frames( add_friend_frame add_Friend_frame , login l,
                                       Friend_frame friend_frame , friend_requests_frame friend_Requests_frame , Main_Frame main_Frame  , New_Acc new_acc ){
         

        this.add_Friend_frame = add_Friend_frame ;
        this.loggin = l;
        this.friend_frame = friend_frame ;
        this. friend_Requests_frame = friend_Requests_frame ;
        this.main_Frame = main_Frame ;
        this.new_acc = new_acc ;
   
        }  
  */

      public void get_main_frame(Main_Frame main_Frame ){
              this.main_Frame = main_Frame ;
      }

       public void get_friend_request_frame(friend_requests_frame friend_Requests_frame ){
              this.friend_Requests_frame = friend_Requests_frame ;
      }

      public void get_friend_frame(Friend_frame friend_frame ){
              this.friend_frame = friend_frame ;
      }


          @Override
          public void mouseClicked(MouseEvent e) {



          if(e.getSource()==Add_friend_label_image || e.getSource()==Add_friend_label_text ){
              Main_Frame.button_sounds();
           add_friend_frame add_Friend_frame = new add_friend_frame();

           }else if(e.getSource()==friend_request_label_image || e.getSource()==friend_request_label_text ){

                  Main_Frame.button_sounds();
                 friend_Requests_frame. add_all_requests_to_frame(Read_from_file.translate_and_return_friend_request_line(Read_from_file.get_data_line_of_current_user()));
                 friend_Requests_frame.setVisible(true);
                 this.setVisible(false);
            
      
              

            }else if(e.getSource()==My_friend_label_image || e.getSource()==My_friend_label_text ){
                  
             Main_Frame.button_sounds();     
            friend_frame.add_all_Friend_to_frame(Read_from_file.translate_and_return_friends_line(Read_from_file.get_data_line_of_current_user()));
            friend_frame.setVisible(true);
            this.setVisible(false);
           
          }else if(e.getSource()==Logout_label_image || e.getSource()==Logout_label_text) {
            System.exit(0);
            /* 
                         /* 
                         loggin.setVisible(true);
                         
                         //        this.setVisible(false);
                         //        main_Frame.setVisible(false);
                         this.dispose();
                         this.main_Frame.dispose();
                         this.friend_frame.dispose();
                         this.friend_Requests_frame.dispose();
                         login l = new login();
                         
                         */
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

            if(e.getSource()==Add_friend_label_image || e.getSource()==Add_friend_label_text ){

                     Add_friend_label_text.setForeground(Color.red);


            }else if(e.getSource()==My_friend_label_image || e.getSource()==My_friend_label_text ){


                My_friend_label_text.setForeground(Color.red);


             }else if(e.getSource()==friend_request_label_image || e.getSource()==friend_request_label_text ){


                friend_request_label_text.setForeground(Color.red);


             }else if(e.getSource()==Logout_label_image || e.getSource()==Logout_label_text ){

                Logout_label_text.setForeground(Color.red);

          }


     }

     @Override
     public void mouseExited(MouseEvent e) {

         if(e.getSource()==Add_friend_label_image || e.getSource()==Add_friend_label_text ){


                  Add_friend_label_text.setForeground(new Color(204,204,0));


          }else if(e.getSource()==My_friend_label_image || e.getSource()==My_friend_label_text ){


                My_friend_label_text.setForeground(new Color(204,204,0));


          }else if(e.getSource()==friend_request_label_image || e.getSource()==friend_request_label_text ){


                friend_request_label_text.setForeground(new Color(204,204,0));


          }else if(e.getSource()==Logout_label_image || e.getSource()==Logout_label_text ){

            
                Logout_label_text.setForeground(new Color(204,204,0));
           
     }     
   }

}