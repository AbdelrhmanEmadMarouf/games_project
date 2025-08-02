
import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import javax.swing.event.*;
import java.awt.event.*;

public class MyFrame extends JFrame implements ActionListener {
    public static ArrayList<BoardButtons> boardButtonsAL = new ArrayList<>();
    public static ArrayList<ChessPiece> blackPieceAL = new ArrayList<>();
    public static ArrayList<ChessPiece> whitePieceAl = new ArrayList<>();
    Boolean step1 = true;
    Boolean step2 = false;

    WKing wKing;
    BKing bKing;

    MyFrame() {

        Knight wKnight1 = new Knight("WKnight.png", Color.white, "2a");
        Knight wKnight2 = new Knight("WKnight.png", Color.white, "7a");
        Knight bKnight1 = new Knight("BKnight.png", Color.black, "2h");
        Knight bKnight2 = new Knight("BKnight.png", Color.black, "7h");


        Rock wRock1 = new Rock("WRock.png", Color.white, "1a");
        Rock wRock2 = new Rock("WRock.png", Color.white, "8a");
        Rock bRock1 = new Rock("BRock.png", Color.black, "1h");
        Rock bRock2 = new Rock("BRock.png", Color.black, "8h");

        Bishob wBishob1 = new Bishob("WBishob.png", Color.white, "3a");
        Bishob wBishob2 = new Bishob("WBishob.png", Color.white, "6a");
        Bishob bBishob1 = new Bishob("BBishob.png", Color.black, "3h");
        Bishob bBishob2 = new Bishob("BBishob.png", Color.black, "6h");

        Queen wQueen = new Queen("WQueen.png", Color.white, "4a");
        Queen bQueen = new Queen("BQueen.png", Color.black, "4h");

        wKing = new WKing("WKing.png", "5a");
        bKing = new BKing("BKing.png", "5h");

        Pone wPone1 = new Pone("WPone.png", Color.white, "1b");
        Pone wPone2 = new Pone("WPone.png", Color.white, "2b");
        Pone wPone3 = new Pone("WPone.png", Color.white, "3b");
        Pone wPone4 = new Pone("WPone.png", Color.white, "4b");
        Pone wPone5 = new Pone("WPone.png", Color.white, "5b");
        Pone wPone6 = new Pone("WPone.png", Color.white, "6b");
        Pone wPone7 = new Pone("WPone.png", Color.white, "7b");
        Pone wPone8 = new Pone("WPone.png", Color.white, "8b");

        Pone bPone1 = new Pone("BPone.png", Color.black, "1g");
        Pone bPone2 = new Pone("BPone.png", Color.black, "2g");
        Pone bPone3 = new Pone("BPone.png", Color.black, "3g");
        Pone bPone4 = new Pone("BPone.png", Color.black, "4g");
        Pone bPone5 = new Pone("BPone.png", Color.black, "5g");
        Pone bPone6 = new Pone("BPone.png", Color.black, "6g");
        Pone bPone7 = new Pone("BPone.png", Color.black, "7g");
        Pone bPone8 = new Pone("BPone.png", Color.black, "8g");

        BoardButtons b1 = new BoardButtons(wRock2, Color.white, "8a");
        boardButtonsAL.add(b1);
        b1.setBackground(Color.white);
        BoardButtons b2 = new BoardButtons(wKnight2, Color.black, "7a");
        boardButtonsAL.add(b2);
        b2.setBackground(Color.black);
        BoardButtons b3 = new BoardButtons(wBishob2, Color.white, "6a");
        boardButtonsAL.add(b3);
        b3.setBackground(Color.white);
        BoardButtons b4 = new BoardButtons(wKing, Color.black, "5a");
        boardButtonsAL.add(b4);
        b4.setBackground(Color.black);
        BoardButtons b5 = new BoardButtons(wQueen, Color.white, "4a");
        boardButtonsAL.add(b5);
        b5.setBackground(Color.white);
        BoardButtons b6 = new BoardButtons(wBishob1, Color.black, "3a");
        boardButtonsAL.add(b6);
        b6.setBackground(Color.black);
        BoardButtons b7 = new BoardButtons(wKnight1, Color.white, "2a");
        boardButtonsAL.add(b7);
        b7.setBackground(Color.white);
        BoardButtons b8 = new BoardButtons(wRock1, Color.black, "1a");
        boardButtonsAL.add(b8);
        b8.setBackground(Color.black);
        BoardButtons b9 = new BoardButtons(wPone8, Color.black, "8b");
        boardButtonsAL.add(b9);
        b9.setBackground(Color.black);
        BoardButtons b10 = new BoardButtons(wPone7, Color.white, "7b");
        boardButtonsAL.add(b10);
        b10.setBackground(Color.white);
        BoardButtons b11 = new BoardButtons(wPone6, Color.black, "6b");
        boardButtonsAL.add(b11);
        b11.setBackground(Color.black);
        BoardButtons b12 = new BoardButtons(wPone5, Color.white, "5b");
        boardButtonsAL.add(b12);
        b12.setBackground(Color.white);
        BoardButtons b13 = new BoardButtons(wPone4, Color.black, "4b");
        boardButtonsAL.add(b13);
        b13.setBackground(Color.black);
        BoardButtons b14 = new BoardButtons(wPone3, Color.white, "3b");
        boardButtonsAL.add(b14);
        b14.setBackground(Color.white);
        BoardButtons b15 = new BoardButtons(wPone2, Color.black, "2b");
        boardButtonsAL.add(b15);
        b15.setBackground(Color.black);
        BoardButtons b16 = new BoardButtons(wPone1, Color.white, "1b");
        boardButtonsAL.add(b16);
        b16.setBackground(Color.white);
        BoardButtons b17 = new BoardButtons(null, Color.white, "8c");
        boardButtonsAL.add(b17);
        b17.setBackground(Color.white);
        BoardButtons b18 = new BoardButtons(null, Color.black, "7c");
        boardButtonsAL.add(b18);
        b18.setBackground(Color.black);
        BoardButtons b19 = new BoardButtons(null, Color.white, "6c");
        boardButtonsAL.add(b19);
        b19.setBackground(Color.white);
        BoardButtons b21 = new BoardButtons(null, Color.black, "5c");
        boardButtonsAL.add(b21);
        b21.setBackground(Color.black);
        BoardButtons b22 = new BoardButtons(null, Color.white, "4c");
        boardButtonsAL.add(b22);
        b22.setBackground(Color.white);
        BoardButtons b23 = new BoardButtons(null, Color.black, "3c");
        boardButtonsAL.add(b23);
        b23.setBackground(Color.black);
        BoardButtons b24 = new BoardButtons(null, Color.white, "2c");
        boardButtonsAL.add(b24);
        b24.setBackground(Color.white);
        BoardButtons b25 = new BoardButtons(null, Color.black, "1c");
        boardButtonsAL.add(b25);
        b25.setBackground(Color.black);
        BoardButtons b26 = new BoardButtons(null, Color.black, "8d");
        boardButtonsAL.add(b26);
        b26.setBackground(Color.black);
        BoardButtons b27 = new BoardButtons(null, Color.white, "7d");
        boardButtonsAL.add(b27);
        b27.setBackground(Color.white);
        BoardButtons b28 = new BoardButtons(null, Color.black, "6d");
        boardButtonsAL.add(b28);
        b28.setBackground(Color.black);
        BoardButtons b29 = new BoardButtons(null, Color.white, "5d");
        boardButtonsAL.add(b29);
        b29.setBackground(Color.white);
        BoardButtons b30 = new BoardButtons(null, Color.black, "4d");
        boardButtonsAL.add(b30);
        b30.setBackground(Color.black);
        BoardButtons b31 = new BoardButtons(null, Color.white, "3d");
        boardButtonsAL.add(b31);
        b31.setBackground(Color.white);
        BoardButtons b32 = new BoardButtons(null, Color.black, "2d");
        boardButtonsAL.add(b32);
        b32.setBackground(Color.black);
        BoardButtons b33 = new BoardButtons(null, Color.white, "1d");
        boardButtonsAL.add(b33);
        b33.setBackground(Color.white);
        BoardButtons b34 = new BoardButtons(null, Color.white, "8e");
        boardButtonsAL.add(b34);
        b34.setBackground(Color.white);
        BoardButtons b35 = new BoardButtons(null, Color.black, "7e");
        boardButtonsAL.add(b35);
        b35.setBackground(Color.black);
        BoardButtons b36 = new BoardButtons(null, Color.white, "6e");
        boardButtonsAL.add(b36);
        b36.setBackground(Color.white);
        BoardButtons b37 = new BoardButtons(null, Color.black, "5e");
        boardButtonsAL.add(b37);
        b37.setBackground(Color.black);
        BoardButtons b38 = new BoardButtons(null, Color.white, "4e");
        boardButtonsAL.add(b38);
        b38.setBackground(Color.white);
        BoardButtons b39 = new BoardButtons(null, Color.black, "3e");
        boardButtonsAL.add(b39);
        b39.setBackground(Color.black);
        BoardButtons b40 = new BoardButtons(null, Color.white, "2e");
        boardButtonsAL.add(b40);
        b40.setBackground(Color.white);
        BoardButtons b41 = new BoardButtons(null, Color.black, "1e");
        boardButtonsAL.add(b41);
        b41.setBackground(Color.black);
        BoardButtons b42 = new BoardButtons(null, Color.black, "8f");
        boardButtonsAL.add(b42);
        b42.setBackground(Color.black);
        BoardButtons b43 = new BoardButtons(null, Color.white, "7f");
        boardButtonsAL.add(b43);
        b43.setBackground(Color.white);
        BoardButtons b44 = new BoardButtons(null, Color.black, "6f");
        boardButtonsAL.add(b44);
        b44.setBackground(Color.black);
        BoardButtons b45 = new BoardButtons(null, Color.white, "5f");
        boardButtonsAL.add(b45);
        b45.setBackground(Color.white);
        BoardButtons b46 = new BoardButtons(null, Color.black, "4f");
        boardButtonsAL.add(b46);
        b46.setBackground(Color.black);
        BoardButtons b47 = new BoardButtons(null, Color.white, "3f");
        boardButtonsAL.add(b47);
        b47.setBackground(Color.white);
        BoardButtons b48 = new BoardButtons(null, Color.black, "2f");
        boardButtonsAL.add(b48);
        b48.setBackground(Color.black);
        BoardButtons b49 = new BoardButtons(null, Color.white, "1f");
        boardButtonsAL.add(b49);
        b49.setBackground(Color.white);
        BoardButtons b50 = new BoardButtons(bPone8, Color.white, "8g");
        boardButtonsAL.add(b50);
        b50.setBackground(Color.white);
        BoardButtons b51 = new BoardButtons(bPone7, Color.black, "7g");
        boardButtonsAL.add(b51);
        b51.setBackground(Color.black);
        BoardButtons b52 = new BoardButtons(bPone6, Color.white, "6g");
        boardButtonsAL.add(b52);
        b52.setBackground(Color.white);
        BoardButtons b53 = new BoardButtons(bPone5, Color.black, "5g");
        boardButtonsAL.add(b53);
        b53.setBackground(Color.black);
        BoardButtons b54 = new BoardButtons(bPone4, Color.white, "4g");
        boardButtonsAL.add(b54);
        b54.setBackground(Color.white);
        BoardButtons b55 = new BoardButtons(bPone3, Color.black, "3g");
        boardButtonsAL.add(b55);
        b55.setBackground(Color.black);
        BoardButtons b56 = new BoardButtons(bPone2, Color.white, "2g");
        boardButtonsAL.add(b56);
        b56.setBackground(Color.white);
        BoardButtons b57 = new BoardButtons(bPone1, Color.black, "1g");
        boardButtonsAL.add(b57);
        b57.setBackground(Color.black);
        BoardButtons b58 = new BoardButtons(bRock2, Color.black, "8h");
        boardButtonsAL.add(b58);
        b58.setBackground(Color.black);
        BoardButtons b59 = new BoardButtons(bKnight2, Color.white, "7h");
        boardButtonsAL.add(b59);
        b59.setBackground(Color.white);
        BoardButtons b60 = new BoardButtons(bBishob2, Color.black, "6h");
        boardButtonsAL.add(b60);
        b60.setBackground(Color.black);
        BoardButtons b61 = new BoardButtons(bKing, Color.white, "5h");
        boardButtonsAL.add(b61);
        b61.setBackground(Color.white);
        BoardButtons b62 = new BoardButtons(bQueen, Color.black, "4h");
        boardButtonsAL.add(b62);
        b62.setBackground(Color.black);
        BoardButtons b63 = new BoardButtons(bBishob1, Color.white, "3h");
        boardButtonsAL.add(b63);
        b63.setBackground(Color.white);
        BoardButtons b64 = new BoardButtons(bKnight1, Color.black, "2h");
        boardButtonsAL.add(b64);
        b64.setBackground(Color.black);
        BoardButtons b65 = new BoardButtons(bRock1, Color.white, "1h");
        boardButtonsAL.add(b65);
        b65.setBackground(Color.white);

        wKnight1.setCurrentButton(b7);
        wKnight2.setCurrentButton(b2);
        bKnight1.setCurrentButton(b64);
        bKnight2.setCurrentButton(b59);

        wRock1.setCurrentButton(b8);
        wRock2.setCurrentButton(b1);
        bRock1.setCurrentButton(b65);
        bRock2.setCurrentButton(b58);

        wBishob1.setCurrentButton(b6);
        wBishob2.setCurrentButton(b3);
        bBishob1.setCurrentButton(b63);
        bBishob2.setCurrentButton(b60);

        wQueen.setCurrentButton(b5);
        bQueen.setCurrentButton(b62);

        wKing.setCurrentButton(b4);
        bKing.setCurrentButton(b61);

        wPone1.setCurrentButton(b16);
        wPone2.setCurrentButton(b15);
        wPone3.setCurrentButton(b14);
        wPone4.setCurrentButton(b13);
        wPone5.setCurrentButton(b12);
        wPone6.setCurrentButton(b11);
        wPone7.setCurrentButton(b10);
        wPone8.setCurrentButton(b9);

        bPone1.setCurrentButton(b57);
        bPone2.setCurrentButton(b56);
        bPone3.setCurrentButton(b55);
        bPone4.setCurrentButton(b54);
        bPone5.setCurrentButton(b53);
        bPone6.setCurrentButton(b52);
        bPone7.setCurrentButton(b51);
        bPone8.setCurrentButton(b50);

        whitePieceAl.add(wKnight1);
        whitePieceAl.add(wKnight2);
        blackPieceAL.add(bKnight1);
        blackPieceAL.add(bKnight2);
        whitePieceAl.add(wRock1);
        whitePieceAl.add(wRock2);
        blackPieceAL.add(bRock1);
        blackPieceAL.add(bRock2);
        whitePieceAl.add(wBishob1);
        whitePieceAl.add(wBishob2);
        blackPieceAL.add(bBishob1);
        blackPieceAL.add(bBishob2);
        whitePieceAl.add(wQueen);
        blackPieceAL.add(bQueen);
        blackPieceAL.add(bPone1);
        blackPieceAL.add(bPone2);
        blackPieceAL.add(bPone3);
        blackPieceAL.add(bPone4);
        blackPieceAL.add(bPone5);
        blackPieceAL.add(bPone6);
        blackPieceAL.add(bPone7);
        blackPieceAL.add(bPone8);
        whitePieceAl.add(wPone1);
        whitePieceAl.add(wPone2);
        whitePieceAl.add(wPone3);
        whitePieceAl.add(wPone4);
        whitePieceAl.add(wPone5);
        whitePieceAl.add(wPone6);
        whitePieceAl.add(wPone7);
        whitePieceAl.add(wPone8);

        for (int i = 0; i < boardButtonsAL.size(); i++) {
            boardButtonsAL.get(i).addActionListener(this);
            boardButtonsAL.get(i).setHorizontalTextPosition(JButton.CENTER);
            boardButtonsAL.get(i).setVerticalTextPosition(JButton.BOTTOM);
        }

        setSize(1000, 750);
        setVisible(true);
        setLayout(new GridLayout(8, 8, 0, 0));
        //setResizable(false);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        for (int i = boardButtonsAL.size() - 1; i >= 0; i--) {
            add(boardButtonsAL.get(i));
        }
    }

    Boolean firstTouch = true;
    private BoardButtons lastClicked = null;
    Boolean player1 = true;
    Boolean player2 = false;
    int cnt=0;

    public void actionPerformed(ActionEvent e) {
        if (step1) {
            if(player1) {
                if(((BoardButtons)e.getSource()).getPiece().getColor()==Color.white) {
                    if (firstTouch) {
                        ((BoardButtons) e.getSource()).getPiece().setPossibleMovesAL();
                    }
                    if (((BoardButtons) e.getSource()).hasAPiece()) {
                        if (((BoardButtons) e.getSource()).getPiece() instanceof WKing) {
                            for (int i = 0; i < ((BoardButtons) e.getSource()).getPiece().getPossibleMovesAL().size(); i++) {
                                if (!(WKing.possibleMovesAL_betweenKings.contains(((BoardButtons) e.getSource()).getPiece().getPossibleMovesAL().get(i)))) {
                                    if (!((BoardButtons) e.getSource()).getPiece().getPossibleMovesAL().get(i).hasAPiece()) {
                                        ((BoardButtons) e.getSource()).getPiece().getPossibleMovesAL().get(i).setBackground(Color.blue);
                                        ((BoardButtons) e.getSource()).getPiece().getPossibleMovesAL().get(i).setCurrentColor(Color.blue);
                                    } else if (((BoardButtons) e.getSource()).getPiece().getPossibleMovesAL().get(i).hasAPiece() && ((BoardButtons) e.getSource()).getPiece().getPossibleMovesAL().get(i).getPiece().getColor() != ((BoardButtons) e.getSource()).getPiece().getColor()) {
                                        ((BoardButtons) e.getSource()).getPiece().getPossibleMovesAL().get(i).setBackground(Color.red);
                                        ((BoardButtons) e.getSource()).getPiece().getPossibleMovesAL().get(i).setCurrentColor(Color.red);
                                    }
                                }
                            }
                        }
                    }
                    if (((BoardButtons) e.getSource()).hasAPiece()) {
                        if (!(((BoardButtons) e.getSource()).getPiece() instanceof WKing)) {
                            for (int i = 0; i < ((BoardButtons) e.getSource()).getPiece().getPossibleMovesAL().size(); i++) {
                                if (!((BoardButtons) e.getSource()).getPiece().getPossibleMovesAL().get(i).hasAPiece()) {
                                    ((BoardButtons) e.getSource()).getPiece().getPossibleMovesAL().get(i).setBackground(Color.blue);
                                    ((BoardButtons) e.getSource()).getPiece().getPossibleMovesAL().get(i).setCurrentColor(Color.blue);
                                } else if (((BoardButtons) e.getSource()).getPiece().getPossibleMovesAL().get(i).hasAPiece() && ((BoardButtons) e.getSource()).getPiece().getPossibleMovesAL().get(i).getPiece().getColor() != ((BoardButtons) e.getSource()).getPiece().getColor()) {
                                    ((BoardButtons) e.getSource()).getPiece().getPossibleMovesAL().get(i).setBackground(Color.red);
                                    ((BoardButtons) e.getSource()).getPiece().getPossibleMovesAL().get(i).setCurrentColor(Color.red);
                                }
                            }
                        }
                    }
                    lastClicked = ((BoardButtons) e.getSource());
                    step1 = false;
                    step2 = true;
                }
            }
            if (player2) {
                if(((BoardButtons)e.getSource()).getPiece().getColor()==Color.black) {
                    if (((BoardButtons) e.getSource()).hasAPiece()) {
                        if (((BoardButtons) e.getSource()).getPiece() instanceof BKing) {
                            for (int i = 0; i < ((BoardButtons) e.getSource()).getPiece().getPossibleMovesAL().size(); i++) {
                                if (!(BKing.possibleMovesAL_betweenKings.contains(((BoardButtons) e.getSource()).getPiece().getPossibleMovesAL().get(i)))) {
                                    if (!((BoardButtons) e.getSource()).getPiece().getPossibleMovesAL().get(i).hasAPiece()) {
                                        ((BoardButtons) e.getSource()).getPiece().getPossibleMovesAL().get(i).setBackground(Color.blue);
                                        ((BoardButtons) e.getSource()).getPiece().getPossibleMovesAL().get(i).setCurrentColor(Color.blue);
                                    } else if (((BoardButtons) e.getSource()).getPiece().getPossibleMovesAL().get(i).hasAPiece() && ((BoardButtons) e.getSource()).getPiece().getPossibleMovesAL().get(i).getPiece().getColor() != ((BoardButtons) e.getSource()).getPiece().getColor()) {
                                        ((BoardButtons) e.getSource()).getPiece().getPossibleMovesAL().get(i).setBackground(Color.red);
                                        ((BoardButtons) e.getSource()).getPiece().getPossibleMovesAL().get(i).setCurrentColor(Color.red);
                                    }
                                }
                            }
                        }
                    }
                    if (((BoardButtons) e.getSource()).hasAPiece()) {
                        if (!(((BoardButtons) e.getSource()).getPiece() instanceof BKing)) {
                            for (int i = 0; i < ((BoardButtons) e.getSource()).getPiece().getPossibleMovesAL().size(); i++) {
                                if (!((BoardButtons) e.getSource()).getPiece().getPossibleMovesAL().get(i).hasAPiece()) {
                                    ((BoardButtons) e.getSource()).getPiece().getPossibleMovesAL().get(i).setBackground(Color.blue);
                                    ((BoardButtons) e.getSource()).getPiece().getPossibleMovesAL().get(i).setCurrentColor(Color.blue);
                                } else if (((BoardButtons) e.getSource()).getPiece().getPossibleMovesAL().get(i).hasAPiece() && ((BoardButtons) e.getSource()).getPiece().getPossibleMovesAL().get(i).getPiece().getColor() != ((BoardButtons) e.getSource()).getPiece().getColor()) {
                                    ((BoardButtons) e.getSource()).getPiece().getPossibleMovesAL().get(i).setBackground(Color.red);
                                    ((BoardButtons) e.getSource()).getPiece().getPossibleMovesAL().get(i).setCurrentColor(Color.red);
                                }
                            }
                        }
                    }
                    lastClicked = ((BoardButtons) e.getSource());
                    step1 = false;
                    step2 = true;
                }
            }
        }
        else if (step2) {
            if (((BoardButtons) e.getSource()).getCurrentColor() == Color.black || ((BoardButtons) e.getSource()).getCurrentColor() == Color.white) {
                if (lastClicked.hasAPiece()) {
                    for (int i = 0; i < lastClicked.getPiece().getPossibleMovesAL().size(); i++) {
                        lastClicked.getPiece().getPossibleMovesAL().get(i).setBackground(lastClicked.getPiece().getPossibleMovesAL().get(i).getMainColor());
                        lastClicked.getPiece().getPossibleMovesAL().get(i).setCurrentColor(lastClicked.getPiece().getPossibleMovesAL().get(i).getMainColor());
                    }
                }
            }
            else if (((BoardButtons) e.getSource()).getCurrentColor() == Color.blue) {
                lastClicked.getPiece().setCurrentButton(((BoardButtons) e.getSource()));
                lastClicked.getPiece().setCurrentButtonString(((BoardButtons) e.getSource()).getText());
                ((BoardButtons) e.getSource()).setImage(lastClicked.getPiece());
                ((BoardButtons) e.getSource()).setPiece(lastClicked.getPiece());
                for (int i = 0; i < lastClicked.getPiece().getPossibleMovesAL().size(); i++) {
                    lastClicked.getPiece().getPossibleMovesAL().get(i).setBackground(lastClicked.getPiece().getPossibleMovesAL().get(i).getMainColor());
                    lastClicked.getPiece().getPossibleMovesAL().get(i).setCurrentColor(lastClicked.getPiece().getPossibleMovesAL().get(i).getMainColor());
                }
                if (lastClicked.getPiece() instanceof Pone) {
                    ((Pone) lastClicked.getPiece()).poneIsClicked = 1;
                }
                lastClicked.setIcon(null);
                lastClicked.setPiece(null);
                for (int i = 0; i < blackPieceAL.size(); i++) {
                    blackPieceAL.get(i).setPossibleMovesAL();
                }
                for (int i = 0; i < whitePieceAl.size(); i++) {
                    whitePieceAl.get(i).setPossibleMovesAL();
                }
                wKing.setPossibleMovesAL();
                bKing.setPossibleMovesAL();
                firstTouch = false;


                /*if(player2){
                    int counter=0;
                    if(BKing.is_checkMate()){
                        wKing.buttonsBetweenKings();
                        for(int i=0;i<wKing.getPossibleMovesAL().size();i++){
                            if(wKing.getPossibleMovesAL().get(i).hasAPiece() && wKing.getPossibleMovesAL().get(i).getPiece().getColor()==Color.white){
                                counter++;
                            }
                            if(wKing.getPossibleMovesAL_betweenKings().contains(wKing.getPossibleMovesAL().get(i))){
                                counter++;
                            }
                        }
                        if(wKing.getPossibleMovesAL().size()==counter){
                            JOptionPane.showMessageDialog(null,"player2 win","WINNER",JOptionPane.INFORMATION_MESSAGE);
                        }
                    }

                }



                if(player1){
                    int counter=0;
                    if(BKing.is_checkMate()){
                        bKing.buttonsBetweenKings();
                        for(int i=0;i<bKing.getPossibleMovesAL().size();i++){
                            if(bKing.getPossibleMovesAL().get(i).hasAPiece() && bKing.getPossibleMovesAL().get(i).getPiece().getColor()==Color.black){
                                counter++;
                            }
                            if(bKing.getPossibleMovesAL_betweenKings().contains(bKing.getPossibleMovesAL().get(i))){
                                counter++;
                            }
                        }
                        if(bKing.getPossibleMovesAL().size()==counter){
                            JOptionPane.showMessageDialog(null,"player1 win","WINNER",JOptionPane.INFORMATION_MESSAGE);
                        }
                    }

                }*/

                if (cnt % 2 == 0) {
                    player2 = true;
                    player1 = false;
                }
                else{
                    player2 = false;
                    player1 = true;
                }
                cnt++;

            }

            else if (((BoardButtons) e.getSource()).getCurrentColor() == Color.red) {
                if(((BoardButtons) e.getSource()).getPiece().getColor()==Color.white){
                    whitePieceAl.remove(((BoardButtons) e.getSource()).getPiece());
                }
                else if(((BoardButtons) e.getSource()).getPiece().getColor()==Color.black){
                    blackPieceAL.remove(((BoardButtons) e.getSource()).getPiece());
                }
                lastClicked.getPiece().setCurrentButton(((BoardButtons) e.getSource()));
                lastClicked.getPiece().setCurrentButtonString(((BoardButtons) e.getSource()).getText());
                ((BoardButtons) e.getSource()).setImage(lastClicked.getPiece());
                ((BoardButtons) e.getSource()).setPiece(lastClicked.getPiece());
                for (int i = 0; i < lastClicked.getPiece().getPossibleMovesAL().size(); i++) {
                    lastClicked.getPiece().getPossibleMovesAL().get(i).setBackground(lastClicked.getPiece().getPossibleMovesAL().get(i).getMainColor());
                    lastClicked.getPiece().getPossibleMovesAL().get(i).setCurrentColor(lastClicked.getPiece().getPossibleMovesAL().get(i).getMainColor());
                }
                if (lastClicked.getPiece() instanceof Pone) {
                    ((Pone) lastClicked.getPiece()).poneIsClicked = 1;
                }
                lastClicked.setIcon(null);
                lastClicked.setPiece(null);
                for (int i = 0; i < blackPieceAL.size(); i++) {
                    blackPieceAL.get(i).setPossibleMovesAL();
                }
                for (int i = 0; i < whitePieceAl.size(); i++) {
                    whitePieceAl.get(i).setPossibleMovesAL();
                }
                wKing.setPossibleMovesAL();
                bKing.setPossibleMovesAL();




                /*if(player2){
                    int counter=0;
                    if(BKing.is_checkMate()){
                        wKing.buttonsBetweenKings();
                        for(int i=0;i<wKing.getPossibleMovesAL().size();i++){
                            if(wKing.getPossibleMovesAL().get(i).hasAPiece() && wKing.getPossibleMovesAL().get(i).getPiece().getColor()==Color.white){
                                counter++;
                            }
                            if(wKing.getPossibleMovesAL_betweenKings().contains(wKing.getPossibleMovesAL().get(i))){
                                counter++;
                            }
                        }
                        if(wKing.getPossibleMovesAL().size()==counter){
                            JOptionPane.showMessageDialog(null,"player2 win","WINNER",JOptionPane.INFORMATION_MESSAGE);
                        }
                    }

                }



                if(player1){
                    int counter=0;
                    if(BKing.is_checkMate()){
                        bKing.buttonsBetweenKings();
                        for(int i=0;i<bKing.getPossibleMovesAL().size();i++){
                            if(bKing.getPossibleMovesAL().get(i).hasAPiece() && bKing.getPossibleMovesAL().get(i).getPiece().getColor()==Color.black){
                                counter++;
                            }
                            if(bKing.getPossibleMovesAL_betweenKings().contains(bKing.getPossibleMovesAL().get(i))){
                                counter++;
                            }
                        }
                        if(bKing.getPossibleMovesAL().size()==counter){
                            JOptionPane.showMessageDialog(null,"player1 win","WINNER",JOptionPane.INFORMATION_MESSAGE);
                        }
                    }

                }*/



                if (cnt % 2 == 0) {
                    player2 = true;
                    player1 = false;
                }
                else{
                    player2 = false;
                    player1 = true;
                }
                cnt++;
            }

            step1 = true;
            step2 = false;

        }
    }

}

