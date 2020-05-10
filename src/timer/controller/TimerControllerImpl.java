package timer.controller;

import java.awt.event.ActionListener;

import javax.swing.Timer;

import playcontroller.PlayController;
import speed.Speed;

/**
 * This class implements the interface MyTimer.
 */
public final class TimerControllerImpl implements TimerController {
    private final PlayController playController;
    private final Timer timer;

    public TimerControllerImpl(final PlayController playController) {
        this.playController = playController;
        final ActionListener taskPerformer = (actionListener) -> {
            this.action();
        };
        this.timer = new Timer(this.playController.getSpeed().getPause(), taskPerformer);
    }

    @Override
    public void start() {
        this.timer.start();
    }

    @Override
    public void stop() {
        this.timer.stop();
    }

    @Override
    public void restart() {
        this.timer.restart();
    }

    /*
     * Defines body of the timer.
     */
    private void action() {
        // drop down the piece
        if (this.playController.getMovements().dropDown()) {
            // sound
            this.playController.getSound().play("movements_sound_1.wav");
        } else {
            // it doesn't move so I place the piece
            this.playController.getGameManagement().placePiece();
        }
        // check the game is not over
        if (!this.playController.getGame().isOver()) {
            // if user activates accelerated speed or user deactivates accelerated speed, or
            // the speed changes because of a level up
            if (this.playController.getSpeed().getPause() != this.timer.getDelay()
                    && this.playController.getSpeed().getPause() == Speed.ACCELERATED_SPEED
                    || this.playController.getSpeed().getPause() != timer.getDelay() && this.playController.getSpeed()
                            .getPause() == this.playController.getGame().getScore().getLevel().getSpeed()) {
                this.playController.getGameManagement().speedChange();
            }
            // TODO//non penso che qua serva invoke later!!
//            SwingUtilities.invokeLater(() -> this.playController.getView().drawPiece(
//                    this.playController.getGame().getCurrent().getPosition(),
//                    this.playController.getGame().getCurrent().getColor()));
            this.playController.getView().drawPiece(this.playController.getGame().getCurrent().getPosition(),
                    this.playController.getGame().getCurrent().getColor());
        } else {
            // is over
            this.playController.getGameManagement().gameOver();
        }
    }

    @Override
    public void setSpeed(final int newSpeed) {
        // set initial delay
        this.timer.setInitialDelay(newSpeed);
        // set delay
        this.timer.setDelay(newSpeed);
    }
}
