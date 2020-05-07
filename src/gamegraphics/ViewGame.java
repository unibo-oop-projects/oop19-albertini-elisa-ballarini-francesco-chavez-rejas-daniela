package gamegraphics;

import java.awt.Color;
import java.util.Map;
import java.util.Set;
import pair.Pair;
import view.View;

public interface ViewGame extends View {
    /**
     * Opens the Pause Menu and waits until it closes
     * 
     */
    void pauseMenu();

    /**
     * Opens the GameOver Menu and waits until it closes
     * 
     */
    void gameOverMenu(int score);

    /**
     * Sets the Score of the Score Label
     * 
     * @param score (integer of the score)
     */
    void setScore(int score);

    /**
     * Gets the TetrisPanel Panel
     * 
     */
    TetrisPanel getTetrisPanel();

    /**
     * Gets the Holdbox Panel
     * 
     */
    BoxPanel getHoldbox();

    /**
     * Gets the Preview Panel
     * 
     */
    BoxPanel getPreview();

    /**
     * Draws the Piece on the main grid
     * 
     * @param piece (Set of Pair<Integer,Integer)
     * @param color (Color of the piece)
     */
    void drawPiece(Set<Pair<Integer, Integer>> piece, Color color);

    /**
     * Draws the Projection of the Piece on the main grid
     * 
     * @param piece (Set of Pair<Integer,Integer)
     * @param color (Color of the projection)
     */
    void drawProjection(Set<Pair<Integer, Integer>> piece, Color color);

    /**
     * Draws the board on the main grid
     * 
     * @param board (Map of Pair<Integer,Integer> (keys) and Color (values)
     */
    void drawBoard(Map<Pair<Integer, Integer>, Color> board);

    /**
     * Draws the Piece on the Holdbox
     * 
     * @param piece (Set of Pair<Integer,Integer)
     * @param color (Color of the piece)
     */
    void drawHoldbox(Set<Pair<Integer, Integer>> piece, Color color);

    /**
     * Draws the Piece on the Preview Box
     * 
     * @param piece (Set of Pair<Integer,Integer)
     * @param color (Color of the piece)
     */
    void drawPreview(Set<Pair<Integer, Integer>> piece, Color color);
}