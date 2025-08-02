import java.awt.*;
import java.util.ArrayList;

public class BKing extends ChessPiece {
    private ArrayList<BoardButtons> possibleMovesAL=new ArrayList<>();
    public static ArrayList<BoardButtons> possibleMovesAL_betweenKings =new ArrayList<>();
    public static String kingCurrentPosition;
    BKing(String str, String s){
        super(str,Color.black,s);
        kingCurrentPosition=s;
    }
    public void setPossibleMovesAL() {
        possibleMovesAL.clear();
        possibleMovesAL_betweenKings.clear();
        char ch = getCurrentButtonString().charAt(0);
        int mainInt = ch - '0';
        char mainChar = getCurrentButtonString().charAt(1);

        String oneUpperButton = Integer.toString(mainInt);
        oneUpperButton += (char) (mainChar + 1);
        String oneDownButton = Integer.toString(mainInt);
        oneDownButton += (char) (mainChar - 1);

        String RightButton = Integer.toString(mainInt + 1);
        RightButton += (char) (mainChar);
        String LeftButton = Integer.toString(mainInt - 1);
        LeftButton += (char) (mainChar);

        String rightUpperDiagonalButton = Integer.toString(mainInt + 1);
        rightUpperDiagonalButton += (char) (mainChar + 1);
        String leftUpperDiagonalButton = Integer.toString(mainInt - 1);
        leftUpperDiagonalButton += (char) (mainChar + 1);

        String rightDownDiagonalButton = Integer.toString(mainInt + 1);
        rightDownDiagonalButton += (char) (mainChar - 1);
        String leftDownDiagonalButton = Integer.toString(mainInt - 1);
        leftDownDiagonalButton += (char) (mainChar - 1);

        for (int i = 0; i < 64; i++) {
            if (MyFrame.boardButtonsAL.get(i).getText().equals(oneUpperButton)) {
                Boolean y = true;
                for (int j = 0; j < MyFrame.whitePieceAl.size(); j++) {
                    if (!(MyFrame.whitePieceAl.get(j) instanceof Pone)) {
                        for (int k = 0; k < MyFrame.whitePieceAl.get(j).getPossibleMovesAL().size(); k++) {
                            if (MyFrame.whitePieceAl.get(j).getPossibleMovesAL().get(k).getText().equals(oneUpperButton)) {
                                y = false;
                                break;
                            }
                        }
                    } else {
                        for (int k = 0; k < ((Pone) MyFrame.whitePieceAl.get(j)).getPossibleMovesAL_diagonal().size(); k++) {
                            if (((Pone) MyFrame.whitePieceAl.get(j)).getPossibleMovesAL_diagonal().get(k).getText().equals(oneUpperButton)) {
                                y = false;
                                break;
                            }
                        }
                    }
                    if (!y) {
                        break;
                    }
                }
                if (y) {
                    possibleMovesAL.add(MyFrame.boardButtonsAL.get(i));
                }
            } else if (MyFrame.boardButtonsAL.get(i).getText().equals(oneDownButton)) {
                Boolean y = true;
                for (int j = 0; j < MyFrame.whitePieceAl.size(); j++) {
                    if (!(MyFrame.whitePieceAl.get(j) instanceof Pone)) {
                        for (int k = 0; k < MyFrame.whitePieceAl.get(j).getPossibleMovesAL().size(); k++) {
                            if (MyFrame.whitePieceAl.get(j).getPossibleMovesAL().get(k).getText().equals(oneDownButton)) {
                                y = false;
                                break;
                            }
                        }
                    } else {
                        for (int k = 0; k < ((Pone) MyFrame.whitePieceAl.get(j)).getPossibleMovesAL_diagonal().size(); k++) {
                            if (((Pone) MyFrame.whitePieceAl.get(j)).getPossibleMovesAL_diagonal().get(k).getText().equals(oneDownButton)) {
                                y = false;
                                break;
                            }
                        }
                    }
                    if (!y) {
                        break;
                    }
                }
                if (y) {
                    possibleMovesAL.add(MyFrame.boardButtonsAL.get(i));
                }
            } else if (MyFrame.boardButtonsAL.get(i).getText().equals(rightUpperDiagonalButton)) {
                Boolean y = true;
                for (int j = 0; j < MyFrame.whitePieceAl.size(); j++) {
                    if (!(MyFrame.whitePieceAl.get(j) instanceof Pone)) {
                        for (int k = 0; k < MyFrame.whitePieceAl.get(j).getPossibleMovesAL().size(); k++) {
                            if (MyFrame.whitePieceAl.get(j).getPossibleMovesAL().get(k).getText().equals(rightUpperDiagonalButton)) {
                                y = false;
                                break;
                            }
                        }
                    } else {
                        for (int k = 0; k < ((Pone) MyFrame.whitePieceAl.get(j)).getPossibleMovesAL_diagonal().size(); k++) {
                            if (((Pone) MyFrame.whitePieceAl.get(j)).getPossibleMovesAL_diagonal().get(k).getText().equals(rightUpperDiagonalButton)) {
                                y = false;
                                break;
                            }
                        }
                    }
                    if (!y) {
                        break;
                    }
                }
                if (y) {
                    possibleMovesAL.add(MyFrame.boardButtonsAL.get(i));
                }
            } else if (MyFrame.boardButtonsAL.get(i).getText().equals(leftUpperDiagonalButton)) {
                Boolean y = true;
                for (int j = 0; j < MyFrame.whitePieceAl.size(); j++) {
                    if (!(MyFrame.whitePieceAl.get(j) instanceof Pone)) {
                        for (int k = 0; k < MyFrame.whitePieceAl.get(j).getPossibleMovesAL().size(); k++) {
                            if (MyFrame.whitePieceAl.get(j).getPossibleMovesAL().get(k).getText().equals(leftUpperDiagonalButton)) {
                                y = false;
                                break;
                            }
                        }
                    } else {
                        for (int k = 0; k < ((Pone) MyFrame.whitePieceAl.get(j)).getPossibleMovesAL_diagonal().size(); k++) {
                            if (((Pone) MyFrame.whitePieceAl.get(j)).getPossibleMovesAL_diagonal().get(k).getText().equals(leftUpperDiagonalButton)) {
                                y = false;
                                break;
                            }
                        }
                    }
                    if (!y) {
                        break;
                    }
                }
                if (y) {
                    possibleMovesAL.add(MyFrame.boardButtonsAL.get(i));
                }
            } else if (MyFrame.boardButtonsAL.get(i).getText().equals(RightButton)) {
                Boolean y = true;
                for (int j = 0; j < MyFrame.whitePieceAl.size(); j++) {
                    if (!(MyFrame.whitePieceAl.get(j) instanceof Pone)) {
                        for (int k = 0; k < MyFrame.whitePieceAl.get(j).getPossibleMovesAL().size(); k++) {
                            if (MyFrame.whitePieceAl.get(j).getPossibleMovesAL().get(k).getText().equals(RightButton)) {
                                y = false;
                                break;
                            }
                        }
                    } else {
                        for (int k = 0; k < ((Pone) MyFrame.whitePieceAl.get(j)).getPossibleMovesAL_diagonal().size(); k++) {
                            if (((Pone) MyFrame.whitePieceAl.get(j)).getPossibleMovesAL_diagonal().get(k).getText().equals(RightButton)) {
                                y = false;
                                break;
                            }
                        }
                    }
                    if (!y) {
                        break;
                    }
                }
                if (y) {
                    possibleMovesAL.add(MyFrame.boardButtonsAL.get(i));
                }
            } else if (MyFrame.boardButtonsAL.get(i).getText().equals(LeftButton)) {
                Boolean y = true;
                for (int j = 0; j < MyFrame.whitePieceAl.size(); j++) {
                    if (!(MyFrame.whitePieceAl.get(j) instanceof Pone)) {
                        for (int k = 0; k < MyFrame.whitePieceAl.get(j).getPossibleMovesAL().size(); k++) {
                            if (MyFrame.whitePieceAl.get(j).getPossibleMovesAL().get(k).getText().equals(LeftButton)) {
                                y = false;
                                break;
                            }
                        }
                    } else {
                        for (int k = 0; k < ((Pone) MyFrame.whitePieceAl.get(j)).getPossibleMovesAL_diagonal().size(); k++) {
                            if (((Pone) MyFrame.whitePieceAl.get(j)).getPossibleMovesAL_diagonal().get(k).getText().equals(LeftButton)) {
                                y = false;
                                break;
                            }
                        }
                    }
                    if (!y) {
                        break;
                    }
                }
                if (y) {
                    possibleMovesAL.add(MyFrame.boardButtonsAL.get(i));
                }
            } else if (MyFrame.boardButtonsAL.get(i).getText().equals(rightDownDiagonalButton)) {
                Boolean y = true;
                for (int j = 0; j < MyFrame.whitePieceAl.size(); j++) {
                    if (!(MyFrame.whitePieceAl.get(j) instanceof Pone)) {
                        for (int k = 0; k < MyFrame.whitePieceAl.get(j).getPossibleMovesAL().size(); k++) {
                            if (MyFrame.whitePieceAl.get(j).getPossibleMovesAL().get(k).getText().equals(rightDownDiagonalButton)) {
                                y = false;
                                break;
                            }
                        }
                    } else {
                        for (int k = 0; k < ((Pone) MyFrame.whitePieceAl.get(j)).getPossibleMovesAL_diagonal().size(); k++) {
                            if (((Pone) MyFrame.whitePieceAl.get(j)).getPossibleMovesAL_diagonal().get(k).getText().equals(rightDownDiagonalButton)) {
                                y = false;
                                break;
                            }
                        }
                    }
                    if (!y) {
                        break;
                    }
                }
                if (y) {
                    possibleMovesAL.add(MyFrame.boardButtonsAL.get(i));
                }
            } else if (MyFrame.boardButtonsAL.get(i).getText().equals(leftDownDiagonalButton)) {
                Boolean y = true;
                for (int j = 0; j < MyFrame.whitePieceAl.size(); j++) {
                    if (!(MyFrame.whitePieceAl.get(j) instanceof Pone)) {
                        for (int k = 0; k < MyFrame.whitePieceAl.get(j).getPossibleMovesAL().size(); k++) {
                            if (MyFrame.whitePieceAl.get(j).getPossibleMovesAL().get(k).getText().equals(leftDownDiagonalButton)) {
                                y = false;
                                break;
                            }
                        }
                    } else {
                        for (int k = 0; k < ((Pone) MyFrame.whitePieceAl.get(j)).getPossibleMovesAL_diagonal().size(); k++) {
                            if (((Pone) MyFrame.whitePieceAl.get(j)).getPossibleMovesAL_diagonal().get(k).getText().equals(leftDownDiagonalButton)) {
                                y = false;
                                break;
                            }
                        }
                    }
                    if (!y) {
                        break;
                    }
                }
                if (y) {
                    possibleMovesAL.add(MyFrame.boardButtonsAL.get(i));
                }
            }
        }
        buttonsBetweenKings();
    }

    public ArrayList<BoardButtons> getPossibleMovesAL() {
        return possibleMovesAL;
    }

    public static Boolean is_checkMate(){
        for (int j = 0; j < MyFrame.whitePieceAl.size(); j++) {
            for (int k = 0; k < MyFrame.whitePieceAl.get(j).getPossibleMovesAL().size(); k++) {
                    /*System.out.println(MyFrame.whitePieceAl.get(j));
                    System.out.println();
                    System.out.println(MyFrame.whitePieceAl.get(j).getPossibleMovesAL().get(k).getText());*/
                if (MyFrame.whitePieceAl.get(j).getPossibleMovesAL().get(k).getText().equals(kingCurrentPosition)) {
                    return true;
                }
            }
            //System.out.println("*****************************");
        }
        return false;
    }

    public static ChessPiece PossibleDangerChessPiece;
    public static Boolean is_checkMate_imiginary(){
        for (int j = 0; j < MyFrame.whitePieceAl.size(); j++) {
            for (int k = 0; k < MyFrame.whitePieceAl.get(j).getImiginaryPossibleNovesAL().size(); k++) {
                if (MyFrame.whitePieceAl.get(j).getImiginaryPossibleNovesAL().get(k).getText().equals(kingCurrentPosition)) {
                    PossibleDangerChessPiece=MyFrame.whitePieceAl.get(j);
                    return true;
                }
            }
        }
        return false;
    }


    public static ChessPiece detectDanger(){
        if(is_checkMate()) {
            for (int j = 0; j < MyFrame.whitePieceAl.size(); j++) {
                for (int k = 0; k < MyFrame.whitePieceAl.get(j).getPossibleMovesAL().size(); k++) {
                    if (MyFrame.whitePieceAl.get(j).getPossibleMovesAL().get(k).getText().equals(kingCurrentPosition)) {
                        return MyFrame.whitePieceAl.get(j);
                    }
                }
            }
        }
        return null;
    }

    public void setCurrentButtonString(String currentButtonString) {
        this.currentButtonString = currentButtonString;
        kingCurrentPosition=currentButtonString;
    }
    public void buttonsBetweenKings(){
        char ch=getCurrentButtonString().charAt(0);
        int mainInt=ch-'0';
        char mainChar=getCurrentButtonString().charAt(1);

        char CH=WKing.kingCurrentPosition.charAt(0);
        int  MAININT=CH-'0';
        char MAINCHAR=WKing.kingCurrentPosition.charAt(1);

        String betKings1="";
        String betKings2="";
        String betKings3="";
        if(MAINCHAR==mainChar && MAININT==mainInt+2){
            betKings1+=Integer.toString(mainInt+1);
            betKings1+=mainChar;
            betKings2+=Integer.toString(mainInt+1);
            betKings2+=(char)(mainChar+1);
            betKings3+=Integer.toString(mainInt+1);
            betKings3+=(char)(mainChar-1);
        }
        else if(MAINCHAR==(char)(mainChar+2) && MAININT==mainInt+2){
            betKings2+=Integer.toString(mainInt+1);
            betKings2+=(char)(mainChar+1);
        }
        else if(MAINCHAR==(char)(mainChar+1) && MAININT==mainInt+2){
            betKings1+=Integer.toString(mainInt+1);
            betKings1+=mainChar;
            betKings2+=Integer.toString(mainInt+1);
            betKings2+=(char)(mainChar+1);
        }
        else if(MAINCHAR==(char)(mainChar-1) && MAININT==mainInt+2){
            betKings1+=Integer.toString(mainInt+1);
            betKings1+=mainChar;
            betKings2+=Integer.toString(mainInt+1);
            betKings2+=(char)(mainChar-1);
        }
        else if(MAINCHAR==(char)(mainChar-2) && MAININT==mainInt+2){
            betKings2+=Integer.toString(mainInt+1);
            betKings2+=(char)(mainChar-1);
        }
        else if(MAINCHAR==(char)(mainChar-2) && MAININT==mainInt){
            betKings1+=Integer.toString(mainInt);
            betKings1+=(char)(mainChar-1);
            betKings2+=Integer.toString(mainInt+1);
            betKings2+=(char)(mainChar-1);
            betKings3+=Integer.toString(mainInt-1);
            betKings3+=(char)(mainChar-1);
        }
        else if(MAINCHAR==(char)(mainChar-2) && MAININT==mainInt-2){
            betKings1+=Integer.toString(mainInt-1);
            betKings1+=(char)(mainChar-1);
        }
        else if(MAINCHAR==(char)(mainChar-2) && MAININT==mainInt+1){
            betKings1+=Integer.toString(mainInt);
            betKings1+=(char)(mainChar-1);
            betKings2+=Integer.toString(mainInt+1);
            betKings2+=(char)(mainChar-1);
        }
        else if(MAINCHAR==(char)(mainChar-2) && MAININT==mainInt-1){
            betKings1+=Integer.toString(mainInt);
            betKings1+=(char)(mainChar-1);
            betKings3+=Integer.toString(mainInt-1);
            betKings3+=(char)(mainChar-1);
        }
        else if(MAINCHAR==(mainChar) && mainInt==MAININT+2){
            betKings1+=Integer.toString(mainInt-1);
            betKings1+=(char)(mainChar);
            betKings2+=Integer.toString(mainInt-1);
            betKings2+=(char)(mainChar+1);
            betKings3+=Integer.toString(mainInt-1);
            betKings3+=(char)(mainChar-1);
        }
        else if(MAINCHAR==(char)(mainChar+2) && mainInt==MAININT+2){
            betKings1=Integer.toString(mainInt-1);
            betKings1+=(char)(mainChar+1);
        }
        else if(MAINCHAR==(char)(mainChar-2) && mainInt==MAININT+2){
            betKings1=Integer.toString(mainInt-1);
            betKings1+=(char)(mainChar-1);
        }
        else if(MAINCHAR==(char)(mainChar+1) && mainInt==MAININT+2){
            betKings1=Integer.toString(mainInt-1);
            betKings1+=(char)(mainChar);
            betKings3=Integer.toString(mainInt-1);
            betKings3+=(char)(mainChar+1);
        }
        else if(MAINCHAR==(char)(mainChar-1) && mainInt==MAININT+2){
            betKings1=Integer.toString(mainInt-1);
            betKings1+=(char)(mainChar);
            betKings3=Integer.toString(mainInt-1);
            betKings3+=(char)(mainChar-1);
        }
        else if(MAINCHAR==(char)(mainChar+2) && mainInt==MAININT){
            betKings1=Integer.toString(mainInt);
            betKings1+=(char)(mainChar+1);
            betKings3=Integer.toString(mainInt+1);
            betKings3+=(char)(mainChar+1);
            betKings2=Integer.toString(mainInt-1);
            betKings2+=(char)(mainChar+1);
        }
        else if(MAINCHAR==(char)(mainChar+2) && mainInt==MAININT-2){
            betKings1=Integer.toString(mainInt+1);
            betKings1+=(char)(mainChar+1);
        }
        else if(MAINCHAR==(char)(mainChar+2) && mainInt==MAININT-1){
            betKings1=Integer.toString(mainInt);
            betKings1+=(char)(mainChar+1);
            betKings2=Integer.toString(mainInt+1);
            betKings2+=(char)(mainChar+1);
        }
        else if(MAINCHAR==(char)(mainChar+2) && mainInt==MAININT+1){
            betKings1=Integer.toString(mainInt);
            betKings1+=(char)(mainChar+1);
            betKings2=Integer.toString(mainInt-1);
            betKings2+=(char)(mainChar+1);
        }
        for(int i=0;i<MyFrame.boardButtonsAL.size();i++){
            if(MyFrame.boardButtonsAL.get(i).getText().equals(betKings1) || MyFrame.boardButtonsAL.get(i).getText().equals(betKings2) || MyFrame.boardButtonsAL.get(i).getText().equals(betKings3)){
                possibleMovesAL_betweenKings.add(MyFrame.boardButtonsAL.get(i));
            }
        }
    }

    public ArrayList<BoardButtons> getPossibleMovesAL_betweenKings(){
        return possibleMovesAL_betweenKings;
    }
}

