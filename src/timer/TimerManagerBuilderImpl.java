package timer;

import playController.PlayController;

/**
 * this class implements the interface TimerManagerBuilder and return the
 * implementation of TimerManager
 * 
 * @author Elisa Albertini
 *
 */
public final class TimerManagerBuilderImpl implements TimerManagerBuilder {

	private PlayController playController;
	private boolean isController = false;
	private boolean isBuilt = false;

	private static void check(boolean bool) {
		if (!bool)
			throw new IllegalStateException();
	}

	@Override
	public TimerManagerBuilder setController(PlayController playController) {
		check(!this.isController);
		this.playController = playController;
		this.isController = true;
		return this;
	}

	@Override
	public TimerManager build() {
		check(this.isController);
		check(!this.isBuilt);
		this.isBuilt = true;

		return new TimerManager() {
			private final MyTimerBuilder tim = new MyTimerBuilderImpl();
			private final MyTimer timer = tim.setController(playController).build();

			/**
			 * this method creates a thread of type MyThread and runs it. It wait for its
			 * dies and after that the create a new object Movement with the new current
			 * piece.
			 */
			private void initTimer() {
				playController.getView().drawPiece(playController.getGame().getCurrent().getPiece(),
						playController.getGame().getCurrent().getColor());
				this.timer.initPlayGroundAndPlay();
				this.timer.start();
			}

			/**
			 * this methods loop the threads until the end of the play (game over)
			 */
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
		};
	}
}
