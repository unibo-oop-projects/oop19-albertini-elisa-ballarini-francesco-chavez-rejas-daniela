package gamegraphics;

/**
 * Logics Class for the BoxPanel.
 */
public class BoxPanelLogicsImpl extends GridPanelLogicsImpl implements BoxPanelLogics {
    public BoxPanelLogicsImpl(final int width, final int height, final int rows, final int cols) {
        super(width, height, rows, cols);
        this.lowerDimensions();
    }

    @Override
    public final void lowerDimensions() {
        // Makes width and height slightly lower
        this.width = this.width - (this.width / 10);
        this.height = this.height - (this.height / 10);
        this.cancelProtrusion();
        this.boxHeight = this.height / this.rows;
        this.boxWidth = this.width / this.cols;
    }
}
