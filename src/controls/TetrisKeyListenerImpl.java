package controls;

import java.awt.event.KeyEvent;
import GameLogic.Game;
import GameLogic.Type;
import gamegraphics.ViewGame;
import movements.Movements;
import projection.Projection;
import sound.Sound;
import speed.Speed;

//KeyListener for the Game
public class TetrisKeyListenerImpl implements TetrisKeyListener {
    private Movements movements;
    private Game game;
    private ViewGame view;
    private Speed speed;
    private Projection projection;
    private Sound sound;

    public TetrisKeyListenerImpl(Movements movements, Game game, Speed speed, Projection projection, Sound sound) {
        this.sound = sound;
        this.movements = movements;
        this.game = game;
        this.speed = speed;
        this.projection = projection;
    }

    @Override
    public void keyTyped(KeyEvent e) {
        // TODO Auto-generated method stub
    }

    @Override
    public void keyPressed(KeyEvent e) {
        // TODO: Add controls for null movements and view

        // LEFT MOVEMENT
        if (e.getKeyCode() == KeyEvent.VK_A || e.getKeyCode() == KeyEvent.VK_LEFT) {
            this.movements.moveLeft();
            this.view.drawPiece(this.game.getCurrent().getPosition(), this.game.getCurrent().getColor());
            this.view.drawProjection(this.projection.newProjection(), this.projection.getColor());
            this.sound.play("movements_sound_2.wav");
        }
        // RIGHT MOVEMENT
        if (e.getKeyCode() == KeyEvent.VK_D || e.getKeyCode() == KeyEvent.VK_RIGHT) {
            this.movements.moveRight();
            this.view.drawPiece(this.game.getCurrent().getPosition(), this.game.getCurrent().getColor());
            this.view.drawProjection(this.projection.newProjection(), this.projection.getColor());
            this.sound.play("movements_sound_2.wav");
        }
        // ROTATE CLOCKWISE
        if (e.getKeyCode() == KeyEvent.VK_E) {
            if (this.game.getCurrent().getType() != Type.O) {
                this.movements.rotateClockwise();
                this.view.drawPiece(this.game.getCurrent().getPosition(), this.game.getCurrent().getColor());
                this.view.drawProjection(this.projection.newProjection(), this.projection.getColor());
                this.sound.play("movements_sound_2.wav");
            }
        }
        // ROTATE COUNTERCLOCKWISE
        if (e.getKeyCode() == KeyEvent.VK_Q) {
            if (this.game.getCurrent().getType() != Type.O) {
                this.movements.rotateCounterclockwise();
                this.view.drawPiece(this.game.getCurrent().getPosition(), this.game.getCurrent().getColor());
                this.view.drawProjection(this.projection.newProjection(), this.projection.getColor());
                this.sound.play("movements_sound_2.wav");
            }
        }
        // HOLDBOX
        if (e.getKeyCode() == KeyEvent.VK_W || e.getKeyCode() == KeyEvent.VK_UP) {
            // if (this.game.hold()) {
            this.game.hold();
            this.view.drawPiece(this.game.getCurrent().getPosition(), this.game.getCurrent().getColor());
            this.view.drawHoldbox(this.game.getCurrent().getCoordinates(), this.game.getCurrent().getColor());
            this.view.drawPreview(this.game.getNext().getCoordinates(), this.game.getNext().getColor());
            this.view.drawProjection(this.projection.newProjection(), this.projection.getColor());
            this.sound.play("movements_sound_2.wav");
            // }
            /*
             * if (this.holdbox.canBeActivated()) {
             * this.view.drawHoldbox(this.game.getCurrent().getCoordinates(),
             * this.game.getCurrent().getColor()); this.holdbox.deactivateAccess();
             * this.holdbox.activate(); }
             */
        }

        // BEGIN ACCELERATION
        if (e.getKeyCode() == KeyEvent.VK_S || e.getKeyCode() == KeyEvent.VK_DOWN) {
            this.speed.acceleratedSpeed();
        }
        // INSTANT POSITIONING
        if (e.getKeyCode() == KeyEvent.VK_SPACE) {
            this.speed.istantPositioning();
            this.view.drawPiece(this.game.getCurrent().getPosition(), this.game.getCurrent().getColor());
            this.sound.play("movements_sound_1.wav");
        }
        // MUTE VOLUME
        if (e.getKeyCode() == KeyEvent.VK_M) {
            if (this.sound.isEnabled()) {
                this.sound.setEnable(false);
            } else {
                this.sound.setEnable(true);
            }
        }

        // ESC - PAUSE
        if (e.getKeyCode() == KeyEvent.VK_ESCAPE) {
            this.view.pauseMenu();
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        // END ACCELERATION
        if (e.getKeyCode() == KeyEvent.VK_S || e.getKeyCode() == KeyEvent.VK_DOWN) {
            this.speed.setSpeedToCurrentLevelSpeed();
        }
    }

    @Override
    public void setMovements(Movements movements) {
        this.movements = movements;
    }

    @Override
    public void setView(ViewGame view) {
        this.view = view;
    }

    @Override
    public void setSpeed(Speed speed) {
        this.speed = speed;
    }
}
