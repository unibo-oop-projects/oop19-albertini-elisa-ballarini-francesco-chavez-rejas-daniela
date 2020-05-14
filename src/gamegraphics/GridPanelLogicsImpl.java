package gamegraphics;

import java.awt.Color;
import java.awt.Graphics;
import java.util.HashSet;
import java.util.Set;
import pair.Pair;

/**
 * Logics Class for the GridPanel.
 */
public class GridPanelLogicsImpl implements GridPanelLogics {
    protected int height, width;
    protected int rows, cols;
    protected int boxHeight, boxWidth;
    private Set<Pair<Integer, Integer>> piece;
    private Color color;

    public GridPanelLogicsImpl(final int width, final int height, final int rows, final int cols) {
        this.width = width;
        this.height = height;
        this.rows = rows;
        this.cols = cols;
        this.boxHeight = this.height / this.rows;
        this.boxWidth = this.width / this.cols;

        this.piece = new HashSet<Pair<Integer, Integer>>();
        this.color = null;
        this.cancelProtrusion();
    }

    @Override
    public final void paintLines(final Graphics g) {
        for (int i = 0; i <= this.rows; i++) { // Draws the game rows
            g.drawLine(0, i * this.boxHeight, this.width, i * this.boxHeight);
        }

        for (int i = 0; i <= this.cols; i++) { // Draws the game columns
            g.drawLine(i * this.boxWidth, 0, i * this.boxWidth, this.height);
        }
    }

    @Override
    public final void cancelProtrusion() {
        while (this.width % this.cols != 0) {
            this.width = this.width - 1;
        }
        while (this.height % this.rows != 0) {
            this.height = this.height - 1;
        }
    }

    @Override
    public final void fillBlock(final int x, final int y, final Color color, final Graphics g) {
        g.setColor(color);
        g.fillRect((y) * this.boxWidth + 1, // +1 and -1 are used to avoid coloring the lines
                (x) * this.boxHeight + 1, this.boxWidth - 1, this.boxHeight - 1);
    }

    @Override
    public final void drawPiece(final Graphics g) {
        // It draws the piece
        for (final Pair<Integer, Integer> coordinate : this.getPiece()) {
            this.fillBlock(coordinate.getX(), coordinate.getY(), this.getColor(), g);
        }
    }

    @Override
    public final Color getColor() {
        return this.color;
    }

    @Override
    public final void setColor(final Color color) {
        this.color = color;
    }

    @Override
    public final Set<Pair<Integer, Integer>> getPiece() {
        return this.piece;
    }

    @Override
    public final void setPiece(final Set<Pair<Integer, Integer>> piece) {
        this.piece = piece;
    }
}
