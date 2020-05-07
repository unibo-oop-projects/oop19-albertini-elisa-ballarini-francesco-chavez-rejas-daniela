package controls;

import java.awt.event.KeyListener;

import gamegraphics.ViewGame;
import movements.Movements;
import speed.Speed;

public interface TetrisKeyListener extends KeyListener {
    /**
     * Sets the Movements in the KeyListener
     * 
     * @param movements
     * 
     */
    public void setMovements(Movements movements);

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
