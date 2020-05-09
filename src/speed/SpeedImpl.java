package speed;

import playcontroller.PlayController;

/**
 * This class implements the interface Speed.
 */
public final class SpeedImpl implements Speed {
    private final PlayController playController;
    private int currentPause;

    public SpeedImpl(final PlayController playController) {
        this.playController = playController;
        // speed equals to the speed associated to the current level
        this.currentPause = this.playController.getGame().getScore().getLevel().getSpeed();
    }

    @Override
    public void setSpeedToCurrentLevelSpeed() {
        this.currentPause = this.playController.getGame().getScore().getLevel().getSpeed();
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
        this.playController.stop();
        // I choose this kind of implementation of the while (with a infinite loop and a
        // break) and not a more simple while
        // with the control as expression because it's better to have a while without an
        // empty statement
        while (true) {
            if (!this.playController.getMovements().dropDown()) {
                break;
            }
        }
        this.playController.getGameManagement().placePiece();
    }
}
