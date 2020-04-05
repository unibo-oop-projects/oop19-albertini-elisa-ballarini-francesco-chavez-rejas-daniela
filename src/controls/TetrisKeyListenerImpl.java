package controls;

import java.awt.event.KeyEvent;
import GameLogic.Game;
import gameGraphics.ViewGame;
import holdbox.Holdbox;
import movements.Movements;
import speed.Speed;

//KeyListener for the Game
public class TetrisKeyListenerImpl implements TetrisKeyListener {
	private Movements movements;
	private Holdbox holdbox;
	private Game game;
	private ViewGame view;
	private Speed speed;
	
	public TetrisKeyListenerImpl(Movements movements, Holdbox holdbox, Game game, ViewGame view, Speed speed) {
		this.movements = movements;
		this.holdbox = holdbox;
		this.game = game;
		this.view = view;
		this.speed = speed;
	}
	
	@Override
	public void keyTyped(KeyEvent e) {
		// TODO Auto-generated method stub
	}

	@Override
	public void keyPressed(KeyEvent e) {
		//LEFT MOVEMENT
		if (e.getKeyCode()==KeyEvent.VK_A || e.getKeyCode()==KeyEvent.VK_LEFT) {
			this.movements.moveLeft();
			this.view.drawPiece(this.game.getCurrent().getCoordinates(), this.game.getCurrent().getColor());
		}
		//RIGHT MOVEMENT
		if (e.getKeyCode()==KeyEvent.VK_D || e.getKeyCode()==KeyEvent.VK_RIGHT) {
			this.movements.moveRight();
			this.view.drawPiece(this.game.getCurrent().getCoordinates(), this.game.getCurrent().getColor());
		}
		//ROTATE CLOCKWISE
		if (e.getKeyCode()==KeyEvent.VK_E) {
			this.movements.rotateClockwise();
			this.view.drawPiece(this.game.getCurrent().getCoordinates(), this.game.getCurrent().getColor());
		}
		//ROTATE COUNTERCLOCKWISE
		if (e.getKeyCode()==KeyEvent.VK_Q) {
			this.movements.rotateCounterclockwise();
			this.view.drawPiece(this.game.getCurrent().getCoordinates(), this.game.getCurrent().getColor());
		}
		//HOLDBOX
		if (e.getKeyCode()==KeyEvent.VK_W || e.getKeyCode()==KeyEvent.VK_UP) {
			if (this.holdbox.canBeActivated()) {
				this.holdbox.deactivateAccess();
				this.holdbox.activate();
			}
		}
		//BEGIN ACCELERATION
		if (e.getKeyCode()==KeyEvent.VK_S || e.getKeyCode()==KeyEvent.VK_DOWN) {
			this.speed.acceleratedSpeed();
		}
		//INSTANT POSITIONING
		if (e.getKeyCode()==KeyEvent.VK_SPACE) {
			this.speed.istantPositioning();
			this.view.drawPiece(this.game.getCurrent().getCoordinates(), this.game.getCurrent().getColor());
		}
		
		//ESC
		if (e.getKeyCode()==KeyEvent.VK_ESCAPE) {
			//TODO: Pause Function
		}
	}

	@Override
	public void keyReleased(KeyEvent e) {
		//END ACCELERATION
		if (e.getKeyCode()==KeyEvent.VK_S || e.getKeyCode()==KeyEvent.VK_DOWN) {
			this.speed.initPause();
		}
	}
	
	@Override
	public void setMovements(Movements movements) {
		this.movements=movements;
	}

	@Override
	public void setHoldbox(Holdbox holdbox) {
		this.holdbox=holdbox;
	}

	@Override
	public void setSpeed(Speed speed) {
		this.speed=speed;
	}
	
	/*
	public static void main(String[] args) {				//For Testing
        JFrame frame = new JFrame("KeyListener Demo");
        frame.addKeyListener(new TetrisKeyListenerImpl());
        frame.setSize(500,500);
        frame.pack();
        frame.setVisible(true);
    }
	*/
}
