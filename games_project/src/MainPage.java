import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

    public class MainPage extends Model_Frame implements ActionListener {

//!-----------------------------------------------------

        JButton Play = new JButton(" Play ");
        JLabel homePage = new JLabel(" HOME PAGE ");

//!-----------------------------------------------------

//! Constructor
    MainPage(){

//!-----------------------------------------------------

        Play.setBounds(600,650,350,90);
        Play.setForeground(Color.YELLOW);
        Play.setFont(new Font("MV Boli",Font.BOLD,60));
        Play.setFocusable(false);
        Play.setBackground(Color.black);
        this.add(Play);
        Play.addActionListener(this);

//!-----------------------------------------------------

        homePage.setBounds(500,30,600,100);
        homePage.setFont(new Font("MV Boli",Font.BOLD,70));
        homePage.setForeground(new Color(0, 0, 0));
        this.add(homePage);

//!-----------------------------------------------------

    }

@Override
    public void actionPerformed(ActionEvent e) {
    // page play
        if(e.getSource()==Play){
            this.dispose();
            Play play = new Play();
        }

    }
}
