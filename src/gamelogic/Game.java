package gamelogic;

import java.util.Set;

import piece.Block;
import pair.Pair;

public interface Game {

	Block getCurrent();

	Block getNext();

	boolean isOver();

	void hold();

	void placePiece();

	boolean isLegalPosition(Set<Pair<Integer, Integer>> piece);
	
	boolean isCurrentLegal();
	
	Board getBoard();
	
	Score getScore();
	
	HoldBox getHoldBox();

}
