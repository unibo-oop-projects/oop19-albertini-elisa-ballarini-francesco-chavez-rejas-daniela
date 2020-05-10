package speed.test;

import static org.junit.Assert.assertEquals;

import java.util.HashSet;
import java.util.Optional;
import java.util.Set;

import GameLogic.Block;
import GameLogic.Game;
import GameLogic.GameImpl;
import level.Levels;
import movements.Movements;
import movements.MovementsImpl;
import pair.Pair;
import sound.Sound;
import sound.SoundImpl;
import speed.Speed;
import speed.SpeedImpl;

/**
 * This class tests methods of class Speed. In the test I need an instance of
 * ControllerManager to create class PlayController. ControllerManager start the
 * GUI of the play, so when the test is run it create the play GUI.
 */
public class TestSpeed {
    private static final int PAUSE = 1000;
    private static final int TOP = 18;
    // J piece
    private static final Set<Pair<Integer, Integer>> COORDINATES_J = new HashSet<>();
    static {
        COORDINATES_J.add(new Pair<>(1, 0));
        COORDINATES_J.add(new Pair<>(1, 1));
        COORDINATES_J.add(new Pair<>(1, 2));
        COORDINATES_J.add(new Pair<>(0, 2));
    }
  //TODO
    Sound sound = new SoundImpl();
    private final Game game = new GameImpl(Levels.LEVEL_1, Optional.empty(), this.sound);
    private final Movements mov = new MovementsImpl(this.game);
    private final Speed speed = new SpeedImpl(this.game, this.mov);
    private final Block piece = this.game.getCurrent();

    /**
     * Tests the method for instant positioning. So the piece must have a top equals to 18.
     */
    @org.junit.Test
    public void testInstantPositioning() {
        //I set the coordinates of a proper piece to be sure of the top value
        this.game.getCurrent().setCoordinates(COORDINATES_J);
        this.speed.istantPositioning();
        assertEquals(TOP, this.game.getCurrent().getTop());
        assertEquals(this.piece, this.game.getCurrent());
    }

    /**
     * Tests the method to initialize the quantity of milliseconds (pause).
     */
    @org.junit.Test
    public void testInitPause() {
        this.speed.setSpeedToCurrentLevelSpeed();
        assertEquals(PAUSE, this.speed.getPause());
    }

    /**
     * Tests the method for the accelerated speed.
     */
    @org.junit.Test
    public void testAcceleratedSpeed() {
        this.speed.acceleratedSpeed();
        assertEquals(Speed.ACCELERATED_SPEED, this.speed.getPause());
        this.speed.setSpeedToCurrentLevelSpeed();
    }
}
