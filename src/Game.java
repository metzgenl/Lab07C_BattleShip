import javax.swing.*;
import java.awt.*;
import java.util.Random;
import java.util.ArrayList;
public class Game extends JFrame {
    Random rnd = new Random();
    private ArrayList<Ship> shipList = new ArrayList<>();
    private int missCounter = 0;
    private int strikeCounter = 0;
    private int totalMissCounter = 0;
    private int totalHitCounter = 0;

    private int[] ships = {5, 4, 3, 3, 2};
    private JPanel mainPnl;
    private JPanel counterPnl;
    private JPanel gamePnl;
    private JPanel controlPnl;

    private Board board;

    private JButton playAgainBtn;
    private JButton quitBtn;

    private JLabel missLbl;
    private JLabel strikeLbl;
    private JLabel totalMissLbl;
    private JLabel totalHitLbl;

    public Game() {
        super("Battle Ship");

        mainPnl = new JPanel(new BorderLayout());
        add(mainPnl);

        createControlPnl();
        mainPnl.add(controlPnl, BorderLayout.SOUTH);
        createGamePnl();
        mainPnl.add(gamePnl, BorderLayout.CENTER);
        createCounterPnl();
        mainPnl.add(counterPnl, BorderLayout.NORTH);


        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 800);
        setVisible(true);

        //Start game with placing down the ships
        placeShips();
    }

    //Play Again and Quit Buttons
    private void createControlPnl() {
        controlPnl = new JPanel();
        controlPnl.setLayout(new GridLayout(1, 2));
        playAgainBtn = new JButton("Play Again");
        controlPnl.add(playAgainBtn);
        playAgainBtn.addActionListener(e -> {
            int option = JOptionPane.showConfirmDialog(null, "Play again?", "BattleShip", JOptionPane.YES_NO_OPTION);
            if (option == JOptionPane.YES_OPTION) {
                resetGame();
            } else {
                //Do Nothing
            }
        });

        quitBtn = new JButton("Quit");
        controlPnl.add(quitBtn);
        quitBtn.addActionListener(e -> System.exit(0));
    }

    // Makes 10x10 grid for game
    private void createGamePnl() {
        gamePnl = new JPanel();
        board = new Board(10, 10, this);
        gamePnl.add(board);
    }

    //Shows count of game
    private void createCounterPnl() {
        counterPnl = new JPanel();
        counterPnl.setLayout(new GridLayout(1, 4));

        counterPnl.setBorder(BorderFactory.createTitledBorder("Overall Stats"));

        missLbl = new JLabel("Misses: " + missCounter);
        strikeLbl = new JLabel("Strikes: " + strikeCounter);
        totalMissLbl = new JLabel("Total Misses: " + totalMissCounter);
        totalHitLbl = new JLabel("Total Hits: " + totalHitCounter);

        counterPnl.add(missLbl);
        counterPnl.add(strikeLbl);
        counterPnl.add(totalMissLbl);
        counterPnl.add(totalHitLbl);

    }

    private void placeShips() {
        GameTile[][] tiles = new GameTile[10][10];

        // Tiles are logic, board is visual
        for (int row = 0; row < 10; row++) {
            for (int col = 0; col < 10; col++) {
                tiles[row][col] = board.getTile(row, col);
            }
        }

        shipList.clear(); // Clear previous ships

        for (int size : ships) {
            boolean placed = false;

            while (!placed) {
                boolean horizontal = rnd.nextBoolean();
                int row = rnd.nextInt(10);
                int col = rnd.nextInt(10);

                // Determine if ship can be placed here
                if (Ship.canPlaceShip(row, col, size, horizontal, tiles)) {
                    Ship ship = new Ship(size, horizontal, row, col);
                    ship.placeShip(tiles); // Mark game tiles as ship
                    shipList.add(ship);
                    placed = true;
                }
            }
        }
    }

    //Determine if the move was a hit or miss. End Game if player wins or loses
    public void handleMove(int row, int col) {
        JButton btn = board.getButton(row, col);
        GameTile tile = board.getTile(row, col);

        // Deactivate button so only first click is counted
        btn.setEnabled(false);

        //Player clicks on ship, reset misses and count hit
        if (tile.isShip()) {
            tile.setHit();
            btn.setText("X");
            btn.setBackground(Color.RED);
            totalHitCounter++;
            missCounter = 0;
            missLbl.setText("Misses: " + missCounter);
            totalHitLbl.setText("Total Hits: " + totalHitCounter);

            // Determine if sunk ship
            for (Ship ship : shipList) {
                if (ship.occupied(row, col)) {
                    ship.registerHit(row, col);
                    if (ship.isSunk()) {
                        JOptionPane.showMessageDialog(null, "You sunk a ship!");
                    }
                    break;
                }
            }

            // All ships sunk, player wins
            if (totalHitCounter == 17) {
                JOptionPane.showMessageDialog(null, "You sunk all ships! You win!");
                int option = JOptionPane.showConfirmDialog(null, "Play again?", "BattleShip", JOptionPane.YES_NO_OPTION);
                if (option == JOptionPane.YES_OPTION) {
                    resetGame();
                } else {
                    //Do Nothing
                }
                ;
            }
        }
        // Player misses, increment misses
        else {
            tile.setMiss();
            btn.setText("M");
            btn.setBackground(Color.YELLOW);
            missCounter++;
            totalMissCounter++;
            totalMissLbl.setText("Total Misses: " + totalMissCounter);
            missLbl.setText("Misses: " + missCounter);

            // Increment Strikes
            if (missCounter == 5) {
                strikeCounter++;
                missCounter = 0;
                strikeLbl.setText("Strikes: " + strikeCounter);
                missLbl.setText("Misses: " + missCounter);

                //End game if 3rd strike, player loses
                if (strikeCounter == 3) {
                    JOptionPane.showMessageDialog(null, "You’ve used up all your strikes.");
                    int option = JOptionPane.showConfirmDialog(null, "Play again?", "BattleShip", JOptionPane.YES_NO_OPTION);
                    if (option == JOptionPane.YES_OPTION) {
                        resetGame();
                    } else {
                        //Do Nothing
                    }
                }
            }
        }
    }

    // Reset board and counters for new game
    private void resetGame() {
        // Reset counters
        missCounter = 0;
        strikeCounter = 0;
        totalMissCounter = 0;
        totalHitCounter = 0;

        // Reset text
        missLbl.setText("Misses: " + missCounter);
        strikeLbl.setText("Strikes: " + strikeCounter);
        totalMissLbl.setText("Total Misses: " + totalMissCounter);
        totalHitLbl.setText("Total Hits: " + totalHitCounter);

        // Reset board and replace ships
        board.resetBoard();
        placeShips();
    }
}
