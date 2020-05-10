package controls;

import java.awt.event.KeyListener;
import gamegraphics.ViewGame;
import movements.Movements;
import speed.Speed;

public interface TetrisKeyListener extends KeyListener {
    /**
     * Sets the Movements in the KeyListenerLogics
     * 
     * @param movements
     */
    void setMovements(Movements movements);

    /**
     * Sets the Speed in the KeyListenerLogics
     * 
     * @param speed
     */
    void setSpeed(Speed speed);

    /**
     * Sets the ViewGame in the KeyListenerLogics
     * 
     * @param view
     */
    void setView(ViewGame view);

    /**
     * Enables the use of the Booster 1 (cancels all lines with 80% or more blocks in it)
     * 
     */
    void enableBooster1();

    /**
     * Enables the use of the Booster 2 (cancels the top line)
     * 
     */
    void enableBooster2();
}