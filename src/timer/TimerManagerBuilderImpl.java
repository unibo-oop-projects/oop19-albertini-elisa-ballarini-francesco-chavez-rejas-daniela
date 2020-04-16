package timer;

import GameLogic.*;
import controls.*;
import gameGraphics.*;
import holdbox.*;
import movements.*;
import speed.*;

/**
 * this class implements the interface ThreadManagerBuilder and return the
 * implementation of ThreadManager
 * 
 * @author Elisa Albertini
 *
 */
public class TimerManagerBuilderImpl implements TimerManagerBuilder {

	// TODO //private final MovementsBuilder movementsToBuild = new
	// MovementsBuilderImpl();
	private Speed speed;
	private Game game;
	private ViewGame view;
	private Movements movements;
	private Holdbox holdbox;
	private TetrisKeyListener controls;
	private boolean isSpeed = false;
	private boolean isGame = false;
	private boolean isView = false;
	private boolean isHoldbox = false;
	private boolean isBuilt = false;
	private boolean isControls = false;

	private static void check(boolean bool) {
		if (!bool)
			throw new IllegalStateException();
	}

	@Override
	public TimerManagerBuilder setSpeed(Speed speed) {
		check(!this.isBuilt);
		this.speed = speed;
		this.isSpeed = true;
		return this;
	}

	@Override
	public TimerManagerBuilder setGame(Game game) {
		check(!this.isBuilt);
		this.game = game;
		this.isGame = true;
		return this;
	}

	@Override
	public TimerManagerBuilder setView(ViewGame view) {
		check(!this.isBuilt);
		this.view = view;
		this.isView = true;
		return this;
	}

	@Override
	public TimerManagerBuilder setHoldbox(Holdbox holdbox) {
		check(!this.isBuilt);
		this.holdbox = holdbox;
		this.isHoldbox = true;
		return this;
	}

	@Override
	public TimerManagerBuilder setControls(TetrisKeyListener controls) {
		check(!this.isBuilt);
		this.controls = controls;
		this.isControls = true;
		return this;
	}

	@Override
	public TimerManager build() {

		check(this.isSpeed);
		check(this.isGame);
		check(this.isView);
		check(this.isHoldbox);
		check(this.isControls);
		check(!this.isBuilt);
		this.isBuilt = true;

		return new TimerManager() {

			private MyTimer timer;

			/**
			 * this method creates a thread of type MyThread and runs it. It wait for its
			 * dies and after that the create a new object Movement with the new current
			 * piece.
			 */
			private void initTimer() {
				MyTimerBuilder tim = new MyTimerBuilderImpl();
				this.timer = tim.setGame(game).setHoldbox(holdbox).setMoviments(movements).setSpeed(speed).setView(view)
						.setControls(controls).build();
				view.drawPiece(game.getCurrent().getPiece(), game.getCurrent().getColor());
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
