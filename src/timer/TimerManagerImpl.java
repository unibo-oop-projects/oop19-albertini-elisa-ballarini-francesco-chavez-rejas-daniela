package timer;

import playController.*;

/**
 * This class implements the interface TimerManager.
 */
public final class TimerManagerImpl implements TimerManager {
	private final PlayController playController;
	private final MyTimer timer;

	public TimerManagerImpl(PlayController playController) {
		this.playController = playController;
		this.timer = new MyTimerImpl(this.playController);
	}

	@Override
	public final void init() {
		this.playController.getView().drawPreview(this.playController.getGame().getNext().getCoordinates(),
				this.playController.getGame().getNext().getColor());// draw the preview
		this.playController.getView().drawProjection(this.playController.getProjection().newProjection(),
				this.playController.getProjection().getColor());// draw the projection
	}

	@Override
	public final void startPlay() {
		this.playController.getView().drawPiece(this.playController.getGame().getCurrent().getPosition(),
				this.playController.getGame().getCurrent().getColor());// draw the piece
		this.init();
		this.timer.start();
	}

	@Override
	public final void stopPlay() {
		this.timer.stop();
	}

	@Override
	public final void resumePlay() {
		this.timer.setSpeed(this.playController.getSpeed().getPause());
		this.timer.restart();
	}

	@Override
	public MyTimer getTimer() {
		return this.timer;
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
		this.timer.setSpeed(this.playController.getSpeed().getPause());
		this.timer.restart();
	}

	@Override
	public void placePieceManagement() {
		this.timer.stop();
		this.playController.getGame().placePiece();// notify the death of the piece to the game
		this.playController.getSpeed().initPause(); // set default speed
		this.playController.getView().drawBoard(this.playController.getGame().getBoard().getBoard());// redraw the
		this.timer.setSpeed(this.playController.getSpeed().getPause()); // board
		this.playController.getView().setScore(this.playController.getGame().getScore().getScore());
		this.timer.setSpeed(this.playController.getSpeed().getPause());
		this.init();
		this.timer.restart();
	}
}
