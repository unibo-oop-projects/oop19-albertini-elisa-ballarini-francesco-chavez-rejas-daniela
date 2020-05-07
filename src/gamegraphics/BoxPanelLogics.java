package gamegraphics;

import java.awt.Graphics;

public interface BoxPanelLogics extends GridPanelLogics {
    /**
     * Draws a piece by the given set of coordinates and color
     * 
     * @param g (Graphics)
     */
    public void drawPiece(Graphics g);
}
