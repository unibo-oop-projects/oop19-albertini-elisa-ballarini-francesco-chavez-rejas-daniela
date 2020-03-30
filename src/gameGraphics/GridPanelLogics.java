package gameGraphics;

import java.awt.Color;
import java.awt.Graphics;

public interface GridPanelLogics {
	/**
     * Slightly changes the width or the height in order to make them divisible by columns and rows respectively	
     * 
     */
	public void cancelProtrusion();
	
	/**
     * Fills the block (x,y) with the color (color)
     * 
     * @param x
     * @param y
     * @param color
     * @param g (Graphics)
     */
	public void fillBlock(int x, int y, Color color, Graphics g);
	
	/**
     * Unfills the block (x,y)
     * 
     * @param x
     * @param y
     * @param g (Graphics)
     */
	public void unfillBlock(int x, int y, Graphics g);
	
	/**
     * Creates all the lines
     * 
     * @param g (Graphics)
     */
	public void paintLines(Graphics g);
}
