import javax.swing.*;
import java.awt.*;


public class Loading_Page extends Model_Frame {

        //!-----------------------------------------------------

          JProgressBar loding =new JProgressBar();
          JLabel loadingPAGE = new JLabel("Loading....");

        //!-----------------------------------------------------

     //!Constructor

    Loading_Page() {

        //!-----------------------------------------------------

            loding.setValue(0);
            loding.setBounds(0,700,1540,80);
            loding.setStringPainted(true);
            loding.setFont(new Font("MV Boli",Font.BOLD,40));
            loding.setForeground(new Color(20, 200, 0));
            loding.setBackground(Color.black);

        //!-----------------------------------------------------

            loadingPAGE.setBounds(680,780,300,40);
            loadingPAGE.setFont(new Font("MV Boli",Font.BOLD,40));
            loadingPAGE.setForeground(new Color(20, 200, 0));

        //!-----------------------------------------------------

            this.add(loadingPAGE);
            this.add(loding);
            fill();
    }

        //!-----------------------------------------------------

    public void fill(){
            int counter = 0 ;
        while (counter<=100){
                loding.setValue(counter);
            try {
                Thread.sleep(50);       //! time of one counter
            } catch (InterruptedException e) {
                e.printStackTrace();          //! print of counter
            }
                counter+=1;
        }
            loding.setString("COMPLETE...");
           if(loding.getString().equals("COMPLETE...")){
               this.dispose();
               MainPage mainPage = new MainPage();
               mainPage.setVisible(true);

           }

    }
        //!-----------------------------------------------------

}