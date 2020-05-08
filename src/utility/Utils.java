package utility;

//import java.nio.file.FileSystems;
import factories.EnumFactory;
import level.Levels;

/**
 * Utility class of default parameters of the application.
 */
public final class Utils {
//    private static final String fileSeparator = FileSystems.getDefault().getSeparator();
//    private static final String actualFolder = ".";
//    private static final String preFolder = "..";
//    private static final String mediaFolder = "media";
    private static final Levels DEFAULT_SPEED = Levels.LEVEL_1;
//  private final static String FILES_FOLDER = "files";
    private static final EnumFactory DEFAULT_CONTROLLER = EnumFactory.MENU;

//  private static Levels selectedSpeed = Utils.DEFAULT_SPEED;

    private Utils() {
    }

    /**
     * @return an enumeration that identifies the default start level of the game.
     */
    public static Levels getDefaultSpeed() {
        return Utils.DEFAULT_SPEED;
    }

//    public static int getStartSpeed() {
//        return Utils.selectedSpeed;
//    }
//
//    public static void setStartSpeed(final int startSpeed) {
//        Utils.selectedSpeed = startSpeed;
//    }

    /**
     * @return an enumeration that identifies the default controller of the
     *         application.
     */
    public static EnumFactory getDefaultController() {
        return DEFAULT_CONTROLLER;
    }

    /** Usando ClassLoader.get... non servono i seguenti 3 metodi **/

//    public static String getFileSeparator() {
//        return fileSeparator;
//    }
//
//    public static String getMediaPath() {
//        return getFolder(mediaFolder);
//    }
//
//    private static String getFolder(String folderName) {
//        return actualFolder + fileSeparator + preFolder + fileSeparator + folderName + fileSeparator;
//    }
    /****/

//    private static String getFile(String folderName, String fileName) {
//        return getFolder(folderName).concat(fileName);
//    }
//
//    public static File getCustomFile() {
//        if (CUSTOM_FILE == null) {
//            CUSTOM_FILE = new File(getFile(FILES_FOLDER, CUSTOM_FILE_NAME));
//            CUSTOM_FILE.getParentFile().mkdir();
//            try {
//                CUSTOM_FILE.createNewFile();
//            } catch (IOException e) {
//                // TODO Auto-generated catch block
//                e.printStackTrace();
//            }
//        }
//        return CUSTOM_FILE;
//    }

}
