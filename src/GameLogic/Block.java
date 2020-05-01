package GameLogic;

import java.util.Set;
import pair.Pair;
import java.awt.Color;

public interface Block {
	
	final static int matrixDimension = 4;

	Set<Pair<Integer, Integer>> getCoordinates();

	Set<Pair<Integer, Integer>> getPosition();

	void setTop(int top);

	void setLeft(int top);

	void setCenter(Pair<Integer, Integer> center);

	void setCoordinates(Set<Pair<Integer, Integer>> coordinates);

	Pair<Integer, Integer> getCenter();

	int getTop();

	int getLeft();

	Color getColor();
	
	Type getType();
	
	void resetPiece();

	Block clone();

}
