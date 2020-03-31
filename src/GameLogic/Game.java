package GameLogic;

import java.util.Map;
import pair.Pair;
import java.awt.Color;

public interface Game {

	public Map<Pair<Integer, Integer>, Color> getBoard();

	public Block getCurrent();

	public Block getNext();

	public int getXSize();

	public int getYSize();

	public int getScore();

	public boolean isOver();

	public void hold();

	public void placePiece();

	public boolean isLegalPosition();

}
