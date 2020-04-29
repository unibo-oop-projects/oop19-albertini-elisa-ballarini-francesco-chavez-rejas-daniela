package gameGraphics;

import java.awt.Color;
import java.awt.Graphics;
import java.util.Map;
import java.util.Set;

import pair.Pair;

public interface TetrisPanelLogics extends GridPanelLogics {
	/**
     * Draws the Board (the Map containing all the already fallen pieces)
     * 
     * @param g (Graphics)
     */
	public void drawBoard(Graphics g);
	
	/**
     * Draws the Projection of the falling Piece
     * 
     * @param g (Graphics)
     */
	public void drawProjection(Graphics g);
	
	/**
     * Gets the Board (the Map containing all the already fallen pieces)
     * 
     * @return board (Map of Pair<Integer,Integer> as keys and Color as values)
     */
	public Map<Pair<Integer,Integer>,Color> getBoard();
	
	/**
     * Gets the set of the Projection
     * 
     * @return projectionPiete (Set of Pair<Integer,Integer> of the projection)
     */
	public Set<Pair<Integer,Integer>> getProjectionPiece();
	
	/**
     * Gets the Color of the Projection
     * 
     * @return color (of the projection)
     */
	public Color getProjectionColor();
	
	/**
     * Sets the Board (the Map containing all the already fallen pieces)
     * 
     * @param board (Map of Pair<Integer,Integer> as keys and Color as values)
     */
	public void setBoard(Map<Pair<Integer,Integer>,Color> board);
	
	/**
     * Sets the Set for the Projection of the falling Piece
     * 
     * @param projectionPiete (Set of Pair<Integer,Integer> of the projection)
     */
	public void setProjection(Set<Pair<Integer,Integer>> projectionPiece);
	
	/**
     * Sets the Color for the Projection of the falling Piece
     * 
     * @param color (of the projection)
     */
	public void setProjectionColor(Color projectionColor);
}
