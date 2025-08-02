

import java.awt.Color;
import java.awt.Font;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class Personal_information extends JFrame {

        ImageIcon background = new ImageIcon("D:\\Abdo\\programming\\JAVA\\صور للتمارين\\background4.jpg");
        ImageIcon my_img = new ImageIcon();
        JLabel information ;
        JPanel panel ;
        String name,email,phone,collage,department,gender,Pass;

    Personal_information(){
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLayout(null);
        this.setSize(800,600);
        JLabel label_background = new JLabel();
        label_background.setIcon(background);
        label_background.setBounds(0,0,800,600);   
        label_background.setLayout(null);     
        this.setContentPane(label_background);
        
        panel = new JPanel();
        panel.setBackground(Color.white);
        panel.setBounds(60,100,240,350);
        label_background.add(panel);


      //  ImageIcon img = new ImageIcon("D:\\Abdo\\programming\\JAVA\\صور للتمارين\\background5.png");
        //ImageIcon img = new ImageIcon("D:\\Abdo\\programming\\JAVA\\صور للتمارين\\back_ground6.jpg");
        ImageIcon img = new ImageIcon("D:\\Abdo\\programming\\JAVA\\صور للتمارين\\back7.jpg");
        JLabel img_label = new JLabel();
        img_label.setIcon(img);
        img_label.setLayout(null);
        JPanel panel2 = new JPanel();
        panel2.setBackground(Color.white);
        panel2.setBounds(350,100,400,350);
        panel2.add(img_label);
        label_background.add(panel2);
        
      

        information = new JLabel(
            "<html>"+
            "Name       : "+name+"<br><br>"+
            "E-MAIL     : "+email+"<br><br>"+
            "PHONE      : "+phone+"<br><br>"+
            "Collage    : "+collage+"<br><br>"+
            "Department : "+department+"<br><br>"+
            "<html>");
        
         information.setBounds(20,0,400,350);  
         information.setFont(new Font("Arial",Font.BOLD,25)); 
       //  information.setForeground(new Color(50,103,50));
         information.setForeground(Color.yellow);
         img_label.add(information);

        

        this.setLocationRelativeTo(null);
        this.setVisible(false);
    }

      public void setInformation(String name, String Email,String PHONE,String Collage,String Department , String pass){
         this.name=name;
         this.email=Email;
         this.phone=PHONE;
         this.collage=Collage;
         this.department=Department;
         this.Pass=pass;

         information.setText(    
            "<html>"+
            "Name       : "+name+"<br><br>"+
            "E-MAIL     : "+email+"<br><br>"+
            "PHONE      : "+phone+"<br><br>"+
            "Collage    : "+collage+"<br><br>"+
            "Department : "+department+"<br><br>"+
            "<html>");
      }

      public void setPersonal_img(ImageIcon img){

       JLabel label = new JLabel();
       label.setIcon(img);
       panel.add(label);
      }

}
