package projection;

import java.awt.*;
import java.util.*;

import GameLogic.Block;
import GameLogic.Game;
import pair.*;
import playController.*;

/**
 * This class implements the interface Projection.
 * 
 * @author Elisa Albertini
 *
 */
public final class ProjectionImpl implements Projection {

	private final PlayController playController;
	private int top;

	public ProjectionImpl(PlayController playController) {
		this.playController = playController;
		this.top = this.playController.getGame().getCurrent().getTop();
	}

	private Color copyColorAndModifyTransparence() {
		return new Color(this.playController.getGame().getCurrent().getColor().getRed(),
				this.playController.getGame().getCurrent().getColor().getGreen(),
				this.playController.getGame().getCurrent().getColor().getBlue(), transparency);
	}

	private Set<Pair<Integer, Integer>> calculateEffectiveCoordinates(final int top) {
		final Set<Pair<Integer, Integer>> newCoordinates = new HashSet<>();
		this.playController.getGame().getCurrent().getCoordinates().forEach(coord -> newCoordinates.add(
				new Pair<>(coord.getX() + top, coord.getY() + this.playController.getGame().getCurrent().getLeft())));
		return newCoordinates;
	}

	@Override
	public Set<Pair<Integer, Integer>> newProjection() {
		// this.initPreview();
		while (true) { // TODO//funzione di michele per vedere se posso ancora andare giù
			top = top + 1;
		}
		// TODO// forse le coordinate effettive vanno calcolate nella funzione di
		// controllo
		return this.calculateEffectiveCoordinates(top);
	}

	@Override
	public Color getColor() {
		return this.copyColorAndModifyTransparence();
	}
}
