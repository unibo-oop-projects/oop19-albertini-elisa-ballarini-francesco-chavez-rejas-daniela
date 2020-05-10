package booster;

import java.util.HashSet;
import java.util.Set;
import pair.Pair;
import playcontroller.PlayController;

public class Booster2Impl implements Booster {
    private boolean boosterStatus;

    public Booster2Impl(final boolean boosterStatus) {
        this.boosterStatus = boosterStatus;
    }

    @Override
    public void useBooster(final PlayController playController) {
        if (this.boosterStatus) {
            // By default, it tries to cancel the higher row
            int rowNumber = playController.getGame().getBoard().getColSize() - 1;
            // For each block, if it's in a row lower than rowNumber, the rowNumber gets
            // updated
            for (final Pair<Integer, Integer> coordinate : playController.getGame().getBoard().getBoard().keySet()) {
                if (coordinate.getX() < rowNumber) {
                    rowNumber = coordinate.getX();
                }
            }
            final Set<Integer> rowToDelete = new HashSet<>();
            rowToDelete.add(rowNumber);
            playController.getGame().getBoard().cancelGivenLines(rowToDelete);
            playController.getGameManagement().eliminationRow();
            this.boosterStatus = false;
        }
    }

    @Override
    public void setBoosterStatus(final boolean boosterStatus) {
        this.boosterStatus = boosterStatus;
    }
}