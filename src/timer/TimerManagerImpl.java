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

	/**
	 * This method creates a thread of type MyThread and runs it.
	 */
	private final void initTimer() {
		this.playController.getView().drawPiece(this.playController.getGame().getCurrent().getPosition(),
				this.playController.getGame().getCurrent().getColor());// draw the piece
		this.playController.getView().drawPreview(this.playController.getGame().getNext().getCoordinates(),
			this.playController.getGame().getNext().getColor());// redraw the preview
		this.playController.getView().drawProjection(this.playController.getProjection().newProjection(),
				this.playController.getProjection().getColor());
		this.timer.start();
	}

	@Override
	public final void startPlay() {
		this.initTimer();
	}

	@Override
	public final void stopPlay() {
		this.timer.stop();
	}

	@Override
	public final void restartPlay() {
		this.timer.setSpeed(this.playController.getSpeed().getPause());
		this.timer.restart();
	}

	@Override
	public final void timerDeathAndCreation(int stop) {
		switch (stop) {
		case DEAD_SPEED:// accelerated speed//level up
			this.timer.stop();
			this.timer.setSpeed(this.playController.getSpeed().getPause());
			this.timer.restart();
			break;
		case DEAD_PLACE:// normal death
			this.timer.stop();
			this.playController.getSpeed().initPause(); // set default speed
			this.playController.getGame().placePiece();// notify the death of the piece to the game
			this.playController.getView().drawBoard(this.playController.getGame().getBoard().getBoard());// redraw the board
			this.timer.setSpeed(this.playController.getSpeed().getPause());
			this.playController.getView().setScore(this.playController.getGame().getScore().getScore());
			if (!this.playController.getGame().isOver()) {
				this.timer.setSpeed(this.playController.getSpeed().getPause());
				this.playController.getView().drawPreview(this.playController.getGame().getNext().getCoordinates(),
						this.playController.getGame().getNext().getColor());
				this.playController.getView().drawProjection(this.playController.getProjection().newProjection(),
						this.playController.getProjection().getColor());
				this.timer.restart();
			}else {
				this.playController.getSound().play("game_over_sound.wav");
				this.playController.getView().gameOverMenu(this.playController.getGame().getScore().getScore());
			}
			break;
		}
	}
}
