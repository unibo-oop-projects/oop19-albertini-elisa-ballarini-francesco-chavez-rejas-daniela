package GameLogic;

import java.util.Set;
import pair.Pair;

public interface Game {

	Block getCurrent();

	Block getNext();

	boolean isOver();

	void hold();

	void placePiece();

	boolean isLegalPosition(Set<Pair<Integer, Integer>> piece);
	
	boolean isCurrentLegal();
	
	int getLevel();
	
	HoldBox getHoldBox();
	
	Board getBoard();
	
	Score getScore();

}
