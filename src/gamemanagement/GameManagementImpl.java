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
    public void startPlay() {
        // draw the piece
        this.playController.getView().drawPiece(this.playController.getGame().getCurrent().getPosition(),
                this.playController.getGame().getCurrent().getColor());
        // Initializing the playground
        this.initPlaygroud();
        this.timer.start();
    }

    @Override
    public void stopPlay() {
        this.timer.stop();
    }

    @Override
    public void resumePlay() {
        // set new delay to the timer
        this.timer.setSpeed(this.playController.getSpeed().getPause());
        this.timer.restart();
    }

    @Override
    public void gameOver() {
        this.timer.stop();
        // sound
        this.playController.getSound().play("game_over_sound.wav");
        // game over view
        this.playController.getView().gameOverMenu(this.playController.getGame().getScore().getScore());
    }

    @Override
    public void speedChange() {
        this.timer.stop();
        this.resumePlay();
    }

    @Override
    public void eliminationRow() {
        // redraw the board
        this.playController.getView().drawBoard(this.playController.getGame().getBoard().getBoard());
        // initializing the playground
        this.initPlaygroud();
    }

    @Override
    public void placePiece() {
        this.timer.stop();
        // notify the death of the piece to the game
        this.playController.getGame().placePiece();
        // row elimination
        this.eliminationRow();
        // initialing the speed
        this.playController.getSpeed().setSpeedToCurrentLevelSpeed();
        this.resumePlay();
    }
    /*
     * This method initialize the playground drawing preview, projection and score.
     */
    private void initPlaygroud() {
        // draw the preview
        this.playController.getView().drawPreview(this.playController.getGame().getNext().getCoordinates(),
                this.playController.getGame().getNext().getColor());
        // draw the projection
        this.playController.getView().drawProjection(this.playController.getProjection().newProjection(),
                this.playController.getProjection().getColor());
        // draw score
        this.playController.getView().setScore(this.playController.getGame().getScore().getScore());
    }
}
