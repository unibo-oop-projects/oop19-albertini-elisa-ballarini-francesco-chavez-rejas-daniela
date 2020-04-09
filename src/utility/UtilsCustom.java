package utility;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.List;

import GameLogic.Block;

public class UtilsCustom {

//	private final static String sep = FileSystems.getDefault().getSeparator();
//	private final static String folder = "resources" + sep + "Files";
//	private final static String pathFileCustom = folder + sep + "CustomPieceList.ser";
//	
//	private final static File sourceFolder = new File(UtilsCustom.folder);
//	private final static File customFile = new File(UtilsCustom.pathFileCustom);
	
	private static final String FS = File.separator;
	private static final String CURRENTPATH = new File(".").toString();
    private static final File CUSTOMRECIPEFOLDER = new File(CURRENTPATH + FS + "CustomFile");
	private static final File TEMPFILE = new File(CUSTOMRECIPEFOLDER.toString()+FS+"CustomPieceList.ser");
	
	private static boolean useCustom = false;
	
	public static void setCheckUse(boolean tick) {
		UtilsCustom.useCustom = tick;
	}
	
	public static boolean getCheckUse() {
		return UtilsCustom.useCustom;
	}
	
	/**
     * Initializes the custom folder.
     * 
     * @param folder
     *            to be initialized.
     */
    private static void folderInit() {
		CUSTOMRECIPEFOLDER.mkdir();
		try {
			TEMPFILE.createNewFile();
		} catch (IOException e1) {
			System.out.println("File non creato!");
			e1.printStackTrace();
		}
	}
    
    public static long lenghtOFCustomFile() {
    	return TEMPFILE.length();
    }
    
    public static void writeOnFile(List<Block> list) throws IOException {
    	folderInit();
    	FileOutputStream fileOut = new FileOutputStream(TEMPFILE);
        ObjectOutputStream objectOut = new ObjectOutputStream(fileOut);
        objectOut.writeObject(list);
        objectOut.close();
        System.out.println("The Object  was succesfully written to a file");
    }
    
    public static List<Block> readFromFile() throws IOException, ClassNotFoundException {
    	FileInputStream fileIn = new FileInputStream(TEMPFILE);
        ObjectInputStream objectIn = new ObjectInputStream(fileIn);

        @SuppressWarnings("unchecked")
		List<Block> obj = (List<Block>) objectIn.readObject();
        System.out.println("The Object has been read from the file");
        objectIn.close();
		return obj;
    	
    }
    
    
    
    /*
     * 
     * 
     * 
     * 
     * 
     */
	
//	@SuppressWarnings({ "resource", "unchecked" })
//	public static List<Block> getCustomPieceList() throws IOException, ClassNotFoundException{
//		initCustomFile();
//		List<Block> tempList = new ArrayList<Block>();
//		
//		if(checkCustomPieceList()) {
//			FileInputStream fileIn = new FileInputStream(sourceFolder);
//			ObjectInputStream in = new ObjectInputStream(fileIn);
//			tempList = (List<Block>) in.readObject();
//		}
//		System.out.println(tempList);
//		return tempList;
//	}
//	
//	public static boolean checkCustomPieceList() {
//		return customFile.length() > 0;
//	}
//	
//	public static File getCustomFile() {
//		UtilsCustom.initCustomFile();
//		return customFile;
//	}
//	
//	private static void initCustomFile() {
//		sourceFolder.mkdirs();
//		try {
//			customFile.createNewFile();
//			customFile.setExecutable(true);
//			customFile.setReadable(true);
//			customFile.setWritable(true);
//		} catch (IOException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}
//	}
//	
//	public void addBlock(Block newPiece) {
//		try {
//			List<Block> oldList = UtilsCustom.getCustomPieceList();
//			oldList.add(newPiece);
//		} catch (ClassNotFoundException | IOException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}
//	}
	
	

}
