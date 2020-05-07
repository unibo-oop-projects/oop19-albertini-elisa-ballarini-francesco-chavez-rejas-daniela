package timer;

import java.awt.event.ActionListener;

import javax.swing.Timer;

import playcontroller.PlayController;
import speed.Speed;

/**
 * This class implements the interface MyTimer.
 */
public final class MyTimerImpl implements MyTimer {
    private final PlayController playController;
    private final Timer timer;

    public MyTimerImpl(final PlayController playController) {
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
     * This method defines body of the timer.
     */
    private void action() {
        if (this.playController.getMovements().dropDown()) {
            this.playController.getSound().play("movements_sound_1.wav");
        } else {
            this.playController.getGameManagement().placePieceManagement();
        }
        if (!this.playController.getGame().isOver()) {
            // in case start accelerated speed and in case finish accelerated speed
            if (this.playController.getSpeed().getPause() != this.timer.getDelay()
                    && this.playController.getSpeed().getPause() == Speed.ACCELERATED_SPEED
                    || this.playController.getSpeed().getPause() != this.timer.getDelay()) {
                this.playController.getGameManagement().speedChangeManagement();
            }

            // TODO//non penso che qua serva invoke later!!
//            SwingUtilities.invokeLater(() -> this.playController.getView().drawPiece(
//                    this.playController.getGame().getCurrent().getPosition(),
//                    this.playController.getGame().getCurrent().getColor()));
            this.playController.getView().drawPiece(
                    this.playController.getGame().getCurrent().getPosition(),
                    this.playController.getGame().getCurrent().getColor());
        } else {
            this.playController.getGameManagement().gameOverManagement();
        }
    }

    @Override
    public void setSpeed(final int newSpeed) {
        this.timer.setInitialDelay(newSpeed);

    }
}
