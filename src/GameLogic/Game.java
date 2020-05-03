package GameLogic;

import java.util.Set;
import pair.Pair;

public interface Game {

	Block getCurrent();

	Block getNext();

	boolean isOver();

	boolean hold();

	void placePiece();

	boolean isLegalPosition(Set<Pair<Integer, Integer>> piece);
	
	boolean isCurrentLegal();
	
	Board getBoard();
	
	Score getScore();

}
