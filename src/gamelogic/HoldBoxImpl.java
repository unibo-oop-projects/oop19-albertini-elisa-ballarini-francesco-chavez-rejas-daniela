package gamelogic;

import piece.Block;

public class HoldBoxImpl implements HoldBox {

	private boolean isHolding = false;
	private boolean canHold = true;
	private Block hold;
	private Game game;
	
	public HoldBoxImpl(Game game) {
		this.game = game;
	}

	@Override
	public Block hold() {
		Block tmp = this.hold.clone();
		this.hold = this.game.getCurrent().clone();
		this.hold.resetPiece();
		return tmp;
	}

	@Override
	public void firstHold() {
		this.hold = this.game.getCurrent().clone();
		this.hold.resetPiece();
		this.isHolding = true;
	}

	@Override
	public boolean isHolding() {
		return this.isHolding;
	}

	@Override
	public boolean canHold() {
		return this.canHold;
	}

	@Override
	public void setCanHold(boolean bool) {
		this.canHold = bool;
	}

}
