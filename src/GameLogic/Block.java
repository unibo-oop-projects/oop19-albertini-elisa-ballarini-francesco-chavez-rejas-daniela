package GameLogic;

import java.util.Set;
import pair.Pair;
import java.awt.Color;

public interface Block {

	public Set<Pair<Integer, Integer>> getCoordinates();

	public Set<Pair<Integer, Integer>> getPiece();

	public void setTop(int top);

	public void setLeft(int top);

	public void setCenter(Pair<Integer, Integer> center);

	public void setCoordinates(Set<Pair<Integer, Integer>> coordinates);

	public Pair<Integer, Integer> getCenter();

	public int getTop();

	public int getLeft();

	public Color getColor();
	
	public Type getType();
	
	public void startingPosition();

//	public void setPosition();

}
