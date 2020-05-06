package speedtest;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotEquals;

import GameLogic.Block;
import controllerManager.ControllerManager;
import controllerManager.ControllerManagerImpl;
import playcontroller.PlayController;
import playcontroller.PlayControllerImpl;
import speed.Speed;

/**
 * This class tests methods of class Speed. In the test I need an instance of
 * ControllerManager to create class PlayController. ControllerManager start the
 * GUI of the play, so when the test is run it create the play GUI.
 */
public class TestSpeed {

    private static final int PAUSE = 1000;
    private final ControllerManager controller = new ControllerManagerImpl();
    private final PlayController play = new PlayControllerImpl(this.controller);
    private final Block piece = this.play.getGame().getCurrent();

    /**
     * Test the method for instant positioning. In particular it tests the gestion
     * after the call. The piece must be another piece (the next one) and it must
     * has top equals to 0.
     */
    @org.junit.Test
    public void testInstantPositioning() {
        this.play.getSpeed().istantPositioning();
        assertEquals(0, this.play.getGame().getCurrent().getTop());
        assertNotEquals(this.piece, this.play.getGame().getCurrent());
    }

    /**
     * Test the method to initialize the quantity of milliseconds (pause).
     */
    @org.junit.Test
    public void testInitPause() {
        this.play.getSpeed().setSpeedToCurrentLevelSpeed();
        assertEquals(PAUSE, this.play.getSpeed().getPause());
    }

    /**
     * Test the method for the accelerated speed.
     */
    @org.junit.Test
    public void testAcceleratedSpeed() {
        this.play.getSpeed().acceleratedSpeed();
        assertEquals(Speed.ACCELERATED_SPEED, this.play.getSpeed().getPause());
        this.play.getSpeed().setSpeedToCurrentLevelSpeed();
    }
}
