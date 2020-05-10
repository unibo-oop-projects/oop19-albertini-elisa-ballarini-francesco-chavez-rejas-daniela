package controls;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import javax.swing.KeyStroke;

import GameLogic.Game;
import GameLogic.Type;
import gamegraphics.ViewGame;
import movements.Movements;
import pair.Pair;
import playcontroller.PlayController;
import projection.Projection;
import sound.Sound;
import speed.Speed;

public class TetrisKeyListenerLogicsImpl implements TetrisKeyListenerLogics {
    private Movements movements;
    final private Game game;
    private ViewGame view;
    private Speed speed;
    final private Projection projection;
    final private Sound sound;
    final private PlayController playController;
    private boolean booster1Usable;
    private boolean booster2Usable;

    static private String soundNamePositioning = "movements_sound_1.wav";
    static private String soundNameMovements = "movements_sound_2.wav";
    
    public TetrisKeyListenerLogicsImpl(final PlayController playController) {
        this.playController = playController;
        this.sound = this.playController.getSound();
        this.movements = this.playController.getMovements();
        this.game = this.playController.getGame();
        this.speed = this.playController.getSpeed();
        this.projection = this.playController.getProjection();

        this.booster1Usable = true;
        this.booster2Usable = true;
    }

    @Override
    public void moveLeft() {
        this.movements.moveLeft();
        this.view.drawPiece(this.game.getCurrent().getPosition(), this.game.getCurrent().getColor());
        this.view.drawProjection(this.projection.newProjection(), this.projection.getColor());
        this.sound.play(soundNameMovements);
    }

    @Override
    public void moveRight() {
        this.movements.moveRight();
        this.view.drawPiece(this.game.getCurrent().getPosition(), this.game.getCurrent().getColor());
        this.view.drawProjection(this.projection.newProjection(), this.projection.getColor());
        this.sound.play(soundNameMovements);
    }

    @Override
    public void rotateClockwise() {
        if (this.game.getCurrent().getType() != Type.O) {
            this.movements.rotateClockwise();
            this.view.drawPiece(this.game.getCurrent().getPosition(), this.game.getCurrent().getColor());
            this.view.drawProjection(this.projection.newProjection(), this.projection.getColor());
            this.sound.play(soundNameMovements);
        }
    }

    @Override
    public void rotateCounterClockwise() {
        if (this.game.getCurrent().getType() != Type.O) {
            this.movements.rotateCounterclockwise();
            this.view.drawPiece(this.game.getCurrent().getPosition(), this.game.getCurrent().getColor());
            this.view.drawProjection(this.projection.newProjection(), this.projection.getColor());
            this.sound.play(soundNameMovements);
        }
    }

    @Override
    public void useHoldbox() {
        if (this.game.getHoldBox().canHold()) {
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
        this.playController.stop();
        this.speed.istantPositioning();
        this.playController.getGameManagement().placePiece();
        this.view.drawPiece(this.game.getCurrent().getPosition(), this.game.getCurrent().getColor());
        this.sound.play(soundNamePositioning);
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
        this.view.pauseMenu();
    }

    @Override
    public void cancelMultipleLines() {
        if (this.booster1Usable) {
            //Value: rowNumber, Key: number of blocks in that row
            final Map<Integer, Integer> repetitionInRow = new HashMap<>();

            //Initialize the Map for each row
            for (int i = 0; i < this.game.getBoard().getColSize(); i++) {
                repetitionInRow.put(i, 0);
            }
            //Each block in put in the repetition map
            for (final Pair<Integer, Integer> coordinate : this.game.getBoard().getBoard().keySet()) {
                repetitionInRow.put(coordinate.getX(), repetitionInRow.get(coordinate.getX()) + 1);
            }

            // This Set will contain all the rowNumber of the rows with 80% or more blocks
            final Set<Integer> rowsToDelete = new HashSet<>();
            for (final int rowNumber : repetitionInRow.keySet()) {
                if (repetitionInRow.get(rowNumber) >= ((this.game.getBoard().getRowSize() / 10) * 8)) {
                    rowsToDelete.add(rowNumber);
                }
            }
            this.game.getBoard().cancelGivenLines(rowsToDelete);
            //this.game.getBoard().updateField();
            //this.view.drawBoard(this.game.getBoard().getBoard());
            this.playController.getGameManagement().eliminationRow();
            this.booster1Usable = false;
        }
    }

    @Override
    public void cancelTopLine() {
        if (this.booster2Usable) {
            //By default, it tries to cancel the higher row
            int rowNumber = this.game.getBoard().getColSize() - 1;
            //For each block, if it's in a row lower than rowNumber, the rowNumber gets updated
            for (final Pair<Integer, Integer> coordinate : this.game.getBoard().getBoard().keySet()) {
                if (coordinate.getX() < rowNumber) {
                    rowNumber = coordinate.getX();
                }
            }
            final Set<Integer> rowToDelete = new HashSet<>();
            rowToDelete.add(rowNumber);
            this.game.getBoard().cancelGivenLines(rowToDelete);
            this.playController.getGameManagement().eliminationRow();
            this.booster2Usable = false;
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
        this.booster1Usable = status;
    }

    @Override
    public void setBooster2(final boolean status) {
        this.booster2Usable = status;
    }
}
