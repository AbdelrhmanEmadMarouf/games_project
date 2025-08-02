

import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

import javax.swing.*;

public class New_Acc extends JFrame implements MouseListener {
    
 
    ImageIcon background = new ImageIcon("background4.jpg");
  
    static int id;
    JTextField full_name;
    JTextField email;
    JTextField phone;
    JTextField Day;
    JTextField Month;
    JTextField Year;
    JTextField Country;
    JTextField pass;
    JButton Submit ;
    Personal_information pp;
    JButton Upload_Photo ;
    String username,password;
    JButton back ;
    JRadioButton male ;
    JRadioButton female ;
    String photoPath;
    JLabel Back;
    

    /* 
    add_friend_frame add_Friend_frame ;
    Display_Data_Frame display_Data_Frame ;
    Friend_frame friend_frame ;
    friend_requests_frame friend_Requests_frame ;
    Main_Frame main_Frame ;
    login loggin ;
     */

       

   
        New_Acc(){
       
        
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLayout(null);
        this.setExtendedState(JFrame.MAXIMIZED_BOTH);
        this.setUndecorated(true);

        //!-----------------------------------------------
        
        
        JLabel label_background = new JLabel();
        label_background.setIcon(background);
        label_background.setBounds(0,0,800,600);   
        label_background.setLayout(null);     
        this.setContentPane(label_background);
        
        //!-----------------------------------------------
        
        
        
        JLabel Titel = new JLabel("حساب جديد");
        Titel.setBounds(570,70,500,100);
        Titel.setFont(new Font("Arial",Font.BOLD,110));
        Titel.setForeground(Color.yellow);
        label_background.add(Titel);
        
        
        //!-----------------------------------------------
        
        
        JLabel second_name_JLabel = new JLabel("Full Name");
        second_name_JLabel.setFont(new Font("Arial",Font.BOLD,40));
        second_name_JLabel.setForeground(Color.white);
        second_name_JLabel.setBounds(300,215,300,40);
        label_background.add(second_name_JLabel);

        
        //!-----------------------------------------------
        
        full_name = new JTextField();
        full_name.addMouseListener(this);
        full_name.setBounds(300,270,400,50);
        full_name.setFont(new Font("Arial",Font.BOLD,35));
        label_background.add(full_name);



        //!-----------------------------------------------
        
        
        
        JLabel email_JLabel = new JLabel("Email");
        email_JLabel.setFont(new Font("Arial",Font.BOLD,40));
        email_JLabel.setForeground(Color.white);
        email_JLabel.setBounds(850,225,300,40);
        label_background.add(email_JLabel);



        //!-----------------------------------------------
        
        
        
        email = new JTextField();
        email.setBounds(850,267,400,45);
        email.setFont(new Font("Arial",Font.BOLD,35));
        label_background.add(email);
        

        //!-----------------------------------------------
        
        
        
        JLabel phone_JLabel = new JLabel("Phone number");
        phone_JLabel.setFont(new Font("Arial",Font.BOLD,40));
        phone_JLabel.setForeground(Color.white);
        phone_JLabel.setBounds(300,325,300,40);
        label_background.add(phone_JLabel);
        
        
        //!-----------------------------------------------
        
        phone = new JTextField();
        phone.addMouseListener(this);
        phone.setBounds(300,370,400,50);
        phone.setFont(new Font("Arial",Font.BOLD,35));
        label_background.add(phone);
        
        
        //!-----------------------------------------------
        
        
        JLabel pass_JLabel = new JLabel("Password");
        pass_JLabel.setFont(new Font("Arial",Font.BOLD,40));
        pass_JLabel.setForeground(Color.white);
        pass_JLabel.setBounds(850,323,300,40);
        label_background.add(pass_JLabel);
        
        
        //!-----------------------------------------------
        
        
        pass = new JTextField();
        pass.addMouseListener(this);
        pass.setBounds(850,370,400,47);
        pass.setFont(new Font("Arial",Font.BOLD,35));
        label_background.add(pass);
        



        //!-----------------------------------------------
        
        
        JLabel Day_JLabel = new JLabel("Day");
        Day_JLabel.setFont(new Font("Arial",Font.BOLD,40));
        Day_JLabel.setForeground(Color.white);
        Day_JLabel.setBounds(320,430,200,45);
        label_background.add(Day_JLabel);



        //!-----------------------------------------------
        
        Day = new JTextField();
        Day.addMouseListener(this);
        Day.setBounds(300,480,120,50);
        Day.setFont(new Font("Arial",Font.BOLD,35));
        label_background.add(Day);



        //!-----------------------------------------------
        
        
        
        
        JLabel Month_JLabel = new JLabel("Month");
        Month_JLabel.setFont(new Font("Arial",Font.BOLD,40));
        Month_JLabel.setForeground(Color.white);
        Month_JLabel.setBounds(450,430,200,45);
        label_background.add(Month_JLabel);
        
        
        //!-----------------------------------------------
        
        
        Month = new JTextField();
        Month.addMouseListener(this);
        Month.setBounds(450,480,120,50);
        Month.setFont(new Font("Arial",Font.BOLD,35));
        label_background.add(Month);
        
        
        //!-----------------------------------------------
        
        
        
        JLabel Year_JLabel = new JLabel("Year");
        Year_JLabel.setFont(new Font("Arial",Font.BOLD,40));
        Year_JLabel.setForeground(Color.white);
        Year_JLabel.setBounds(620,430,200,45);
        label_background.add(Year_JLabel);
        
        //!-----------------------------------------------
        
        
        Year = new JTextField();
        Year.addMouseListener(this);
        Year.setBounds(600,480,120,50);
        Year.setFont(new Font("Arial",Font.BOLD,35));
        label_background.add(Year);
        
        
        //!-----------------------------------------------
        
        
        JLabel Country_JLabel = new JLabel("Country");
        Country_JLabel.setFont(new Font("Arial",Font.BOLD,40));
        Country_JLabel.setForeground(Color.white);
        Country_JLabel.setBounds(850,420,300,40);
        label_background.add(Country_JLabel);
        
        //!-----------------------------------------------
        
        
        Country = new JTextField();
        Country.addMouseListener(this);
        Country.setBounds(850,470,400,50);
        Country.setFont(new Font("Arial",Font.BOLD,35));
        label_background.add(Country);
        
        
        //!-----------------------------------------------
        
        JPanel male_femall_Panel = new JPanel();
        male_femall_Panel.setBounds(300,550,300,50);
        male_femall_Panel.setLayout(new FlowLayout());
        label_background.add(male_femall_Panel);
        


        //!-----------------------------------------------
        
        
        
        male = new JRadioButton("Male");
        male.addMouseListener(this);
        male.setFocusable(false); 
        male.setFont(new Font("Arial",Font.BOLD,30));
        male_femall_Panel.add(male);
        


        //!-----------------------------------------------
        
        
        female = new JRadioButton("Female");
        female.addMouseListener(this);
        female.setFocusable(false); 
        female.setFont(new Font("Arial",Font.BOLD,30));
        male_femall_Panel.add(female);



        //!-----------------------------------------------
        
        
        
        ButtonGroup group = new ButtonGroup();
        group.add(male);
        group.add(female);



        //!-----------------------------------------------
        //!-----------------------------------------------
        
        Upload_Photo = new JButton("Upload Photo");
        Upload_Photo.setBounds(850,550,300,50);
        Upload_Photo.setFont(new Font("Arial",Font.BOLD,35));
        Upload_Photo.setFocusable(false);
        Upload_Photo.addMouseListener(this);
        label_background.add(Upload_Photo);
        
        //!-----------------------------------------------
        
        
        Submit = new JButton("Submit");
        Submit.setEnabled(false);
        Submit.setBounds(620,650,300,50);
        Submit.setFont(new Font("Arial",Font.BOLD,35));
        Submit.setFocusable(false);
        Submit.addMouseListener(this);
        label_background.add(Submit);
        


        //!-----------------------------------------------
        
        
        
        JLabel warning = new JLabel("Enter بعد اكمال البيانات اضفط ");
        warning.setBounds(605,700,350,100);
        warning.setForeground(Color.yellow);
        warning.setFont(new Font("Arial",Font.BOLD,30));
        label_background.add(warning);
        


        //!-----------------------------------------------
        
        
        
        Back = new JLabel("Back");
        Back.addMouseListener(this);
        Back.setBounds(30,50,300,100);
        Back.setFont(new Font("Arial",Font.BOLD,100));
        Back.setForeground(Color.yellow);
        label_background.add(Back);
        
        
        //!-----------------------------------------------


        this.setLocationRelativeTo(null);
        this.setVisible(true);
    }
    
         /* 
          public void get_another_frames( add_friend_frame add_Friend_frame , Display_Data_Frame display_Data_Frame ,
                                       Friend_frame friend_frame , friend_requests_frame friend_Requests_frame , Main_Frame main_Frame  , login l ){
         
      
        this.add_Friend_frame = add_Friend_frame ;
        this.display_Data_Frame = display_Data_Frame ;
        this.friend_frame = friend_frame ;
        this. friend_Requests_frame = friend_Requests_frame ;
        this.main_Frame = main_Frame ;
        this.loggin=l;
   
        } 

          */

          static  public String getCurrentId(){

             String current_id;

             current_id = Read_from_file.read_from_id_file();

             int id_val = Integer.parseInt(current_id);

             id_val++;

             current_id=String.valueOf(id_val);

             Write_in_file.write_id(current_id);

             return current_id;   
         }



    
          private void collect_data(){

            String ID = getCurrentId();
            String name = this.full_name.getText();
            String email = this.email.getText();
            String country = this.Country.getText();
            String phone = this.phone.getText();
            String gender = null;


           if( male.isSelected() ){
                   gender="Male";
            }else if(female.isSelected()){
                   gender="Female";         
            }


            String day = this.Day.getText();
            String month = this.Month.getText();
            String year = this.Year.getText();
            String photo_path = this.photoPath;
            String Score ="0";
            String pass = this.pass.getText();

            login.indx_of_current_account=Integer.parseInt(ID);

            Write_in_file.write_user_data(ID, name, email, pass, phone, country, gender, day, month, year, photo_path, Score);

            login.user_dates_arraylist.add(new User_Date(ID, name, email, phone, country, gender, day, month, year, phone,Score,pass," "," "));

            Read_from_file.lines_of_users_data.add(ID+"|"+name+"|"+email+"|"+pass+"|"+phone+"|"+country+"|"+gender+"|"+day+"|"+month+"|"+year+"|"+photo_path+"|"+Score+"|"+" "+"|"+" ");
            
    }

  
     
         @Override
         public void mouseClicked(MouseEvent e) {

                 if(e.getSource()==Submit){
             
                       this.collect_data();
                       this.dispose();

           friend_requests_frame Friend_requests_frame = new friend_requests_frame();
           Friend_frame friend_frame = new Friend_frame();
           Display_Data_Frame display_Data_Frame = new Display_Data_Frame();
           Main_Frame main_Frame = new Main_Frame();
            
           main_Frame.get_display_data_object(display_Data_Frame);

           Friend_requests_frame.get_main_frame(main_Frame);
           Friend_requests_frame.get_display_data_frame(display_Data_Frame);

           friend_frame.get_main_frame(main_Frame);
           friend_frame.get_display_data_frame(display_Data_Frame);

           display_Data_Frame.get_main_frame(main_Frame);
           display_Data_Frame.get_friend_request_frame(Friend_requests_frame);
           display_Data_Frame.get_friend_frame(friend_frame);
           
                     //  main_Frame.set_account_name();
                     
  
                       

                    

         //  Main_Frame main_Frame = new Main_Frame();
         //   main_Frame.get_login_object(loggin);

                   }else if(  e.getSource()==Upload_Photo  ){
 
                       JFileChooser fileChooser = new JFileChooser();
            
                       int response = fileChooser.showOpenDialog(null);

                                 if(response==fileChooser.APPROVE_OPTION){

                                         ImageIcon img = new ImageIcon(fileChooser.getSelectedFile().getAbsolutePath());
                                         this.photoPath=fileChooser.getSelectedFile().getAbsolutePath();
                                  }


                      }else if(    e.getSource()==this.full_name || e.getSource()==this.email || e.getSource()==this.phone ||
                                   e.getSource()==this.pass || e.getSource()==this.Day || e.getSource()==this.Month ||
                                   e.getSource()==this.Year || e.getSource()==this.Country || e.getSource()==this.pass  ){
                                    

                                      if(!this.full_name.getText().trim().isEmpty() && 
                                      !this.email.getText().trim().isEmpty() && 
                                      !this.Year.getText().trim().isEmpty()  &&
                                      !this.Month.getText().trim().isEmpty() &&
                                      !this.Day.getText().trim().isEmpty()   &&
                                      !this.Country.getText().trim().isEmpty() &&
                                      !this.pass.getText().trim().isEmpty()  &&
                                      !this.phone.getText().trim().isEmpty() && 
                                      (this.male.isSelected() || this.female.isSelected())
                                       ){
                                      
                                          this.Submit.setEnabled(true);

                                       }else{

                                          this.Submit.setEnabled(false);

                                       }


                      }else if(e.getSource()==Back){

                       this.dispose();
                       login loggin = new login();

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

               Back.setForeground(Color.yellow);

            }
         }


    }
    
     
    


