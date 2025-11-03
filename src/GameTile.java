public class GameTile {
    private boolean isEmpty;
    public boolean isShip;
    private boolean isHit;
    private boolean isMiss;

    public GameTile() {
        // Set Empty to true initially
        this.isEmpty = true;
        this.isShip = false;
        this.isHit = false;
        this.isMiss = false;
    }
    //Getters and Setter functions
    public boolean isEmpty() {
        return isEmpty;
    }

    public void setEmpty(boolean empty) {
        isEmpty = empty;
    }

    public boolean isShip() {
        return isShip;
    }
    // Update tile to be ship
    public void setShip() {
        isShip = true;
        isEmpty = false;
    }

    public boolean isHit() {
        return isHit;
    }

   //Tile clicked on, has a ship
    public void setHit() {
        isHit = true;
        isEmpty = false;
    }

    public boolean isMiss() {
        return isMiss;
    }

    //Tile clicked on, does not have ship
    public void setMiss() {
        isMiss = true;
        isEmpty = false;
    }
}
