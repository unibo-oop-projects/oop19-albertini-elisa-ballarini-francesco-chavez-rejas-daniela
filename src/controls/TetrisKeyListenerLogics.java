package controls;

import gamegraphics.ViewGame;
import movements.Movements;
import speed.Speed;

public interface TetrisKeyListenerLogics {
    void moveLeft();

    void moveRight();

    void rotateClockwise();

    void rotateCounterClockwise();

    void useHoldbox();

    void beginAcceleration();

    void endAcceleration();

    void instantPositioning();

    void muteVolume();

    void pauseGame();

    void cancelMultipleLines();

    void cancelTopLine();

    void setMovements(Movements movements);

    void setView(ViewGame view);

    void setSpeed(Speed speed);

    void setBooster1(boolean status);

    void setBooster2(boolean status);
}
