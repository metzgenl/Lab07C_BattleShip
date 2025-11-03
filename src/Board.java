import javax.swing.*;
import java.awt.*;

public class Board extends JPanel{
    //Board is visual, Game Tiles is logic
    private JButton[][] board;
    private GameTile[][] gameTiles;
    private int ROWS;
    private int COLS;
    private Game game;

    public Board(int ROWS, int COLS, Game game){
        this.ROWS = ROWS;
        this.COLS = COLS;
        this.game = game;

        setLayout(new GridLayout(ROWS, COLS));
        board = new JButton[ROWS][COLS];
        gameTiles = new GameTile[ROWS][COLS];

        //// createGamePnl from TicTacToeGUI
        for (int row = 0; row < ROWS; row++) {
            for (int col = 0; col < COLS; col++) {
                JButton btn = new JButton();
                btn.setText("~");
                btn.setBackground(Color.BLUE);
                btn.setPreferredSize(new Dimension(50, 50));
                btn.setEnabled(true);

                int currentRow = row;
                int currentCol = col;

                btn.addActionListener(e -> game.handleMove(currentRow, currentCol));
                board[row][col] = btn;
                gameTiles[row][col] = new GameTile();
                add(btn);
            }
        }
    }
    public JButton getButton(int row, int col) {
        return board[row][col];
    }

    public GameTile getTile(int row, int col) {
        return gameTiles[row][col];
    }

    public void resetBoard() {
        for (int row = 0; row < ROWS; row++) {
            for (int col = 0; col < COLS; col++) {
                board[row][col].setText("~");
                board[row][col].setBackground(Color.BLUE);
                board[row][col].setEnabled(true);
                //Update state of each tile
                gameTiles[row][col] = new GameTile();
            }
        }
    }


}
