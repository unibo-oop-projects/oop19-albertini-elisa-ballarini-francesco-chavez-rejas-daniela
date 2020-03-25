package GameLogic;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.awt.Color;

public class BlockImpl implements Block {

	private final static int fieldX = 10;
	private final Set<Pair<Integer, Integer>> piece = new HashSet<>();
	private Color color;
	private Pair<Integer, Integer> center;
	private int left = fieldX /2;
	private int top = 0;
	
	public BlockImpl(Type type, Optional<Set<Pair<Integer, Integer>>> form, Optional<Color> color, Optional<Pair<Integer, Integer>> center) {
		switch(type) {
		case I:
			this.color = Color.cyan;
			this.center = new Pair<Integer, Integer> (0, 1);
			this.piece.add(new Pair<Integer, Integer>(0, 0));
			this.piece.add(new Pair<Integer, Integer>(1, 0));
			this.piece.add(new Pair<Integer, Integer>(2, 0));
			this.piece.add(new Pair<Integer, Integer>(3, 0));
			break;
		case J:
			this.color = Color.blue;
			this.center = new Pair<Integer, Integer> (1, 1);
			this.piece.add(new Pair<Integer, Integer>(0, 0));
			this.piece.add(new Pair<Integer, Integer>(1, 0));
			this.piece.add(new Pair<Integer, Integer>(1, 1));
			this.piece.add(new Pair<Integer, Integer>(2, 1));
			break;
		case L:
			this.color = Color.orange;
			this.center = new Pair<Integer, Integer> (1, 1);
			this.piece.add(new Pair<Integer, Integer>(0, 2));
			this.piece.add(new Pair<Integer, Integer>(1, 0));
			this.piece.add(new Pair<Integer, Integer>(1, 1));
			this.piece.add(new Pair<Integer, Integer>(1, 2));
			break;
		case O:
			this.color = Color.yellow;
			this.center = new Pair<Integer, Integer> (1, 0);
			this.piece.add(new Pair<Integer, Integer>(0, 0));
			this.piece.add(new Pair<Integer, Integer>(0, 1));
			this.piece.add(new Pair<Integer, Integer>(1, 0));
			this.piece.add(new Pair<Integer, Integer>(1, 1));
			break;
		case S:
			this.color = Color.green;
			this.center = new Pair<Integer, Integer> (1, 1);
			this.piece.add(new Pair<Integer, Integer>(0, 1));
			this.piece.add(new Pair<Integer, Integer>(0, 2));
			this.piece.add(new Pair<Integer, Integer>(1, 0));
			this.piece.add(new Pair<Integer, Integer>(1, 1));
			break;
		case T:
			this.color = Color.pink;
			this.center = new Pair<Integer, Integer> (1, 1);
			this.piece.add(new Pair<Integer, Integer>(0, 1));
			this.piece.add(new Pair<Integer, Integer>(1, 0));
			this.piece.add(new Pair<Integer, Integer>(1, 1));
			this.piece.add(new Pair<Integer, Integer>(1, 2));
			break;
		case Z:
			this.color = Color.red;
			this.center = new Pair<Integer, Integer> (1, 1);
			this.piece.add(new Pair<Integer, Integer>(0, 0));
			this.piece.add(new Pair<Integer, Integer>(0, 1));
			this.piece.add(new Pair<Integer, Integer>(1, 1));
			this.piece.add(new Pair<Integer, Integer>(1, 2));
			break;
		case CUSTOM:
			this.color = color.get();
			this.center = center.get();
			this.piece.addAll(form.get());
		default:
			break;
		}
	}

	@Override
	public Map<Pair<Integer, Integer>, Color> getPiece() {
		final Map<Pair<Integer, Integer>, Color> tmp = new HashMap<>();
		for (Pair<Integer, Integer> i : this.piece) {
			tmp.put(i, this.color);
		}
		return tmp;
	}

	@Override
	public Set<Pair<Integer, Integer>> getPosition() {
		return this.piece;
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

}
