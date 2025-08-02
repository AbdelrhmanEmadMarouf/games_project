import java.awt.*;
import java.util.ArrayList;
public class Pone extends ChessPiece {
    private ArrayList<BoardButtons> possibleMovesAL = new ArrayList<>();
    private ArrayList<BoardButtons> possibleMovesAL_firstMove = new ArrayList<>();
    private ArrayList<BoardButtons> possibleMovesAL_diagonal = new ArrayList<>();
    private ArrayList<BoardButtons> similarMovesAl = new ArrayList<>();
    private ArrayList<BoardButtons> imiginaryPossibleMovesAL = new ArrayList<>();
    private ArrayList<BoardButtons> imiginaryPossibleMovesAL_firstMove = new ArrayList<>();
    private ArrayList<BoardButtons> imiginaryPossibleMovesAL_diagonal = new ArrayList<>();
    private ArrayList<BoardButtons> possibleMoves_atCheck = new ArrayList<>();
    /*  must not be static*/ public int poneIsClicked = 0;

    Pone(String str, Color c, String s) {
        super(str, c, s);
    }

    public void setPossibleMovesAL() {
        possibleMovesAL.clear();
        possibleMovesAL_firstMove.clear();
        possibleMovesAL_diagonal.clear();
        if (this.getColor() == Color.white) {
            if (!WKing.is_checkMate()) {
                int l = 0;
                char ch = getCurrentButtonString().charAt(0);
                final int mainInt = ch - '0';
                final char mainChar = getCurrentButtonString().charAt(1);
                String oneUpperButton = Integer.toString(mainInt);
                oneUpperButton += (char) (mainChar + 1);
                String twoUpperButton = Integer.toString(mainInt);
                twoUpperButton += (char) (mainChar + 2);
                String rightDiagonalButton = Integer.toString(mainInt + 1);
                rightDiagonalButton += (char) (mainChar + 1);
                String leftDiagonalButton = Integer.toString(mainInt - 1);
                leftDiagonalButton += (char) (mainChar + 1);

                for (int i = 0; i < 64; i++) {
                    if (MyFrame.boardButtonsAL.get(i).getText().equals(oneUpperButton)) {
                        if (!MyFrame.boardButtonsAL.get(i).hasAPiece()) {
                            possibleMovesAL.add(MyFrame.boardButtonsAL.get(i));
                            if (poneIsClicked == 0) {
                                possibleMovesAL_firstMove.add(MyFrame.boardButtonsAL.get(i));
                            }
                        } else l = 1;
                    }
                    if (poneIsClicked == 0 && l == 0) {
                        if (MyFrame.boardButtonsAL.get(i).getText().equals(twoUpperButton)) {
                            if (!MyFrame.boardButtonsAL.get(i).hasAPiece()) {
                                possibleMovesAL_firstMove.add(MyFrame.boardButtonsAL.get(i));
                            }

                        }
                    }
                    if (MyFrame.boardButtonsAL.get(i).getText().equals(rightDiagonalButton) || MyFrame.boardButtonsAL.get(i).getText().equals(leftDiagonalButton)) {
                        if (MyFrame.boardButtonsAL.get(i).hasAPiece()) {
                            possibleMovesAL.add(MyFrame.boardButtonsAL.get(i));
                            if (poneIsClicked == 0) {
                                possibleMovesAL_firstMove.add(MyFrame.boardButtonsAL.get(i));
                            }
                        }
                        possibleMovesAL_diagonal.add(MyFrame.boardButtonsAL.get(i));
                    }
                }
                if (poneIsClicked == 0) {
                    modifyPossipleMoves(possibleMovesAL_firstMove);
                }
                else modifyPossipleMoves(possibleMovesAL);
            }
            else if (canProtect() && WKing.is_checkMate()) {
                if (poneIsClicked == 0) {
                    for (int k = 0; k < possibleMoves_atCheck.size(); k++) {
                        possibleMovesAL_firstMove.add(possibleMoves_atCheck.get(k));
                    }
                } else {
                    for (int k = 0; k < possibleMoves_atCheck.size(); k++) {
                        possibleMovesAL.add(possibleMoves_atCheck.get(k));
                    }
                }
            } else {
                possibleMovesAL.clear();
                possibleMovesAL_firstMove.clear();
            }

        }
        if (this.getColor() == Color.black) {
            if (!BKing.is_checkMate()) {
                int l = 0;
                char ch = getCurrentButtonString().charAt(0);
                final int mainInt = ch - '0';
                final char mainChar = getCurrentButtonString().charAt(1);
                String oneLowerButton = Integer.toString(mainInt);
                oneLowerButton += (char) (mainChar - 1);
                String twoLowerButton = Integer.toString(mainInt);
                twoLowerButton += (char) (mainChar - 2);
                String rightDiagonalButton = Integer.toString(mainInt + 1);
                rightDiagonalButton += (char) (mainChar - 1);
                String leftDiagonalButton = Integer.toString(mainInt - 1);
                leftDiagonalButton += (char) (mainChar - 1);

                for (int i = 0; i < 64; i++) {
                    if (MyFrame.boardButtonsAL.get(i).getText().equals(oneLowerButton)) {
                        if (!MyFrame.boardButtonsAL.get(i).hasAPiece()) {
                            possibleMovesAL.add(MyFrame.boardButtonsAL.get(i));
                            if (poneIsClicked == 0) {
                                possibleMovesAL_firstMove.add(MyFrame.boardButtonsAL.get(i));
                            }
                        } else l = 1;
                    }
                    if (poneIsClicked == 0 && l == 0) {
                        if (MyFrame.boardButtonsAL.get(i).getText().equals(twoLowerButton)) {
                            if (!MyFrame.boardButtonsAL.get(i).hasAPiece()) {
                                possibleMovesAL_firstMove.add(MyFrame.boardButtonsAL.get(i));
                            }
                        }
                    }
                    if (MyFrame.boardButtonsAL.get(i).getText().equals(rightDiagonalButton) || MyFrame.boardButtonsAL.get(i).getText().equals(leftDiagonalButton)) {
                        if (MyFrame.boardButtonsAL.get(i).hasAPiece()) {
                            possibleMovesAL.add(MyFrame.boardButtonsAL.get(i));
                            if (poneIsClicked == 0) {
                                possibleMovesAL_firstMove.add(MyFrame.boardButtonsAL.get(i));
                            }
                        }
                        possibleMovesAL_diagonal.add(MyFrame.boardButtonsAL.get(i));
                    }
                }
                if (poneIsClicked == 0) {
                    modifyPossipleMoves(possibleMovesAL_firstMove);
                } else modifyPossipleMoves(possibleMovesAL);
            } else if (canProtect() && BKing.is_checkMate()) {
                if (poneIsClicked == 0) {
                    for (int k = 0; k < possibleMoves_atCheck.size(); k++) {
                        possibleMovesAL_firstMove.add(possibleMoves_atCheck.get(k));
                    }
                } else {
                    for (int k = 0; k < possibleMoves_atCheck.size(); k++) {
                        possibleMovesAL.add(possibleMoves_atCheck.get(k));
                    }
                }
            } else {
                possibleMovesAL.clear();
                possibleMovesAL_firstMove.clear();
            }
        }
    }

    public ArrayList<BoardButtons> getPossibleMovesAL() {
        if (poneIsClicked == 0) {
            return possibleMovesAL_firstMove;
        } else return possibleMovesAL;
    }

    public ArrayList<BoardButtons> getPossibleMovesAL_diagonal() {
        return possibleMovesAL_diagonal;
    }

    //*******************************************************************************************************************
    public void setImiginaryPossibleNovesAL() {
        imiginaryPossibleMovesAL.clear();
        imiginaryPossibleMovesAL_firstMove.clear();
        imiginaryPossibleMovesAL_diagonal.clear();

        if (this.getColor() == Color.white) {
            int l = 0;
            char ch = getCurrentButtonString().charAt(0);
            final int mainInt = ch - '0';
            final char mainChar = getCurrentButtonString().charAt(1);
            String oneUpperButton = Integer.toString(mainInt);
            oneUpperButton += (char) (mainChar + 1);
            String twoUpperButton = Integer.toString(mainInt);
            twoUpperButton += (char) (mainChar + 2);
            String rightDiagonalButton = Integer.toString(mainInt + 1);
            rightDiagonalButton += (char) (mainChar + 1);
            String leftDiagonalButton = Integer.toString(mainInt - 1);
            leftDiagonalButton += (char) (mainChar + 1);

            for (int i = 0; i < 64; i++) {
                if (MyFrame.boardButtonsAL.get(i).getText().equals(oneUpperButton)) {
                    if (!MyFrame.boardButtonsAL.get(i).hasAPiece()) {
                        imiginaryPossibleMovesAL.add(MyFrame.boardButtonsAL.get(i));
                        if (poneIsClicked == 0) {
                            imiginaryPossibleMovesAL_firstMove.add(MyFrame.boardButtonsAL.get(i));
                        }
                    } else l = 1;
                }
                if (poneIsClicked == 0 && l == 0) {
                    if (MyFrame.boardButtonsAL.get(i).getText().equals(twoUpperButton)) {
                        if (!MyFrame.boardButtonsAL.get(i).hasAPiece()) {
                            imiginaryPossibleMovesAL_firstMove.add(MyFrame.boardButtonsAL.get(i));
                        }

                    }
                }
                if (MyFrame.boardButtonsAL.get(i).getText().equals(rightDiagonalButton) || MyFrame.boardButtonsAL.get(i).getText().equals(leftDiagonalButton)) {
                    if (MyFrame.boardButtonsAL.get(i).hasAPiece()) {
                        imiginaryPossibleMovesAL.add(MyFrame.boardButtonsAL.get(i));
                        if (poneIsClicked == 0) {
                            imiginaryPossibleMovesAL_firstMove.add(MyFrame.boardButtonsAL.get(i));
                        }
                    }
                    imiginaryPossibleMovesAL_diagonal.add(MyFrame.boardButtonsAL.get(i));
                }
            }
        }
        if (this.getColor() == Color.black) {
            int l = 0;
            char ch = getCurrentButtonString().charAt(0);
            final int mainInt = ch - '0';
            final char mainChar = getCurrentButtonString().charAt(1);
            String oneLowerButton = Integer.toString(mainInt);
            oneLowerButton += (char) (mainChar - 1);
            String twoLowerButton = Integer.toString(mainInt);
            twoLowerButton += (char) (mainChar - 2);
            String rightDiagonalButton = Integer.toString(mainInt + 1);
            rightDiagonalButton += (char) (mainChar - 1);
            String leftDiagonalButton = Integer.toString(mainInt - 1);
            leftDiagonalButton += (char) (mainChar - 1);

            for (int i = 0; i < 64; i++) {
                if (MyFrame.boardButtonsAL.get(i).getText().equals(oneLowerButton)) {
                    if (!MyFrame.boardButtonsAL.get(i).hasAPiece()) {
                        imiginaryPossibleMovesAL.add(MyFrame.boardButtonsAL.get(i));
                        if (poneIsClicked == 0) {
                            imiginaryPossibleMovesAL_firstMove.add(MyFrame.boardButtonsAL.get(i));
                        }
                    } else l = 1;
                }
                if (poneIsClicked == 0 && l == 0) {
                    if (MyFrame.boardButtonsAL.get(i).getText().equals(twoLowerButton)) {
                        if (!MyFrame.boardButtonsAL.get(i).hasAPiece()) {
                            imiginaryPossibleMovesAL_firstMove.add(MyFrame.boardButtonsAL.get(i));
                        }
                    }
                }
                if (MyFrame.boardButtonsAL.get(i).getText().equals(rightDiagonalButton) || MyFrame.boardButtonsAL.get(i).getText().equals(leftDiagonalButton)) {
                    if (MyFrame.boardButtonsAL.get(i).hasAPiece()) {
                        imiginaryPossibleMovesAL.add(MyFrame.boardButtonsAL.get(i));
                        if (poneIsClicked == 0) {
                            imiginaryPossibleMovesAL_firstMove.add(MyFrame.boardButtonsAL.get(i));
                        }
                    }
                    imiginaryPossibleMovesAL_diagonal.add(MyFrame.boardButtonsAL.get(i));
                }
            }

        }
    }

    public ArrayList<BoardButtons> getImiginaryPossibleNovesAL() {
        if (poneIsClicked == 0) {
            return imiginaryPossibleMovesAL_firstMove;
        } else {
            return imiginaryPossibleMovesAL;
        }
    }

    public void setSimillarMovesAl() {
        similarMovesAl.clear();
        setImiginaryPossibleNovesAL();
        if (this.getColor() == Color.white) {
            for (int i = 0; i < getImiginaryPossibleNovesAL().size(); i++) {
                for (int j = 0; j < WKing.detectDanger().getPossibleMovesAL().size(); j++) {
                    if (getImiginaryPossibleNovesAL().get(i).getText().equals(WKing.detectDanger().getPossibleMovesAL().get(j).getText()) || getImiginaryPossibleNovesAL().get(i).getText().equals(WKing.detectDanger().getCurrentButtonString())) {
                        if (!getImiginaryPossibleNovesAL().get(i).hasAPiece()) {
                            similarMovesAl.add(getImiginaryPossibleNovesAL().get(i));
                        }
                        if (getImiginaryPossibleNovesAL().get(i).getText().equals(WKing.detectDanger().getCurrentButtonString())) {
                            similarMovesAl.add(getImiginaryPossibleNovesAL().get(i));
                        }
                    }
                }
            }
        }
        if (this.getColor() == Color.black) {
            for (int i = 0; i < getImiginaryPossibleNovesAL().size(); i++) {
                for (int j = 0; j < BKing.detectDanger().getPossibleMovesAL().size(); j++) {
                    if (getImiginaryPossibleNovesAL().get(i).getText().equals(BKing.detectDanger().getPossibleMovesAL().get(j).getText()) || getImiginaryPossibleNovesAL().get(i).getText().equals(BKing.detectDanger().getCurrentButtonString())) {
                        if (!getImiginaryPossibleNovesAL().get(i).hasAPiece()) {
                            similarMovesAl.add(getImiginaryPossibleNovesAL().get(i));
                        }
                        if (getImiginaryPossibleNovesAL().get(i).getText().equals(BKing.detectDanger().getCurrentButtonString())) {
                            similarMovesAl.add(getImiginaryPossibleNovesAL().get(i));
                        }
                    }
                }
            }
        }
    }

    public ArrayList<BoardButtons> getSimillarMovesAl() {
        return similarMovesAl;
    }

    ChessPiece chessPiece;

    public void setPossibleMoves_atCheck() {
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

    public Boolean canProtect() {
        setPossibleMoves_atCheck();
        if (possibleMoves_atCheck.size() == 0) {
            return false;
        } else return true;
    }
    //*************************************************************************************************************************************

    BoardButtons boardButton;

    public void modifyPossipleMoves(ArrayList<BoardButtons> newPossibleMovesAL) {
        if (this.getColor() == Color.white) {
            boardButton = this.getCurrentButton();
            boardButton.setPiece(null);

            ChessPiece chessPiece2 = null;
            BoardButtons boardButton2;
            int cnt = 0;

            for (int i = newPossibleMovesAL.size() - 1; i >= 0; i--) {
                boardButton2 = newPossibleMovesAL.get(i);
                if (!newPossibleMovesAL.get(i).hasAPiece()) {
                    newPossibleMovesAL.get(i).setPiece(this);
                    for (int j = 0; j < MyFrame.blackPieceAL.size(); j++) {
                        MyFrame.blackPieceAL.get(j).setImiginaryPossibleNovesAL();
                    }
                    if (WKing.is_checkMate_imiginary()) {
                        newPossibleMovesAL.remove(newPossibleMovesAL.get(i));
                        chessPiece2 = WKing.PossibleDangerChessPiece;
                        cnt = 1;
                    }
                    boardButton2.setPiece(null);
                }
            }
            if (cnt == 1) {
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
        if (this.getColor() == Color.black) {
            boardButton = this.getCurrentButton();
            boardButton.setPiece(null);

            ChessPiece chessPiece2 = null;
            BoardButtons boardButton2;
            int cnt = 0;

            for (int i = newPossibleMovesAL.size() - 1; i >= 0; i--) {
                boardButton2 = newPossibleMovesAL.get(i);
                if (!newPossibleMovesAL.get(i).hasAPiece()) {
                    newPossibleMovesAL.get(i).setPiece(this);
                    for (int j = 0; j < MyFrame.whitePieceAl.size(); j++) {
                        MyFrame.whitePieceAl.get(j).setImiginaryPossibleNovesAL();
                    }
                    if (BKing.is_checkMate_imiginary()) {
                        newPossibleMovesAL.remove(newPossibleMovesAL.get(i));
                        chessPiece2 = BKing.PossibleDangerChessPiece;
                        cnt = 1;
                    }
                    boardButton2.setPiece(null);
                }
            }
            if (cnt == 1) {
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
         