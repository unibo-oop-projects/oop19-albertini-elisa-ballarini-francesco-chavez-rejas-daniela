package GameLogic;

import java.awt.Color;
import java.util.Set;
import java.util.Map;
import pair.Pair;

public interface Board {
	
	/**
	 * This static variable is the length of the columns
	 */
	final static int colLength = 20;
	
	/**
	 * This static variable is the length of the rows
	 */
	final static int rowLength = 10;
	
	/**
	 * @return the length of the columns
	 */
	int getColSize();
	
	/**
	 * @return the length of the rows
	 */
	int getRowSize();
	
	/*
	 * This method saves the coordinates of the current on the board as a new obstacle
	 */
	void placePiece();
	
	/**
	 * This method clears
	 */
	void cancelCompleteLines();
	
	/**
	 * This method clears the 
	 * @param lines
	 */
	void cancelGivenLines(Set<Integer> lines);
	
	Map<Pair<Integer, Integer>, Color> getBoard();
	
	void findRowsCompleted();
	
	/**
	 * This method 
	 */
	void updateField();
	
	int countEliminatedRows();
	
}
