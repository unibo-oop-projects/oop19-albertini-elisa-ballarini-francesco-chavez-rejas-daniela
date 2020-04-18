package preview;

import GameLogic.*;

/**
 * this interface models the builder for the object Preview
 * 
 * @author Elisa Albertini
 *
 */
public interface PreviewBuilder {

	/**
	 * Sets the game, which is mandatory
	 */
	PreviewBuilder setGame(Game game);

	/**
	 * If everything is set, it build the object Movements
	 */
	Preview builder();
}
