package GameLogic;

import java.util.HashSet;
import java.util.Optional;
import java.util.Set;
import pair.Pair;
import java.awt.Color;
import java.io.Serializable;

public class BlockImpl implements Block, Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 6126742313682778126L;
	private final static int fieldX = 10;
	private Set<Pair<Integer, Integer>> coordinates = new HashSet<>();
	private final Set<Pair<Integer, Integer>> standardPosition = new HashSet<>();
	private final Color color;
	private Pair<Integer, Integer> center;
	private int left;
	private int top;
	private Type type;

	public BlockImpl(Type type, Optional<Set<Pair<Integer, Integer>>> form, Optional<Color> color,
			Optional<Pair<Integer, Integer>> center) {
		this.type = type;
		switch (type) {
		case I:
			this.color = Color.cyan;
			this.center = new Pair<Integer, Integer>(0, 1);
			this.standardPosition.add(new Pair<Integer, Integer>(0, 0));
			this.standardPosition.add(new Pair<Integer, Integer>(0, 1));
			this.standardPosition.add(new Pair<Integer, Integer>(0, 2));
			this.standardPosition.add(new Pair<Integer, Integer>(0, 3));
			break;
		case J:
			this.color = Color.blue;
			this.center = new Pair<Integer, Integer>(1, 1);
			this.standardPosition.add(new Pair<Integer, Integer>(0, 0));
			this.standardPosition.add(new Pair<Integer, Integer>(1, 0));
			this.standardPosition.add(new Pair<Integer, Integer>(1, 1));
			this.standardPosition.add(new Pair<Integer, Integer>(1, 2));
			break;
		case L:
			this.color = Color.orange;
			this.center = new Pair<Integer, Integer>(1, 1);
			this.standardPosition.add(new Pair<Integer, Integer>(0, 2));
			this.standardPosition.add(new Pair<Integer, Integer>(1, 0));
			this.standardPosition.add(new Pair<Integer, Integer>(1, 1));
			this.standardPosition.add(new Pair<Integer, Integer>(1, 2));
			break;
		case O:
			this.color = Color.yellow;
			this.center = new Pair<Integer, Integer>(1, 0);
			this.standardPosition.add(new Pair<Integer, Integer>(0, 0));
			this.standardPosition.add(new Pair<Integer, Integer>(0, 1));
			this.standardPosition.add(new Pair<Integer, Integer>(1, 0));
			this.standardPosition.add(new Pair<Integer, Integer>(1, 1));
			break;
		case S:
			this.color = Color.green;
			this.center = new Pair<Integer, Integer>(1, 1);
			this.standardPosition.add(new Pair<Integer, Integer>(0, 1));
			this.standardPosition.add(new Pair<Integer, Integer>(0, 2));
			this.standardPosition.add(new Pair<Integer, Integer>(1, 0));
			this.standardPosition.add(new Pair<Integer, Integer>(1, 1));
			break;
		case T:
			this.color = Color.pink;
			this.center = new Pair<Integer, Integer>(1, 1);
			this.standardPosition.add(new Pair<Integer, Integer>(0, 1));
			this.standardPosition.add(new Pair<Integer, Integer>(1, 0));
			this.standardPosition.add(new Pair<Integer, Integer>(1, 1));
			this.standardPosition.add(new Pair<Integer, Integer>(1, 2));
			break;
		case Z:
			this.color = Color.red;
			this.center = new Pair<Integer, Integer>(1, 1);
			this.standardPosition.add(new Pair<Integer, Integer>(0, 0));
			this.standardPosition.add(new Pair<Integer, Integer>(0, 1));
			this.standardPosition.add(new Pair<Integer, Integer>(1, 1));
			this.standardPosition.add(new Pair<Integer, Integer>(1, 2));
			break;
		default:
			this.color = color.get();
			this.center = center.get();
			this.standardPosition.addAll(form.get());
			break;
		}
		this.startingPosition();
	}

	@Override
	public Set<Pair<Integer, Integer>> getPiece() {
		final Set<Pair<Integer, Integer>> copy = new HashSet<>();
		for (Pair<Integer, Integer> i : this.coordinates) {
			copy.add(new Pair<Integer, Integer>(i.getX() + this.top, i.getY() + this.left));
		}
		return copy;
	}

	@Override
	public Set<Pair<Integer, Integer>> getCoordinates() {
		final Set<Pair<Integer, Integer>> copy = new HashSet<>();
		copy.addAll(this.coordinates);
		return copy;
	}

	@Override
	public void setLeft(int left) {
		this.left = left;
	}

	@Override
	public void setTop(int top) {
		this.top = top;
	}

	@Override
	public int getLeft() {
		return this.left;
	}

	@Override
	public int getTop() {
		return this.top;
	}

	@Override
	public void setCenter(Pair<Integer, Integer> center) {
		this.center = center;
	}

	@Override
	public Pair<Integer, Integer> getCenter() {
		return this.center;
	}

	@Override
	public void setCoordinates(Set<Pair<Integer, Integer>> update) {
		this.coordinates.clear();
		this.coordinates.addAll(update);
	}

	@Override
	public Type getType() {
		return this.type;
	}

	@Override
	public Color getColor() {
		return this.color;
	}

	@Override
	public void startingPosition() {
		this.top = 0;
		this.left = (fieldX / 2) - 2;
		this.coordinates.clear();
		this.coordinates.addAll(this.standardPosition);
	}

}
