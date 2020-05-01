package GameLogic;

public interface HoldBox {
	
	Block hold();

	boolean isHolding();
	
	boolean canHold();
	
	void setCanHold(boolean bool);
	
	void firstHold();
	
}
