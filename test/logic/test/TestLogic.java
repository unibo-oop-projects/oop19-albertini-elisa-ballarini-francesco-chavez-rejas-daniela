package logic.test;

import static org.junit.Assert.assertEquals;

import java.util.HashSet;
import java.util.Optional;
import java.util.Set;

import gamelogic.Board;
import gamelogic.Game;
import gamelogic.GameImpl;
import gamelogic.HoldBox;
import gamelogic.HoldBoxImpl;
import gamelogic.Score;
import gamelogic.ScoreImpl;
import level.Levels;
import pair.Pair;
import piece.Block;
import piece.Type;

public class TestLogic {
	private final Game game = new GameImpl(Levels.LEVEL_1, Optional.empty(), null);
	private final Score score = this.game.getScore();
	private final HoldBox holdBox = this.game.getHoldBox();
	private final Board board = this.game.getBoard();
	
	/**
	 * Tests the increment of the score with 1, 2, 3 or 4 lines eliminated
	 */
	@org.junit.Test
	public void testScore() {
		this.score.addPoints(1);
		assertEquals(10, this.score.getScore());
		this.score.addPoints(2);
		assertEquals(40, this.score.getScore());
		this.score.addPoints(3);
		assertEquals(100, this.score.getScore());
		this.score.addPoints(4);
		assertEquals(200, this.score.getScore());
		assertEquals(Levels.LEVEL_2, this.score.getLevel());
		this.score.addPoints(16);
		assertEquals(1560, this.score.getScore());
		assertEquals(Levels.LEVEL_10, this.score.getLevel());
		this.score.addPoints(4);
		assertEquals(1660, this.score.getScore());
		assertEquals(Levels.LEVEL_10, this.score.getLevel());
	}
	
	@org.junit.Test
	public void testHoldBox() {
		assertEquals(false, this.holdBox.isHolding());
		assertEquals(true, this.holdBox.canHold());
		Type test1 = this.game.getCurrent().getType();
		this.game.hold();
		Type test2 = this.game.getCurrent().getType();
		assertEquals(true, this.holdBox.isHolding());
		assertEquals(false, this.holdBox.canHold());
		this.holdBox.setCanHold(true);
		this.game.hold();
		assertEquals(test1, this.game.getCurrent().getType());
		this.holdBox.setCanHold(true);
		this.game.hold();
		assertEquals(test2, this.game.getCurrent().getType());
		assertEquals(true, this.holdBox.isHolding());
		assertEquals(false, this.holdBox.canHold());
	}
	
	@org.junit.Test
	public void testBoard() {
		
	}
	
}
