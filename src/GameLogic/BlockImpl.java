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
	private Set<Pair<Integer, Integer>> startingPosition = new HashSet<>();
	private final Color color;
	private Pair<Integer, Integer> center;
	private int left;
	private int top;
	private Type type;
	private final Set<Pair<Integer, Integer>> coordinates = new HashSet<>();
	private Game game;

	public BlockImpl(Game game, Type type, Optional<Set<Pair<Integer, Integer>>> form, Optional<Color> color,
			Optional<Pair<Integer, Integer>> center) {
		this.game = game;
		this.type = type;
		switch (type) {
		case I:
			this.color = Color.cyan;
			this.center = new Pair<Integer, Integer>(0, 1);
			this.startingPosition.add(new Pair<Integer, Integer>(0, 0));
			this.startingPosition.add(new Pair<Integer, Integer>(0, 1));
			this.startingPosition.add(new Pair<Integer, Integer>(0, 2));
			this.startingPosition.add(new Pair<Integer, Integer>(0, 3));
			break;
		case J:
			this.color = Color.blue;
			this.center = new Pair<Integer, Integer>(1, 1);
			this.startingPosition.add(new Pair<Integer, Integer>(0, 0));
			this.startingPosition.add(new Pair<Integer, Integer>(1, 0));
			this.startingPosition.add(new Pair<Integer, Integer>(1, 1));
			this.startingPosition.add(new Pair<Integer, Integer>(1, 2));
			break;
		case L:
			this.color = Color.orange;
			this.center = new Pair<Integer, Integer>(1, 1);
			this.startingPosition.add(new Pair<Integer, Integer>(0, 2));
			this.startingPosition.add(new Pair<Integer, Integer>(1, 0));
			this.startingPosition.add(new Pair<Integer, Integer>(1, 1));
			this.startingPosition.add(new Pair<Integer, Integer>(1, 2));
			break;
		case O:
			this.color = Color.yellow;
			this.center = new Pair<Integer, Integer>(1, 0);
			this.startingPosition.add(new Pair<Integer, Integer>(0, 0));
			this.startingPosition.add(new Pair<Integer, Integer>(0, 1));
			this.startingPosition.add(new Pair<Integer, Integer>(1, 0));
			this.startingPosition.add(new Pair<Integer, Integer>(1, 1));
			break;
		case S:
			this.color = Color.green;
			this.center = new Pair<Integer, Integer>(1, 1);
			this.startingPosition.add(new Pair<Integer, Integer>(0, 1));
			this.startingPosition.add(new Pair<Integer, Integer>(0, 2));
			this.startingPosition.add(new Pair<Integer, Integer>(1, 0));
			this.startingPosition.add(new Pair<Integer, Integer>(1, 1));
			break;
		case T:
			this.color = Color.pink;
			this.center = new Pair<Integer, Integer>(1, 1);
			this.startingPosition.add(new Pair<Integer, Integer>(0, 1));
			this.startingPosition.add(new Pair<Integer, Integer>(1, 0));
			this.startingPosition.add(new Pair<Integer, Integer>(1, 1));
			this.startingPosition.add(new Pair<Integer, Integer>(1, 2));
			break;
		case Z:
			this.color = Color.red;
			this.center = new Pair<Integer, Integer>(1, 1);
			this.startingPosition.add(new Pair<Integer, Integer>(0, 0));
			this.startingPosition.add(new Pair<Integer, Integer>(0, 1));
			this.startingPosition.add(new Pair<Integer, Integer>(1, 1));
			this.startingPosition.add(new Pair<Integer, Integer>(1, 2));
			break;
		default:
			this.color = color.get();
			this.center = center.get();
			this.startingPosition.addAll(form.get());
			break;
		}
		this.resetPiece();
	}

	@Override
	public Set<Pair<Integer, Integer>> getPosition() {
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
	public void resetPiece() {
		this.top = 0;
		this.left = (this.game.getBoard().getRowSize() / 2) - 2;
		this.coordinates.clear();
		this.coordinates.addAll(this.startingPosition);
	}
	
	public Block clone() {
		Block clone;
		if (this.type != Type.CUSTOM) {
			clone = new BlockImpl(this.game, this.type, Optional.empty(), Optional.empty(), Optional.empty());
		} else {
			clone = new BlockImpl(this.game, this.type, Optional.of(this.startingPosition), Optional.of(this.color),
					Optional.of(this.center));
		}
		return clone;
	}

}
