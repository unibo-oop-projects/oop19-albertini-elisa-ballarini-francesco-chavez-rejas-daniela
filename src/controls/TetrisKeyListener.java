package controls;


import java.awt.event.KeyListener;
import holdbox.Holdbox;
import movements.Movements;
import speed.Speed;
import gameGraphics.ViewGame;

public interface TetrisKeyListener extends KeyListener {
	/**
     * Sets the Movements in the KeyListener
     * 
     * @param movements
     * 
     */
	public void setMovements(Movements movements);
	
	/**
     * Sets the Holdbox in the KeyListener
     * 
     * @param holdbox
     * 
     */
	public void setHoldbox(Holdbox holdbox);
	
	/**
     * Sets the Speed in the KeyListener
     * 
     * @param speed
     * 
     */
	public void setSpeed(Speed speed);
	
	/**
     * Sets the ViewGame in the KeyListener
     * 
     * @param view
     * 
     */
	public void setView(ViewGame view);
}
