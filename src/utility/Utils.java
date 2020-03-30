package utility;

import java.io.File;
import java.nio.file.FileSystems;

import factories.EnumFactory;

public final class Utils {
	private final static String fileSeparator = FileSystems.getDefault().getSeparator();
	private final static String actualFolder = ".";
	private final static String preFolder = "..";
	private final static String mediaFolder = "media";
	private final static int DEFAULT_SPEED = 3000;
	private final static String FILES_FOLDER = "files";
	private final static String CUSTOM_FILE_NAME = "CustomPieces.txt";
	private final static EnumFactory DEFAULT_CONTROLLER = EnumFactory.MainMenu;
	
	private static File CUSTOM_FILE;
	
	public static EnumFactory getDefaultController() {
		return DEFAULT_CONTROLLER;
	}
	
	public static String getFileSeparator() {
		return fileSeparator;
	}
	
	public static String getMediaPath() {
		return getFolder(mediaFolder);
	}
	
	private static String getFolder(String folderName) {
		return actualFolder + fileSeparator + preFolder + fileSeparator + folderName + fileSeparator;
	}

	public static int defaultSpeed() {
		return DEFAULT_SPEED;
	}
	private static String getFile(String folderName, String fileName) {
		return getFolder(folderName).concat(fileName);
	}
	public static File getCustomFile() {
		if (!CUSTOM_FILE.exists()) {
			CUSTOM_FILE = new File(getFile(FILES_FOLDER, CUSTOM_FILE_NAME));
		}
		return CUSTOM_FILE;
	}
	
	
}
