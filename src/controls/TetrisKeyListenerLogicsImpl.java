package controls;

import booster.Booster;
import booster.Booster1Impl;
import booster.Booster2Impl;
import booster.Booster3Impl;
import gamegraphics.ViewGame;
import gamelogic.Game;
import movements.Movements;
import piece.Type;
import playcontroller.PlayController;
import projection.Projection;
import sound.Sound;
import speed.Speed;

public class TetrisKeyListenerLogicsImpl implements TetrisKeyListenerLogics {
    final private Game game;
    final private Projection projection;
    final private Sound sound;
    final private PlayController playController;
    final private Booster booster1, booster2, booster3;
    private ViewGame view;
    private Speed speed;
    private Movements movements;

    static private String soundNamePositioning = "movements_sound_1.wav";
    static private String soundNameMovements = "movements_sound_2.wav";

    public TetrisKeyListenerLogicsImpl(final PlayController playController) {
        this.playController = playController;
        this.sound = this.playController.getSound();
        this.movements = this.playController.getMovements();
        this.game = this.playController.getGame();
        this.speed = this.playController.getSpeed();
        this.projection = this.playController.getProjection();

        this.booster1 = new Booster1Impl(true);
        this.booster2 = new Booster2Impl(true);
        this.booster3 = new Booster3Impl(true);
    }

    @Override
    public void moveLeft() {
        if (this.view != null) {
            this.movements.moveLeft();
            this.view.drawPiece(this.game.getCurrent().getPosition(), this.game.getCurrent().getColor());
            this.view.drawProjection(this.projection.newProjection(), this.projection.getColor());
            this.sound.play(soundNameMovements);
        }
    }

    @Override
    public void moveRight() {
        if (this.view != null) {
            this.movements.moveRight();
            this.view.drawPiece(this.game.getCurrent().getPosition(), this.game.getCurrent().getColor());
            this.view.drawProjection(this.projection.newProjection(), this.projection.getColor());
            this.sound.play(soundNameMovements);
        }
    }

    @Override
    public void rotateClockwise() {
        if (this.game.getCurrent().getType() != Type.O && this.view != null) {
            this.movements.rotateClockwise();
            this.view.drawPiece(this.game.getCurrent().getPosition(), this.game.getCurrent().getColor());
            this.view.drawProjection(this.projection.newProjection(), this.projection.getColor());
            this.sound.play(soundNameMovements);
        }
    }

    @Override
    public void rotateCounterClockwise() {
        if (this.game.getCurrent().getType() != Type.O && this.view != null) {
            this.movements.rotateCounterclockwise();
            this.view.drawPiece(this.game.getCurrent().getPosition(), this.game.getCurrent().getColor());
            this.view.drawProjection(this.projection.newProjection(), this.projection.getColor());
            this.sound.play(soundNameMovements);
        }
    }

    @Override
    public void useHoldbox() {
        if (this.game.getHoldBox().canHold() && this.view != null) {
            this.view.drawHoldbox(this.game.getCurrent().getCoordinates(), this.game.getCurrent().getColor());
            this.game.hold();
            this.view.drawPiece(this.game.getCurrent().getPosition(), this.game.getCurrent().getColor());
            this.view.drawProjection(this.projection.newProjection(), this.projection.getColor());
            this.view.drawPreview(this.game.getNext().getCoordinates(), this.game.getNext().getColor());
            this.sound.play(soundNameMovements);
        }
    }

    @Override
    public void beginAcceleration() {
        this.speed.acceleratedSpeed();
    }

    @Override
    public void endAcceleration() {
        this.speed.setSpeedToCurrentLevelSpeed();
    }

    @Override
    public void instantPositioning() {
        if (this.view != null) {
            this.playController.stop();
            this.speed.istantPositioning();
            this.playController.getGameManagement().placePiece();
            this.view.drawPiece(this.game.getCurrent().getPosition(), this.game.getCurrent().getColor());
            this.sound.play(soundNamePositioning);
        }
    }

    @Override
    public void muteVolume() {
        if (this.sound.isEnabled()) {
            this.sound.setEnable(false);
        } else {
            this.sound.setEnable(true);
        }
    }

    @Override
    public void pauseGame() {
        if (this.view != null) {
            this.view.pauseMenu();
        }
    }

    @Override
    public void cancelMultipleLines() {
        if (this.view != null) {
            this.booster1.useBooster(this.playController);
        }
    }

    @Override
    public void cancelTopLine() {
        if (this.view != null) {
            this.booster2.useBooster(this.playController);
        }
    }

    @Override
    public void setMovements(final Movements movements) {
        this.movements = movements;
    }

    @Override
    public void setView(final ViewGame view) {
        this.view = view;
    }

    @Override
    public void setSpeed(final Speed speed) {
        this.speed = speed;
    }

    @Override
    public void setBooster1(final boolean status) {
        this.booster1.setBoosterStatus(status);
    }

    @Override
    public void setBooster2(final boolean status) {
        this.booster2.setBoosterStatus(status);
    }

    @Override
    public void setBooster3(final boolean status) {
        this.booster3.setBoosterStatus(status);
    }

    @Override
    public final void switchPiece() {
        if (this.view != null) {
            this.booster3.useBooster(this.playController);
        }
    }
}