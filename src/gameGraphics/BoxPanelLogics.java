package gameGraphics;

import java.awt.Color;
import java.awt.Graphics;
import java.util.Set;
import pair.Pair;

public interface BoxPanelLogics extends GridPanelLogics {
	/**
     * Deletes the drawn piece
     * 
     * @param g (Graphics)
     */
	public void deletePiece(Graphics g);

	/**
     * Draws a piece by the given set of coordinates and color
     * 
     * @param coordinates (Set of Pair<int,int> containing the coordinates to draw)
     * @param c (Color)
     * @param g (Graphics)
     */
	public void drawPiece(Set<Pair<Integer,Integer>> coordinates, Color c,Graphics g);
}
