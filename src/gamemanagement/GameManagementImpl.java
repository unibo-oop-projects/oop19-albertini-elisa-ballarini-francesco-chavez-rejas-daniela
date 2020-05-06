package gamemanagement;

import playcontroller.PlayController;
import timer.MyTimer;
import timer.MyTimerImpl;

/**
 * This class implements the interface TimerManager.
 */
public final class GameManagementImpl implements GameManagement {
    private final PlayController playController;
    private final MyTimer timer;

    public GameManagementImpl(final PlayController playController) {
        this.playController = playController;
        this.timer = new MyTimerImpl(this.playController);
    }

    @Override
    public void init() {
        this.playController.getView().drawPreview(this.playController.getGame().getNext().getCoordinates(),
                this.playController.getGame().getNext().getColor()); // draw the preview
        this.playController.getView().drawProjection(this.playController.getProjection().newProjection(),
                this.playController.getProjection().getColor()); // draw the projection
    }

    @Override
    public void startPlay() {
        this.playController.getView().drawPiece(this.playController.getGame().getCurrent().getPosition(),
                this.playController.getGame().getCurrent().getColor()); // draw the piece
        this.init();
        this.timer.start();
    }

    @Override
    public void stopPlay() {
        this.timer.stop();
    }

    @Override
    public void resumePlay() {
        this.timer.setSpeed(this.playController.getSpeed().getPause());
        this.timer.restart();
    }

    @Override
    public void gameOverManagement() {
        this.timer.stop();
        this.playController.getSound().play("game_over_sound.wav");
        this.playController.getView().gameOverMenu(this.playController.getGame().getScore().getScore());
    }

    @Override
    public void speedChangeManagement() {
        this.timer.stop();
        this.resumePlay();
    }

    @Override
    public void eliminationRowManagement() {
        this.playController.getSpeed().setSpeedToCurrentLevelSpeed(); // set default speed
        this.playController.getView().drawBoard(this.playController.getGame().getBoard().getBoard()); // redraw the
        this.timer.setSpeed(this.playController.getSpeed().getPause()); // board
        this.playController.getView().setScore(this.playController.getGame().getScore().getScore());
        this.init();
    }

    @Override
    public void placePieceManagement() {
        this.timer.stop();
        this.playController.getGame().placePiece(); // notify the death of the piece to the game
        this.eliminationRowManagement();
        this.resumePlay();
    }
}
