package GameLogic;

import java.awt.Color;
import java.util.Map;

import pair.Pair;

public interface Board {
	
	final static int colLength = 20;
	
	final static int rowLength = 10;
	
	int getColSize();
	
	int getRowSize();
	
	void placePiece();
	
	void cancelLines();
	
	Map<Pair<Integer, Integer>, Color> getBoard();
	
	void findRowsCompleted();
	
	void updateField();
	
	int countEliminatedRows();
	
}
