package timer;

import java.util.Comparator;
import java.util.HashSet;
import java.util.Set;

import GameLogic.Type;
import pair.Pair;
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
	private void initTimer() {
		this.playController.getView().drawPiece(this.playController.getGame().getCurrent().getPosition(),
				this.playController.getGame().getCurrent().getColor());// draw the piece
		this.playController.getView().drawPreview(this.playController.getGame().getNext().getCoordinates(),
				this.playController.getGame().getNext().getColor());// redraw the preview
		this.playController.getView().drawProjection(this.playController.getProjection().newProjection(),
				this.playController.getProjection().getColor());
		this.timer.start();
	}

	@Override
	public void startPlay() {
		this.initTimer();
	}

	@Override
	public void stopPlay() {
		this.timer.stop();
	}

	@Override
	public void restartPlay() {
		this.timer.setSpeed(this.playController.getSpeed().getPause());
		this.timer.restart();
	}

	@Override
	public void timerDeathAndCreation(final int stop) {
		switch (stop) {
		case DEAD_SPEED:// accelerated speed//level up
			this.timer.stop();
			this.timer.setSpeed(this.playController.getSpeed().getPause());
			break;
		case DEAD_PLACE:// normal death
			this.playController.getSpeed().initPause(); // set default speed
			this.playController.getGame().placePiece();// notify the death of the piece to the game
			this.timer.stop();
			this.playController.getView().drawBoard(this.playController.getGame().getBoard().getBoard());// redraw the board
			this.timer.setSpeed(this.playController.getSpeed().getPause());
			//this.timer.restart();
			break;
		}
		//if (!playController.getGame().isOver()) {
		this.timer.setSpeed(this.playController.getSpeed().getPause());
		this.playController.getView().drawPreview(this.playController.getGame().getNext().getCoordinates(),
				this.playController.getGame().getNext().getColor());
		this.timer.restart();
		/*} else {
			// TODO// va gestito
			System.out.println("exit");
		}*/
	}
}
