package login;

import java.util.ArrayList;
import java.util.List;


//import com.fasterxml.jackson.annotation.JsonCreator;
//import com.fasterxml.jackson.annotation.JsonProperty;

import GameLogic.Block;

public class PlayerImpl implements Player {
	
	private static final Integer START_SCORE = 0;
	
	private String name;
//	@SuppressWarnings("unused") //TODO check why
	private String country;
	private List<Block> customPiece;
	private Integer bestScore;
//	private Optional<Integer> bestSpeed;

	public PlayerImpl(String name) {
		this.name = name;
		this.country = "none";
		this.customPiece = new ArrayList<>();
		this.bestScore = START_SCORE;
	}
	
	public PlayerImpl(String name, String country) {
		this.name = name;
		this.country = country;
		this.customPiece = new ArrayList<>();
		this.bestScore = START_SCORE;
	}

//	@JsonCreator
//    public PlayerImpl(
//            @JsonProperty("name") String name,
//            @JsonProperty("customPiece") Optional<List<Block>> customPiece,
//            @JsonProperty("bestScore") Optional<Integer> bestScore) {
//        this.name = name;
//        this.bestScore = bestScore;
//        this.customPiece = customPiece;
//    }
	
	
	@Override
	public List<Block> getCustomPiece() {
		return this.customPiece;
	}
	
	@Override
	public void addCustomPiece(Block customPiece) {
		if (this.customPiece.isEmpty()) {
			final List<Block> temp = new ArrayList<>();
			temp.add(customPiece);
			this.customPiece = temp;
		}else {
			this.customPiece.add(customPiece); //TODO TEST 
		}
	}
	
	@Override
	public Integer getBestScore() {
		return bestScore;
	}
	
	@Override
	public void setBestScore(Integer bestScore) {
		this.bestScore = bestScore;
	}

	@Override
	public String getName() {
		return name;
	}

	@Override
	public void setName(String name) {
//		if(!this.name.equalsIgnoreCase(name)) { //TODO control on controllerUser
			this.name = name;
//		}
	}

	@Override
	public String getCountry() {
		return this.getCountry();
	}

	@Override
	public void setCountry(String country) {
//		if(!this.country.equalsIgnoreCase(country)) {//TODO control on controllerUser
			this.country = country;
//		}
	}
	
}
