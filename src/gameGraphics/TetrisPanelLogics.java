package gameGraphics;

import java.awt.Color;
import java.awt.Graphics;
import java.util.Map;
import java.util.Set;
import pair.Pair;

public interface TetrisPanelLogics extends GridPanelLogics {
	/**
     * To be used when a line gets deleted, redraws all the game grid from a map
     * 
     * @param drawGrid (Map of Pair<int,int> and Color, for each coordinate in associates its respective color)
     * @param g (Graphics)
     */
	public void drawFromMap(Map<Pair<Integer,Integer>,Color> drawGrid, Graphics g);
	
	/**
     * Draws the falling block
     * 
     * @param coordinates (Set of Pair<int,int> containing the coordinates to draw)
     * @param color
     * @param g (Graphics)
     */
	public void drawBlock(Set<Pair<Integer,Integer>> coordinates, Color c, Graphics g);

	/**
     * Erases the current block
     * 
     * @param g (Graphics)
     */
	public void erase(Graphics g);

}
