package testSpeed;

import static org.junit.Assert.assertEquals;

import speed.*;

public class TestSpeed {

	private final static int ISTANT_POSITIONING = 0;
	private final static int LOWER_BOUND = 100;
	private final static int DECREASE = 5;
	private final static int ACCELERATED_PAUSE = 200;
	private final int pause = 1500;
	private final SpeedBuilder Initspeed = new SpeedBuilderImpl();
	private final Speed speed = this.Initspeed.setPause(this.pause).build();

	/**
	 * Test the method to initialize the quantity of milliseconds (pause)
	 */
	@org.junit.Test
	public void testInitPause() {
		this.speed.initPause();
		assertEquals(this.pause, speed.getPause());
	}

	/**
	 * Test the method for the accelerated speed
	 */
	@org.junit.Test
	public void testAcceleratedSpeed() {
		this.speed.acceleratedSpeed();
		assertEquals(ACCELERATED_PAUSE, this.speed.getPause());
		this.speed.initPause();
	}

	/**
	 * Test the method for the instant positioning
	 */
	@org.junit.Test
	public void testInstantPositioning() {
		this.speed.istantPositioning();
		assertEquals(ISTANT_POSITIONING, this.speed.getPause());
		this.speed.initPause();
	}

	/**
	 * Test the method for level up
	 */
	@org.junit.Test
	public void testLevelUp() {
		this.speed.levelUp();
		this.speed.initPause();
		assertEquals(this.pause - DECREASE, this.speed.getPause());
		this.speed.initPause();
	}

	/**
	 * Test the control of the method levelUp (pause can't be lower then a certain
	 * lower bound)
	 */
	@org.junit.Test
	public void testCannotLevelUp() {
		int testPause = this.pause;
		
		while (this.speed.getPause() > LOWER_BOUND) {
			this.speed.levelUp();
			testPause = testPause - DECREASE;
			this.speed.initPause();
		}
		
		this.speed.levelUp();
		this.speed.levelUp();
		this.speed.levelUp();
		this.speed.initPause();
		assertEquals(testPause, this.speed.getPause());
		this.speed.initPause();
	}

}
