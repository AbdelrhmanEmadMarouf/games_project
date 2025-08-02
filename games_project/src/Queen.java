import java.awt.*;
import java.util.ArrayList;

public class Queen extends ChessPiece{
    private ArrayList<BoardButtons> possibleMovesAL=new ArrayList<>();
    private ArrayList<BoardButtons> similarMovesAl =new ArrayList<>();
    private ArrayList<BoardButtons> imiginaryPossibleMovesAL=new ArrayList<>();
    private ArrayList<BoardButtons> possibleMoves_atCheck=new ArrayList<>();
    Queen(String str,Color c,String s){
        super(str,c,s);
    }
    public void setPossibleMoves_UDRL(){
        int counter1=0;
        int counter2=0;
        int counter3=0;
        int counter4=0;

        char ch=getCurrentButtonString().charAt(0);
        int constantInt=ch-'0';
        int left,right;
        left=constantInt;
        right=constantInt;
        char constantchar=getCurrentButtonString().charAt(1);
        char up=constantchar;
        char down=constantchar;

        right++;
        left--;
        up=(char)(up+1);
        down=(char)(down-1);

        for(int j=0; right<=8 || left>=1 || down>='a' || up<='h';j++){
            String upperButtonsString=Integer.toString(constantInt);
            upperButtonsString=upperButtonsString+up;
            String downButtonsString=Integer.toString(constantInt);
            downButtonsString=downButtonsString+down;

            String rightButtonsString=Integer.toString(right);
            rightButtonsString=rightButtonsString+constantchar;
            String leftButtonsString=Integer.toString(left);
            leftButtonsString=leftButtonsString+constantchar;
            for(int i=0;i<64;i++) {
                if (MyFrame.boardButtonsAL.get(i).getText().equals(upperButtonsString) && counter1 == 0) {
                    if (MyFrame.boardButtonsAL.get(i).hasAPiece()) {
                        counter1 = 1;
                        possibleMovesAL.add(MyFrame.boardButtonsAL.get(i));
                        up = 'z'; //any character greater than h
                    } else possibleMovesAL.add(MyFrame.boardButtonsAL.get(i));
                }
                if (MyFrame.boardButtonsAL.get(i).getText().equals(downButtonsString) && counter2 == 0) {
                    if (MyFrame.boardButtonsAL.get(i).hasAPiece()) {
                        counter2 = 1;
                        possibleMovesAL.add(MyFrame.boardButtonsAL.get(i));
                        down = 'A'; //any char less than a
                    } else possibleMovesAL.add(MyFrame.boardButtonsAL.get(i));
                }

                if (MyFrame.boardButtonsAL.get(i).getText().equals(rightButtonsString) && counter3 == 0) {
                    if (MyFrame.boardButtonsAL.get(i).hasAPiece()) {
                        counter3 = 1;
                        possibleMovesAL.add(MyFrame.boardButtonsAL.get(i));
                        right = 9;
                    } else possibleMovesAL.add(MyFrame.boardButtonsAL.get(i));
                }
                if (MyFrame.boardButtonsAL.get(i).getText().equals(leftButtonsString) && counter4 == 0) {
                    if (MyFrame.boardButtonsAL.get(i).hasAPiece()) {
                        counter4 = 1;
                        possibleMovesAL.add(MyFrame.boardButtonsAL.get(i));
                        left = 0;
                    } else possibleMovesAL.add(MyFrame.boardButtonsAL.get(i));
                }
            }
            right++;
            left--;
            up=(char)(up+1);
            down=(char)(down-1);
        }
    }
    public void setImiginaryPossibleMoves_UDRL(){
        int counter1=0;
        int counter2=0;
        int counter3=0;
        int counter4=0;

        char ch=getCurrentButtonString().charAt(0);
        int constantInt=ch-'0';
        int left,right;
        left=constantInt;
        right=constantInt;
        char constantchar=getCurrentButtonString().charAt(1);
        char up=constantchar;
        char down=constantchar;

        right++;
        left--;
        up=(char)(up+1);
        down=(char)(down-1);

        for(int j=0; right<=8 || left>=1 || down>='a' || up<='h';j++){
            String upperButtonsString=Integer.toString(constantInt);
            upperButtonsString=upperButtonsString+up;
            String downButtonsString=Integer.toString(constantInt);
            downButtonsString=downButtonsString+down;

            String rightButtonsString=Integer.toString(right);
            rightButtonsString=rightButtonsString+constantchar;
            String leftButtonsString=Integer.toString(left);
            leftButtonsString=leftButtonsString+constantchar;
            for(int i=0;i<64;i++) {
                if (MyFrame.boardButtonsAL.get(i).getText().equals(upperButtonsString) && counter1 == 0) {
                    if (MyFrame.boardButtonsAL.get(i).hasAPiece()) {
                        counter1 = 1;
                        imiginaryPossibleMovesAL.add(MyFrame.boardButtonsAL.get(i));
                        up = 'z'; //any character greater than h
                    } else imiginaryPossibleMovesAL.add(MyFrame.boardButtonsAL.get(i));
                }
                if (MyFrame.boardButtonsAL.get(i).getText().equals(downButtonsString) && counter2 == 0) {
                    if (MyFrame.boardButtonsAL.get(i).hasAPiece()) {
                        counter2 = 1;
                        imiginaryPossibleMovesAL.add(MyFrame.boardButtonsAL.get(i));
                        down = 'A'; //any char less than a
                    } else imiginaryPossibleMovesAL.add(MyFrame.boardButtonsAL.get(i));
                }

                if (MyFrame.boardButtonsAL.get(i).getText().equals(rightButtonsString) && counter3 == 0) {
                    if (MyFrame.boardButtonsAL.get(i).hasAPiece()) {
                        counter3 = 1;
                        imiginaryPossibleMovesAL.add(MyFrame.boardButtonsAL.get(i));
                        right = 9;
                    } else imiginaryPossibleMovesAL.add(MyFrame.boardButtonsAL.get(i));
                }
                if (MyFrame.boardButtonsAL.get(i).getText().equals(leftButtonsString) && counter4 == 0) {
                    if (MyFrame.boardButtonsAL.get(i).hasAPiece()) {
                        counter4 = 1;
                        imiginaryPossibleMovesAL.add(MyFrame.boardButtonsAL.get(i));
                        left = 0;
                    } else imiginaryPossibleMovesAL.add(MyFrame.boardButtonsAL.get(i));
                }
            }
            right++;
            left--;
            up=(char)(up+1);
            down=(char)(down-1);


        }
    }


    public void setDiagonalPossibleMoves(){
        int counter1=0;
        int counter2=0;
        int counter3=0;
        int counter4=0;
        Boolean upperRight=true;
        Boolean upperLeft=true;
        Boolean downLeft=true;
        Boolean downRight=true;

        char ch=getCurrentButtonString().charAt(0);
        int right=ch-'0';
        int left=right;

        char up=getCurrentButtonString().charAt(1);
        char down=up;

        right++;
        left--;
        up=(char)(up+1);
        down=(char)(down-1);

        for(int j=0; upperRight || upperLeft || downRight || downLeft ;j++){
            String upperRightButtonsString=Integer.toString(right);
            upperRightButtonsString=upperRightButtonsString+up;
            String downRightButtonsString=Integer.toString(right);
            downRightButtonsString=downRightButtonsString+down;

            String downLeftButtonsString=Integer.toString(left);
            downLeftButtonsString=downLeftButtonsString+down;
            String upperLeftButtonsString=Integer.toString(left);
            upperLeftButtonsString=upperLeftButtonsString+up;
            for(int i=0;i<64;i++) {
                if (MyFrame.boardButtonsAL.get(i).getText().equals(upperRightButtonsString) && counter1 == 0) {
                    if (MyFrame.boardButtonsAL.get(i).hasAPiece()) {
                        counter1 = 1;
                        possibleMovesAL.add(MyFrame.boardButtonsAL.get(i));
                        upperRight = false;
                    } else possibleMovesAL.add(MyFrame.boardButtonsAL.get(i));
                }
                if (MyFrame.boardButtonsAL.get(i).getText().equals(downRightButtonsString) && counter2 == 0) {
                    if (MyFrame.boardButtonsAL.get(i).hasAPiece()) {
                        counter2 = 1;
                        possibleMovesAL.add(MyFrame.boardButtonsAL.get(i));
                        downRight = false;
                    } else possibleMovesAL.add(MyFrame.boardButtonsAL.get(i));
                }

                if (MyFrame.boardButtonsAL.get(i).getText().equals(downLeftButtonsString) && counter3 == 0) {
                    if (MyFrame.boardButtonsAL.get(i).hasAPiece()) {
                        counter3 = 1;
                        possibleMovesAL.add(MyFrame.boardButtonsAL.get(i));
                        downLeft = false;
                    } else possibleMovesAL.add(MyFrame.boardButtonsAL.get(i));
                }
                if (MyFrame.boardButtonsAL.get(i).getText().equals(upperLeftButtonsString) && counter4 == 0) {
                    if (MyFrame.boardButtonsAL.get(i).hasAPiece()) {
                        counter4 = 1;
                        possibleMovesAL.add(MyFrame.boardButtonsAL.get(i));
                        upperLeft = false;
                    } else possibleMovesAL.add(MyFrame.boardButtonsAL.get(i));
                }
            }

            left--;
            right++;
            up=(char)(up+1);
            down=(char)(down-1);

            if((right>8 && up<='h') || (up>'h' && right<=8) || (up>'h' && right>8)){upperRight=false; }
            if((left<1 && up<='h') || (up>'h' && left<=1) || (up>'h' && left<1)){upperLeft=false; }
            if((left<1 && down>='a') || (down<'a' && left>=1) || (down<'a' && left<1)){downLeft=false; }
            if((right>8 && down>='a') || (down<'a' && right<=8) || (down<'a' && right>8)){downRight=false; }
        }
    }
    public void setImiginaryDiagonalPossibleMoves() {
        int counter1=0;
        int counter2=0;
        int counter3=0;
        int counter4=0;
        Boolean upperRight=true;
        Boolean upperLeft=true;
        Boolean downLeft=true;
        Boolean downRight=true;

        char ch=getCurrentButtonString().charAt(0);
        int right=ch-'0';
        int left=right;

        char up=getCurrentButtonString().charAt(1);
        char down=up;

        right++;
        left--;
        up=(char)(up+1);
        down=(char)(down-1);

        for(int j=0; upperRight || upperLeft || downRight || downLeft ;j++){
            String upperRightButtonsString=Integer.toString(right);
            upperRightButtonsString=upperRightButtonsString+up;
            String downRightButtonsString=Integer.toString(right);
            downRightButtonsString=downRightButtonsString+down;

            String downLeftButtonsString=Integer.toString(left);
            downLeftButtonsString=downLeftButtonsString+down;
            String upperLeftButtonsString=Integer.toString(left);
            upperLeftButtonsString=upperLeftButtonsString+up;
            for(int i=0;i<64;i++) {
                if (MyFrame.boardButtonsAL.get(i).getText().equals(upperRightButtonsString) && counter1 == 0) {
                    if (MyFrame.boardButtonsAL.get(i).hasAPiece()) {
                        counter1 = 1;
                        imiginaryPossibleMovesAL.add(MyFrame.boardButtonsAL.get(i));
                        upperRight = false;
                    } else imiginaryPossibleMovesAL.add(MyFrame.boardButtonsAL.get(i));
                }
                if (MyFrame.boardButtonsAL.get(i).getText().equals(downRightButtonsString) && counter2 == 0) {
                    if (MyFrame.boardButtonsAL.get(i).hasAPiece()) {
                        counter2 = 1;
                        imiginaryPossibleMovesAL.add(MyFrame.boardButtonsAL.get(i));
                        downRight = false;
                    } else imiginaryPossibleMovesAL.add(MyFrame.boardButtonsAL.get(i));
                }

                if (MyFrame.boardButtonsAL.get(i).getText().equals(downLeftButtonsString) && counter3 == 0) {
                    if (MyFrame.boardButtonsAL.get(i).hasAPiece()) {
                        counter3 = 1;
                        imiginaryPossibleMovesAL.add(MyFrame.boardButtonsAL.get(i));
                        downLeft = false;
                    } else imiginaryPossibleMovesAL.add(MyFrame.boardButtonsAL.get(i));
                }
                if (MyFrame.boardButtonsAL.get(i).getText().equals(upperLeftButtonsString) && counter4 == 0) {
                    if (MyFrame.boardButtonsAL.get(i).hasAPiece()) {
                        counter4 = 1;
                        imiginaryPossibleMovesAL.add(MyFrame.boardButtonsAL.get(i));
                        upperLeft = false;
                    } else imiginaryPossibleMovesAL.add(MyFrame.boardButtonsAL.get(i));
                }
            }

            left--;
            right++;
            up=(char)(up+1);
            down=(char)(down-1);

            if((right>8 && up<='h') || (up>'h' && right<=8) || (up>'h' && right>8)){upperRight=false; }
            if((left<1 && up<='h') || (up>'h' && left<=1) || (up>'h' && left<1)){upperLeft=false; }
            if((left<1 && down>='a') || (down<'a' && left>=1) || (down<'a' && left<1)){downLeft=false; }
            if((right>8 && down>='a') || (down<'a' && right<=8) || (down<'a' && right>8)){downRight=false; }
        }
    }


    public void setPossibleMovesAL(){
        possibleMovesAL.clear();
        if(this.getColor()==Color.white) {
            if(!WKing.is_checkMate()) {
                setPossibleMoves_UDRL();
                setDiagonalPossibleMoves();
                modifyPossipleMoves(possibleMovesAL);
            }
            else if(canProtect() && WKing.is_checkMate()){
                for(int k=0;k<possibleMoves_atCheck.size();k++){
                    possibleMovesAL.add(possibleMoves_atCheck.get(k));
                }
            }
            else possibleMovesAL.clear();
        }
        if(this.getColor()==Color.black) {
            if(!BKing.is_checkMate()) {
                setPossibleMoves_UDRL();
                setDiagonalPossibleMoves();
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
    public ArrayList<BoardButtons> getPossibleMovesAL() {
        return possibleMovesAL;
    }
    //*******************************************************************************************************************
    public void setImiginaryPossibleNovesAL() {
        imiginaryPossibleMovesAL.clear();
        setImiginaryPossibleMoves_UDRL();
        setImiginaryDiagonalPossibleMoves();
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
