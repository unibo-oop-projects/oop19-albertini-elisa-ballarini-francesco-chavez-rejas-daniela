package utility;

import java.io.File;
import com.fasterxml.jackson.annotation.JsonInclude.Include;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jdk8.Jdk8Module;

import login.CustomPieces;
import login.CustomPiecesImpl;
import login.Player;
import login.PlayerImpl;

public final class UtilsPlayer {
	
	private static final String FS = File.separator;
	private static final String CURRENT_PATH = new File(".").toString();
    private static final File PLAYERS_FOLDER = new File(CURRENT_PATH + FS + "JSON_Players");
    private static final File CUSTOM_FOLDER = new File(CURRENT_PATH + FS + "JSON_Custom");

//	private static final File TEMPFILE = new File(PLAYERS_FOLDER.toString()+FS+"CustomPieceList.ser");
	
    public static String getCustomFolder() {
    	return CUSTOM_FOLDER.toString();
    }
    
    public static String getJSONPlayerFile(String playerName) {
    	return playerName+".json";
    }
    
	public static void writeJSON(Player writePlayer) {
		initFolder(PLAYERS_FOLDER);
//		ObjectMapper mapper = new ObjectMapper();
//		mapper.registerModule(new Jdk8Module());
		
		ObjectMapper mapper = registerJdkModuleAndGetMapper();
		mapper.setSerializationInclusion(Include.NON_NULL);
		 
        /**
         * Write object to file
         */
        try {
            mapper.writerWithDefaultPrettyPrinter().writeValue(new File(PLAYERS_FOLDER+ FS + writePlayer.getName()+".json"), writePlayer);//Plain JSON
//            mapper.writerWithDefaultPrettyPrinter().writeValue(new File("result.json"), carFleet);//Prettified JSON
        } catch (Exception e) {
            e.printStackTrace();
        }
	}
	
	private static ObjectMapper registerJdkModuleAndGetMapper() {
	    ObjectMapper objectMapper = new ObjectMapper();
	    Jdk8Module module = new Jdk8Module();
	    module.configureAbsentsAsNulls(true);
	    objectMapper.registerModule(module);
	    return objectMapper;
	}
	
	public static Player readPlayerFromJSON(String namePlayer) {
		
		ObjectMapper mapper = registerJdkModuleAndGetMapper();
//		mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
		 
        /**
         * Read object from file
         */
        Player player = null; //TODO check if there is another way to initialize player
		try {
			player = mapper.readValue(new File(PLAYERS_FOLDER + FS + namePlayer + ".json"), PlayerImpl.class);
	         System.out.println("[Utils.Player]Leggo nel try player:"+player);
			return player;
		} catch (Exception e) {
			e.printStackTrace();
		}
         System.out.println("[Utils.Player]Leggo player:"+player);
		return player;
		
	}
	
	private static void initFolder(File folder) {
		folder.mkdir();
	}
	
	public static boolean isFilePresent(String folder, String fileName) {
		final File checkPresent =  new File(folder + FS+ fileName);
		return checkPresent.exists();
	}
	
	public static void writeCustomJSON(Player currentPlayer, CustomPieces pieces) {
		initFolder(CUSTOM_FOLDER);
		ObjectMapper mapper = registerJdkModuleAndGetMapper();
//		mapper.setSerializationInclusion(Include.NON_NULL);
		 
        /**
         * Write object to file
         */
        try {
            mapper.writerWithDefaultPrettyPrinter().writeValue(new File(CUSTOM_FOLDER+ FS + currentPlayer.getName()+".json"), pieces);//Plain JSON
            //mapper.writerWithDefaultPrettyPrinter().writeValue(new File("result.json"), carFleet);//Prettified JSON
        } catch (Exception e) {
            e.printStackTrace();
        }
		
	}
	
public static CustomPieces readCustomFromJSON(String namePlayer) {
		
		ObjectMapper mapper = registerJdkModuleAndGetMapper();
		mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
		 
        /**
         * Read object from file
         */
        CustomPieces pieces = null; //TODO check if there is another way to initialize player
		try {
			pieces = mapper.readValue(new File(CUSTOM_FOLDER + FS + namePlayer + ".json"), CustomPiecesImpl.class);
		} catch (Exception e) {
			e.printStackTrace();
		}
         System.out.println("[Utils.Player]Leggo custom player:"+pieces);
		return pieces;
		
	}
}
