package gamelogic;

import piece.Block;

public interface HoldBox {
	
	/**
	 * This method hold the current piece and returns the last hold one
	 * 
	 * @return the hold piece
	 */
	Block hold();

	/**
	 * @return true if a piece is hold, otherwise returns false
	 */
	boolean isHolding();
	
	/**
	 * @return true if the hold is available, otherwise returns false
	 */
	boolean canHold();
	
	/**
	 * This method sets the canHold flag
	 * 
	 * @param bool
	 */
	void setCanHold(boolean bool);
	
	/**
	 * This method is called only for the first hold, it holds the current piece and sets the next piece as new current
	 */
	void firstHold();
	
}
