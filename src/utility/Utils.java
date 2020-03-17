package utility;

import java.nio.file.FileSystems;

public final class Utils {
	private final static String fileSeparator = FileSystems.getDefault().getSeparator();
	private final static String actualFolder = ".";
	private final static String preFolder = "..";
	private final static String mediaFolder = "media";



	public static String getFileSeparator() {
		return fileSeparator;
	}
	
	public static String getMediaPath() {
		return actualFolder + fileSeparator + preFolder + fileSeparator + mediaFolder + fileSeparator;
	}
}
