import javax.swing.*;

public class pac_man extends JFrame  {
   private int row=21;
    private  int coloumn=19;
    private   int size =32;
    private   int width = coloumn*size;
    private   int height =row*size;

     pac_man(){

         panelpacman omar1= new panelpacman();
         this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
         this.setResizable(false);
         this.setTitle("PAC-MAN");
         this.setVisible(true);
         this.setSize(width,height);
         this.setLocationRelativeTo(null);
         this.add(omar1);
         this.pack();
     }


















}
