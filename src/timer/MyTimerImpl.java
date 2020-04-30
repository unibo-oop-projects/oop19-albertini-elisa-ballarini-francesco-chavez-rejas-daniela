package timer;

import java.awt.event.*;
import javax.swing.*;

import GameLogic.Type;
import playController.*;
import speed.Speed;


/**
 * This class implements the interface MyTimer.
 */
public final class MyTimerImpl implements MyTimer {
	private final PlayController playController;
	private final ActionListener taskPerformer;
	private final Timer timer;
	
	public MyTimerImpl(PlayController playController) {
		this.playController = playController;
		//TODO//lamda??
		this.taskPerformer = new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				action();
			}
		};
		this.timer = new Timer(this.playController.getSpeed().getPause(), taskPerformer);
	}

	@Override
	public void start() {
		this.timer.start();
	}

	@Override
	public void stop() {
		this.timer.stop();
	}

	@Override
	public void restart() {
		this.timer.restart();
	}

	private void action() {
		if(this.playController.getGame().getCurrent().getType() == Type.CUSTOM) {
		System.out.println("===>"+this.playController.getGame().getCurrent().getCoordinates());
		System.out.println(this.playController.getGame().getCurrent().getCenter());
		}else if(this.playController.getGame().getCurrent().getType() == Type.I) {
			System.out.println("    "+this.playController.getGame().getCurrent().getCoordinates());
			System.out.println(this.playController.getGame().getCurrent().getCenter());
		}
		//System.out.println("vado");
		//TODO// il fatto che venga controllato prima dropDown potrebbe far si che il pezzo che viene holdato
		//vada giù prima di holdare e quindi in quel caso andrebbero messi sopra prima gli altri controlli
		//tuttavia facendo così il pezzo va giù anche quando non dovrebbe!! BISOGNA CONTROLLARE
		if (!this.playController.getMovements().dropDown())
			this.playController.getTimerManager().timerDeathAndCreation(TimerManager.DEAD_PLACE);
		// TODO this version has the meccanic implementation of instantPositioning
		if (this.playController.getSpeed().getPause() != this.timer.getDelay()
				&& this.playController.getSpeed().getPause() == Speed.ACCELERATED_SPEED
				|| this.playController.getSpeed().getPause() != this.timer.getDelay()
						&& this.playController.getSpeed().getPause() == this.playController.getSpeed().getAbsolutePause()) {
			//AL POSTO DI GETABSOLUTE va messo l'accesso da game del level//TODO
			this.playController.getTimerManager().timerDeathAndCreation(TimerManager.DEAD_SPEED);
		}
		// TODO//non penso che qua serva invoke later!!
		//TODO NO
		SwingUtilities
				.invokeLater(() -> this.playController.getView().drawPiece(this.playController.getGame().getCurrent().getPiece(),
						this.playController.getGame().getCurrent().getColor()));
		//TODO provvisorio
		/*this.playController.getView().drawProjection(this.playController.getProjection().newProjection(),
				this.playController.getProjection().getColor());*/
		if (this.playController.getHoldBox().isActivated()) {
			//System.out.println("hold");
			this.playController.getHoldBox().deactivate();
			this.playController.getTimerManager().timerDeathAndCreation(TimerManager.DEAD_SPEED);
		}
	}

	@Override
	public void setSpeed(final int newSpeed) {
		this.timer.setInitialDelay(newSpeed);

	}
}
