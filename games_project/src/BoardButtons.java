import javax.swing.*;
import java.awt.*;
import javax.swing.event.*;
import java.awt.event.*;

public class BoardButtons extends JButton{
    private ImageIcon image;
    private ChessPiece chessPiece;
    private Color mainColor;
    private Color currentColor;

    BoardButtons(ChessPiece piece,Color wb,String txt){
        setImage(piece);
        setPiece(piece);
        setMainColor(wb);
        setText(txt);
        setCurrentColor(wb);
    }
    public void paintComponent(Graphics g){
        if(getBackground()!=null){
            g.setColor(getBackground());
            g.fillRect(0,0,getWidth(),getHeight());
        }
        super.paintComponent(g);
    }
    public void setImage(ChessPiece chessPiece){
        if(chessPiece!=null){
            image=chessPiece.getpieceimage();
            setIcon(image);
        }
    }
    public Boolean hasAPiece(){
        if (this.getPiece() != null) {
            return true;
        }
        else return false;
    }
    public void setPiece(ChessPiece chesspiece){
        this.chessPiece=chesspiece;
    }
    public ChessPiece getPiece(){
        return chessPiece;
    }
    public void setMainColor(Color color){
        this.mainColor=color;
    }
    public Color getMainColor(){
        return mainColor;
    }
    public void setCurrentColor(Color color){
        currentColor=color;
    }
    public Color getCurrentColor(){
        return currentColor;
    }
}
