package projectiontest;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.awt.Color;
import java.util.HashSet;
import java.util.Set;

import controllerManager.ControllerManager;
import controllerManager.ControllerManagerImpl;
import pair.Pair;
import playcontroller.PlayController;
import playcontroller.PlayControllerImpl;
import projection.Projection;


/**
 * This class tests methods of class Projection. In the test I need an instance
 * of ControllerManager to create class PlayController. ControllerManager start
 * the GUI of the play, so when the test is run it create the play GUI.
 */
public class TestProjection {
    private static final int TOP = 18;
    private static final int LEFT = 3;
    private static final Set<Pair<Integer, Integer>> COORDINATES = new HashSet<>();
    static {
        COORDINATES.add(new Pair<>(1, 0));
        COORDINATES.add(new Pair<>(1, 1));
        COORDINATES.add(new Pair<>(1, 2));
        COORDINATES.add(new Pair<>(0, 2));
    }
    private static final Set<Pair<Integer, Integer>> PROJECTION_COORDINATES = new HashSet<>();
    static {
        PROJECTION_COORDINATES.add(new Pair<>(1 + TOP, 0 + LEFT));
        PROJECTION_COORDINATES.add(new Pair<>(1 + TOP, 1 + LEFT));
        PROJECTION_COORDINATES.add(new Pair<>(1 + TOP, 2 + LEFT));
        PROJECTION_COORDINATES.add(new Pair<>(0 + TOP, 2 + LEFT));
    }
    private static final Set<Pair<Integer, Integer>> DISABLED_COORDINATES = new HashSet<>();
    private final ControllerManager controller = new ControllerManagerImpl();
    private final PlayController play = new PlayControllerImpl(this.controller);

    @org.junit.Before
    public void initProjection() {
        // select piece J
        // this.play.stop();
        this.play.getGame().getCurrent().setCoordinates(COORDINATES);
    }

    /**
     * This test test the color returned by getColor.
     */
    @org.junit.Test
    public void testColor() {
        final Color newColor = this.play.getProjection().getColor();
        assertEquals(newColor.getAlpha(), Projection.TRANSPARENCY); // same alpha
        assertEquals(newColor.getRed(), this.play.getGame().getCurrent().getColor().getRed()); // same red
        assertEquals(newColor.getGreen(), this.play.getGame().getCurrent().getColor().getGreen()); // same green
        assertEquals(newColor.getBlue(), this.play.getGame().getCurrent().getColor().getBlue()); // same blue
    }

    /**
     * This test tests the projection in case it is enabled or disabled.
     */
    @org.junit.Test
    public void testNewProjection() {
        assertTrue(this.play.getProjection().isEnabled());
        assertEquals(this.play.getProjection().newProjection(), PROJECTION_COORDINATES);
        this.play.getProjection().setEnable(false);
        assertFalse(this.play.getProjection().isEnabled());
        assertEquals(this.play.getProjection().newProjection(), DISABLED_COORDINATES);
    }
}
