package movimentstest;

import static org.junit.Assert.assertEquals;

import java.util.HashSet;
import java.util.Set;

import GameLogic.Board;
import controllerManager.ControllerManager;
import controllerManager.ControllerManagerImpl;
import pair.Pair;
import playcontroller.PlayController;
import playcontroller.PlayControllerImpl;

/**
 * This class tests methods of class Movements. In this test I can test just the
 * main methods and some of them "functionality", other are too difficult or
 * impossible to test. In the test I need an instance of ControllerManager to
 * create class PlayController. ControllerManager start the GUI of the play, so
 * when the test is run it create the play GUI.
 */
public class TestMovements {

    private static final int SIZE_O = 2;
    private static final int SIZE_V = 3;
    private static final int LEFT = 1;
    private static final int TOP = 0;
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
    private final Pair<Integer, Integer> centerType1 = new Pair<>(1, 1);
    private final Pair<Integer, Integer> centerType2 = new Pair<>(0, 1);
    private final ControllerManager controller = new ControllerManagerImpl();
    private final PlayController play = new PlayControllerImpl(this.controller);

    @org.junit.Before
    public void initMovements() {
        // select piece J
        // this.play.stop();
        this.play.getGame().getCurrent().setCoordinates(COORDINATES_J);
        this.play.getGame().getCurrent().setCenter(this.centerType1);
        this.play.getGame().getCurrent().setLeft(0);
    }

    /**
     * This test tests the movement to the right.
     */
    @org.junit.Test
    public void testMoveRight() {
        this.play.getMovements().rotateClockwise();
        this.play.getGame().getCurrent().setLeft(0);
        this.play.getMovements().moveRight();
        assertEquals(LEFT, this.play.getGame().getCurrent().getLeft());
    }

    /**
     * This test tests the movement to the left.
     */
    @org.junit.Test
    public void testMoveLeft() {
        this.play.getMovements().moveLeft();
        assertEquals(LEFT - 1, this.play.getGame().getCurrent().getLeft());
    }

    /**
     * This test test the fix for the piece rotates out of the playground on the
     * left size. (it is shifted to the right)
     */
    @org.junit.Test
    public void testFixRotationOutOfThePlaygroud() {
        this.play.getGame().getCurrent().setCoordinates(COORDINATES_2_J); // this is the right position
        this.play.getGame().getCurrent().setLeft(0);
        assertEquals(0, this.play.getGame().getCurrent().getLeft());
        this.play.getMovements().rotateClockwise();
        assertEquals(0, this.play.getGame().getCurrent().getLeft());
    }

    /**
     * This test test the fix for the piece rotates out of the playground on the
     * right side. (it is shifted to the left)
     */
    @org.junit.Test
    public void testFixRotationOutOfThePlaygroudRight() {
        this.play.getGame().getCurrent().setCoordinates(COORDINATES_3_J); // this is the right position
        this.play.getGame().getCurrent().setLeft(Board.rowLength - SIZE_O);
        assertEquals(Board.rowLength - SIZE_O, this.play.getGame().getCurrent().getLeft());
        this.play.getMovements().rotateClockwise();
        assertEquals(Board.rowLength - SIZE_V, this.play.getGame().getCurrent().getLeft());
    }

    /**
     * This test tests the drop down.
     */
    @org.junit.Test
    public void testDropDown() {
        this.play.getMovements().dropDown();
        assertEquals(TOP + 1, this.play.getGame().getCurrent().getTop());
    }

    /**
     * This test tests the clockwise rotation.
     * This method checks also the center.
     */
    @org.junit.Test
    public void testRotateClockwiseJ() {
        // J piece
        this.play.getGame().getCurrent().setLeft(3);
        assertEquals(COORDINATES_J, this.play.getGame().getCurrent().getCoordinates());
        this.play.getMovements().rotateClockwise();
        assertEquals(COORDINATES_1_J, this.play.getGame().getCurrent().getCoordinates());
        assertEquals(new Pair<>(1, 0), this.play.getGame().getCurrent().getCenter());
        this.play.getMovements().rotateClockwise();
        assertEquals(COORDINATES_2_J, this.play.getGame().getCurrent().getCoordinates());
        assertEquals(new Pair<>(1, 1), this.play.getGame().getCurrent().getCenter());
        this.play.getMovements().rotateClockwise();
        assertEquals(COORDINATES_3_J, this.play.getGame().getCurrent().getCoordinates());
        assertEquals(new Pair<>(1, 1), this.play.getGame().getCurrent().getCenter());
        this.play.getMovements().rotateClockwise();
        assertEquals(COORDINATES_J, this.play.getGame().getCurrent().getCoordinates());
        assertEquals(new Pair<>(1, 1), this.play.getGame().getCurrent().getCenter());
    }

    /**
     * This test tests the clockwise rotation of piece I.
     * This method checks also the center.
     */
    @org.junit.Test
    public void testRotateClockwiseI() {
        this.play.getGame().getCurrent().setCoordinates(COORDINATES_I);
        this.play.getGame().getCurrent().setCenter(this.centerType2);
        this.play.getGame().getCurrent().setLeft(3);
        assertEquals(COORDINATES_I, this.play.getGame().getCurrent().getCoordinates());
        this.play.getMovements().rotateClockwise();
        assertEquals(COORDINATES_1_I, this.play.getGame().getCurrent().getCoordinates());
        assertEquals(new Pair<>(1, 0), this.play.getGame().getCurrent().getCenter());
        this.play.getMovements().rotateClockwise();
        assertEquals(COORDINATES_2_I, this.play.getGame().getCurrent().getCoordinates());
        assertEquals(new Pair<>(1, 2), this.play.getGame().getCurrent().getCenter());
        this.play.getMovements().rotateClockwise();
        assertEquals(COORDINATES_1_I, this.play.getGame().getCurrent().getCoordinates());
        assertEquals(new Pair<>(2, 0), this.play.getGame().getCurrent().getCenter());
        this.play.getMovements().rotateClockwise();
        assertEquals(COORDINATES_3_I, this.play.getGame().getCurrent().getCoordinates());
        assertEquals(new Pair<>(2, 1), this.play.getGame().getCurrent().getCenter());
    }

    /**
     * This test tests the clockwise rotation of piece S.
     * This method checks also the center.
     */
    @org.junit.Test
    public void testRotateClockwiseS() {
        this.play.getGame().getCurrent().setCoordinates(COORDINATES_S);
        this.play.getGame().getCurrent().setCenter(this.centerType1);
        this.play.getGame().getCurrent().setLeft(3);
        assertEquals(COORDINATES_S, this.play.getGame().getCurrent().getCoordinates());
        this.play.getMovements().rotateClockwise();
        assertEquals(COORDINATES_1_S, this.play.getGame().getCurrent().getCoordinates());
        assertEquals(new Pair<>(1, 0), this.play.getGame().getCurrent().getCenter());
        this.play.getMovements().rotateClockwise();
        assertEquals(COORDINATES_2_S, this.play.getGame().getCurrent().getCoordinates());
        assertEquals(new Pair<>(1, 1), this.play.getGame().getCurrent().getCenter());
        this.play.getMovements().rotateClockwise();
        assertEquals(COORDINATES_1_S, this.play.getGame().getCurrent().getCoordinates());
        assertEquals(new Pair<>(1, 1), this.play.getGame().getCurrent().getCenter());
        this.play.getMovements().rotateClockwise();
        assertEquals(COORDINATES_S, this.play.getGame().getCurrent().getCoordinates());
        assertEquals(new Pair<>(1, 1), this.play.getGame().getCurrent().getCenter());
    }

    /**
     * This test tests the clockwise rotation of piece L.
     * This method checks also the center.
     */
    @org.junit.Test
    public void testRotateClockwiseL() {
        this.play.getGame().getCurrent().setCoordinates(COORDINATES_L);
        this.play.getGame().getCurrent().setCenter(this.centerType1);
        this.play.getGame().getCurrent().setLeft(3);
        assertEquals(COORDINATES_L, this.play.getGame().getCurrent().getCoordinates());
        this.play.getMovements().rotateClockwise();
        assertEquals(COORDINATES_1_L, this.play.getGame().getCurrent().getCoordinates());
        assertEquals(new Pair<>(1, 0), this.play.getGame().getCurrent().getCenter());
        this.play.getMovements().rotateClockwise();
        assertEquals(COORDINATES_2_L, this.play.getGame().getCurrent().getCoordinates());
        assertEquals(new Pair<>(1, 1), this.play.getGame().getCurrent().getCenter());
        this.play.getMovements().rotateClockwise();
        assertEquals(COORDINATES_3_L, this.play.getGame().getCurrent().getCoordinates());
        assertEquals(new Pair<>(1, 1), this.play.getGame().getCurrent().getCenter());
        this.play.getMovements().rotateClockwise();
        assertEquals(COORDINATES_L, this.play.getGame().getCurrent().getCoordinates());
        assertEquals(new Pair<>(1, 1), this.play.getGame().getCurrent().getCenter());
    }

    /**
     * This test tests the clockwise rotation of piece Z.
     * This method checks also the center.
     */
    @org.junit.Test
    public void testRotateClockwiseZ() {
        this.play.getGame().getCurrent().setCoordinates(COORDINATES_Z);
        this.play.getGame().getCurrent().setCenter(this.centerType1);
        this.play.getGame().getCurrent().setLeft(3);
        assertEquals(COORDINATES_Z, this.play.getGame().getCurrent().getCoordinates());
        this.play.getMovements().rotateClockwise();
        assertEquals(COORDINATES_1_Z, this.play.getGame().getCurrent().getCoordinates());
        assertEquals(new Pair<>(1, 0), this.play.getGame().getCurrent().getCenter());
        this.play.getMovements().rotateClockwise();
        assertEquals(COORDINATES_2_Z, this.play.getGame().getCurrent().getCoordinates());
        assertEquals(new Pair<>(1, 1), this.play.getGame().getCurrent().getCenter());
        this.play.getMovements().rotateClockwise();
        assertEquals(COORDINATES_1_Z, this.play.getGame().getCurrent().getCoordinates());
        assertEquals(new Pair<>(1, 1), this.play.getGame().getCurrent().getCenter());
        this.play.getMovements().rotateClockwise();
        assertEquals(COORDINATES_Z, this.play.getGame().getCurrent().getCoordinates());
        assertEquals(new Pair<>(1, 1), this.play.getGame().getCurrent().getCenter());
    }

    /**
     * This test tests the clockwise rotation of piece T.
     * This method checks also the center.
     */
    @org.junit.Test
    public void testRotateClockwiseT() {
        this.play.getGame().getCurrent().setCoordinates(COORDINATES_T);
        this.play.getGame().getCurrent().setCenter(this.centerType1);
        this.play.getGame().getCurrent().setLeft(3);
        assertEquals(COORDINATES_T, this.play.getGame().getCurrent().getCoordinates());
        this.play.getMovements().rotateClockwise();
        assertEquals(COORDINATES_1_T, this.play.getGame().getCurrent().getCoordinates());
        assertEquals(new Pair<>(1, 0), this.play.getGame().getCurrent().getCenter());
        this.play.getMovements().rotateClockwise();
        assertEquals(COORDINATES_2_T, this.play.getGame().getCurrent().getCoordinates());
        assertEquals(new Pair<>(1, 1), this.play.getGame().getCurrent().getCenter());
        this.play.getMovements().rotateClockwise();
        assertEquals(COORDINATES_3_T, this.play.getGame().getCurrent().getCoordinates());
        assertEquals(new Pair<>(1, 1), this.play.getGame().getCurrent().getCenter());
        this.play.getMovements().rotateClockwise();
        assertEquals(COORDINATES_T, this.play.getGame().getCurrent().getCoordinates());
        assertEquals(new Pair<>(1, 1), this.play.getGame().getCurrent().getCenter());
    }

    /**
     * This test tests the counterclockwise rotation of piece J.
     * This method checks also the center.
     */
    @org.junit.Test
    public void testRotateCounterclockwiseJ() {
        this.play.getGame().getCurrent().setLeft(3);
        assertEquals(COORDINATES_J, this.play.getGame().getCurrent().getCoordinates());
        this.play.getMovements().rotateCounterclockwise();
        assertEquals(COORDINATES_3_J, this.play.getGame().getCurrent().getCoordinates());
        assertEquals(new Pair<>(1, 1), this.play.getGame().getCurrent().getCenter());
        this.play.getMovements().rotateCounterclockwise();
        assertEquals(COORDINATES_2_J, this.play.getGame().getCurrent().getCoordinates());
        assertEquals(new Pair<>(1, 1), this.play.getGame().getCurrent().getCenter());
        this.play.getMovements().rotateCounterclockwise();
        assertEquals(COORDINATES_1_J, this.play.getGame().getCurrent().getCoordinates());
        assertEquals(new Pair<>(1, 0), this.play.getGame().getCurrent().getCenter());
        this.play.getMovements().rotateCounterclockwise();
        assertEquals(COORDINATES_J, this.play.getGame().getCurrent().getCoordinates());
        assertEquals(new Pair<>(1, 1), this.play.getGame().getCurrent().getCenter());
    }

    /**
     * This test tests the counterclockwise rotation of piece I.
     * This method checks also the center.
     */
    @org.junit.Test
    public void testRotateCounterclockwiseI() {
        this.play.getGame().getCurrent().setCoordinates(COORDINATES_I);
        this.play.getGame().getCurrent().setCenter(this.centerType2);
        this.play.getGame().getCurrent().setLeft(3);
        assertEquals(COORDINATES_I, this.play.getGame().getCurrent().getCoordinates());
        this.play.getMovements().rotateCounterclockwise();
        assertEquals(COORDINATES_1_I, this.play.getGame().getCurrent().getCoordinates());
        assertEquals(new Pair<>(2, 0), this.play.getGame().getCurrent().getCenter());
        this.play.getMovements().rotateCounterclockwise();
        assertEquals(COORDINATES_3_I, this.play.getGame().getCurrent().getCoordinates());
        assertEquals(new Pair<>(2, 2), this.play.getGame().getCurrent().getCenter());
        this.play.getMovements().rotateCounterclockwise();
        assertEquals(COORDINATES_1_I, this.play.getGame().getCurrent().getCoordinates());
        assertEquals(new Pair<>(1, 0), this.play.getGame().getCurrent().getCenter());
        this.play.getMovements().rotateCounterclockwise();
        assertEquals(COORDINATES_2_I, this.play.getGame().getCurrent().getCoordinates());
        assertEquals(new Pair<>(1, 1), this.play.getGame().getCurrent().getCenter());
    }

    /**
     * This test tests the counterclockwise rotation of piece S.
     * This method checks also the center.
     */
    @org.junit.Test
    public void testRotateCounterclockwiseS() {
        this.play.getGame().getCurrent().setCoordinates(COORDINATES_S);
        this.play.getGame().getCurrent().setCenter(this.centerType1);
        this.play.getGame().getCurrent().setLeft(3);
        assertEquals(COORDINATES_S, this.play.getGame().getCurrent().getCoordinates());
        this.play.getMovements().rotateCounterclockwise();
        assertEquals(COORDINATES_1_S, this.play.getGame().getCurrent().getCoordinates());
        assertEquals(new Pair<>(1, 1), this.play.getGame().getCurrent().getCenter());
        this.play.getMovements().rotateCounterclockwise();
        assertEquals(COORDINATES_2_S, this.play.getGame().getCurrent().getCoordinates());
        assertEquals(new Pair<>(1, 1), this.play.getGame().getCurrent().getCenter());
        this.play.getMovements().rotateCounterclockwise();
        assertEquals(COORDINATES_1_S, this.play.getGame().getCurrent().getCoordinates());
        assertEquals(new Pair<>(1, 0), this.play.getGame().getCurrent().getCenter());
        this.play.getMovements().rotateCounterclockwise();
        assertEquals(COORDINATES_S, this.play.getGame().getCurrent().getCoordinates());
        assertEquals(new Pair<>(1, 1), this.play.getGame().getCurrent().getCenter());
    }

    /**
     * This test tests the counterclockwise rotation of piece L.
     * This method checks also the center.
     */
    @org.junit.Test
    public void testRotateCounterclockwiseL() {
        this.play.getGame().getCurrent().setCoordinates(COORDINATES_L);
        this.play.getGame().getCurrent().setCenter(this.centerType1);
        this.play.getGame().getCurrent().setLeft(3);
        assertEquals(COORDINATES_L, this.play.getGame().getCurrent().getCoordinates());
        this.play.getMovements().rotateCounterclockwise();
        assertEquals(COORDINATES_3_L, this.play.getGame().getCurrent().getCoordinates());
        assertEquals(new Pair<>(1, 1), this.play.getGame().getCurrent().getCenter());
        this.play.getMovements().rotateCounterclockwise();
        assertEquals(COORDINATES_2_L, this.play.getGame().getCurrent().getCoordinates());
        assertEquals(new Pair<>(1, 1), this.play.getGame().getCurrent().getCenter());
        this.play.getMovements().rotateCounterclockwise();
        assertEquals(COORDINATES_1_L, this.play.getGame().getCurrent().getCoordinates());
        assertEquals(new Pair<>(1, 0), this.play.getGame().getCurrent().getCenter());
        this.play.getMovements().rotateCounterclockwise();
        assertEquals(COORDINATES_L, this.play.getGame().getCurrent().getCoordinates());
        assertEquals(new Pair<>(1, 1), this.play.getGame().getCurrent().getCenter());
    }

    /**
     * This test tests the counterclockwise rotation of piece Z.
     * This method checks also the center.
     */
    @org.junit.Test
    public void testRotateCounterclockwiseZ() {
        this.play.getGame().getCurrent().setCoordinates(COORDINATES_Z);
        this.play.getGame().getCurrent().setCenter(this.centerType1);
        this.play.getGame().getCurrent().setLeft(3);
        assertEquals(COORDINATES_Z, this.play.getGame().getCurrent().getCoordinates());
        this.play.getMovements().rotateCounterclockwise();
        assertEquals(COORDINATES_1_Z, this.play.getGame().getCurrent().getCoordinates());
        assertEquals(new Pair<>(1, 1), this.play.getGame().getCurrent().getCenter());
        this.play.getMovements().rotateCounterclockwise();
        assertEquals(COORDINATES_2_Z, this.play.getGame().getCurrent().getCoordinates());
        assertEquals(new Pair<>(1, 1), this.play.getGame().getCurrent().getCenter());
        this.play.getMovements().rotateCounterclockwise();
        assertEquals(COORDINATES_1_Z, this.play.getGame().getCurrent().getCoordinates());
        assertEquals(new Pair<>(1, 0), this.play.getGame().getCurrent().getCenter());
        this.play.getMovements().rotateCounterclockwise();
        assertEquals(COORDINATES_Z, this.play.getGame().getCurrent().getCoordinates());
        assertEquals(new Pair<>(1, 1), this.play.getGame().getCurrent().getCenter());
    }

    /**
     * This test tests the counterclockwise rotation of piece T.
     * This method checks also the center.
     */
    @org.junit.Test
    public void testRotateCounterclockwiseT() {
        this.play.getGame().getCurrent().setCoordinates(COORDINATES_T);
        this.play.getGame().getCurrent().setCenter(this.centerType1);
        this.play.getGame().getCurrent().setLeft(3);
        assertEquals(COORDINATES_T, this.play.getGame().getCurrent().getCoordinates());
        this.play.getMovements().rotateCounterclockwise();
        assertEquals(COORDINATES_3_T, this.play.getGame().getCurrent().getCoordinates());
        assertEquals(new Pair<>(1, 1), this.play.getGame().getCurrent().getCenter());
        this.play.getMovements().rotateCounterclockwise();
        assertEquals(COORDINATES_2_T, this.play.getGame().getCurrent().getCoordinates());
        assertEquals(new Pair<>(1, 1), this.play.getGame().getCurrent().getCenter());
        this.play.getMovements().rotateCounterclockwise();
        assertEquals(COORDINATES_1_T, this.play.getGame().getCurrent().getCoordinates());
        assertEquals(new Pair<>(1, 0), this.play.getGame().getCurrent().getCenter());
        this.play.getMovements().rotateCounterclockwise();
        assertEquals(COORDINATES_T, this.play.getGame().getCurrent().getCoordinates());
        assertEquals(new Pair<>(1, 1), this.play.getGame().getCurrent().getCenter());
    }
}
