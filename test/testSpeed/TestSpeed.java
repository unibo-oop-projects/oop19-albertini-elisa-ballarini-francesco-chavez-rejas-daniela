package testSpeed;

import static org.junit.Assert.assertEquals;

import java.util.HashSet;
import java.util.Optional;
import java.util.Set;

import GameLogic.Block;
import GameLogic.BlockImpl;
import GameLogic.Game;
import GameLogic.GameImpl;
import GameLogic.Type;
import movements.Movements;
import movements.MovementsBuilder;
import movements.MovementsBuilderImpl;
import pair.Pair;
import speed.*;

public class TestSpeed {

	private final static int ISTANT_POSITIONING = 0;
	private final static int LOWER_BOUND = 100;
	private final static int DECREASE = 5;
	private final static int ACCELERATED_PAUSE = 200;
	private final static int aspected_left = 0;
	private final static int aspected_top = 0;
	private final static Set<Pair<Integer, Integer>> aspected_coordinates = new HashSet<>();
	static {
		aspected_coordinates.add(new Pair<>(1, 0));
		aspected_coordinates.add(new Pair<>(1, 1));
		aspected_coordinates.add(new Pair<>(1, 2));
		aspected_coordinates.add(new Pair<>(0, 2));
	}
	private final int pause = 1500;
	private final SpeedBuilder Initspeed = new SpeedBuilderImpl();
	private final Speed speed = this.Initspeed.setPause(this.pause).build();
	/*private final Game game = new GameImpl();
	private final Block piece = new BlockImpl(Type.L, Optional.empty(), Optional.empty(), Optional.empty());
	private final MovementsBuilder movementToBuild = new MovementsBuilderImpl();
	private final Movements movement = movementToBuild.setPiece(this.piece).setGame(this.game).build();*/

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
