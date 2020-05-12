package controls;

import java.awt.event.KeyEvent;
import gamegraphics.ViewGame;
import movements.Movements;
import playcontroller.PlayController;
import speed.Speed;

/**
 * KeyListener for the Game
 * 
 */
public class TetrisKeyListenerImpl implements TetrisKeyListener {
    private final TetrisKeyListenerLogics logics;

    public TetrisKeyListenerImpl(final PlayController playController) {
        this.logics = new TetrisKeyListenerLogicsImpl(playController);
    }

    @Override
    public void keyTyped(final KeyEvent e) {
    }

    @Override
    public void keyPressed(final KeyEvent e) {
        // LEFT MOVEMENT
        if (e.getKeyCode() == KeyEvent.VK_A || e.getKeyCode() == KeyEvent.VK_LEFT) {
            this.logics.moveLeft();
        }
        // RIGHT MOVEMENT
        if (e.getKeyCode() == KeyEvent.VK_D || e.getKeyCode() == KeyEvent.VK_RIGHT) {
            this.logics.moveRight();
        }
        // ROTATE CLOCKWISE
        if (e.getKeyCode() == KeyEvent.VK_E) {
            this.logics.rotateClockwise();
        }
        // ROTATE COUNTERCLOCKWISE
        if (e.getKeyCode() == KeyEvent.VK_Q) {
            this.logics.rotateCounterClockwise();
        }
        // HOLDBOX
        if (e.getKeyCode() == KeyEvent.VK_W || e.getKeyCode() == KeyEvent.VK_UP) {
            this.logics.useHoldbox();
        }
        // BEGIN ACCELERATION
        if (e.getKeyCode() == KeyEvent.VK_S || e.getKeyCode() == KeyEvent.VK_DOWN) {
            this.logics.beginAcceleration();
        }
        // INSTANT POSITIONING
        if (e.getKeyCode() == KeyEvent.VK_SPACE) {
            this.logics.instantPositioning();
        }
        // MUTE VOLUME
        if (e.getKeyCode() == KeyEvent.VK_M) {
            this.logics.muteVolume();
        }
        // ESC - PAUSE
        if (e.getKeyCode() == KeyEvent.VK_ESCAPE) {
            this.logics.pauseGame();
        }
        // BOOSTER 1
        // When pressed, deletes all the rows with 80% or more blocks in it
        if (e.getKeyCode() == KeyEvent.VK_1) {
            this.logics.cancelMultipleLines();
        }
        // BOOSTER 2
        // When pressed, deletes the top row
        if (e.getKeyCode() == KeyEvent.VK_2) {
            this.logics.cancelTopLine();
        }
        
        //BOOSTER 3
        // When pressed, deletes the first row from the button
        if(e.getKeyCode() == KeyEvent.VK_3) {
            this.logics.switchPiece();
        }
    }

    @Override
    public void keyReleased(final KeyEvent e) {
        // END ACCELERATION
        if (e.getKeyCode() == KeyEvent.VK_S || e.getKeyCode() == KeyEvent.VK_DOWN) {
            this.logics.endAcceleration();
        }
    }

    @Override
    public void setMovements(final Movements movements) {
        this.logics.setMovements(movements);
    }

    @Override
    public void setView(final ViewGame view) {
        this.logics.setView(view);
    }

    @Override
    public void setSpeed(final Speed speed) {
        this.logics.setSpeed(speed);
    }

    @Override
    public void enableBooster1() {
        this.logics.setBooster1(true);
    }

    @Override
    public void enableBooster2() {
        this.logics.setBooster2(true);
    }
    
    //TODO Dani's change
    @Override
    public void enableBooster3() {
        this.logics.setBooster3(true);
    }
}