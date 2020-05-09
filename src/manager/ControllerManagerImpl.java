package manager;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import GameLogic.Block;
//import controller.Controller;
import factories.EnumFactory;
import factories.FactoryController;
import level.Levels;
import login.Player;
import utility.Utils;
import view.View;

//TODO Check: inserito final nei campi ovunque
//TODO Check: aggiunto in setController: this.setView
/**
 * 
 *
 */
public class ControllerManagerImpl implements ControllerManager {

    private Levels speed = Utils.getDefaultSpeed();
//    private Controller currentController;
    private final ViewManager viewManager;
    private Optional<Player> player;
    private Optional<List<Block>> tempCustom;
    private Optional<List<Block>> rtCustom;

    /**
     * 
     */
    public ControllerManagerImpl() {
        this.viewManager = new ViewManagerImpl();
        this.player = Optional.empty();
        this.tempCustom = Optional.empty();
        this.rtCustom = Optional.empty();
        System.out.println("Setto dal controlManager il controller di default");
        this.setController(Utils.getDefaultController());
    }

    @Override
    public final void setController(final EnumFactory typeController) {
        System.out.println("-->Cambio controller");
        /* this.currentController = */ FactoryController.createController(typeController, this);
    }

    @Override
    public final void setView(final View view) {
        this.viewManager.setView(view);
        System.out.println("[controllerManager] chiamata setView");
    }

    @Override
    public final Levels getSpeedLevel() {
        return speed;
    }

    @Override
    public final void setSpeed(final Levels speedLevel) {
        this.speed = speedLevel;
    }

    @Override
    public final void setPlayer(final Optional<Player> loggedPlayer) {
        this.player = loggedPlayer;
        System.out.println("[ControllerManager.setPlayer] isEmpty: " + this.player.isEmpty());

    }

    @Override
    public final Optional<Player> getPlayer() {
        return this.player;
    }

    @Override
    public final Optional<List<Block>> getTempCustom() {
        return this.tempCustom;
    }

    @Override
    public final void initRtCustomList() {
        this.rtCustom = Optional.of(new ArrayList<>());
    }

    @Override
    public final Optional<List<Block>> getRtCustom() {
        return this.rtCustom;
    }

    @Override
    public final void setTempCustom(final Optional<List<Block>> gameStartList) {
        System.out.println("[ControllerManagerImpl] gameStartList is present: " + gameStartList.isPresent());
        if (gameStartList.isPresent()) {
            System.out.println("[ControllerManagerImpl] gameStartList size: " + gameStartList.get().size());
        }
//        if (this.tempCustom.isEmpty()) {
//            this.tempCustom = Optional.of(new ArrayList<>());
//        }
//        this.tempCustom.get().addAll(gameStartList);
        System.out.println("[ControllerManagerImpl] setto tempCustom");
        this.tempCustom = gameStartList;
        System.out.println("[ControllerManagerImpl] tempCustom is present: " + this.tempCustom.isPresent());
    }

    // TODO Decomment if the join option of the 2 lists is avaliable
//    public void merge() {
//        if (this.startCustom.isEmpty()) {
//            if (this.player.get().getCustomPiece().size() > 0) {
//                this.startCustom.get().addAll(this.player.get().getCustomPiece());
//            }
//            if (this.tempCustom.isPresent()) {
//                this.startCustom.get().addAll(this.tempCustom.get());
//            }
//        }
//    }
}
