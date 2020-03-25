package GameLogic;

import java.util.Map;
import java.util.Set;
import java.awt.Color;

public interface Block {

	public Set<Pair<Integer, Integer>> getPosition();

	public Map<Pair<Integer, Integer>, Color> getPiece();
	
	public void setTop(int top);
	
	public void setLeft(int top);
	
	public int getTop();
	
	public int getLeft();

//	public void setPosition();

}
