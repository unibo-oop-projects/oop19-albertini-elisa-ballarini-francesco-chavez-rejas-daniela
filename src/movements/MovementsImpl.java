package movements;

import GameLogic.Block;
import GameLogic.Game;

/**
 * @author Elisa Albertini
 * 
 *         This class implements the interface "Movements" extending the class
 *         MovementsLogic
 */
public class MovementsImpl extends MovementsLogic implements Movements {

	public MovementsImpl(Block piece, Game game) {
		
		super(piece, game);
	}

	@Override
	public void rotateClockwise() {

		super.rotate(true);
	}

	@Override
	public void rotateCounterclockwise() {

		super.rotate(false);
	}

	@Override
	public void moveLeft() {

		super.move(-1);
	}

	@Override
	public void moveRight() {

		super.move(1);
	}

	@Override
	public boolean dropDown() {

		return super.dropDown();
	}

}
