package timer;

import java.awt.event.*;
import javax.swing.*;
import playController.*;
import speed.*;

/**
 * This class implements the interface MyTimer.
 */
public final class MyTimerImpl implements MyTimer {
	private final PlayController playController;
	private final ActionListener taskPerformer;
	private final Timer timer;
	
	
	public MyTimerImpl(final PlayController playController) {
		this.playController = playController;
		this.taskPerformer = (actionListener) -> {
			this.action();
		};
		this.timer = new Timer(this.playController.getSpeed().getPause(), taskPerformer);
	}
	
	public Timer getTimer() {
		//this.timer.stop();
		//System.out.println("GAME OVER" + this.timer.getTimer().isRunning());
		this.playController.getSound().play("game_over_sound.wav");
		this.playController.getView().gameOverMenu(this.playController.getGame().getScore().getScore());
		//this.playController.backToMenu();
		System.out.println("GAME OVER");
		return this.timer;
	}

	@Override
	public final void start() {
		this.timer.start();
	}

	@Override
	public final void stop() {
		this.timer.stop();
	}

	@Override
	public final void restart() {
		this.timer.restart();
	}

	/*
	 *This method defines body of the timer.
	 */
	private final void action() {
//TODO
		System.out.println("TIMER 1");
		if (!this.playController.getMovements().dropDown())
			this.placePieceManagement();
		else
			this.playController.getSound().play("movements_sound_1.wav");
		if(!this.playController.getGame().isOver()) {
			//TODO
		System.out.println("TIMER 2");
		if (this.playController.getSpeed().getPause() != this.timer.getDelay()
				&& this.playController.getSpeed().getPause() == Speed.ACCELERATED_SPEED
				|| this.playController.getSpeed().getPause() != this.timer.getDelay()) {
			this.speedChangeManagement();
		}
		// TODO//non penso che qua serva invoke later!!
		SwingUtilities.invokeLater(
				() -> this.playController.getView().drawPiece(this.playController.getGame().getCurrent().getPosition(),
						this.playController.getGame().getCurrent().getColor()));}
		else
			this.gameOverManagement();
	}
	
	private final void speedChangeManagement() {
		this.timer.stop();
		this.timer.setInitialDelay(this.playController.getSpeed().getPause());
		this.timer.restart();
	}
	
	private final void gameOverManagement() {
		this.timer.stop();
		this.playController.getSound().play("game_over_sound.wav");
		this.playController.getView().gameOverMenu(this.playController.getGame().getScore().getScore());
	}
	
	public final void placePieceManagement() {
		System.out.println("no over");
			this.timer.stop();
			this.playController.getGame().placePiece();// notify the death of the piece to the game
			this.playController.getSpeed().initPause(); // set default speed
			this.playController.getView().drawBoard(this.playController.getGame().getBoard().getBoard());// redraw the
			this.timer.setInitialDelay(this.playController.getSpeed().getPause()); // board
			this.playController.getView().setScore(this.playController.getGame().getScore().getScore());
			//if (!this.playController.getGame().isOver()) {
				this.timer.setInitialDelay(this.playController.getSpeed().getPause());
				this.playController.getTimerManager().init();
				this.timer.restart();
//			} else
//				this.gameOverManagement();
	}
	
		

	@Override
	public final void setSpeed(final int newSpeed) {
		this.timer.setInitialDelay(newSpeed);

	}
}
