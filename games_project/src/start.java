import javax.swing.*;

public class start {
    start (){

        int boardWidth=360;
        int boardHeight=640;
       /*ابعاد الفريمه
       السبب ان دي ابعاد الصوره بتاعه الخلفيه
        */
        FlappyBird flappyBird=new FlappyBird();
        JFrame frame=new JFrame("Flappy Bird");
        frame.setSize(boardWidth,boardHeight);
        frame.setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);
        frame.add(flappyBird);
        frame.pack();/*علشان تخلي البعاد بتاعه البار اللي فوق مش محسوبه فخليت البانل ابعادها نفس ابعاد الصوره */
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);
        flappyBird.requestFocus();
        frame.setVisible(true);
    }
}
