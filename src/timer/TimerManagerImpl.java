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
			break;
		case DEAD_PLACE:// normal death
			this.playController.getSpeed().initPause(); // set default speed
			this.playController.getGame().placePiece();// notify the death of the piece to the game
			this.timer.stop();
			this.playController.getView().drawBoard(this.playController.getGame().getBoard().getBoard());// redraw the board
			break;
		case DEAD_HOLD:// hold death
			this.playController.getSpeed().initPause(); // set default speed
			this.playController.getGame().hold();// notify the piece is hold
			this.timer.stop();
			break;
		}
		if (!playController.getGame().isOver()) {
			this.playController.getView().drawPreview(this.playController.getGame().getNext().getCoordinates(),
					this.playController.getGame().getNext().getColor());
			this.timer.setSpeed(this.playController.getSpeed().getPause());
			this.timer.restart();
/////////////////////TODO//serve a pulire le coordinate dei custom, va tolto
	if(this.playController.getGame().getCurrent().getType() == Type.CUSTOM) {
		final Set<Pair<Integer, Integer>> newCoordinates = new HashSet<>();
		final int minY = this.playController.getGame().getCurrent().getCoordinates().stream().map(x -> x.getY())
				.min(Comparator.naturalOrder()).get();

		if (minY > 0) {
			//this.usedFixEmptyCol(minY);
			this.playController.getGame().getCurrent()
					.setCenter(new Pair<>(this.playController.getGame().getCurrent().getCenter().getX(),
							this.playController.getGame().getCurrent().getCenter().getY() - minY));
			this.playController.getGame().getCurrent()
					.setLeft(this.playController.getGame().getCurrent().getLeft() + minY);
			this.playController.getGame().getCurrent().getCoordinates()
					.forEach(coord -> newCoordinates.add(new Pair<>(coord.getX(), coord.getY() - minY)));
			this.playController.getGame().getCurrent().setCoordinates(newCoordinates);
			// this.newCoordinates.clear();
		}// else
			//this.isFix = false;
		this.playController.getGame().getCurrent().setLeft(3);
		final int newMinY = this.playController.getGame().getCurrent().getCoordinates().stream().map(x -> x.getY())
				.min(Comparator.naturalOrder()).get();
		final int newMaxY = this.playController.getGame().getCurrent().getCoordinates().stream().map(x -> x.getY())
				.max(Comparator.naturalOrder()).get();
		final int newMinX = this.playController.getGame().getCurrent().getCoordinates().stream().map(x -> x.getX())
				.min(Comparator.naturalOrder()).get();
		final int newMaxX = this.playController.getGame().getCurrent().getCoordinates().stream().map(x -> x.getX())
				.max(Comparator.naturalOrder()).get();
		
		this.playController.getGame().getCurrent().setCenter(new Pair<>(((newMaxX-newMinX)/2), ((newMaxY-newMinY)/2)));
		
	}
	/////////////////////TODO
		} else {
			// TODO// va gestito
			System.out.println("exit");
		}
	}
}
