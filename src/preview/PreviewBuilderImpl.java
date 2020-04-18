package preview;

import java.awt.*;
import java.util.*;

import GameLogic.*;
import pair.*;

/**
 * this class implements the interface PreviewBuilder and return the
 * implementation of Preview
 * 
 * @author Elisa Albertini
 *
 */
public final class PreviewBuilderImpl implements PreviewBuilder {
	private static final int transparency = 150;
	private Game game;
	private boolean isGame = false;
	private boolean isBuilt = false;

	private static void check(boolean bool) {
		if (!bool)
			throw new IllegalStateException();
	}

	@Override
	public PreviewBuilder setGame(Game game) {
		check(!this.isBuilt);
		this.game = game;
		this.isGame = true;
		return this;
	}

	@Override
	public Preview builder() {
		check(this.isGame);
		check(!this.isBuilt);
		this.isBuilt = true;

		return new Preview() {
			private Set<Pair<Integer, Integer>> coordinates = new HashSet<>();
			private int left;
			private int top;
			private Color color;

			private void initPreview() {
				this.left = game.getCurrent().getLeft();
				this.top = game.getCurrent().getTop();
				this.coordinates.addAll(game.getCurrent().getCoordinates());
				this.color = this.copyColorAndModifyTransparence();
			}

			private Color copyColorAndModifyTransparence() {
				int RGB = 0;
				return new Color(game.getCurrent().getColor().getRed(), game.getCurrent().getColor().getGreen(),
						game.getCurrent().getColor().getBlue(), transparency);
			}

			private Set<Pair<Integer, Integer>> calculateEffectiveCoordinates() {
				Set<Pair<Integer, Integer>> newCoordinates = new HashSet<>();
				coordinates.forEach(
						coord -> newCoordinates.add(new Pair<>(coord.getX() + this.top, coord.getY() + this.left)));
				return newCoordinates;
			}

			@Override
			public Set<Pair<Integer, Integer>> newPreview() {
				this.initPreview();
				while (/* game */true/*
										 * la funzione per ricalcolare le coordinate va richiamata nella funzione di
										 * Michele
										 */) {
					top = top + 1;
				}
				return this.calculateEffectiveCoordinates();
			}

			@Override
			public Color getColor() {
				return this.color;
			}

		};
	}
}
