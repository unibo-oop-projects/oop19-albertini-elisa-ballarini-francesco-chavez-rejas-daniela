package speed;

import gamelogic.GameLogic;
import movements.Movements;

/**
 * This class implements the interface Speed.
 */
public final class SpeedImpl implements Speed {
    private final GameLogic game;
    private final Movements movements;
    private int currentPause;

    public SpeedImpl(final GameLogic game, final Movements movements) {
        this.movements = movements;
        this.game = game;
        // speed equals to the speed associated to the current level
        this.currentPause = this.game.getScore().getLevel().getSpeed();
    }

    @Override
    public void setSpeedToCurrentLevel() {
        this.currentPause = this.game.getScore().getLevel().getSpeed();
    }

    @Override
    public void acceleratedSpeed() {
        this.currentPause = ACCELERATED_SPEED;
    }

    @Override
    public void istantPositioning() {
        // to have a while without an empty statement
        while (true) {
            if (!this.movements.dropDown()) {
                break;
            }
        }
    }

    @Override
    public int getPause() {
        return this.currentPause;
    }
}
