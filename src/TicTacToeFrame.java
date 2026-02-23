import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class TicTacToeFrame extends JFrame {

    private static final int ROW = 3;
    private static final int COL = 3;
    private final int MOVES_FOR_WIN = 5;
    private final int MOVES_FOR_TIE = 7;

    private String[][] board = new String[ROW][COL];
    private String player = "X";
    private int moveCnt = 0;
    private boolean playing = true;

    private TicTacToeTile[][] tiles = new TicTacToeTile[ROW][COL];
    private JLabel statusLabel;

    public TicTacToeFrame() {
        setTitle("Tic Tac Toe");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());


        statusLabel = new JLabel("Player X's turn", SwingConstants.CENTER);
        statusLabel.setFont(new Font("Arial", Font.BOLD, 20));
        statusLabel.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        add(statusLabel, BorderLayout.NORTH);


        JPanel boardPanel = new JPanel(new GridLayout(ROW, COL));
        TileListener listener = new TileListener();

        for (int row = 0; row < ROW; row++) {
            for (int col = 0; col < COL; col++) {
                TicTacToeTile tile = new TicTacToeTile(row, col);
                tile.setFont(new Font("Arial", Font.BOLD, 60));
                tile.setFocusPainted(false);
                tile.addActionListener(listener);
                tiles[row][col] = tile;
                boardPanel.add(tile);
            }
        }
        add(boardPanel, BorderLayout.CENTER);

        JButton quitBtn = new JButton("Quit");
        quitBtn.setFont(new Font("Arial", Font.PLAIN, 14));
        quitBtn.addActionListener(e -> {
            JOptionPane.showMessageDialog(this, "Thanks for playing!", "GG",
                    JOptionPane.INFORMATION_MESSAGE);
            System.exit(0);
        });
        JPanel southPanel = new JPanel();
        southPanel.add(quitBtn);
        add(southPanel, BorderLayout.SOUTH);

        clearBoard();

        setSize(450, 520);
        setLocationRelativeTo(null);
        setVisible(true);
    }


    private void clearBoard() {
        for (int row = 0; row < ROW; row++)
            for (int col = 0; col < COL; col++) {
                board[row][col] = " ";
                if (tiles[row][col] != null) {
                    tiles[row][col].setText(" ");
                    tiles[row][col].setEnabled(true);
                }
            }
        player = "X";
        moveCnt = 0;
        playing = true;
        statusLabel.setText("Player X's turn");
    }

    private boolean isValidMove(int row, int col) {
        return board[row][col].equals(" ");
    }

    private boolean isWin(String player) {
        return isColWin(player) || isRowWin(player) || isDiagnalWin(player);
    }

    private boolean isColWin(String player) {
        for (int col = 0; col < COL; col++)
            if (board[0][col].equals(player) &&
                    board[1][col].equals(player) &&
                    board[2][col].equals(player))
                return true;
        return false;
    }

    private boolean isRowWin(String player) {
        for (int row = 0; row < ROW; row++)
            if (board[row][0].equals(player) &&
                    board[row][1].equals(player) &&
                    board[row][2].equals(player))
                return true;
        return false;
    }

    private boolean isDiagnalWin(String player) {
        if (board[0][0].equals(player) &&
                board[1][1].equals(player) &&
                board[2][2].equals(player)) return true;
        if (board[0][2].equals(player) &&
                board[1][1].equals(player) &&
                board[2][0].equals(player)) return true;
        return false;
    }

    private boolean isTie() {
        boolean xFlag = false;
        boolean oFlag = false;

        for (int row = 0; row < ROW; row++) {
            xFlag = false; oFlag = false;
            if (board[row][0].equals("X") || board[row][1].equals("X") || board[row][2].equals("X")) xFlag = true;
            if (board[row][0].equals("O") || board[row][1].equals("O") || board[row][2].equals("O")) oFlag = true;
            if (!(xFlag && oFlag)) return false;
        }

        for (int col = 0; col < COL; col++) {
            xFlag = false; oFlag = false;
            if (board[0][col].equals("X") || board[1][col].equals("X") || board[2][col].equals("X")) xFlag = true;
            if (board[0][col].equals("O") || board[1][col].equals("O") || board[2][col].equals("O")) oFlag = true;
            if (!(xFlag && oFlag)) return false;
        }

        xFlag = false; oFlag = false;
        if (board[0][0].equals("X") || board[1][1].equals("X") || board[2][2].equals("X")) xFlag = true;
        if (board[0][0].equals("O") || board[1][1].equals("O") || board[2][2].equals("O")) oFlag = true;
        if (!(xFlag && oFlag)) return false;

        xFlag = false; oFlag = false;
        if (board[0][2].equals("X") || board[1][1].equals("X") || board[2][0].equals("X")) xFlag = true;
        if (board[0][2].equals("O") || board[1][1].equals("O") || board[2][0].equals("O")) oFlag = true;
        if (!(xFlag && oFlag)) return false;

        return true;
    }



    private class TileListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            if (!playing) return;

            TicTacToeTile tile = (TicTacToeTile) e.getSource();
            int row = tile.getRow();
            int col = tile.getCol();

            if (!isValidMove(row, col)) {
                JOptionPane.showMessageDialog(TicTacToeFrame.this,
                        "That square is already taken! Pick another.",
                        "Invalid Move", JOptionPane.WARNING_MESSAGE);
                return;
            }

            board[row][col] = player;
            tile.setText(player);
            tile.setEnabled(false);
            moveCnt++;

            if (moveCnt >= MOVES_FOR_WIN && isWin(player)) {
                statusLabel.setText("Player " + player + " wins!");
                playing = false;
                disableBoard();
                JOptionPane.showMessageDialog(TicTacToeFrame.this,
                        "Player " + player + " wins!",
                        "We Have a Winner!", JOptionPane.INFORMATION_MESSAGE);
                askPlayAgain();
                return;
            }

            if (moveCnt >= MOVES_FOR_TIE && isTie()) {
                statusLabel.setText("It's a tie!");
                playing = false;
                disableBoard();
                JOptionPane.showMessageDialog(TicTacToeFrame.this,
                        "It's a tie!", "Tie Game", JOptionPane.INFORMATION_MESSAGE);
                askPlayAgain();
                return;
            }

            player = player.equals("X") ? "O" : "X";
            statusLabel.setText("Player " + player + "'s turn");
        }

        private void disableBoard() {
            for (int r = 0; r < ROW; r++)
                for (int c = 0; c < COL; c++)
                    tiles[r][c].setEnabled(false);
        }

        private void askPlayAgain() {
            int choice = JOptionPane.showConfirmDialog(TicTacToeFrame.this,
                    "Would you like to play again?", "Play Again?",
                    JOptionPane.YES_NO_OPTION);
            if (choice == JOptionPane.YES_OPTION) {
                clearBoard();
            } else {
                JOptionPane.showMessageDialog(TicTacToeFrame.this,
                        "Thanks for playing!", "GG", JOptionPane.INFORMATION_MESSAGE);
                System.exit(0);
            }
        }
    }
}