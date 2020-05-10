package booster;

import playcontroller.PlayController;

public interface Booster {
    /**
     * Uses the Booster
     * 
     * @param playController
     */
    void useBooster(PlayController playController);

    /**
     * Sets the Status for the usage of the booster
     * (true = it can be used, false = it can't be used)
     * 
     * @param status
     */
    void setBoosterStatus(boolean status);
}