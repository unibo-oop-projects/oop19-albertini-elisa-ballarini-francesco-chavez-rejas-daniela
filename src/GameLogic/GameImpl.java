package GameLogic;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

import pair.Pair;

//import java.util.stream.Stream;
import java.awt.Color;

public class GameImpl implements Game {

	private final int standardPieces = 7;
	private final int lineLength = 10;
	private final int colLength = 20;
	private final Map<Pair<Integer, Integer>, Color> board = new HashMap<>();
	private final Set<Integer> lastLines = new HashSet<>();
	private int score = 0;
	private final List<Block> pieceList = new ArrayList<>();
	private int counter = 0;
	private Block current;
	private Block next;
	private Block hold = null;

	public GameImpl() {
		for (var i : Type.values()) {
			if (i != Type.CUSTOM) {
				this.pieceList.add(new BlockImpl(i, Optional.empty(), Optional.empty(), Optional.empty()));
			}
		}
//		Stream.of(Type.values()).forEach(i-> this.pieceList.add((new BlockImpl(i, Optional.empty(), Optional.empty(), Optional.empty()))));
		this.shuffleBlocks();
		this.current = this.pieceList.get(this.counter);
		this.next = this.pieceList.get(this.counter + 1);
		if (this.counter == this.standardPieces) {
			this.shuffleBlocks();
		}
	}
	
	@Override
	public void holdPiece() {
		if (this.hold.equals(null)) {
			this.setHold();
			this.changePiece();
		} else {
			Block tmp = this.hold;
			this.setHold();
			this.current = tmp;
		}
	}
	
	private void setHold() {
		this.hold = this.current;
		this.hold.setLeft(this.lineLength / 2);
		this.hold.setTop(0);
	}
	
	private void changePiece() {
		this.current = this.next;
		if (this.counter + 1 == this.pieceList.size()) {
			this.shuffleBlocks();
			this.counter = 0;
		} else {
			this.counter = this.counter + 1;
		}
		this.next = this.pieceList.get(this.counter);
	}
	
	public void addPiece(Block piece) {
		this.pieceList.add(piece);
		this.shuffleBlocks();
	}
	
	public Block getCurrent() {
		return this.current;
	}
	
	public Block getNext() {
		return this.next;
	}

	private void shuffleBlocks() {
		Collections.shuffle(pieceList);
		this.counter = 0;
	}

	public boolean isLegalPosition(Set<Pair<Integer, Integer>> currentPiece) {
		for (Pair<Integer, Integer> i : currentPiece) {
			if (this.board.containsKey(i) || i.getX() >= this.lineLength || i.getX() < 0 || i.getY() < 0) {
				return false;
			}
		}
		return true;
	}

	@Override
	public Map<Pair<Integer, Integer>, Color> getBoard() {
		return this.board;
	}
	
	@Override
	public void placePiece() {
		for (var i : this.current.getPiece()) {
			this.board.put(i, this.current.getColor());
		}
		this.linesCompleted(this.current.getPiece());
		this.changePiece();
	}

/*	@Override
	public void addBlocks() {
		this.board.putAll(this.pieceList.get(this.counter).getPiece());
		this.linesCompleted(this.pieceList.get(this.counter).getPiece());
		if (this.lastLines.size() > 0) {
			this.cancelLines(this.lastLines);
			this.updateField();
			this.score = this.score + this.points();
		}
	}
*/
	
	@Override
	public void linesCompleted(Set<Pair<Integer, Integer>> newBlocks) {
		this.lastLines.clear();
		for (var i : newBlocks) {
			int count = 0;
			for (var blocks : this.board.entrySet()) {
				if (blocks.getKey().getY().equals(i.getY())) {
					count++;
				}
			}
			if (count == this.lineLength) {
				this.lastLines.add(i.getY());
			}
		}
		if (this.lastLines.size() > 0) {
			this.cancelLines();
			this.updateField();
			this.addPoints();
		}
	}

	private void cancelLines() {
		for (var block : this.board.entrySet()) {
			for (int i : this.lastLines) {
				if (block.getKey().getY() == i) {
					this.board.remove(block.getKey(), block.getValue());
				}
			}
		}
	}

	private void updateField() {
		final Map<Pair<Integer, Integer>, Color> update = new HashMap<>();
		int shift = 0;
		for (var block : this.board.entrySet()) {
			shift = 0;
			for (int i : this.lastLines) {
				if (block.getKey().getY() > i) {
					shift++;
				}
			}
			update.put(new Pair<Integer, Integer>(block.getKey().getX(), block.getKey().getY() - shift),
					block.getValue());
		}
		this.board.clear();
		this.board.putAll(update);
	}

	private void addPoints() {
		int points = 0;
		for (int i = 0; i < this.lastLines.size(); i++) {
			points += (this.lastLines.size() - i) * 10;
		}
		this.score = this.score + points;
	}

	@Override
	public int getLines() {
		return this.lastLines.size();
	}

	@Override
	public int getXSize() {
		return this.colLength;
	}

	@Override
	public int getYSize() {
		return this.lineLength;
	}
	
	@Override
	public int getScore() {
		return this.score;
	}

	@Override
	public boolean isOver() {
		for (var i : this.current.getPiece()) {
			if (this.board.containsKey(i)) {
				return true;
			}
		}
		return false;
	}

}
