import java.awt.*;
import java.util.ArrayList;

public class Knight extends ChessPiece{
    private ArrayList<BoardButtons> possibleMovesAL=new ArrayList<>();
    private ArrayList<BoardButtons> similarMovesAl =new ArrayList<>();
    private ArrayList<BoardButtons> imiginaryPossibleMovesAL=new ArrayList<>();
    private ArrayList<BoardButtons> possibleMoves_atCheck=new ArrayList<>();

    Knight(String str,Color c,String s){
        super(str,c,s);
    }
    public void setPossibleMovesAL(){
        possibleMovesAL.clear();
        if(this.getColor() == Color.white) {
            if (!WKing.is_checkMate()) {
                char ch = getCurrentButtonString().charAt(0);
                final int mainInt = ch - '0';
                final char mainChar = getCurrentButtonString().charAt(1);

                String twoUp_oneLeft = Integer.toString(mainInt - 1);
                twoUp_oneLeft += (char) (mainChar + 2);

                String twoUp_oneRight = Integer.toString(mainInt + 1);
                twoUp_oneRight += (char) (mainChar + 2);

                String twoRight_oneUp = Integer.toString(mainInt + 2);
                twoRight_oneUp += (char) (mainChar + 1);

                String twoRight_oneDown = Integer.toString(mainInt + 2);
                twoRight_oneDown += (char) (mainChar - 1);

                String twoDown_oneRight = Integer.toString(mainInt + 1);
                twoDown_oneRight += (char) (mainChar - 2);

                String twoDown_oneLeft = Integer.toString(mainInt - 1);
                twoDown_oneLeft += (char) (mainChar - 2);

                String twoLeft_oneUp = Integer.toString(mainInt - 2);
                twoLeft_oneUp += (char) (mainChar + 1);

                String twoLeft_oneDown = Integer.toString(mainInt - 2);
                twoLeft_oneDown += (char) (mainChar - 1);


                for (int i = 0; i < 64; i++) {
                    if (MyFrame.boardButtonsAL.get(i).getText().equals(twoUp_oneLeft)) {
                        possibleMovesAL.add(MyFrame.boardButtonsAL.get(i));
                    } else if (MyFrame.boardButtonsAL.get(i).getText().equals(twoUp_oneRight)) {
                        possibleMovesAL.add(MyFrame.boardButtonsAL.get(i));
                    } else if (MyFrame.boardButtonsAL.get(i).getText().equals(twoRight_oneUp)) {
                        possibleMovesAL.add(MyFrame.boardButtonsAL.get(i));
                    } else if (MyFrame.boardButtonsAL.get(i).getText().equals(twoRight_oneDown)) {
                        possibleMovesAL.add(MyFrame.boardButtonsAL.get(i));
                    } else if (MyFrame.boardButtonsAL.get(i).getText().equals(twoDown_oneRight)) {
                        possibleMovesAL.add(MyFrame.boardButtonsAL.get(i));
                    } else if (MyFrame.boardButtonsAL.get(i).getText().equals(twoDown_oneLeft)) {
                        possibleMovesAL.add(MyFrame.boardButtonsAL.get(i));
                    } else if (MyFrame.boardButtonsAL.get(i).getText().equals(twoLeft_oneUp)) {
                        possibleMovesAL.add(MyFrame.boardButtonsAL.get(i));
                    } else if (MyFrame.boardButtonsAL.get(i).getText().equals(twoLeft_oneDown)) {
                        possibleMovesAL.add(MyFrame.boardButtonsAL.get(i));
                    }
                }
                modifyPossipleMoves(possibleMovesAL);
            }
            else if(canProtect() && WKing.is_checkMate()){
                for(int k=0;k<possibleMoves_atCheck.size();k++){
                    possibleMovesAL.add(possibleMoves_atCheck.get(k));
                }
            }
            else possibleMovesAL.clear();
        }
        else if(this.getColor() == Color.black){
            if (!BKing.is_checkMate()) {
                possibleMovesAL.clear();
                char ch = getCurrentButtonString().charAt(0);
                final int mainInt = ch - '0';
                final char mainChar = getCurrentButtonString().charAt(1);

                String twoUp_oneLeft = Integer.toString(mainInt - 1);
                twoUp_oneLeft += (char) (mainChar + 2);

                String twoUp_oneRight = Integer.toString(mainInt + 1);
                twoUp_oneRight += (char) (mainChar + 2);

                String twoRight_oneUp = Integer.toString(mainInt + 2);
                twoRight_oneUp += (char) (mainChar + 1);

                String twoRight_oneDown = Integer.toString(mainInt + 2);
                twoRight_oneDown += (char) (mainChar - 1);

                String twoDown_oneRight = Integer.toString(mainInt + 1);
                twoDown_oneRight += (char) (mainChar - 2);

                String twoDown_oneLeft = Integer.toString(mainInt - 1);
                twoDown_oneLeft += (char) (mainChar - 2);

                String twoLeft_oneUp = Integer.toString(mainInt - 2);
                twoLeft_oneUp += (char) (mainChar + 1);

                String twoLeft_oneDown = Integer.toString(mainInt - 2);
                twoLeft_oneDown += (char) (mainChar - 1);


                for (int i = 0; i < 64; i++) {
                    if (MyFrame.boardButtonsAL.get(i).getText().equals(twoUp_oneLeft)) {
                        possibleMovesAL.add(MyFrame.boardButtonsAL.get(i));
                    } else if (MyFrame.boardButtonsAL.get(i).getText().equals(twoUp_oneRight)) {
                        possibleMovesAL.add(MyFrame.boardButtonsAL.get(i));
                    } else if (MyFrame.boardButtonsAL.get(i).getText().equals(twoRight_oneUp)) {
                        possibleMovesAL.add(MyFrame.boardButtonsAL.get(i));
                    } else if (MyFrame.boardButtonsAL.get(i).getText().equals(twoRight_oneDown)) {
                        possibleMovesAL.add(MyFrame.boardButtonsAL.get(i));
                    } else if (MyFrame.boardButtonsAL.get(i).getText().equals(twoDown_oneRight)) {
                        possibleMovesAL.add(MyFrame.boardButtonsAL.get(i));
                    } else if (MyFrame.boardButtonsAL.get(i).getText().equals(twoDown_oneLeft)) {
                        possibleMovesAL.add(MyFrame.boardButtonsAL.get(i));
                    } else if (MyFrame.boardButtonsAL.get(i).getText().equals(twoLeft_oneUp)) {
                        possibleMovesAL.add(MyFrame.boardButtonsAL.get(i));
                    } else if (MyFrame.boardButtonsAL.get(i).getText().equals(twoLeft_oneDown)) {
                        possibleMovesAL.add(MyFrame.boardButtonsAL.get(i));
                    }
                }
                modifyPossipleMoves(possibleMovesAL);
            }
            else if(canProtect() && BKing.is_checkMate()){
                for(int k=0;k<possibleMoves_atCheck.size();k++){
                    possibleMovesAL.add(possibleMoves_atCheck.get(k));
                }
            }
            else possibleMovesAL.clear();
        }
    }
    public ArrayList<BoardButtons> getPossibleMovesAL(){
        return possibleMovesAL;
    }
    //*******************************************************************************************************************
    public void setImiginaryPossibleNovesAL() {
        imiginaryPossibleMovesAL.clear();
        char ch = getCurrentButtonString().charAt(0);
        final int mainInt = ch - '0';
        final char mainChar = getCurrentButtonString().charAt(1);

        String twoUp_oneLeft = Integer.toString(mainInt - 1);
        twoUp_oneLeft += (char) (mainChar + 2);

        String twoUp_oneRight = Integer.toString(mainInt + 1);
        twoUp_oneRight += (char) (mainChar + 2);

        String twoRight_oneUp = Integer.toString(mainInt + 2);
        twoRight_oneUp += (char) (mainChar + 1);

        String twoRight_oneDown = Integer.toString(mainInt + 2);
        twoRight_oneDown += (char) (mainChar - 1);

        String twoDown_oneRight = Integer.toString(mainInt + 1);
        twoDown_oneRight += (char) (mainChar - 2);

        String twoDown_oneLeft = Integer.toString(mainInt - 1);
        twoDown_oneLeft += (char) (mainChar - 2);

        String twoLeft_oneUp = Integer.toString(mainInt - 2);
        twoLeft_oneUp += (char) (mainChar + 1);

        String twoLeft_oneDown = Integer.toString(mainInt - 2);
        twoLeft_oneDown += (char) (mainChar - 1);

        for (int i = 0; i < 64; i++) {
            if (MyFrame.boardButtonsAL.get(i).getText().equals(twoUp_oneLeft)) {
                imiginaryPossibleMovesAL.add(MyFrame.boardButtonsAL.get(i));
            } else if (MyFrame.boardButtonsAL.get(i).getText().equals(twoUp_oneRight)) {
                imiginaryPossibleMovesAL.add(MyFrame.boardButtonsAL.get(i));
            } else if (MyFrame.boardButtonsAL.get(i).getText().equals(twoRight_oneUp)) {
                imiginaryPossibleMovesAL.add(MyFrame.boardButtonsAL.get(i));
            } else if (MyFrame.boardButtonsAL.get(i).getText().equals(twoRight_oneDown)) {
                imiginaryPossibleMovesAL.add(MyFrame.boardButtonsAL.get(i));
            } else if (MyFrame.boardButtonsAL.get(i).getText().equals(twoDown_oneRight)) {
                imiginaryPossibleMovesAL.add(MyFrame.boardButtonsAL.get(i));
            } else if (MyFrame.boardButtonsAL.get(i).getText().equals(twoDown_oneLeft)) {
                imiginaryPossibleMovesAL.add(MyFrame.boardButtonsAL.get(i));
            } else if (MyFrame.boardButtonsAL.get(i).getText().equals(twoLeft_oneUp)) {
                imiginaryPossibleMovesAL.add(MyFrame.boardButtonsAL.get(i));
            } else if (MyFrame.boardButtonsAL.get(i).getText().equals(twoLeft_oneDown)) {
                imiginaryPossibleMovesAL.add(MyFrame.boardButtonsAL.get(i));
            }
        }
    }

    public ArrayList<BoardButtons> getImiginaryPossibleNovesAL(){
        return imiginaryPossibleMovesAL;
    }

    public void setSimillarMovesAl(){
        similarMovesAl.clear();
        setImiginaryPossibleNovesAL();
        if(this.getColor()==Color.white){
            for(int i=0;i<imiginaryPossibleMovesAL.size();i++){
                for(int j=0;j<WKing.detectDanger().getPossibleMovesAL().size();j++){
                    if(imiginaryPossibleMovesAL.get(i).getText().equals(WKing.detectDanger().getPossibleMovesAL().get(j).getText()) || imiginaryPossibleMovesAL.get(i).getText().equals(WKing.detectDanger().getCurrentButtonString())) {
                        if (!imiginaryPossibleMovesAL.get(i).hasAPiece()) {
                            similarMovesAl.add(imiginaryPossibleMovesAL.get(i));
                        }
                        if(imiginaryPossibleMovesAL.get(i).getText().equals(WKing.detectDanger().getCurrentButtonString())){
                            similarMovesAl.add(imiginaryPossibleMovesAL.get(i));
                        }
                    }
                }
            }
        }
        if(this.getColor()==Color.black) {
            for (int i = 0; i < imiginaryPossibleMovesAL.size(); i++) {
                for (int j = 0; j < BKing.detectDanger().getPossibleMovesAL().size(); j++) {
                    if (imiginaryPossibleMovesAL.get(i).getText().equals(BKing.detectDanger().getPossibleMovesAL().get(j).getText()) || imiginaryPossibleMovesAL.get(i).getText().equals(BKing.detectDanger().getCurrentButtonString())) {
                        if (!imiginaryPossibleMovesAL.get(i).hasAPiece()) {
                            similarMovesAl.add(imiginaryPossibleMovesAL.get(i));
                        }
                        if(imiginaryPossibleMovesAL.get(i).getText().equals(BKing.detectDanger().getCurrentButtonString())){
                            similarMovesAl.add(imiginaryPossibleMovesAL.get(i));
                        }
                    }
                }
            }
        }
    }
    public ArrayList<BoardButtons> getSimillarMovesAl(){
        return similarMovesAl;
    }

    ChessPiece chessPiece;
    public void setPossibleMoves_atCheck(){
        possibleMoves_atCheck.clear();
        setSimillarMovesAl();
        if(this.getColor()==Color.white) {
            chessPiece=WKing.detectDanger();
            for (int i = 0; i < getSimillarMovesAl().size(); i++) {
                if((!getSimillarMovesAl().get(i).getText().equals(chessPiece.getCurrentButtonString()))) {
                    getSimillarMovesAl().get(i).setPiece(this);
                    chessPiece.setPossibleMovesAL();
                    if (!WKing.is_checkMate()) {
                        possibleMoves_atCheck.add(getSimillarMovesAl().get(i));
                    }
                    getSimillarMovesAl().get(i).setPiece(null);
                    chessPiece.setPossibleMovesAL();
                }
                else{possibleMoves_atCheck.add(getSimillarMovesAl().get(i));}
            }
        }
        else if(this.getColor()==Color.black){
            chessPiece=BKing.detectDanger();
            for (int i = 0; i < getSimillarMovesAl().size(); i++) {
                if((!getSimillarMovesAl().get(i).getText().equals(chessPiece.getCurrentButtonString()))) {
                    getSimillarMovesAl().get(i).setPiece(this);
                    chessPiece.setPossibleMovesAL();
                    if (!BKing.is_checkMate()) {
                        possibleMoves_atCheck.add(getSimillarMovesAl().get(i));
                    }
                    getSimillarMovesAl().get(i).setPiece(null);
                    chessPiece.setPossibleMovesAL();
                }
                else{possibleMoves_atCheck.add(getSimillarMovesAl().get(i));}
            }
        }
    }

    public Boolean canProtect(){
        setPossibleMoves_atCheck();
        if(possibleMoves_atCheck.size()==0){
            return false;
        }
        else return true;
    }
    //*************************************************************************************************************************************

    BoardButtons boardButton;
    public void modifyPossipleMoves(ArrayList<BoardButtons> newPossibleMovesAL){
        if(this.getColor()==Color.white){
            boardButton=this.getCurrentButton();
            boardButton.setPiece(null);

            ChessPiece chessPiece2=null;
            BoardButtons boardButton2;
            int cnt=0;

            for (int i=newPossibleMovesAL.size()-1; i >=0; i--) {
                boardButton2 = newPossibleMovesAL.get(i);
                if (!newPossibleMovesAL.get(i).hasAPiece()) {
                    newPossibleMovesAL.get(i).setPiece(this);
                    for (int j = 0; j < MyFrame.blackPieceAL.size(); j++) {
                        MyFrame.blackPieceAL.get(j).setImiginaryPossibleNovesAL();
                    }
                    if (WKing.is_checkMate_imiginary()) {
                        newPossibleMovesAL.remove(newPossibleMovesAL.get(i));
                        chessPiece2 = WKing.PossibleDangerChessPiece;
                        cnt=1;
                    }
                    boardButton2.setPiece(null);
                }
            }
            if(cnt==1) {
                for (int i = newPossibleMovesAL.size() - 1; i >= 0; i--) {
                    boardButton2 = newPossibleMovesAL.get(i);
                    if (newPossibleMovesAL.get(i).hasAPiece() && newPossibleMovesAL.get(i).getPiece().getColor() == Color.black && !(newPossibleMovesAL.get(i).getText().equals(chessPiece2.getCurrentButtonString()))) {
                        ChessPiece chessPiece1 = boardButton2.getPiece();
                        boardButton2.setPiece(null);
                        boardButton2.setPiece(this);
                        for (int j = 0; j < MyFrame.blackPieceAL.size(); j++) {
                            MyFrame.blackPieceAL.get(j).setImiginaryPossibleNovesAL();
                        }
                        if (WKing.is_checkMate_imiginary()) {
                            newPossibleMovesAL.remove(newPossibleMovesAL.get(i));
                        }
                        boardButton2.setPiece(null);
                        boardButton2.setPiece(chessPiece1);
                    }
                }
            }
            boardButton.setPiece(this);
        }
        if(this.getColor()==Color.black){
            boardButton=this.getCurrentButton();
            boardButton.setPiece(null);

            ChessPiece chessPiece2=null;
            BoardButtons boardButton2;
            int cnt=0;

            for (int i=newPossibleMovesAL.size()-1; i >=0; i--) {
                boardButton2 = newPossibleMovesAL.get(i);
                if (!newPossibleMovesAL.get(i).hasAPiece()) {
                    newPossibleMovesAL.get(i).setPiece(this);
                    for (int j = 0; j < MyFrame.whitePieceAl.size(); j++) {
                        MyFrame.whitePieceAl.get(j).setImiginaryPossibleNovesAL();
                    }
                    if (BKing.is_checkMate_imiginary()) {
                        newPossibleMovesAL.remove(newPossibleMovesAL.get(i));
                        chessPiece2 = BKing.PossibleDangerChessPiece;
                        cnt=1;
                    }
                    boardButton2.setPiece(null);
                }
            }
            if(cnt==1) {
                for (int i = newPossibleMovesAL.size() - 1; i >= 0; i--) {
                    boardButton2 = newPossibleMovesAL.get(i);
                    if (newPossibleMovesAL.get(i).hasAPiece() && newPossibleMovesAL.get(i).getPiece().getColor() == Color.white && !(newPossibleMovesAL.get(i).getText().equals(chessPiece2.getCurrentButtonString()))) {
                        ChessPiece chessPiece1 = boardButton2.getPiece();
                        boardButton2.setPiece(null);
                        boardButton2.setPiece(this);
                        for (int j = 0; j < MyFrame.whitePieceAl.size(); j++) {
                            MyFrame.whitePieceAl.get(j).setImiginaryPossibleNovesAL();
                        }
                        if (BKing.is_checkMate_imiginary()) {
                            newPossibleMovesAL.remove(newPossibleMovesAL.get(i));
                        }
                        boardButton2.setPiece(null);
                        boardButton2.setPiece(chessPiece1);
                    }
                }
            }
            boardButton.setPiece(this);
        }
    }
}
