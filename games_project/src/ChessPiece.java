import javax.swing.*;
import java.awt.*;
import javax.swing.event.*;
import java.awt.event.*;
import java.io.IOException;
import java.util.ArrayList;


public class ChessPiece {
    private BoardButtons currentButton;
    private ImageIcon pieceimage;
    protected Color color;
    String currentButtonString;

    ChessPiece(String str,Color c,String s){
        setpieceImage(str);
        setColor(c);
        setCurrentButtonString(s);
    }


    public void setPossibleMovesAL(){
        System.out.println("i am the parent class method ");
    }
    public void modifyPossipleMoves(ArrayList<BoardButtons> newPossibleMovesAL){
        System.out.println("i am the parent class method");
    }
    public void setImiginaryPossibleNovesAL(){
        System.out.println("i am the parent class method");
    }
    public ArrayList<BoardButtons> getImiginaryPossibleNovesAL(){
        System.out.println("i am the parent class method");
        return MyFrame.boardButtonsAL;
    }
    public ArrayList<BoardButtons> getPossibleMovesAL(){
        System.out.println("i am the parent class method (getter)");
        return MyFrame.boardButtonsAL;
    }
    // دا اى كلام بس علشان احل مشكلة ال methode calling


    public void setpieceImage(String s) {
        pieceimage = new ImageIcon(s);
    }
    public ImageIcon getpieceimage(){
        return pieceimage;
    }
    public void setColor(Color color) { // white piece or black piece
        this.color = color;
    }
    public Color getColor(){
        return color;
    }
    public void setCurrentButtonString(String currentButtonString) {
        this.currentButtonString = currentButtonString;
    }
    public String getCurrentButtonString(){
        return currentButtonString;
    }
    public void setCurrentButton(BoardButtons myButton) {
        this.currentButton = myButton;
    }
    public BoardButtons getCurrentButton() {
        return currentButton;
    }
}
