package timer;

import java.util.concurrent.atomic.AtomicBoolean;

import movements.*;
import playController.*;

/**
 * this class implements the interface TimerManagerBuilder and return the
 * implementation of TimerManager
 * 
 * @author Elisa Albertini
 *
 */
public final class TimerManagerImpl implements TimerManager {
	private final static int DEAD_SPEED = 1;
	private final static int DEAD_PLACE = 2;
	private final static int DEAD_HOLD = 3;
	private final PlayController playController;
	private final MyTimer timer;

	public TimerManagerImpl(PlayController playController) {
		this.playController = playController;
		this.timer = new MyTimerImpl(this.playController);

	}

	/**
	 * this method creates a thread of type MyThread and runs it. It wait for its
	 * dies and after that the create a new object Movement with the new current
	 * piece.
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
		this.timer.restart();
	}

	@Override
	public void timerDeathAndCreation(final int stop) {
		AtomicBoolean isDead = new AtomicBoolean();
		isDead.set(false);
		switch (stop) {
		case DEAD_SPEED:// instantPositioning//accelerated speed//level up
			this.timer.stop();
			break;
		case DEAD_PLACE:// normal death
			// System.out.println("place");
			this.playController.getSpeed().initPause(); // the piece must have the "normal" speed when it starts
													// running//TODO non credo serva
			this.playController.getGame().placePiece();// notify the death of the piece to the game
			this.timer.stop();
			isDead.set(true);
			break;
		case DEAD_HOLD:// hold death
			// System.out.println("morto");
			// speed.initPause();//TODO non credo serva
			this.playController.getGame().hold();// notify the piece is hold
			this.timer.stop();
			isDead.set(true);
			break;
		}
		if (!playController.getGame().isOver()) {
			if (isDead.get())
				this.initPlayGroundAndPlay();
			this.timer.setSpeed(playController.getSpeed().getPause());
			this.timer.restart();
		} else {
			System.out.println("exit");
			// TODO
		}
	}

	@Override
	public void initPlayGroundAndPlay() {
		this.playController.getHoldBox().activateAccess();// this is for holdbox gestion
		this.playController.getView().drawBoard(this.playController.getGame().getBoard());// redraw the board
		this.playController.getView().drawPreview(this.playController.getGame().getNext().getCoordinates(),
				this.playController.getGame().getNext().getColor());// redraw the preview
	}

	@Override
	public int getDEAD_SPEED() {
		return DEAD_SPEED;
	}

	@Override
	public int getDEAD_PLACE() {
		return DEAD_PLACE;
	}

	@Override
	public int getDEAD_HOLD() {
		return DEAD_HOLD;
	}
}
