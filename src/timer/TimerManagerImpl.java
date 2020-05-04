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
	public final void restartPlay() {
		this.timer.setSpeed(this.playController.getSpeed().getPause());
		this.timer.restart();
	}

	@Override
	public MyTimer getTimer() {
		return this.timer;
	}
}
