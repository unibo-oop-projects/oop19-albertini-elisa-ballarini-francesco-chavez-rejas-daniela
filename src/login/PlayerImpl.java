package login;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

import utility.UtilsPlayer;


//import com.fasterxml.jackson.annotation.JsonCreator;
//import com.fasterxml.jackson.annotation.JsonProperty;


public class PlayerImpl implements Player {
	
	private static final Integer START_SCORE = 0;
	
	private String name;
//	private String password;
	private String country;
//	private Optional<CustomPieces> customPiece;
	private int age;
	private Integer bestScore;

//	public PlayerImpl(String name) {
//		this.name = name;
//		this.country = new String();
//		this.customPiece = Optional.empty();
//		this.bestScore = START_SCORE;
//	}
//	
	public PlayerImpl(final String name,final String country,final int age ) {
		this.name = name;
		this.country = country;
		this.age = age;
//		this.customPiece = Optional.empty();
		this.bestScore = START_SCORE;
	}

	@JsonCreator
    public PlayerImpl(
            @JsonProperty("name") String name,
            @JsonProperty("country") String country,
            @JsonProperty("age") int age,
//            @JsonProperty("customPiece") Optional<CustomPieces> customPiece,
            @JsonProperty("bestScore") Integer bestScore) {
        this.name = name;
        this.country = country;
        this.age = age;
//        this.customPiece = customPiece;
        this.bestScore = bestScore;
    }
	
	@Override
	public void setAge(int age) {
		this.age = age;
	}
	
	@Override
	public int getAge() {
		return this.age;
	}
	
	
//	@Override
//	public Optional<CustomPieces> getCustomPiece() {
//		return this.customPiece;
//	}
	
//	@Override
//	public void setCustomPiece(Optional<CustomPieces> customList) {
//		if(customList == null) {
//			this.customPiece = Optional.empty();
//		}
//		this.customPiece = customList;
//		
//	}
	
//	@Override
//	public void addCustomPiece(Custom customPiece) {
//		if (this.customPiece.isEmpty()) {
//			this.customPiece = Optional.of(new CustomPiecesImpl(new HashSet<>()));
//		}
//		this.customPiece.get().addPiece(customPiece);
//	}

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
		return this.country;
	}

	@Override
	public void setCountry(String country) {
//		if(!this.country.equalsIgnoreCase(country)) {//TODO control on controllerUser
			this.country = country;
//		}
	}
	
//	@Override
//	public String toString() {
//		return "Player [name = " + this.name + ", country = " + this.country + ", customPiece = " + this.customPiece
//				+ ", bestScore = " + this.bestScore + "]";
//	}
	
	@Override
	public String toString() {
		return "Player [name = " + this.name + ", country = " + this.country + ", bestScore = " + this.bestScore + "]";
	}

	@Override
	public void writeOnFile() {
		//TODO Check if the user's name is already in the Players Folder? 
		UtilsPlayer.writeJSON(this);
		System.out.println("[PlayerImpl] "+UtilsPlayer.readPlayerFromJSON(this.name));
	}
	
}
