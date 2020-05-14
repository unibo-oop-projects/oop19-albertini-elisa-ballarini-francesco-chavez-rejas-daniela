package gamegraphics;

import java.awt.Color;
import java.awt.Graphics;
import java.util.Set;
import pair.Pair;

/**
 * Interface for the Logics for the GridPanel.
 *
 */
public interface GridPanelLogics {
    /** 
     * Creates all the lines.
     * 
     * @param g (Graphics)
     */
    void paintLines(Graphics g);

    /**
     * Slightly changes the width or the height in order to make them divisible by
     * columns and rows respectively.
     * 
     */
    void cancelProtrusion();

    /**
     * Fills the block (x,y) with the color (color).
     * 
     * @param x
     * @param y
     * @param color
     * @param g     (Graphics)
     */
    void fillBlock(int x, int y, Color color, Graphics g);

    /**
     * Draws the saved Piece.
     * 
     * @param g (Graphics)
     */
    void drawPiece(Graphics g);

    /**
     * Gets the Color of the current piece (null if no piece).
     * 
     * @return Color
     */
    Color getColor();

    /**
     * Sets the Color of the current piece (null if no piece).
     * 
     * @param color
     */
    void setColor(Color color);

    /**
     * Gets the Set of the current piece (empty if no piece).
     * 
     * @return Set<Pair<Integer,Integer>>
     */
    Set<Pair<Integer, Integer>> getPiece();

    /**
     * Sets the Set of the current piece (empty if no piece).
     * 
     * @param piece
     */
    void setPiece(Set<Pair<Integer, Integer>> piece);

    Pair<Integer, Integer> getSize();

    void setSize(Pair<Integer, Integer> size);

    Pair<Integer, Integer> getnLines();

    void setnLines(Pair<Integer, Integer> nLines);

    Pair<Integer, Integer> getBoxSize();

    void setBoxSize(Pair<Integer, Integer> boxSize);
}
