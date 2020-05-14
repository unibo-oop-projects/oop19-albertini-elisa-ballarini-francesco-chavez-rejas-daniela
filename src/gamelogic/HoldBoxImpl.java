package gamelogic;

import piece.Block;

public final class HoldBoxImpl implements HoldBox {

    private boolean isHolding;
    private boolean canHold = true;
    private Block hold;
    private final Game game;

    public HoldBoxImpl(final Game game) {
        this.game = game;
    }

    @Override
    public Block hold() {
        final Block tmp = this.hold.duplicate();
        this.hold = this.game.getCurrent().duplicate();
        this.hold.resetPiece();
        return tmp;
    }

    @Override
    public void firstHold() {
        this.hold = this.game.getCurrent().duplicate();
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
    public void setCanHold(final boolean bool) {
        this.canHold = bool;
    }

}
