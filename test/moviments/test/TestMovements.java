package moviments.test;

import static org.junit.Assert.assertEquals;

import java.util.HashSet;
import java.util.Optional;
import java.util.Set;
import gamelogic.Board;
import gamelogic.Game;
import gamelogic.GameImpl;
import level.Levels;
import movements.Movements;
import movements.MovementsImpl;
import pair.Pair;

/**
 * This class tests methods of class Movements. To test specific pieces I set
 * coordinates and center in the current piece because I cannot assign which it
 * will be (it's randomized).
 */
public class TestMovements {
    private static final int SIZE_Y = 2;
    private static final int SIZE_X = 3;
    private static final int EXPECTED_LEFT = 1;
    private static final int EXPECTED_TOP = 0;
    private static final int TOP_BOTTOM_BEFORE = 18;
    private static final int TOP_BOTTOM_AFTER = 17;
    // sets with coordinates of the rotated pieces
    // J piece
    private static final Set<Pair<Integer, Integer>> COORDINATES_J = new HashSet<>();
    static {
        COORDINATES_J.add(new Pair<>(1, 0));
        COORDINATES_J.add(new Pair<>(1, 1));
        COORDINATES_J.add(new Pair<>(1, 2));
        COORDINATES_J.add(new Pair<>(0, 2));
    }
    private static final Set<Pair<Integer, Integer>> COORDINATES_1_J = new HashSet<>();
    static {
        COORDINATES_1_J.add(new Pair<>(0, 0));
        COORDINATES_1_J.add(new Pair<>(1, 0));
        COORDINATES_1_J.add(new Pair<>(2, 0));
        COORDINATES_1_J.add(new Pair<>(2, 1));
    }
    private static final Set<Pair<Integer, Integer>> COORDINATES_2_J = new HashSet<>();
    static {
        COORDINATES_2_J.add(new Pair<>(1, 0));
        COORDINATES_2_J.add(new Pair<>(1, 1));
        COORDINATES_2_J.add(new Pair<>(1, 2));
        COORDINATES_2_J.add(new Pair<>(2, 0));
    }
    private static final Set<Pair<Integer, Integer>> COORDINATES_3_J = new HashSet<>();
    static {
        COORDINATES_3_J.add(new Pair<>(2, 1));
        COORDINATES_3_J.add(new Pair<>(1, 1));
        COORDINATES_3_J.add(new Pair<>(0, 0));
        COORDINATES_3_J.add(new Pair<>(0, 1));
    }
    // I piece
    private static final Set<Pair<Integer, Integer>> COORDINATES_I = new HashSet<>();
    static {
        COORDINATES_I.add(new Pair<>(0, 0));
        COORDINATES_I.add(new Pair<>(0, 1));
        COORDINATES_I.add(new Pair<>(0, 2));
        COORDINATES_I.add(new Pair<>(0, 3));
    }
    private static final Set<Pair<Integer, Integer>> COORDINATES_1_I = new HashSet<>();
    static {
        COORDINATES_1_I.add(new Pair<>(0, 0));
        COORDINATES_1_I.add(new Pair<>(1, 0));
        COORDINATES_1_I.add(new Pair<>(2, 0));
        COORDINATES_1_I.add(new Pair<>(3, 0));
    }
    private static final Set<Pair<Integer, Integer>> COORDINATES_2_I = new HashSet<>();
    static {
        COORDINATES_2_I.add(new Pair<>(1, 0));
        COORDINATES_2_I.add(new Pair<>(1, 1));
        COORDINATES_2_I.add(new Pair<>(1, 2));
        COORDINATES_2_I.add(new Pair<>(1, 3));
    }
    private static final Set<Pair<Integer, Integer>> COORDINATES_3_I = new HashSet<>();
    static {
        COORDINATES_3_I.add(new Pair<>(2, 0));
        COORDINATES_3_I.add(new Pair<>(2, 1));
        COORDINATES_3_I.add(new Pair<>(2, 2));
        COORDINATES_3_I.add(new Pair<>(2, 3));
    }
    // L piece
    private static final Set<Pair<Integer, Integer>> COORDINATES_L = new HashSet<>();
    static {
        COORDINATES_L.add(new Pair<>(0, 0));
        COORDINATES_L.add(new Pair<>(1, 0));
        COORDINATES_L.add(new Pair<>(1, 1));
        COORDINATES_L.add(new Pair<>(1, 2));
    }
    private static final Set<Pair<Integer, Integer>> COORDINATES_1_L = new HashSet<>();
    static {
        COORDINATES_1_L.add(new Pair<>(0, 0));
        COORDINATES_1_L.add(new Pair<>(0, 1));
        COORDINATES_1_L.add(new Pair<>(1, 0));
        COORDINATES_1_L.add(new Pair<>(2, 0));
    }
    private static final Set<Pair<Integer, Integer>> COORDINATES_2_L = new HashSet<>();
    static {
        COORDINATES_2_L.add(new Pair<>(1, 0));
        COORDINATES_2_L.add(new Pair<>(1, 1));
        COORDINATES_2_L.add(new Pair<>(1, 2));
        COORDINATES_2_L.add(new Pair<>(2, 2));
    }
    private static final Set<Pair<Integer, Integer>> COORDINATES_3_L = new HashSet<>();
    static {
        COORDINATES_3_L.add(new Pair<>(0, 1));
        COORDINATES_3_L.add(new Pair<>(1, 1));
        COORDINATES_3_L.add(new Pair<>(2, 0));
        COORDINATES_3_L.add(new Pair<>(2, 1));
    }
    // S piece
    private static final Set<Pair<Integer, Integer>> COORDINATES_S = new HashSet<>();
    static {
        COORDINATES_S.add(new Pair<>(0, 1));
        COORDINATES_S.add(new Pair<>(0, 2));
        COORDINATES_S.add(new Pair<>(1, 0));
        COORDINATES_S.add(new Pair<>(1, 1));
    }
    private static final Set<Pair<Integer, Integer>> COORDINATES_1_S = new HashSet<>();
    static {
        COORDINATES_1_S.add(new Pair<>(0, 0));
        COORDINATES_1_S.add(new Pair<>(1, 0));
        COORDINATES_1_S.add(new Pair<>(1, 1));
        COORDINATES_1_S.add(new Pair<>(2, 1));
    }
    private static final Set<Pair<Integer, Integer>> COORDINATES_2_S = new HashSet<>();
    static {
        COORDINATES_2_S.add(new Pair<>(1, 1));
        COORDINATES_2_S.add(new Pair<>(1, 2));
        COORDINATES_2_S.add(new Pair<>(2, 0));
        COORDINATES_2_S.add(new Pair<>(2, 1));
    }
    // Z piece
    private static final Set<Pair<Integer, Integer>> COORDINATES_Z = new HashSet<>();
    static {
        COORDINATES_Z.add(new Pair<>(0, 0));
        COORDINATES_Z.add(new Pair<>(0, 1));
        COORDINATES_Z.add(new Pair<>(1, 2));
        COORDINATES_Z.add(new Pair<>(1, 1));
    }
    private static final Set<Pair<Integer, Integer>> COORDINATES_1_Z = new HashSet<>();
    static {
        COORDINATES_1_Z.add(new Pair<>(0, 1));
        COORDINATES_1_Z.add(new Pair<>(1, 0));
        COORDINATES_1_Z.add(new Pair<>(1, 1));
        COORDINATES_1_Z.add(new Pair<>(2, 0));
    }
    private static final Set<Pair<Integer, Integer>> COORDINATES_2_Z = new HashSet<>();
    static {
        COORDINATES_2_Z.add(new Pair<>(1, 0));
        COORDINATES_2_Z.add(new Pair<>(1, 1));
        COORDINATES_2_Z.add(new Pair<>(2, 1));
        COORDINATES_2_Z.add(new Pair<>(2, 2));
    }
    // L piece
    private static final Set<Pair<Integer, Integer>> COORDINATES_T = new HashSet<>();
    static {
        COORDINATES_T.add(new Pair<>(0, 0));
        COORDINATES_T.add(new Pair<>(1, 0));
        COORDINATES_T.add(new Pair<>(1, 1));
        COORDINATES_T.add(new Pair<>(1, 2));
    }
    private static final Set<Pair<Integer, Integer>> COORDINATES_1_T = new HashSet<>();
    static {
        COORDINATES_1_T.add(new Pair<>(0, 0));
        COORDINATES_1_T.add(new Pair<>(0, 1));
        COORDINATES_1_T.add(new Pair<>(1, 0));
        COORDINATES_1_T.add(new Pair<>(2, 0));
    }
    private static final Set<Pair<Integer, Integer>> COORDINATES_2_T = new HashSet<>();
    static {
        COORDINATES_2_T.add(new Pair<>(1, 0));
        COORDINATES_2_T.add(new Pair<>(1, 1));
        COORDINATES_2_T.add(new Pair<>(1, 2));
        COORDINATES_2_T.add(new Pair<>(2, 2));
    }
    private static final Set<Pair<Integer, Integer>> COORDINATES_3_T = new HashSet<>();
    static {
        COORDINATES_3_T.add(new Pair<>(0, 1));
        COORDINATES_3_T.add(new Pair<>(1, 1));
        COORDINATES_3_T.add(new Pair<>(2, 0));
        COORDINATES_3_T.add(new Pair<>(2, 1));
    }
    // CUSTOM piece
    private static final Set<Pair<Integer, Integer>> COORDINATES_CUSTOM = new HashSet<>();
    static {
        COORDINATES_CUSTOM.add(new Pair<>(0, 0));
        COORDINATES_CUSTOM.add(new Pair<>(1, 0));
        COORDINATES_CUSTOM.add(new Pair<>(1, 1));
        COORDINATES_CUSTOM.add(new Pair<>(2, 0));
        COORDINATES_CUSTOM.add(new Pair<>(2, 1));
        COORDINATES_CUSTOM.add(new Pair<>(2, 2));
        COORDINATES_CUSTOM.add(new Pair<>(3, 1));
        COORDINATES_CUSTOM.add(new Pair<>(3, 2));
        COORDINATES_CUSTOM.add(new Pair<>(3, 3));
    }
    private static final Set<Pair<Integer, Integer>> COORDINATES_1_CUSTOM = new HashSet<>();
    static {
        COORDINATES_1_CUSTOM.add(new Pair<>(0, 1));
        COORDINATES_1_CUSTOM.add(new Pair<>(0, 2));
        COORDINATES_1_CUSTOM.add(new Pair<>(0, 3));
        COORDINATES_1_CUSTOM.add(new Pair<>(1, 0));
        COORDINATES_1_CUSTOM.add(new Pair<>(1, 1));
        COORDINATES_1_CUSTOM.add(new Pair<>(1, 2));
        COORDINATES_1_CUSTOM.add(new Pair<>(2, 0));
        COORDINATES_1_CUSTOM.add(new Pair<>(2, 1));
        COORDINATES_1_CUSTOM.add(new Pair<>(3, 0));
    }
    private static final Set<Pair<Integer, Integer>> COORDINATES_2_CUSTOM = new HashSet<>();
    static {
        COORDINATES_2_CUSTOM.add(new Pair<>(0, 0));
        COORDINATES_2_CUSTOM.add(new Pair<>(0, 1));
        COORDINATES_2_CUSTOM.add(new Pair<>(0, 2));
        COORDINATES_2_CUSTOM.add(new Pair<>(1, 1));
        COORDINATES_2_CUSTOM.add(new Pair<>(1, 2));
        COORDINATES_2_CUSTOM.add(new Pair<>(1, 3));
        COORDINATES_2_CUSTOM.add(new Pair<>(2, 2));
        COORDINATES_2_CUSTOM.add(new Pair<>(2, 3));
        COORDINATES_2_CUSTOM.add(new Pair<>(3, 3));
    }
    private static final Set<Pair<Integer, Integer>> COORDINATES_3_CUSTOM = new HashSet<>();
    static {
        COORDINATES_3_CUSTOM.add(new Pair<>(0, 3));
        COORDINATES_3_CUSTOM.add(new Pair<>(1, 2));
        COORDINATES_3_CUSTOM.add(new Pair<>(1, 3));
        COORDINATES_3_CUSTOM.add(new Pair<>(2, 1));
        COORDINATES_3_CUSTOM.add(new Pair<>(2, 2));
        COORDINATES_3_CUSTOM.add(new Pair<>(2, 3));
        COORDINATES_3_CUSTOM.add(new Pair<>(3, 0));
        COORDINATES_3_CUSTOM.add(new Pair<>(3, 1));
        COORDINATES_3_CUSTOM.add(new Pair<>(3, 2));
    }
    private final Pair<Integer, Integer> centerType1 = new Pair<>(1, 1);
    private final Pair<Integer, Integer> centerType2 = new Pair<>(0, 1);
    private final Game game = new GameImpl(Levels.LEVEL_1, Optional.empty());
    private final Movements mov = new MovementsImpl(this.game);

    @org.junit.Before
    public void initMovements() {
        // select piece J
        // this.play.stop();
        this.game.getCurrent().setCoordinates(COORDINATES_J);
        this.game.getCurrent().setCenter(this.centerType1);
        this.game.getCurrent().setLeft(0);
    }

    /**
     * Tests the movement to the right.
     */
    @org.junit.Test
    public void testMoveRight() {
        this.mov.rotateClockwise();
        this.game.getCurrent().setLeft(0);
        this.mov.moveRight();
        assertEquals(EXPECTED_LEFT, this.game.getCurrent().getLeft());
    }

    /**
     * Tests the movement to the left.
     */
    @org.junit.Test
    public void testMoveLeft() {
        this.mov.moveLeft();
        assertEquals(EXPECTED_LEFT - 1, this.game.getCurrent().getLeft());
    }

    /**
     * Tests the fix for the piece rotates on the left wall (it is shifted to the right).
     */
    @org.junit.Test
    public void testFixRotationLeft() {
        // this is the right position
        this.game.getCurrent().setCoordinates(COORDINATES_2_J);
        this.game.getCurrent().setLeft(0);
        assertEquals(0, this.game.getCurrent().getLeft());
        this.mov.rotateClockwise();
        assertEquals(0, this.game.getCurrent().getLeft());
    }

    /**
     * Test the fix for the piece rotates on the right wall (it is shifted to the left).
     */
    @org.junit.Test
    public void testFixRotationRight() {
        // this is the right position
        this.game.getCurrent().setCoordinates(COORDINATES_3_J);
        this.game.getCurrent().setLeft(Board.rowLength - SIZE_Y);
        assertEquals(Board.rowLength - SIZE_Y, this.game.getCurrent().getLeft());
        this.mov.rotateClockwise();
        assertEquals(Board.rowLength - SIZE_X, this.game.getCurrent().getLeft());
    }

    /**
     * Test the fix for the piece rotates on the
     * bottom. 
     */
    @org.junit.Test
    public void testFixRotationBottom() {
        this.game.getCurrent().setCoordinates(COORDINATES_J); 
        this.game.getCurrent().setCenter(centerType1);
        this.game.getCurrent().setLeft(3);
        this.game.getCurrent().setTop(TOP_BOTTOM_BEFORE);
        assertEquals(TOP_BOTTOM_BEFORE, this.game.getCurrent().getTop());
        this.mov.rotateClockwise();
        assertEquals(TOP_BOTTOM_AFTER, this.game.getCurrent().getTop());
        assertEquals(COORDINATES_1_J, this.game.getCurrent().getCoordinates());
    }

    /**
     * Tests the drop down.
     */
    @org.junit.Test
    public void testDropDown() {
        this.mov.dropDown();
        assertEquals(EXPECTED_TOP + 1, this.game.getCurrent().getTop());
    }

    /**
     * Tests the clockwise rotation of piece J.
     * Checks also the center.
     */
    @org.junit.Test
    public void testRotateClockwiseJ() {
        // J piece
        this.game.getCurrent().setLeft(3);
        assertEquals(COORDINATES_J, this.game.getCurrent().getCoordinates());
        this.mov.rotateClockwise();
        assertEquals(COORDINATES_1_J, this.game.getCurrent().getCoordinates());
        assertEquals(new Pair<>(1, 0), this.game.getCurrent().getCenter());
        this.mov.rotateClockwise();
        assertEquals(COORDINATES_2_J, this.game.getCurrent().getCoordinates());
        assertEquals(new Pair<>(1, 1), this.game.getCurrent().getCenter());
        this.mov.rotateClockwise();
        assertEquals(COORDINATES_3_J, this.game.getCurrent().getCoordinates());
        assertEquals(new Pair<>(1, 1), this.game.getCurrent().getCenter());
        this.mov.rotateClockwise();
        assertEquals(COORDINATES_J, this.game.getCurrent().getCoordinates());
        assertEquals(new Pair<>(1, 1), this.game.getCurrent().getCenter());
    }

    /**
     * Tests the clockwise rotation of piece I.
     * Checks also the center.
     */
    @org.junit.Test
    public void testRotateClockwiseI() {
        this.game.getCurrent().setCoordinates(COORDINATES_I);
        this.game.getCurrent().setCenter(this.centerType2);
        this.game.getCurrent().setLeft(3);
        assertEquals(COORDINATES_I, this.game.getCurrent().getCoordinates());
        this.mov.rotateClockwise();
        assertEquals(COORDINATES_1_I, this.game.getCurrent().getCoordinates());
        assertEquals(new Pair<>(1, 0), this.game.getCurrent().getCenter());
        this.mov.rotateClockwise();
        assertEquals(COORDINATES_2_I, this.game.getCurrent().getCoordinates());
        assertEquals(new Pair<>(1, 2), this.game.getCurrent().getCenter());
        this.mov.rotateClockwise();
        assertEquals(COORDINATES_1_I, this.game.getCurrent().getCoordinates());
        assertEquals(new Pair<>(2, 0), this.game.getCurrent().getCenter());
        this.mov.rotateClockwise();
        assertEquals(COORDINATES_3_I, this.game.getCurrent().getCoordinates());
        assertEquals(new Pair<>(2, 1), this.game.getCurrent().getCenter());
    }

    /**
     * Tests the clockwise rotation of piece S.
     * Checks also the center.
     */
    @org.junit.Test
    public void testRotateClockwiseS() {
        this.game.getCurrent().setCoordinates(COORDINATES_S);
        this.game.getCurrent().setCenter(this.centerType1);
        this.game.getCurrent().setLeft(3);
        assertEquals(COORDINATES_S, this.game.getCurrent().getCoordinates());
        this.mov.rotateClockwise();
        assertEquals(COORDINATES_1_S, this.game.getCurrent().getCoordinates());
        assertEquals(new Pair<>(1, 0), this.game.getCurrent().getCenter());
        this.mov.rotateClockwise();
        assertEquals(COORDINATES_2_S, this.game.getCurrent().getCoordinates());
        assertEquals(new Pair<>(1, 1), this.game.getCurrent().getCenter());
        this.mov.rotateClockwise();
        assertEquals(COORDINATES_1_S, this.game.getCurrent().getCoordinates());
        assertEquals(new Pair<>(1, 1), this.game.getCurrent().getCenter());
        this.mov.rotateClockwise();
        assertEquals(COORDINATES_S, this.game.getCurrent().getCoordinates());
        assertEquals(new Pair<>(1, 1), this.game.getCurrent().getCenter());
    }

    /**
     * Tests the clockwise rotation of piece L.
     * Checks also the center.
     */
    @org.junit.Test
    public void testRotateClockwiseL() {
        this.game.getCurrent().setCoordinates(COORDINATES_L);
        this.game.getCurrent().setCenter(this.centerType1);
        this.game.getCurrent().setLeft(3);
        assertEquals(COORDINATES_L, this.game.getCurrent().getCoordinates());
        this.mov.rotateClockwise();
        assertEquals(COORDINATES_1_L, this.game.getCurrent().getCoordinates());
        assertEquals(new Pair<>(1, 0), this.game.getCurrent().getCenter());
        this.mov.rotateClockwise();
        assertEquals(COORDINATES_2_L, this.game.getCurrent().getCoordinates());
        assertEquals(new Pair<>(1, 1), this.game.getCurrent().getCenter());
        this.mov.rotateClockwise();
        assertEquals(COORDINATES_3_L, this.game.getCurrent().getCoordinates());
        assertEquals(new Pair<>(1, 1), this.game.getCurrent().getCenter());
        this.mov.rotateClockwise();
        assertEquals(COORDINATES_L, this.game.getCurrent().getCoordinates());
        assertEquals(new Pair<>(1, 1), this.game.getCurrent().getCenter());
    }

    /**
     * Tests the clockwise rotation of piece Z.
     * Checks also the center.
     */
    @org.junit.Test
    public void testRotateClockwiseZ() {
        this.game.getCurrent().setCoordinates(COORDINATES_Z);
        this.game.getCurrent().setCenter(this.centerType1);
        this.game.getCurrent().setLeft(3);
        assertEquals(COORDINATES_Z, this.game.getCurrent().getCoordinates());
        this.mov.rotateClockwise();
        assertEquals(COORDINATES_1_Z, this.game.getCurrent().getCoordinates());
        assertEquals(new Pair<>(1, 0), this.game.getCurrent().getCenter());
        this.mov.rotateClockwise();
        assertEquals(COORDINATES_2_Z, this.game.getCurrent().getCoordinates());
        assertEquals(new Pair<>(1, 1), this.game.getCurrent().getCenter());
        this.mov.rotateClockwise();
        assertEquals(COORDINATES_1_Z, this.game.getCurrent().getCoordinates());
        assertEquals(new Pair<>(1, 1), this.game.getCurrent().getCenter());
        this.mov.rotateClockwise();
        assertEquals(COORDINATES_Z, this.game.getCurrent().getCoordinates());
        assertEquals(new Pair<>(1, 1), this.game.getCurrent().getCenter());
    }

    /**
     * Tests the clockwise rotation of piece T.
     * Checks also the center.
     */
    @org.junit.Test
    public void testRotateClockwiseT() {
        this.game.getCurrent().setCoordinates(COORDINATES_T);
        this.game.getCurrent().setCenter(this.centerType1);
        this.game.getCurrent().setLeft(3);
        assertEquals(COORDINATES_T, this.game.getCurrent().getCoordinates());
        this.mov.rotateClockwise();
        assertEquals(COORDINATES_1_T, this.game.getCurrent().getCoordinates());
        assertEquals(new Pair<>(1, 0), this.game.getCurrent().getCenter());
        this.mov.rotateClockwise();
        assertEquals(COORDINATES_2_T, this.game.getCurrent().getCoordinates());
        assertEquals(new Pair<>(1, 1), this.game.getCurrent().getCenter());
        this.mov.rotateClockwise();
        assertEquals(COORDINATES_3_T, this.game.getCurrent().getCoordinates());
        assertEquals(new Pair<>(1, 1), this.game.getCurrent().getCenter());
        this.mov.rotateClockwise();
        assertEquals(COORDINATES_T, this.game.getCurrent().getCoordinates());
        assertEquals(new Pair<>(1, 1), this.game.getCurrent().getCenter());
    }

    /**
     * Tests the clockwise rotation of piece CUSTOM.
     * Checks also the center.
     */
    @org.junit.Test
    public void testRotateClockwiseCUSTOM() {
        this.game.getCurrent().setCoordinates(COORDINATES_CUSTOM);
        this.game.getCurrent().setCenter(this.centerType1);
        this.game.getCurrent().setLeft(3);
        assertEquals(COORDINATES_CUSTOM, this.game.getCurrent().getCoordinates());
        this.mov.rotateClockwise();
        assertEquals(COORDINATES_1_CUSTOM, this.game.getCurrent().getCoordinates());
        assertEquals(new Pair<>(1, 2), this.game.getCurrent().getCenter());
        this.mov.rotateClockwise();
        assertEquals(COORDINATES_2_CUSTOM, this.game.getCurrent().getCoordinates());
        assertEquals(new Pair<>(2, 2), this.game.getCurrent().getCenter());
        this.mov.rotateClockwise();
        assertEquals(COORDINATES_3_CUSTOM, this.game.getCurrent().getCoordinates());
        assertEquals(new Pair<>(2, 1), this.game.getCurrent().getCenter());
        this.mov.rotateClockwise();
        assertEquals(COORDINATES_CUSTOM, this.game.getCurrent().getCoordinates());
        assertEquals(new Pair<>(1, 1), this.game.getCurrent().getCenter());
    }

    /**
     * Tests the counterclockwise rotation of piece J.
     * Checks also the center.
     */
    @org.junit.Test
    public void testRotateCounterclockwiseJ() {
        this.game.getCurrent().setLeft(3);
        assertEquals(COORDINATES_J, this.game.getCurrent().getCoordinates());
        this.mov.rotateCounterclockwise();
        assertEquals(COORDINATES_3_J, this.game.getCurrent().getCoordinates());
        assertEquals(new Pair<>(1, 1), this.game.getCurrent().getCenter());
        this.mov.rotateCounterclockwise();
        assertEquals(COORDINATES_2_J, this.game.getCurrent().getCoordinates());
        assertEquals(new Pair<>(1, 1), this.game.getCurrent().getCenter());
        this.mov.rotateCounterclockwise();
        assertEquals(COORDINATES_1_J, this.game.getCurrent().getCoordinates());
        assertEquals(new Pair<>(1, 0), this.game.getCurrent().getCenter());
        this.mov.rotateCounterclockwise();
        assertEquals(COORDINATES_J, this.game.getCurrent().getCoordinates());
        assertEquals(new Pair<>(1, 1), this.game.getCurrent().getCenter());
    }

    /**
     * Tests the counterclockwise rotation of piece I.
     * Checks also the center.
     */
    @org.junit.Test
    public void testRotateCounterclockwiseI() {
        this.game.getCurrent().setCoordinates(COORDINATES_I);
        this.game.getCurrent().setCenter(this.centerType2);
        this.game.getCurrent().setLeft(3);
        assertEquals(COORDINATES_I, this.game.getCurrent().getCoordinates());
        this.mov.rotateCounterclockwise();
        assertEquals(COORDINATES_1_I, this.game.getCurrent().getCoordinates());
        assertEquals(new Pair<>(2, 0), this.game.getCurrent().getCenter());
        this.mov.rotateCounterclockwise();
        assertEquals(COORDINATES_3_I, this.game.getCurrent().getCoordinates());
        assertEquals(new Pair<>(2, 2), this.game.getCurrent().getCenter());
        this.mov.rotateCounterclockwise();
        assertEquals(COORDINATES_1_I, this.game.getCurrent().getCoordinates());
        assertEquals(new Pair<>(1, 0), this.game.getCurrent().getCenter());
        this.mov.rotateCounterclockwise();
        assertEquals(COORDINATES_2_I, this.game.getCurrent().getCoordinates());
        assertEquals(new Pair<>(1, 1), this.game.getCurrent().getCenter());
    }

    /**
     * Tests the counterclockwise rotation of piece S.
     * Checks also the center.
     */
    @org.junit.Test
    public void testRotateCounterclockwiseS() {
        this.game.getCurrent().setCoordinates(COORDINATES_S);
        this.game.getCurrent().setCenter(this.centerType1);
        this.game.getCurrent().setLeft(3);
        assertEquals(COORDINATES_S, this.game.getCurrent().getCoordinates());
        this.mov.rotateCounterclockwise();
        assertEquals(COORDINATES_1_S, this.game.getCurrent().getCoordinates());
        assertEquals(new Pair<>(1, 1), this.game.getCurrent().getCenter());
        this.mov.rotateCounterclockwise();
        assertEquals(COORDINATES_2_S, this.game.getCurrent().getCoordinates());
        assertEquals(new Pair<>(1, 1), this.game.getCurrent().getCenter());
        this.mov.rotateCounterclockwise();
        assertEquals(COORDINATES_1_S, this.game.getCurrent().getCoordinates());
        assertEquals(new Pair<>(1, 0), this.game.getCurrent().getCenter());
        this.mov.rotateCounterclockwise();
        assertEquals(COORDINATES_S, this.game.getCurrent().getCoordinates());
        assertEquals(new Pair<>(1, 1), this.game.getCurrent().getCenter());
    }

    /**
     * Tests the counterclockwise rotation of piece L.
     * Checks also the center.
     */
    @org.junit.Test
    public void testRotateCounterclockwiseL() {
        this.game.getCurrent().setCoordinates(COORDINATES_L);
        this.game.getCurrent().setCenter(this.centerType1);
        this.game.getCurrent().setLeft(3);
        assertEquals(COORDINATES_L, this.game.getCurrent().getCoordinates());
        this.mov.rotateCounterclockwise();
        assertEquals(COORDINATES_3_L, this.game.getCurrent().getCoordinates());
        assertEquals(new Pair<>(1, 1), this.game.getCurrent().getCenter());
        this.mov.rotateCounterclockwise();
        assertEquals(COORDINATES_2_L, this.game.getCurrent().getCoordinates());
        assertEquals(new Pair<>(1, 1), this.game.getCurrent().getCenter());
        this.mov.rotateCounterclockwise();
        assertEquals(COORDINATES_1_L, this.game.getCurrent().getCoordinates());
        assertEquals(new Pair<>(1, 0), this.game.getCurrent().getCenter());
        this.mov.rotateCounterclockwise();
        assertEquals(COORDINATES_L, this.game.getCurrent().getCoordinates());
        assertEquals(new Pair<>(1, 1), this.game.getCurrent().getCenter());
    }

    /**
     * Tests the counterclockwise rotation of piece Z.
     * Checks also the center.
     */
    @org.junit.Test
    public void testRotateCounterclockwiseZ() {
        this.game.getCurrent().setCoordinates(COORDINATES_Z);
        this.game.getCurrent().setCenter(this.centerType1);
        this.game.getCurrent().setLeft(3);
        assertEquals(COORDINATES_Z, this.game.getCurrent().getCoordinates());
        this.mov.rotateCounterclockwise();
        assertEquals(COORDINATES_1_Z, this.game.getCurrent().getCoordinates());
        assertEquals(new Pair<>(1, 1), this.game.getCurrent().getCenter());
        this.mov.rotateCounterclockwise();
        assertEquals(COORDINATES_2_Z, this.game.getCurrent().getCoordinates());
        assertEquals(new Pair<>(1, 1), this.game.getCurrent().getCenter());
        this.mov.rotateCounterclockwise();
        assertEquals(COORDINATES_1_Z, this.game.getCurrent().getCoordinates());
        assertEquals(new Pair<>(1, 0), this.game.getCurrent().getCenter());
        this.mov.rotateCounterclockwise();
        assertEquals(COORDINATES_Z, this.game.getCurrent().getCoordinates());
        assertEquals(new Pair<>(1, 1), this.game.getCurrent().getCenter());
    }

    /**
     * Tests the counterclockwise rotation of piece T.
     * Checks also the center.
     */
    @org.junit.Test
    public void testRotateCounterclockwiseT() {
        this.game.getCurrent().setCoordinates(COORDINATES_T);
        this.game.getCurrent().setCenter(this.centerType1);
        this.game.getCurrent().setLeft(3);
        assertEquals(COORDINATES_T, this.game.getCurrent().getCoordinates());
        this.mov.rotateCounterclockwise();
        assertEquals(COORDINATES_3_T, this.game.getCurrent().getCoordinates());
        assertEquals(new Pair<>(1, 1), this.game.getCurrent().getCenter());
        this.mov.rotateCounterclockwise();
        assertEquals(COORDINATES_2_T, this.game.getCurrent().getCoordinates());
        assertEquals(new Pair<>(1, 1), this.game.getCurrent().getCenter());
        this.mov.rotateCounterclockwise();
        assertEquals(COORDINATES_1_T, this.game.getCurrent().getCoordinates());
        assertEquals(new Pair<>(1, 0), this.game.getCurrent().getCenter());
        this.mov.rotateCounterclockwise();
        assertEquals(COORDINATES_T, this.game.getCurrent().getCoordinates());
        assertEquals(new Pair<>(1, 1), this.game.getCurrent().getCenter());
    }

    /**
     * Tests the counterclockwise rotation of CUSTOM piece.
     * Checks also the center.
     */
    @org.junit.Test
    public void testRotateCounterclockwiseCUSTOM() {
        this.game.getCurrent().setCoordinates(COORDINATES_CUSTOM);
        this.game.getCurrent().setCenter(this.centerType1);
        this.game.getCurrent().setLeft(3);
        assertEquals(COORDINATES_CUSTOM, this.game.getCurrent().getCoordinates());
        this.mov.rotateCounterclockwise();
        assertEquals(COORDINATES_3_CUSTOM, this.game.getCurrent().getCoordinates());
        assertEquals(new Pair<>(2, 1), this.game.getCurrent().getCenter());
        this.mov.rotateCounterclockwise();
        assertEquals(COORDINATES_2_CUSTOM, this.game.getCurrent().getCoordinates());
        assertEquals(new Pair<>(2, 2), this.game.getCurrent().getCenter());
        this.mov.rotateCounterclockwise();
        assertEquals(COORDINATES_1_CUSTOM, this.game.getCurrent().getCoordinates());
        assertEquals(new Pair<>(1, 2), this.game.getCurrent().getCenter());
        this.mov.rotateCounterclockwise();
        assertEquals(COORDINATES_CUSTOM, this.game.getCurrent().getCoordinates());
        assertEquals(new Pair<>(1, 1), this.game.getCurrent().getCenter());
    }
}
