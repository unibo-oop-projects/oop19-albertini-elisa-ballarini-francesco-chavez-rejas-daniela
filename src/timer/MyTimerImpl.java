package timer;

import java.awt.event.*;
import javax.swing.*;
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

	private final void action() {
		
		if (!this.playController.getMovements().dropDown())
			this.playController.getTimerManager().timerDeathAndCreation(TimerManager.DEAD_PLACE);
		else
			this.playController.getSound().play("movements_sound_1.wav");
		
		if (this.playController.getSpeed().getPause() != this.timer.getDelay()
				&& this.playController.getSpeed().getPause() == Speed.ACCELERATED_SPEED
				|| this.playController.getSpeed().getPause() != this.timer.getDelay()
						&& this.playController.getSpeed().getPause() == this.playController.getGame().getScore().getLevel().getSpeed()) {
			this.playController.getTimerManager().timerDeathAndCreation(TimerManager.DEAD_SPEED);
		}
		// TODO//non penso che qua serva invoke later!!
		SwingUtilities
				.invokeLater(() -> this.playController.getView().drawPiece(this.playController.getGame().getCurrent().getPosition(),
						this.playController.getGame().getCurrent().getColor()));
//		//TODO provvisorio
//		this.playController.getView().drawProjection(this.playController.getProjection().newProjection(),
//				this.playController.getProjection().getColor());
	}

	@Override
	public final void setSpeed(int newSpeed) {
		this.timer.setInitialDelay(newSpeed);

	}
}
