package utility;

import java.awt.Color;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

import com.fasterxml.jackson.annotation.JsonInclude.Include;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jdk8.Jdk8Module;

import GameLogic.Block;
import GameLogic.BlockImpl;
import GameLogic.Type;
import login.Custom;
import login.GlobalRank;
import login.GlobalRankImpl;
import login.Player;
import login.PlayerImpl;
import pair.Pair;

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
     * Method that return the name of the JSON file of the specific player from the
     * database of the players in the application.
     * 
     * @param playerName : the name of the player to look for.
     * @return : the name of the JSON file of the player.
     */
    public static String getJSONPlayerFile(final String playerName) {
        return playerName + ".json";
    }

    /**
     * @param writePlayer : player that will be written on a JSON file.
     */
    public static void writeJSON(final Player writePlayer) {

        initFolderInRes(PLAYERS_FOLDER_NAME);

        final ObjectMapper mapper = registerJdkModuleAndGetMapper();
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

        final GlobalRank newRank = new GlobalRankImpl();
        newRank.updateRank(writePlayer);
    }

    private static ObjectMapper registerJdkModuleAndGetMapper() {
        final ObjectMapper objectMapper = new ObjectMapper();
        final Jdk8Module module = new Jdk8Module();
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

        /**
         * Read object from file
         */
        Player player = null; // FIXME check if there is another way to initialize player
        try {
            // FIXME Carica file tramite ClassLoader. qualcosa (vedi lab08)
            player = mapper.readValue(new File(PATH_PLAYERS_FOLDER + namePlayer + ".json"), PlayerImpl.class);
            System.out.println("[Utils.Player]Leggo nel try player:" + player);
            return player;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return player;

    }

    private static void initFolderInRes(final String folder) {
        final File correctPath = new File("." + FS + "res" + FS + folder);
        correctPath.mkdirs();
    }

    /**
     * @param folder   : name of the folder in which will be the research.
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

        final List<Block> blockList = new ArrayList<>();

        changeList.forEach(e -> blockList
                .add(new BlockImpl(Type.CUSTOM, Optional.of(e.getCoords().stream().collect(Collectors.toSet())),
                        Optional.of(new Color(e.getColor())), Optional.of(e.getCenter()))));
        return blockList;
    }

    /**
     * Method that sort in a descending order a Map<String, Integer> by value.
     * 
     * @param map : the unsorted map.
     * @return the map sorted.
     */
    public static Map<String, Integer> sortByValueDesc(final Map<String, Integer> map) {
        List<Map.Entry<String, Integer>> list = new LinkedList<>(map.entrySet());
        Collections.sort(list, new Comparator<Map.Entry<String, Integer>>() {
            @Override
            public int compare(final Map.Entry<String, Integer> o1, final Map.Entry<String, Integer> o2) {
                return o2.getValue().compareTo(o1.getValue());
            }
        });

        Map<String, Integer> result = new LinkedHashMap<>();
        for (Map.Entry<String, Integer> entry : list) {
            result.put(entry.getKey(), entry.getValue());
        }
        return result;
    }

    /**
     * Method to get the position of a player by his name.
     * 
     * @param name : the name of the player.
     * @return the position in the global rank.
     */
    public static int getRankPosition(final String name) {
        final GlobalRank tempRank = new GlobalRankImpl();
        System.out.println("[GlobalRankImpl] actual rank: \n" + tempRank);
        final List<String> tempList = new ArrayList<>(tempRank.getRank().keySet());
        System.out.println("[GlobalRankImpl] name: " + name + ", position: " + tempList.indexOf(name) + 1);
        return tempList.indexOf(name) + 1;
    }

    /**
     * @return a pair that contains the name and the score of the first in the global rank.
     */
    public static Pair<String, Integer> getFirstInRank() {
        final GlobalRank tempRank = new GlobalRankImpl();
        final String firstPlaceName = new ArrayList<>(tempRank.getRank().keySet()).get(0);
        return new Pair<>(firstPlaceName, tempRank.getRank().get(firstPlaceName));
    }

}
