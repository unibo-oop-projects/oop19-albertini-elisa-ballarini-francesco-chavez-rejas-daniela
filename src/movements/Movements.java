package movements;

/**
 * This class implements all the methods to move safety all the kind of pieces
 * (the classic ones and the custom ones). In particular, the rotation is
 * applied directly on the coordinates of the piece using the center, so, if a
 * piece has a not symmetric center, the piece could rotate in two different way
 * for clockwise and counterclockwise rotation.
 */
public interface Movements {

    /**
     * Rotates the piece clockwise.
     */
    void rotateClockwise();

    /**
     * Rotates the piece counterclockwise.
     */
    void rotateCounterclockwise();

    /**
     * Shifts left the piece.
     */
    void moveLeft();

    /**
     * Shifts right the piece.
     */
    void moveRight();

    /**
     * Drop down the piece.
     * 
     * @return true, if the movement is successful otherwise it returns false.
     */
    boolean dropDown();
}
