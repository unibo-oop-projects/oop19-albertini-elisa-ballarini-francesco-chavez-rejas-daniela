package controller;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import GameLogic.Block;
import factories.EnumFactory;
import level.Levels;
import manager.ControllerManager;
import utility.UtilsPlayer;
import view.View;
import view.ViewSettingsImpl;

/**
 * Class that implements {@linkplain ControllerSettings}.
 * 
 * @see ControllerSettings.
 */
public class SettingsImpl implements ControllerSettings {

    private final View view;
    private final ControllerManager manager;

    /**
     * @param manager : controller manager of the application.
     */
    public SettingsImpl(final ControllerManager manager) {
        this.manager = manager;
        System.out.println("[SettingsImpl] azzero il tempCustomList");
        this.manager.setTempCustom(Optional.empty());
        this.view = new ViewSettingsImpl(this);
        this.manager.setView(view);
    }

    @Override
    public final void chageController(final EnumFactory type) {
        this.manager.setController(type);
    }

    @Override
    public final void setStartLevel(final Levels startLevel) {
        this.manager.setSpeed(startLevel);
    }

    @Override
    public final boolean isPlayerPresent() {
        return this.manager.getPlayer().isPresent();
    }

    @Override
    public final void setCustomList() {
        this.manager.setTempCustom(this.getCustomList());
    }

    private Optional<List<Block>> getCustomList() {
        Optional<List<Block>> tempList = Optional.empty();

        if (this.manager.getPlayer().isPresent()) {
            if (this.manager.getPlayer().get().getCustomPiece().isPresent()) {
                tempList = Optional.of(UtilsPlayer.getBlockList(this.manager.getPlayer().get().getCustomPiece().get()));
            }
        } else {
            if (this.manager.getRtCustom().isPresent()) {
                tempList = this.manager.getRtCustom();
            }
        }
        return tempList;
    }

    @Override
    public final ControllerManager getManager() {
        return this.manager;
    }

    @Override
    public final boolean checkCustomsPresent() {
        if (this.getCustomList().isEmpty()) {
            return false;
        }
        return true;
    }

}
