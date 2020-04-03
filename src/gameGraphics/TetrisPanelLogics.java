package gameGraphics;

import java.awt.Color;
import java.awt.Graphics;
import java.util.Map;
import pair.Pair;

public interface TetrisPanelLogics extends GridPanelLogics {
	/**
     * Draws the Board (the Map containing all the already fallen pieces)
     * 
     * @param g (Graphics)
     */
	public void drawBoard(Graphics g);
	
	/**
     * Gets the Board (the Map containing all the already fallen pieces)
     * 
     * @return board (Map of Pair<Integer,Integer> as keys and Color as values)
     */
	public Map<Pair<Integer,Integer>,Color> getBoard();
	
	/**
     * Sets the Board (the Map containing all the already fallen pieces)
     * 
     * @param board (Map of Pair<Integer,Integer> as keys and Color as values)
     */
	public void setBoard(Map<Pair<Integer,Integer>,Color> board);
}
