package utility;

import java.awt.Color;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import com.fasterxml.jackson.annotation.JsonInclude.Include;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jdk8.Jdk8Module;

import GameLogic.Block;
import GameLogic.BlockImpl;
import GameLogic.Type;
import login.Custom;
import login.Player;
import login.PlayerImpl;

/**
 *
 */
public final class UtilsPlayer {

    private static final String FS = File.separator;
    private static final String CURRENT_PATH = new File(".").toString();
    private static final String PLAYERS_FOLDER_NAME = "Players";
    private static final String PATH_PLAYERS_FOLDER = CURRENT_PATH + FS + "res" + FS + PLAYERS_FOLDER_NAME + FS;

    private UtilsPlayer() {
    }

    /**
     * Method that return the name of the JSON file of the specific player from the database of the players in the application.
     * 
     * @param playerName : the name of the player to look for.
     * @return : the name of the JSON file of the player. 
     */
    public static String getJSONPlayerFile(final String playerName) {
        return playerName + ".json";
    }

    /**
     * @param writePlayer 
     */
    public static void writeJSON(final Player writePlayer) {

        initFolderInRes(PLAYERS_FOLDER_NAME);

        ObjectMapper mapper = registerJdkModuleAndGetMapper();
        mapper.setSerializationInclusion(Include.NON_NULL);

        /**
         * Write object to file
         */
        try {
            mapper.writerWithDefaultPrettyPrinter()
                    .writeValue(new File(PATH_PLAYERS_FOLDER + writePlayer.getName() + ".json"), writePlayer); // Plain
                                                                                                              // JSON
        } catch (IOException e) {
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

    /**
     * @param namePlayer : the name of the player to get from the database.
     * @return the Player related to the name searched.
     */
    public static Player readPlayerFromJSON(final String namePlayer) {

        ObjectMapper mapper = registerJdkModuleAndGetMapper();
//      mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);

        /**
         * Read object from file
         */
        Player player = null; // FIXME check if there is another way to initialize player
        try {
            // FIXME Carica file tramite ClassLoader. qualcosa (vedi lab08)
//          player = mapper.readValue(new File((ClassLoader.getSystemResource("/"+PLAYERS_FOLDER_NAME+"/"+namePlayer+".json")).toURI()), PlayerImpl.class);
            player = mapper.readValue(new File(PATH_PLAYERS_FOLDER + namePlayer + ".json"), PlayerImpl.class);
            System.out.println("[Utils.Player]Leggo nel try player:" + player);
            return player;
        } catch (Exception e) {
            e.printStackTrace();
        }
        System.out.println("[Utils.Player]Leggo player:" + player);
        return player;

    }

    private static void initFolderInRes(final String folder) {
        final File correctPath = new File("." + FS + "res" + FS + folder);
        correctPath.mkdirs();
    }

    /**
     * @param folder : name of the folder in which will be the research.
     * @param fileName : the file name to research.
     * @return : true if the file is present, false otherwise.
     */
    public static boolean isFilePresent(final String folder, final String fileName) {
        final File checkPresent = new File(folder + FS + fileName);
        return checkPresent.exists();
    }

    /**
     * @param playerName : the name of the player to search for in the database.
     * @return true if the player is present, false otherwise.
     */
    public static boolean isPlayerInDatabes(final String playerName) {
        return new File(PATH_PLAYERS_FOLDER + playerName + ".json").exists();
    }

    /**
     * @param changeList : the list to convert to a list of Block objects.
     * @return : the list converted.
     */
    public static List<Block> getBlockList(final List<Custom> changeList) {
        System.out.println("[UtilsPlayer] changeList size: " + changeList.size());

        final List<Block> blockList = new ArrayList<>();
        System.out.println("[UtilsPlayer] blockList size prima: " + blockList.size());

        changeList.forEach(e -> blockList
                .add(new BlockImpl(Type.CUSTOM, Optional.of(e.getCoords().stream().collect(Collectors.toSet())),
                        Optional.of(new Color(e.getColor())), Optional.of(e.getCenter()))));
        System.out.println("[UtilsPlayer] blockList size dopo: " + blockList.size());
        return blockList;
    }

}
