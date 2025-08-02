

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class framxo extends JFrame {
    private JLabel turnLabel = new JLabel("[X] Turn", SwingConstants.CENTER);
    private JLabel xScoreLabel = new JLabel("X:0");
    private JLabel oScoreLabel = new JLabel("O:0");
    private JLabel drawLabel = new JLabel("Draw:0");
    private ImagePanel gamePanel;
    private JButton[][] buttons = new JButton[3][3];

    private int xScore = 0;
    private int oScore = 0;
    private int drawCount = 0;
    private boolean isPlayerOneTurn = true;

    public framxo() {
        this.setTitle("Tic-Tac-Toe");
        this.setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);
        
        this.setLayout(new BorderLayout());
          this.setResizable(false);
        // لوجو اللعبة
        this.setIconImage(new ImageIcon("E:\\3amor\\logoxo.PNG").getImage());

        turnLabel.setFont(new Font("MV BOLI", Font.BOLD, 20));
        turnLabel.setForeground(Color.WHITE);
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setOpaque(false);
        topPanel.add(turnLabel, BorderLayout.CENTER);
        topPanel.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));

        // مكان ل new game 
        JPanel bottomPanel = new JPanel();
        bottomPanel.setLayout(new BoxLayout(bottomPanel, BoxLayout.X_AXIS));
        bottomPanel.setOpaque(false);
        
        // مكان النتيجة
        JPanel scorePanel = new JPanel();
        scorePanel.setLayout(new BoxLayout(scorePanel, BoxLayout.X_AXIS));
        scorePanel.setOpaque(false);
        
        xScoreLabel.setFont(new Font("MV BOLI", Font.BOLD, 16));
        xScoreLabel.setForeground(Color.BLACK);
        oScoreLabel.setFont(new Font("MV BOLI", Font.BOLD, 16));
        oScoreLabel.setForeground(Color.BLACK);
        drawLabel.setFont(new Font("MV BOLI", Font.BOLD, 16));
        drawLabel.setForeground(Color.BLACK);
        
        scorePanel.add(Box.createHorizontalGlue());
        scorePanel.add(xScoreLabel);
        scorePanel.add(Box.createHorizontalStrut(40));
        scorePanel.add(oScoreLabel);
        scorePanel.add(Box.createHorizontalStrut(40));
        scorePanel.add(drawLabel);
        scorePanel.add(Box.createHorizontalGlue());
        
        // مكان لل buttons
        JPanel buttonPanel = new JPanel();
        buttonPanel.setOpaque(false);
        
        JButton newGameButton = new JButton("New Game");
        
        styleButton(newGameButton);
        
        newGameButton.addActionListener(e -> resetGame());
        
        buttonPanel.add(Box.createHorizontalGlue());
        buttonPanel.add(newGameButton);
        buttonPanel.add(Box.createHorizontalStrut(20));
        buttonPanel.add(Box.createHorizontalGlue());
        
        bottomPanel.add(scorePanel);
        bottomPanel.add(Box.createHorizontalStrut(20));
        bottomPanel.add(buttonPanel);

        // اضافة الصورة
        gamePanel = new ImagePanel("XObackgroud.png");
        gamePanel.setLayout(null); // عشان احدد اماكن الbuttons 
        
        addGameButtons();

        this.add(topPanel, BorderLayout.NORTH);
        this.add(gamePanel, BorderLayout.CENTER);
        this.add(bottomPanel, BorderLayout.SOUTH);

        this.setSize(500, 600);
        this.setVisible(true);
        this.setLocationRelativeTo(null);
    }

    private void styleButton(JButton button) {
        button.setFont(new Font("MV BOLI", Font.PLAIN, 14));
        button.setForeground(Color.BLACK);
        button.setFocusPainted(false);
    }

    private void addGameButtons() {
        Font buttonFont = new Font("MV BOLI", Font.PLAIN, 60);
        // اماكن ال          ْ  X - O
        int[][] buttonPositions = {
            {27, 68}, {190, 68}, {350, 68}, 
            {27, 192}, {190, 192}, {350, 192},  
            {27, 330}, {190, 330}, {350, 330}   
        };
        
        int buttonIndex = 0;
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                JButton btn = new JButton();
                btn.setFont(buttonFont);
                btn.setOpaque(false);
                btn.setContentAreaFilled(false);
                btn.setBorderPainted(false);
                btn.setForeground(Color.black);
                btn.setBounds(buttonPositions[buttonIndex][0], 
                            buttonPositions[buttonIndex][1], 80, 80);
                
                final int r = row, c = col;
                btn.addActionListener(e -> handleMove(btn, r, c));
                
                buttons[row][col] = btn;
                gamePanel.add(btn);
                buttonIndex++;
            }
        }
    }

    private void handleMove(JButton btn, int row, int col) {
        if (!btn.getText().isEmpty()) return; // Already marked
        
        String symbol = isPlayerOneTurn ? "X" : "O";
        btn.setText(symbol);
        
        if (checkWin(symbol, row, col)) {
            if (isPlayerOneTurn) {
                xScore++;
                JOptionPane.showMessageDialog(this, "X wins!");
            } else {
                oScore++;
                JOptionPane.showMessageDialog(this, "O wins!");
            }
            updateScores();
            disableAllButtons();
            return;
        }
        
        if (isBoardFull()) {
            drawCount++;
            JOptionPane.showMessageDialog(this, "It's a draw!");
            updateScores();
            resetBoard();
            return;
        }
        
        isPlayerOneTurn = !isPlayerOneTurn;
        turnLabel.setText("[" + (isPlayerOneTurn ? "X" : "O") + "] Turn");
    }

    private boolean checkWin(String symbol, int row, int col) {
        // التاكيد علي المكسب
        if (buttons[row][0].getText().equals(symbol) &&
            buttons[row][1].getText().equals(symbol) &&
            buttons[row][2].getText().equals(symbol)) return true;
        
        if (buttons[0][col].getText().equals(symbol) &&
            buttons[1][col].getText().equals(symbol) &&
            buttons[2][col].getText().equals(symbol)) return true;
        
        if (row == col) { 
            if (buttons[0][0].getText().equals(symbol) &&
                buttons[1][1].getText().equals(symbol) &&
                buttons[2][2].getText().equals(symbol)) return true;
        }
        
        if (row + col == 2) { 
            if (buttons[0][2].getText().equals(symbol) &&
                buttons[1][1].getText().equals(symbol) &&
                buttons[2][0].getText().equals(symbol)) return true;
        }
        
        return false;
    }

    private boolean isBoardFull() {
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                if (buttons[row][col].getText().isEmpty()) {
                    return false;
                }
            }
        }
        return true;
    }

    private void disableAllButtons() {
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                buttons[row][col].setEnabled(false);
            }
        }
    }

    private void resetGame() {
        xScore = 0;
        oScore = 0;
        drawCount = 0;
        updateScores();
        resetBoard();
    }

    private void resetBoard() {
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                buttons[row][col].setText("");
                buttons[row][col].setEnabled(true);
            }
        }
        isPlayerOneTurn = true;
        turnLabel.setText("[X] Turn");
    }

    private void updateScores() {
        xScoreLabel.setText("X:" + xScore);
        oScoreLabel.setText("O:" + oScore);
        drawLabel.setText("Draw:" + drawCount);
    }

    class ImagePanel extends JPanel {
        private Image background;

        public ImagePanel(String imagePath) {
            background = new ImageIcon(imagePath).getImage();
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            if (background != null) {
                g.drawImage(background, 0, 0, getWidth(), getHeight(), this);
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new framxo());
    }
}