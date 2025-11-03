public class Ship {
    private int size;
    private boolean horizontal;
    private int startRow;
    private int startCol;
    private boolean[] hits;

    // Constructor
    public Ship(int size, boolean horizontal, int startRow, int startCol) {
        this.size = size;
        this.horizontal = horizontal;
        this.startRow = startRow;
        this.startCol = startCol;
        this.hits = new boolean[size];
    }

    // Check if a ship can be placed at this position
    public static boolean canPlaceShip(int row, int col, int size, boolean horizontal, GameTile[][] tiles) {
        if (horizontal) {
            // Check if ship would go off the right edge
            if (col + size > 10) {
                return false;
            }
            // Check each tile for existing ship
            for (int i = 0; i < size; i++) {
                if (tiles[row][col + i].isShip()) {
                    return false;
                }
            }
        } else {
            // Check if ship would go off the bottom edge
            if (row + size > 10) {
                return false;
            }
            // Check each tile for existing ship
            for (int i = 0; i < size; i++) {
                if (tiles[row + i][col].isShip()) {
                    return false;
                }
            }
        }
        return true;
    }

    // Actually place the ship on the board
    public void placeShip(GameTile[][] tiles) {
        for (int i = 0; i < size; i++) {
            if (horizontal) {
                tiles[startRow][startCol + i].setShip();
            } else {
                tiles[startRow + i][startCol].setShip();
            }
        }
    }

    // Checks if this ship occupies the given tile
    public boolean occupied(int row, int col) {
        for (int i = 0; i < size; i++) {
            int shipRow;
            int shipCol;

            if (horizontal) {
                shipRow = startRow;
                shipCol = startCol + i;
            } else {
                shipRow = startRow + i;
                shipCol = startCol;
            }

            if (shipRow == row && shipCol == col) {
                return true;
            }
        }
        return false;
    }

    // Marks a part of the ship as hit
    public void registerHit(int row, int col) {
        for (int i = 0; i < size; i++) {
            int shipRow;
            int shipCol;
            // Track where hit occured
            if (horizontal) {
                shipRow = startRow;
                shipCol = startCol + i;
            }
            else {
                shipRow = startRow + i;
                shipCol = startCol;
            }
            // Player selected row and col of a ship
            if (shipRow == row && shipCol == col) {
                hits[i] = true;
            }
        }
    }

    // Checks if all parts of this ship are hit
    public boolean isSunk() {
        for (int i = 0; i < size; i++) {
            // Any part of the ship not hit
            if (!hits[i]) {
                return false;
            }
        }
        // Ship is sunk
        return true;
    }
}
