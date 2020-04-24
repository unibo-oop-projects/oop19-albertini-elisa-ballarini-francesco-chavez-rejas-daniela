package testSpeed;

import static org.junit.Assert.*;

import java.util.*;
import controllerManager.*;
import pair.*;
import playController.*;

public class TestSpeed {

	//private final static int ISTANT_POSITIONING = 0;
	//private final static int LOWER_BOUND = 100;
	//private final static int DECREASE = 5;
	private final static int ACCELERATED_PAUSE = 200;
	//private final static int aspected_left = 0;
	//private final static int aspected_top = 0;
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
		assertEquals(ACCELERATED_PAUSE, this.play.getSpeed().getPause());
		this.play.getSpeed().initPause();
	}

	/**
	 * Test the method for the instant positioning
	 */
	/*@org.junit.Test
	public void testInstantPositioning() {
		this.speed.istantPositioning(this.movement);
		assertEquals(aspected_left, this.game.getCurrent().getLeft());
		assertEquals(aspected_top, this.game.getCurrent().getTop());
		assertEquals(aspected_coordinates, this.game.getCurrent().getCoordinates());
		this.speed.initPause();
	}*/

	/**
	 * Test the method for level up
	 */
	/*@org.junit.Test
	public void testLevelUp() {
		this.play.getSpeed().levelUp();
		this.play.getSpeed().initPause();
		assertEquals(this.pause - DECREASE, this.play.getSpeed().getPause());
		this.play.getSpeed().initPause();
	}*/

	/**
	 * Test the control of the method levelUp (pause can't be lower then a certain
	 * lower bound)
	 */
	/*@org.junit.Test
	public void testCannotLevelUp() {
		int testPause = this.pause;
		
		while (this.play.getSpeed().getPause() > LOWER_BOUND) {
			this.play.getSpeed().levelUp();
			testPause = testPause - DECREASE;
			this.play.getSpeed().initPause();
		}
		
		this.play.getSpeed().levelUp();
		this.play.getSpeed().levelUp();
		this.play.getSpeed().levelUp();
		this.play.getSpeed().initPause();
		assertEquals(testPause, this.play.getSpeed().getPause());
		this.play.getSpeed().initPause();
	}*/

}
