package utility;

//import java.nio.file.FileSystems;
import factories.EnumFactory;
import level.Levels;

/**
 * Utility class of default parameters of the application.
 */
public final class Utils {
    
    private static final Levels DEFAULT_SPEED = Levels.LEVEL_1;
    private static final EnumFactory DEFAULT_CONTROLLER = EnumFactory.MENU;

    private Utils() {
    }

    /**
     * @return an enumeration that identifies the default start level of the game.
     */
    public static Levels getDefaultSpeed() {
        return Utils.DEFAULT_SPEED;
    }

    /**
     * @return an enumeration that identifies the default controller of the
     *         application.
     */
    public static EnumFactory getDefaultController() {
        return DEFAULT_CONTROLLER;
    }

}
