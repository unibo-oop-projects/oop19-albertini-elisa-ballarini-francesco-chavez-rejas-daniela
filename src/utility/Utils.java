package utility;

import java.nio.file.FileSystems;
import factories.EnumFactory;
import level.Levels;

public final class Utils {
	private final static String fileSeparator = FileSystems.getDefault().getSeparator();
	private final static String actualFolder = ".";
	private final static String preFolder = "..";
	private final static String mediaFolder = "media";
	private final static Levels DEFAULT_SPEED = Levels.LEVEL_1;
//	private final static String FILES_FOLDER = "files";
	private final static EnumFactory DEFAULT_CONTROLLER = EnumFactory.MainMenu;
	
//	private static Levels selectedSpeed = Utils.DEFAULT_SPEED;
	
	public static Levels getDefaultSpeed() {
		return Utils.DEFAULT_SPEED;
	}
//	
//	public static int getStartSpeed() {
//		return Utils.selectedSpeed;
//	}
//	
//	public static void setStartSpeed(final int startSpeed) {
//		Utils.selectedSpeed = startSpeed;
//	}
	
	public static EnumFactory getDefaultController() {
		return DEFAULT_CONTROLLER;
	}
	
	/**Usando ClassLoader.get... non servono i seguenti 3 metodi**/
	
	public static String getFileSeparator() {
		return fileSeparator;
	}
	
	public static String getMediaPath() {
		return getFolder(mediaFolder);
	}
	
	private static String getFolder(String folderName) {
		return actualFolder + fileSeparator + preFolder + fileSeparator + folderName + fileSeparator;
	}
	/****/

//	private static String getFile(String folderName, String fileName) {
//		return getFolder(folderName).concat(fileName);
//	}
//	public static File getCustomFile() {
//		if (CUSTOM_FILE == null) {
//			CUSTOM_FILE = new File(getFile(FILES_FOLDER, CUSTOM_FILE_NAME));
//			CUSTOM_FILE.getParentFile().mkdir();
//			try {
//				CUSTOM_FILE.createNewFile();
//			} catch (IOException e) {
//				// TODO Auto-generated catch block
//				e.printStackTrace();
//			}
//		}
//		return CUSTOM_FILE;
//	}
		
}
