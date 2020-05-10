package booster;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import pair.Pair;
import playcontroller.PlayController;

public class Booster1Impl implements Booster {
    private boolean boosterStatus;

    public Booster1Impl(final boolean boosterStatus) {
        this.boosterStatus = boosterStatus;
    }

    @Override
    public void useBooster(final PlayController playController) {
        if (this.boosterStatus) {
            // Value: rowNumber, Key: number of blocks in that row
            final Map<Integer, Integer> repetitionInRow = new HashMap<>();

            // Initialize the Map for each row
            for (int i = 0; i < playController.getGame().getBoard().getColSize(); i++) {
                repetitionInRow.put(i, 0);
            }
            // Each block in put in the repetition map
            for (final Pair<Integer, Integer> coordinate : playController.getGame().getBoard().getBoard().keySet()) {
                repetitionInRow.put(coordinate.getX(), repetitionInRow.get(coordinate.getX()) + 1);
            }

            // This Set will contain all the rowNumber of the rows with 80% or more blocks
            final Set<Integer> rowsToDelete = new HashSet<>();
            for (final int rowNumber : repetitionInRow.keySet()) {
                if (repetitionInRow.get(rowNumber) >= ((playController.getGame().getBoard().getRowSize() / 10) * 8)) {
                    rowsToDelete.add(rowNumber);
                }
            }
            playController.getGame().getBoard().cancelGivenLines(rowsToDelete);
            // playController.getGame().getBoard().updateField();
            // playController.getView().drawBoard(this.game.getBoard().getBoard());
            playController.getGameManagement().eliminationRow();
            this.boosterStatus = false;
        }
    }

    @Override
    public void setBoosterStatus(final boolean boosterStatus) {
        this.boosterStatus = boosterStatus;
    }
}