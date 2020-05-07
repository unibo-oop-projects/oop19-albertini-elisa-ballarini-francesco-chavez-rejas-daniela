package gamegraphics;

import java.awt.Color;
import java.awt.Graphics;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import pair.Pair;

/**
 * Logics for the TetrisPanel
 */
public class TetrisPanelLogicsImpl extends BoxPanelLogicsImpl implements TetrisPanelLogics {
    private Map<Pair<Integer, Integer>, Color> board;
    private Set<Pair<Integer, Integer>> projectionPiece;
    private Color projectionColor;

    public TetrisPanelLogicsImpl(final int width, final int height, final int rows, final int cols) {
        super(width, height, rows, cols);

        this.board = new HashMap<Pair<Integer, Integer>, Color>();
        this.projectionPiece = new HashSet<Pair<Integer, Integer>>();
        this.projectionColor = null;
    }

    @Override
    public void drawBoard(final Graphics g) {
        for (final Pair<Integer, Integer> coordinate : this.getBoard().keySet()) {
            this.fillBlock(coordinate.getX(), coordinate.getY(), this.getBoard().get(coordinate), g);
        }
    }

    @Override
    public void drawProjection(final Graphics g) {
        for (final Pair<Integer, Integer> coordinate : this.getProjectionPiece()) {
            this.fillBlock(coordinate.getX(), coordinate.getY(), this.getProjectionColor(), g);
        }
    }

    @Override
    public Map<Pair<Integer, Integer>, Color> getBoard() {
        return this.board;
    }

    @Override
    public Set<Pair<Integer, Integer>> getProjectionPiece() {
        return this.projectionPiece;
    }

    @Override
    public Color getProjectionColor() {
        return this.projectionColor;
    }

    @Override
    public void setBoard(final Map<Pair<Integer, Integer>, Color> board) {
        this.board = board;
    }

    @Override
    public void setProjection(final Set<Pair<Integer, Integer>> projectionPiece) {
        this.projectionPiece = projectionPiece;
    }

    @Override
    public void setProjectionColor(final Color projectionColor) {
        this.projectionColor = projectionColor;
    }
}
