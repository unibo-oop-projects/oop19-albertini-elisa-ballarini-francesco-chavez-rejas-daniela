package movements;

import GameLogic.*;

/**
 * this interface models the builder for the object Movements
 * 
 * @author Elisa Albertini
 *
 */
public interface MovementsBuilder {

	/**
	 * Sets the piece, which is mandatory
	 */
	MovementsBuilder setPiece(Block piece);

	/**
	 * Sets the game, which is mandatory
	 */
	MovementsBuilder setGame(Game game);

	/**
	 * If everything is set, it build the object Movements
	 */
	Movements build();
}
