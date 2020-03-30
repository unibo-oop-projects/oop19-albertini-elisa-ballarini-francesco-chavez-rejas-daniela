package GameLogic;

import java.util.Map;
import java.util.Set;
import java.awt.Color;

public interface Game {

	public void addBlocks();

	public boolean isLegalPosition(Set<Pair<Integer, Integer>> currentPiece);

	public Map<Pair<Integer, Integer>, Color> getBoard();

	public int getLines();
	
	public Block getCurrent();
	
	public Block getNext();

}
