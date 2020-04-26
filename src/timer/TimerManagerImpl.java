package timer;

import java.util.concurrent.atomic.*;
import playController.*;

/**
 * This class implements the interface TimerManager.
 * 
 * @author Elisa Albertini
 *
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
		this.playController.getView().drawPiece(this.playController.getGame().getCurrent().getPiece(),
				this.playController.getGame().getCurrent().getColor());
		this.initPlayGroundAndPlay();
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
		AtomicBoolean isDead = new AtomicBoolean();
		isDead.set(false);
		switch (stop) {
		case DEAD_SPEED:// accelerated speed//level up
			this.timer.stop();
			break;
		case DEAD_PLACE:// normal death
			// System.out.println("place");
			this.playController.getSpeed().initPause(); // set default speed
			this.playController.getGame().placePiece();// notify the death of the piece to the game
			this.timer.stop();
			isDead.set(true);
			break;
		case DEAD_HOLD:// hold death
			// System.out.println("morto");
			this.playController.getSpeed().initPause(); // set default speed
			this.playController.getGame().hold();// notify the piece is hold
			this.timer.stop();
			isDead.set(true);
			break;
		}
		if (!playController.getGame().isOver()) {
			if (isDead.get())
				this.initPlayGroundAndPlay();
			this.timer.setSpeed(this.playController.getSpeed().getPause());
			System.out.println("ANDATO");
			this.timer.restart();
		} else {
			System.out.println("exit");
			// TODO
		}
	}

	@Override
	public void initPlayGroundAndPlay() {
		// TODO
		this.playController.getHoldBox().activateAccess();// this is for holdbox gestion
		this.playController.getView().drawBoard(this.playController.getGame().getBoard());// redraw the board
		this.playController.getView().drawPreview(this.playController.getGame().getNext().getCoordinates(),
				this.playController.getGame().getNext().getColor());// redraw the preview
	}
}
