package projection;

import java.awt.*;
import java.util.*;

import GameLogic.Block;
import GameLogic.Game;
import pair.*;
import playController.*;

/**
 * this class implements the interface PreviewBuilder and return the
 * implementation of Preview
 * 
 * @author Elisa Albertini
 *
 */
public final class ProjectionImpl implements Projection {
	private static final int transparency = 150;
	private final PlayController playController;
	private final Block piece;
	private final Game game;
	private int top;

	public ProjectionImpl(PlayController playController) {
		this.playController = playController;
		this.top = this.playController.getGame().getCurrent().getTop();
		this.piece = this.playController.getGame().getCurrent();
		this.game = this.playController.getGame();
	}

	private Color copyColorAndModifyTransparence() {
		return new Color(this.piece.getColor().getRed(),
				this.piece.getColor().getGreen(),
				this.piece.getColor().getBlue(), transparency);
	}

	private Set<Pair<Integer, Integer>> calculateEffectiveCoordinates(final int top) {
		final Set<Pair<Integer, Integer>> newCoordinates = new HashSet<>();
		this.piece.getCoordinates()
				.forEach(coord -> newCoordinates.add(new Pair<>(coord.getX() + top,
						coord.getY() + this.piece.getLeft())));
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
