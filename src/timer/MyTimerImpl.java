package timer;

import java.awt.event.*;
import javax.swing.*;
import movements.*;
import playController.*;

/**
 * this class implements the interface MyTimerBuilder and return the
 * implementation of MyTimer
 * 
 * @author Elisa Albertini
 *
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
		this.timer = new Timer(playController.getSpeed().getPause(), taskPerformer);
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
		System.out.println("giù");
		if (!this.playController.getMovements().dropDown())
			this.playController.getTimerManager().timerDeathAndCreation(this.playController.getTimerManager().getDEAD_PLACE());
		// TODO this version has the meccanic implementation of instantPositioning
		if (this.playController.getSpeed().getPause() != this.timer.getDelay()
				&& this.playController.getSpeed().getPause() == this.playController.getSpeed().getAcceleratedSpeed()
				|| this.playController.getSpeed().getPause() != this.timer.getDelay()
						&& this.playController.getSpeed().getPause() == this.playController.getSpeed().getAbsolutePause()) {
			this.playController.getTimerManager().timerDeathAndCreation(this.playController.getTimerManager().getDEAD_SPEED());
		}
		// TODO//non penso che qua serva invoke later!!
		SwingUtilities
				.invokeLater(() -> this.playController.getView().drawPiece(this.playController.getGame().getCurrent().getPiece(),
						this.playController.getGame().getCurrent().getColor()));
		if (this.playController.getHoldBox().isActivated()) {
			//System.out.println("hold");
			this.playController.getHoldBox().deactivate();
			this.playController.getTimerManager().timerDeathAndCreation(playController.getTimerManager().getDEAD_HOLD());
		}
	}

	@Override
	public void setSpeed(final int newSpeed) {
		this.timer.setInitialDelay(newSpeed);

	}
}
