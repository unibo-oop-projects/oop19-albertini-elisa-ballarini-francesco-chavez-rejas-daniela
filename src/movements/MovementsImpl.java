package movements;

import java.util.Comparator;
import java.util.HashSet;
import java.util.Set;

import GameLogic.Block;
import GameLogic.Board;
import pair.Pair;
import playcontroller.PlayController;

/**
 * This class implements the interface Movements.
 */
public final class MovementsImpl implements Movements {

    private final PlayController playController;
    /*
     * Saving these to roll back the fix for the empty column. I save the quantity
     * of the fix, the old left, the piece in which the fix is applied and if the
     * fix is applied.
     */
    private int fixEmptyCol;
    private int leftBeforeFix;
    private Block pieceFixed;
    private boolean isFixed;

    public MovementsImpl(final PlayController playController) {
        this.isFixed = false;
        this.playController = playController;
    }

    @Override
    public void rotateClockwise() {
        this.rotate(true);
    }

    @Override
    public void rotateCounterclockwise() {
        this.rotate(false);
    }

    @Override
    public void moveLeft() {
        this.move(-1);
    }

    @Override
    public void moveRight() {
        this.move(1);
    }

    @Override
    public boolean dropDown() {
        // in case the movement is not legal I save the old top
        final int oldTop = this.playController.getGame().getCurrent().getTop();
        // top + 1
        this.playController.getGame().getCurrent().setTop(this.playController.getGame().getCurrent().getTop() + 1);
        if (this.playController.getGame().isCurrentLegal()) {
            return true;
        } else {
            //it's not legal so I restore the old top
            this.playController.getGame().getCurrent().setTop(oldTop); 
            return false;
        }
    }

    /*
     * The algorithm used to rotate clockwise is: new_x= old_y + center_x -
     * center_y; new_y = center_x + center_y - old_x. The algorithm used to rotate
     * counterclockwise is: new_x = centre_x + centre_y - old_y; new_y = old_x +
     * center_y - centre_x. The program control also the coordinates (x and y)
     * doesn't became negative (in that case it fixes that). the program control
     * piece doesn't move out of the right wall all the playground (in that case it
     * fixes that).It sets the new coordinates only if it is possible in the
     * playground.
     * 
     * I use a boolean, isClockwise, to choose witch kind of rotation is
     * required.
     */
    private void rotate(final boolean isClockwise) {
        // calculate the number of empty row on the top of the piece
        final int emptyRow = this.minX();
        // in case movement is not legal I save all the field of the piece before
        // rotate it
        final int oldLeft = this.playController.getGame().getCurrent().getLeft();
        final int oldTop = this.playController.getGame().getCurrent().getTop();
        final Pair<Integer, Integer> oldCenter = this.playController.getGame().getCurrent().getCenter();
        final Set<Pair<Integer, Integer>> oldCoordinates = this.playController.getGame().getCurrent().getCoordinates();
        // set for new coordinates
        final Set<Pair<Integer, Integer>> newCoordinates = new HashSet<>();
        // rotate
        if (isClockwise) {
            this.playController.getGame().getCurrent().getCoordinates()
                    .forEach(coord -> newCoordinates.add(
                            new Pair<>(coord.getY() + this.playController.getGame().getCurrent().getCenter().getX()
                                    - this.playController.getGame().getCurrent().getCenter().getY(),
                                    this.playController.getGame().getCurrent().getCenter().getX()
                                    + this.playController.getGame().getCurrent().getCenter().getY() - coord.getX())));
        } else {
            this.playController.getGame().getCurrent().getCoordinates()
                    .forEach(coord -> newCoordinates.add(
                            new Pair<>(this.playController.getGame().getCurrent().getCenter().getX()
                                    + this.playController.getGame().getCurrent().getCenter().getY() - coord.getY(),
                                    coord.getX() + this.playController.getGame().getCurrent().getCenter().getY()
                                    - this.playController.getGame().getCurrent().getCenter().getX())));
        }
        // set new coordinates
        this.playController.getGame().getCurrent().setCoordinates(newCoordinates);
        // fix coordinates (remove fix for empty column, fix negative coord, empty cols
        // and over size cols)
        this.fixCoordinatesIfNecessary();
        // check the new position is legal
        if (!this.playController.getGame().isCurrentLegal()) {
            // fix coordinates (rotation prevented by the bottom or by the left or right wall)
            this.fixIfCurrentIsNotLegal(oldTop, emptyRow, oldLeft);
        }
        // check the new position is legal
        if (!this.playController.getGame().isCurrentLegal()) {
            // restore the piece as before the rotation
            this.playController.getGame().getCurrent().setLeft(oldLeft);
            this.playController.getGame().getCurrent().setTop(oldTop);
            this.playController.getGame().getCurrent().setCenter(oldCenter);
            this.playController.getGame().getCurrent().setCoordinates(oldCoordinates);
        }
    }

    /*
     * This methods tries every fix methods necessary if the final coordinates are
     * not legal.
     */
    private void fixIfCurrentIsNotLegal(final int oldTop, final int emptyRow, final int oldLeft) {
        final int replaceTop = this.playController.getGame().getCurrent().getTop();
        // management of horizontal case
        this.fixRotationHorizontalCase(oldTop, emptyRow);
        // check the new position is legal
        if (!this.playController.getGame().isCurrentLegal()) {
            // restore the old top
            this.playController.getGame().getCurrent().setTop(replaceTop);
            // management of vertical case
            this.fixRotationVertivalCase(oldLeft);
        }
    }

    /*
     * This method fix the rotation if the isLegal method says it can't move, but he
     * actually can. In fact, in particular case, the piece has just not enough
     * space to rotate. So this method translate the piece so it can move.
     */
    private void fixRotationHorizontalCase(final int oldTop, final int emptyRow) {
        final int top = this.playController.getGame().getCurrent().getTop();
        // in case the new top is equal to the old one
        if (top == oldTop) {
            // the right top is the number of row - the X size of the piece
            this.playController.getGame().getCurrent().setTop(Board.colLength - this.xPieceSize());
        }
        // check the new position is legal
        if (!this.playController.getGame().isCurrentLegal()) {
            // the first case is solved reducing by one the top
            this.playController.getGame().getCurrent().setTop(top - 1);
            // check the new position is legal
            if (!this.playController.getGame().isCurrentLegal()) {
                // difference between the old and the new pos translated
                this.playController.getGame().getCurrent()
                        .setTop(top - (top + this.xPieceSize() - oldTop - emptyRow - this.yPieceSize()));
            }
        }
    }

    /*
     * This method calculates the max of X
     */
    private int maxX() {
        return this.playController.getGame().getCurrent().getCoordinates()
                .stream()
                .map(x -> x.getX())
                .max(Comparator.naturalOrder())
                .get();
    }

    /*
     * This method calculates the max of Y
     */
    private int maxY() {
        return this.playController.getGame().getCurrent().getCoordinates()
                .stream()
                .map(x -> x.getY())
                .max(Comparator.naturalOrder())
                .get();
    }

    /*
     * This method calculates the min of X
     */
    private int minX() {
        return this.playController.getGame().getCurrent().getCoordinates()
                .stream()
                .map(x -> x.getX())
                .min(Comparator.naturalOrder())
                .get();
    }

    /*
     * This method calculates the min of Y
     */
    private int minY() {
        return this.playController.getGame().getCurrent().getCoordinates()
                .stream()
                .map(x -> x.getY())
                .min(Comparator.naturalOrder())
                .get();
    }

    /*
     * This method calculates the Y size of the piece
     */
    private int yPieceSize() {
        return this.maxY() - this.minY() + 1;
    }

    /*
     * This method calculates the X size of the piece
     */
    private int xPieceSize() {
        return this.maxX() - this.minX() + 1;
    }

    /*
     * This method fix the rotation if the isLegal method says it can't move, but he
     * actually can. In fact, in particular case, the piece has just not enough
     * space to rotate. So this method translate the piece so it can move. This
     * method test two different case (to the left and to the right).
     */
    private void fixRotationVertivalCase(final int oldLeft) {
        final int left = this.playController.getGame().getCurrent().getLeft();
        // LEFT CASE
        // this is the case when the piece is not adjacent to the left but it can't
        // rotate
        // the first case is solved increasing by one the left
        this.playController.getGame().getCurrent().setLeft(left + 1);
        // check the new position is legal
        if (!this.playController.getGame().isCurrentLegal()) {
            // this is the case when the piece is adjacent on the left
            // I set the left equals to the old one
            this.playController.getGame().getCurrent().setLeft(oldLeft);
        }
        if (!this.playController.getGame().isCurrentLegal()) {
            // RIGHT CASE
            // this is the case when the piece is not adjacent to the right but it can't
            // rotate
            // the first case is solved reducing by one the left
            this.playController.getGame().getCurrent().setLeft(left - 1);
            // check the new position is legal
            if (!this.playController.getGame().isCurrentLegal()) {
                // this is the case when the piece is adjacent on the right
                // difference between the old and the new pos translated
                this.playController.getGame().getCurrent()
                        .setLeft(left - (left + this.yPieceSize() - oldLeft - this.xPieceSize()));
            }
        }
    }

    /*
     * This method fixes coordinates under zero. It also fixes the left and the
     * center of the piece if it is necessary.
     */
    private void fixUnderZero() {
        // set for new coordinates
        final Set<Pair<Integer, Integer>> newCoordinates = new HashSet<>();
        // calculate the min of x and y to check if they are negative
        final int minX = this.minX();
        final int minY = this.minY();

        final int fixX;
        final int fixY;
        // check the negative x
        if (minX < 0) {
            if (this.playController.getGame().getCurrent().getTop() < 0) {
                this.playController.getGame().getCurrent().setTop(0);
            }
            fixX = Math.abs(minX);
        } else {
            fixX = 0;
        }
        // check the negative y
        if (minY < 0) {
            if (this.playController.getGame().getCurrent().getLeft() < 0) {
                this.playController.getGame().getCurrent().setLeft(0);
            }
            fixY = Math.abs(minY);
        } else {
            fixY = 0;
        }
        // at least one of the two must be different from 0
        if (fixX != 0 || fixY != 0) {
            // all the coordinates, even the center, are translated to transform all the
            // negative coordinates in positive
            // fix center
            this.playController.getGame().getCurrent()
                    .setCenter(
                            new Pair<>(this.playController.getGame().getCurrent().getCenter().getX() + fixX,
                            this.playController.getGame().getCurrent().getCenter().getY() + fixY));
            // fix coordinates
            this.playController.getGame().getCurrent().getCoordinates()
            .forEach(coord -> newCoordinates.add(
                    new Pair<>(coord.getX() + fixX, coord.getY() + Math.abs(fixY))));
            // set new coordinates
            this.playController.getGame().getCurrent().setCoordinates(newCoordinates);
        }
    }

    /*
     * This method translates to left the piece in its "matrix" if there are some
     * empty columns on the left.
     */
    private void fixEmptyColumns() {
        // set for new coordinates
        final Set<Pair<Integer, Integer>> newCoordinates = new HashSet<>();
        // calculate the min of y to check the empty columns
        final int minY = this.minY();
        // in this case there are some empty column I fix coordinates and center to
        // eliminate the empty column, and fix the left
        // increasing it by the quantity of empty row to not see the fix
        if (minY > 0) {
            // this function save all the useful field to roll back the fix applied on the
            // left
            this.usedFixEmptyCol(minY);
            // fix center
            this.playController.getGame().getCurrent()
                    .setCenter(new Pair<>(this.playController.getGame().getCurrent().getCenter().getX(),
                            this.playController.getGame().getCurrent().getCenter().getY() - minY));
            // fix left
            this.playController.getGame().getCurrent()
                    .setLeft(this.playController.getGame().getCurrent().getLeft() + minY);
            // fix coordinates
            this.playController.getGame().getCurrent().getCoordinates()
                    .forEach(coord -> newCoordinates.add(
                            new Pair<>(coord.getX(), coord.getY() - minY)));
          // set new coordinates
            this.playController.getGame().getCurrent().setCoordinates(newCoordinates);
        } else {
            this.isFixed = false;
        }
    }

    /*
     * this methods saves all the parameters useful to roll back the fix. If the fix
     * is not rolled back the piece starts move left when he continues rotate.
     * 
     * The parameter used is minY (the corrective factor used in the fix).
     */
    private void usedFixEmptyCol(final int minY) {
        // if this correction change the left it must return to the old one at the
        // second rotation
        this.isFixed = true;
        this.leftBeforeFix = this.playController.getGame().getCurrent().getLeft();
        this.fixEmptyCol = minY;
        this.pieceFixed = this.playController.getGame().getCurrent();
    }

    /*
     * This method rolls back the fix for the empty columns so the piece doesn't
     * translate to left when it rotates. This fix is applied just in case the piece
     * is the same.
     */
    private void rollBackFixEmptyCol() {
        if (this.isFixed && this.pieceFixed.equals(this.playController.getGame().getCurrent())) {
            final int fix;
            if (this.leftBeforeFix - this.playController.getGame().getCurrent().getLeft() > 0) { // in case the left
                                                                                                // changed
                fix = this.fixEmptyCol - (this.leftBeforeFix - this.playController.getGame().getCurrent().getLeft());
            } else {
                fix = this.fixEmptyCol;
            }
            if (fix > 0) {
                this.playController.getGame().getCurrent()
                        .setLeft(this.playController.getGame().getCurrent().getLeft() - fix);
           } else {
               this.playController.getGame().getCurrent()
               .setLeft(this.playController.getGame().getCurrent().getLeft() - Math.abs(fix));
           }
        }
        this.isFixed = false;
    }

    /**
     * This method fixes coordinates out of the "matrix" of the piece.
     */
    private void fixCoordinatesOverSize() {
        // set for new coordinates
        final Set<Pair<Integer, Integer>> newCoordinates = new HashSet<>();
        // to check the oversize coordinates I calculate the max of x and y
        final int maxX = this.maxX();
        final int maxY = this.maxY();

        final int fixX;
        final int fixY;
//in this case X are over size
        if (maxX > (Block.matrixDimension - 1)) {
            fixX = maxX - (Block.matrixDimension - 1);
        } else {
            fixX = 0;
        }
//in this case Y are over size
        if (maxY > (Block.matrixDimension - 1)) {
            fixY = maxY - (Block.matrixDimension - 1);
        } else {
            fixY = 0;
        }
        // at least one of the two must be different from 0
        if (fixX != 0 || fixY != 0) {
            // in case they are over size I reduce the coordinates and the left by the
            // difference between the max and the matrix dimension
            // fix center
            this.playController.getGame().getCurrent()
                    .setCenter(new Pair<>(this.playController.getGame().getCurrent().getCenter().getX() - fixX,
                            this.playController.getGame().getCurrent().getCenter().getY() - fixY));
            // fix coordinates
            this.playController.getGame().getCurrent().getCoordinates()
                    .forEach(coord -> newCoordinates.add(new Pair<>(coord.getX() - fixX, coord.getY() - fixY)));
          // set new coordinates
            this.playController.getGame().getCurrent().setCoordinates(newCoordinates);
        }
    }

    /*
     * This method fixes all problems the piece could have rotating, such as
     * coordinates become negatives, the piece is out from the playground or the
     * piece come out from its own "matrix".
     */
    private void fixCoordinatesIfNecessary() {
        // remove the fix for the empty column possibly applied on the previous rotation
        this.rollBackFixEmptyCol();
        // fix negative coordinates
        this.fixUnderZero();
        // fix empty columns
        this.fixEmptyColumns();
        // fix oversize coordinates
        this.fixCoordinatesOverSize();
    }

    /*
     * This method shifts the piece of a factor "direction".
     * The parameter used is direction: the factor of translation.
     */
    private void move(final int direction) {
        // in case the movement is not legal I save the old left
        final int oldLeft = this.playController.getGame().getCurrent().getLeft();
        // shift the coordinates
        this.playController.getGame().getCurrent()
                .setLeft(this.playController.getGame().getCurrent().getLeft() + direction);
        //check if the new position is legal
        if (!this.playController.getGame().isCurrentLegal()) {
            // in this case I restore the old left
            this.playController.getGame().getCurrent().setLeft(oldLeft);
        }
    }
}
