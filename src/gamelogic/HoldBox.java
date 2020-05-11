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
	
	
	void setCanHold(boolean bool);
	
	void firstHold();
	
}
