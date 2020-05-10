package speed;

import GameLogic.Game;
import movements.Movements;

/**
 * This class implements the interface Speed.
 */
public final class SpeedImpl implements Speed {
    private final Game game;
    private final Movements movements;
    private int currentPause;

    public SpeedImpl(final Game game, final Movements movements) {
        this.movements = movements;
        this.game = game;
        // speed equals to the speed associated to the current level
        this.currentPause = this.game.getScore().getLevel().getSpeed();
    }

    @Override
    public void setSpeedToCurrentLevelSpeed() {
        this.currentPause = this.game.getScore().getLevel().getSpeed();
    }

    @Override
    public int getPause() {
        return this.currentPause;
    }

    @Override
    public void acceleratedSpeed() {
        this.currentPause = ACCELERATED_SPEED;
    }

    @Override
    public void istantPositioning() {
        // I choose this kind of implementation of the while (with a infinite loop and a
        // break) and not a more simple while
        // with the control as expression because it's better to have a while without an
        // empty statement
        while (true) {
            if (!this.movements.dropDown()) {
                break;
            }
        }
    }
}
