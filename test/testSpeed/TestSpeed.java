package testSpeed;

import static org.junit.Assert.*;

import java.util.*;
import controllerManager.*;
import pair.*;
import playController.*;
import speed.Speed;

/**
 * This class tests methods of class Speed, but I can't test the instant
 * positioning because it depends completely from the board, and it uses a
 * method from class movements (test in TestMovements)
 * 
 * @author Elisa Albertini
 *
 */
public class TestSpeed {

	private final static Set<Pair<Integer, Integer>> aspected_coordinates = new HashSet<>();
	static {
		aspected_coordinates.add(new Pair<>(1, 0));
		aspected_coordinates.add(new Pair<>(1, 1));
		aspected_coordinates.add(new Pair<>(1, 2));
		aspected_coordinates.add(new Pair<>(0, 2));
	}
	private final int pause = 1000;
	private final ControllerManager controller = new ControllerManagerImpl();
	private final PlayController play = new PlayControllerImpl(this.controller);

	/**
	 * Test the method to initialize the quantity of milliseconds (pause)
	 */
	@org.junit.Test
	public void testInitPause() {
		this.play.getSpeed().initPause();
		assertEquals(this.pause, this.play.getSpeed().getPause());
	}

	/**
	 * Test the method for the accelerated speed
	 */
	@org.junit.Test
	public void testAcceleratedSpeed() {
		this.play.getSpeed().acceleratedSpeed();
		assertEquals(Speed.ACCELERATED_SPEED, this.play.getSpeed().getPause());
		this.play.getSpeed().initPause();
	}
}
