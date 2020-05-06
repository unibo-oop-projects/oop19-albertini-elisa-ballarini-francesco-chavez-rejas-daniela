package projection;

import java.awt.*;
import java.util.*;
import pair.*;
import playController.*;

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
	private final Set<Pair<Integer, Integer>> calculateEffectiveCoordinates(final int top) {
		final Set<Pair<Integer, Integer>> newCoordinates = new HashSet<>();
		this.playController.getGame().getCurrent().getCoordinates().forEach(coord -> newCoordinates.add(
				new Pair<>(coord.getX() + top, coord.getY() + this.playController.getGame().getCurrent().getLeft())));
		return newCoordinates;
	}

	@Override
	public final Set<Pair<Integer, Integer>> newProjection() {
		if (this.isEnabled) {
			this.top = this.playController.getGame().getCurrent().getTop();
			//calculate the right top
			while (this.playController.getGame().isLegalPosition(this.calculateEffectiveCoordinates(this.top + 1)))
				this.top = this.top + 1;
			return this.calculateEffectiveCoordinates(this.top);
		} else
			return new HashSet<>();
	}

	@Override
	public final Color getColor() {
		return new Color(this.playController.getGame().getCurrent().getColor().getRed(),
				this.playController.getGame().getCurrent().getColor().getGreen(),
				this.playController.getGame().getCurrent().getColor().getBlue(), transparency);
	}

	@Override
	public void setEnable(boolean isEnabled) {
		this.isEnabled = isEnabled;
	}

	@Override
	public boolean isEnabled() {
		return this.isEnabled;
	}
}
