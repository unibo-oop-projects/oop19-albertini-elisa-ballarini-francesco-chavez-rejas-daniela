package utility;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.nio.file.FileSystems;
import java.util.ArrayList;
import java.util.List;

import GameLogic.Block;
import factories.EnumFactory;

public final class Utils {
	private final static String fileSeparator = FileSystems.getDefault().getSeparator();
	private final static String actualFolder = ".";
	private final static String preFolder = "..";
	private final static String mediaFolder = "media";
	private final static int DEFAULT_SPEED = 3000;
	private final static String FILES_FOLDER = "files";
	private final static String CUSTOM_FILE_NAME = "CustomPieces.ser";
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
		if (CUSTOM_FILE == null) {
			CUSTOM_FILE = new File(getFile(FILES_FOLDER, CUSTOM_FILE_NAME));
			CUSTOM_FILE.getParentFile().mkdir();
			try {
				CUSTOM_FILE.createNewFile();
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		return CUSTOM_FILE;
	}
	
	@SuppressWarnings("unchecked")
	public static List<Block> getCustomPieceList() throws IOException, ClassNotFoundException{
		List<Block> list = new ArrayList<>();

		FileInputStream fileIn = new FileInputStream(getCustomFile());
		ObjectInputStream in = new ObjectInputStream(fileIn);
		if(in.available() > 0) {
			list = (List<Block>) in.readObject();
		}
		in.close();
		fileIn.close();
		return list;
	}
	
}
