package login;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonInclude.Include;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jdk8.Jdk8Module;

import utility.UtilsPlayer;

/**
 * Class that implements the global rank of the players in the application.
 */
public class GlobalRankImpl implements GlobalRank {

    private static final String RANK_PATH = "." + File.separator + "res" + File.separator + "Players" + File.separator;
    private static final String FILE_RANK_NAME = "GlobalRank";

    private Map<String, Integer> rank;

    /**
     * 
     */
    public GlobalRankImpl() {
        if (UtilsPlayer.isPlayerInDatabes(FILE_RANK_NAME)) {

            this.rank = this.readRankFromFile();
        } else {
            this.rank = new HashMap<>();
        }
    }

    /**
     * @param rank .
     */
    @JsonCreator
    public GlobalRankImpl(@JsonProperty("rank") final Map<String, Integer> rank) {
        this.rank = rank;
    }

    @Override
    public final Map<String, Integer> getRank() {
        return rank;
    }

    @Override
    public final void setRank(final Map<String, Integer> rank) {
        this.rank = rank;
    }

    @Override
    public final void updateRank(final Player updatePlayer) {
        this.rank.put(updatePlayer.getName(), updatePlayer.getBestScore());
        this.rank = UtilsPlayer.sortByValueDesc(this.getRank());
        this.writeRankOnFile();
    }

    private void writeRankOnFile() {

        final ObjectMapper mapper = registerJdkModuleAndGetMapper();
        mapper.setSerializationInclusion(Include.NON_NULL);

        /**
         * Write object to file
         */
        try {
            mapper.writerWithDefaultPrettyPrinter().writeValue(new File(RANK_PATH + FILE_RANK_NAME + ".json"), this); 
        } catch (IOException e) {
            e.printStackTrace();
        }

    }

    private static ObjectMapper registerJdkModuleAndGetMapper() {
        final ObjectMapper objectMapper = new ObjectMapper();
        final Jdk8Module module = new Jdk8Module();
        module.configureAbsentsAsNulls(true);
        objectMapper.registerModule(module);
        return objectMapper;
    }

    private Map<String, Integer> readRankFromFile() {
        ObjectMapper mapper = registerJdkModuleAndGetMapper();

        /**
         * Read object from file
         */
        GlobalRank rank = null;
        try {
            rank = mapper.readValue(new File(RANK_PATH + FILE_RANK_NAME + ".json"), GlobalRankImpl.class);
            System.out.println("[GlobalRank]Leggo il global rank:" + rank);
            return rank.getRank();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return rank.getRank();
    }

    @Override
    public final String toString() {
        return "rank: " + this.rank;
    }

}
