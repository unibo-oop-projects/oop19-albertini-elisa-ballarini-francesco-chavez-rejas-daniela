package projection;

import java.awt.Color;
import java.util.HashSet;
import java.util.Set;

import pair.Pair;
import playcontroller.PlayController;

/**
 * This class implements the interface Projection.
 */
public final class ProjectionImpl implements Projection {

    private final PlayController playController;
    private int top;
    private boolean isEnabled;

    public ProjectionImpl(final PlayController playController) {
        this.playController = playController;
        this.isEnabled = true;
    }

    /*
     * This method calculates the effective coordinates of the projection.
     */
    private Set<Pair<Integer, Integer>> calculateEffectiveCoordinates(final int top) {
        // set for new coordinates
        final Set<Pair<Integer, Integer>> newCoordinates = new HashSet<>();
        // calculate the new coordinates with the current left and the new speed
        this.playController.getGame().getCurrent().getCoordinates().forEach(coord -> newCoordinates.add(
                new Pair<>(coord.getX() + top, coord.getY() + this.playController.getGame().getCurrent().getLeft())));
        return newCoordinates;
    }

    @Override
    public Set<Pair<Integer, Integer>> newProjection() {
        if (this.isEnabled) {
            this.top = this.playController.getGame().getCurrent().getTop();
            // calculate the right top
            while (this.playController.getGame().isLegalPosition(this.calculateEffectiveCoordinates(this.top + 1))) {
                this.top = this.top + 1;
            }
            return this.calculateEffectiveCoordinates(this.top);
        } else {
            return new HashSet<>();
        }
    }

    @Override
    public Color getColor() {
        return new Color(this.playController.getGame().getCurrent().getColor().getRed(),
                this.playController.getGame().getCurrent().getColor().getGreen(),
                this.playController.getGame().getCurrent().getColor().getBlue(), TRANSPARENCY);
    }

    @Override
    public void setEnable(final boolean isEnabled) {
        this.isEnabled = isEnabled;
    }

    @Override
    public boolean isEnabled() {
        return this.isEnabled;
    }
}
