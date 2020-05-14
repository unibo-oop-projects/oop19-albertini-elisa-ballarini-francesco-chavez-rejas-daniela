package gamegraphics;

import java.awt.Graphics;
import javax.swing.JPanel;

/**
 * Special GridPanel used for the main game grid.
 */
public class TetrisPanel extends JPanel {
    private static final long serialVersionUID = 8660098482297818678L;
    private TetrisPanelLogics logics;

    public TetrisPanel(final int width, final int height, final int rows, final int cols) {
        this.logics = new TetrisPanelLogicsImpl(width, height, rows, cols);
    }

    @Override
    public final void paint(final Graphics g) { // Paint Method that gets called with repaint()
        super.paint(g);

        this.logics.paintLines(g);

        this.logics.drawPiece(g); // Draws the falling piece, then the projection, then the rest of the board
        this.logics.drawProjection(g);
        this.logics.drawBoard(g);
    }

    public final TetrisPanelLogics getLogics() {
        return this.logics;
    }

    public final void setLogics(final TetrisPanelLogics logics) {
        this.logics = logics;
    }
}
