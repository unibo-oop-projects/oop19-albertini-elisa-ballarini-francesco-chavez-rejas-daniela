package preview;

import java.awt.*;
import java.util.*;
import pair.*;
import playController.*;

/**
 * this class implements the interface PreviewBuilder and return the
 * implementation of Preview
 * 
 * @author Elisa Albertini
 *
 */
public final class PreviewImpl implements Preview {
	private static final int transparency = 150;
	private PlayController playController;
	private Set<Pair<Integer, Integer>> coordinates = new HashSet<>();
	private int left;
	private int top;
	private Color color;

	public PreviewImpl(PlayController playController) {
		this.playController = playController;
	}

	private void initPreview() {
		this.left = this.playController.getGame().getCurrent().getLeft();
		this.top = this.playController.getGame().getCurrent().getTop();
		this.coordinates.addAll(this.playController.getGame().getCurrent().getCoordinates());
		this.color = this.copyColorAndModifyTransparence();
	}

	private Color copyColorAndModifyTransparence() {
		int RGB = 0;
		return new Color(this.playController.getGame().getCurrent().getColor().getRed(),
				this.playController.getGame().getCurrent().getColor().getGreen(),
				this.playController.getGame().getCurrent().getColor().getBlue(), transparency);
	}

	private Set<Pair<Integer, Integer>> calculateEffectiveCoordinates() {
		Set<Pair<Integer, Integer>> newCoordinates = new HashSet<>();
		coordinates.forEach(coord -> newCoordinates.add(new Pair<>(coord.getX() + this.top, coord.getY() + this.left)));
		return newCoordinates;
	}

	@Override
	public Set<Pair<Integer, Integer>> newPreview() {
		this.initPreview();
		while (true) { //TODO//funzione di michele per vedere se posso ancora andare giù
			top = top + 1;
		}
		return this.calculateEffectiveCoordinates();
	}

	@Override
	public Color getColor() {
		return this.color;
	}
}
