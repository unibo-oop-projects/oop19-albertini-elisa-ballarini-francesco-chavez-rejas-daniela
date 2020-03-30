package GameLogic;

import java.util.Map;
import java.util.Set;

import pair.Pair;

import java.awt.Color;

public interface Game {

	public void placePiece();

	public boolean isLegalPosition(Set<Pair<Integer, Integer>> currentPiece);

	public Map<Pair<Integer, Integer>, Color> getBoard();

	public int getLines();
	
	public Block getCurrent();
	
	public Block getNext();
	
	public void holdPiece();
	
	public int getXSize();
	
	public int getYSize();
	
	public int getScore();
	
	public boolean isOver();

	public void linesCompleted(Set<Pair<Integer, Integer>> newBlocks);

}
