package login;

import java.security.NoSuchAlgorithmException;
import java.security.spec.InvalidKeySpecException;
import java.util.ArrayList;
import java.util.Optional;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

import utility.UtilsPassword;
import utility.UtilsPlayer;

public class PlayerImpl implements Player {
	
	private static final Integer START_SCORE = 0;
	
	private String name;
	private String encryptedPassword;
	private String salt;
	private String country;
	private Optional<CustomPieces> customPiece;
	private int age;
	private Integer bestScore;

	public PlayerImpl(final String name,final String password, final String country,final int age ) {
		this.name = name;
		try {
			this.salt = UtilsPassword.generateSalt();
		} catch (NoSuchAlgorithmException e) {
			System.out.println("[PlayerImpl] generate salt failed");
			e.printStackTrace();
		}
		try {
			this.encryptedPassword = UtilsPassword.getEncryptedPassword(password, this.salt);
		} catch (NoSuchAlgorithmException | InvalidKeySpecException e) {
			System.out.println("[PlayerImpl] generate encrypted password failed");
			e.printStackTrace();
		}
		this.country = country;
		this.age = age;
		this.customPiece = Optional.empty();
		this.bestScore = START_SCORE;
	}

	@JsonCreator
    public PlayerImpl(
            @JsonProperty("name") String name,
            @JsonProperty("encryptedPassword") String encryptedPssword,
            @JsonProperty("salt") String salt,
            @JsonProperty("country") String country,
            @JsonProperty("age") int age,
            @JsonProperty("customPiece") Optional<CustomPieces> customPiece,
            @JsonProperty("bestScore") Integer bestScore) {
        this.name = name;
        this.encryptedPassword = encryptedPssword;
        this.salt = salt;
        this.country = country;
        this.age = age;
        this.customPiece = customPiece;
        this.bestScore = bestScore;
    }
	
	@Override
	public String getEncryptedPassword() {
		return encryptedPassword;
	}
	
	@Override
	public void setEncryptedPassword(String encryptedPassword) {
		this.encryptedPassword = encryptedPassword;
	}
	
	@Override
	public String getSalt() {
		return salt;
	}
	
	@Override
	public void setSalt(String salt) {
		this.salt = salt;
	}

	@Override
	public void setAge(int age) {
		this.age = age;
	}
	
	@Override
	public int getAge() {
		return this.age;
	}
	
	
	@Override
	public Optional<CustomPieces> getCustomPiece() {
		return this.customPiece;
	}
	
	@Override
	public void setCustomPiece(Optional<CustomPieces> customList) {
		if(customList == null) {
			this.customPiece = Optional.empty();
		}
		this.customPiece = customList;
		
	}
	
	@Override
	public void addCustomPiece(Custom customPiece) {
		if (this.customPiece.isEmpty()) {
			this.customPiece = Optional.of(new CustomPiecesImpl(new ArrayList<>()));
		}
		this.customPiece.get().addPiece(customPiece);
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
			this.name = name;
	}

	@Override
	public String getCountry() {
		return this.country;
	}

	@Override
	public void setCountry(String country) {
			this.country = country;
	}
	
	@Override
	public String toString() {
		return "Player [name = " + this.name + ", country = " + this.country + ", age = " + this.age
				+ ", customPieces = " + this.customPiece + ", bestScore = " + this.bestScore + "]";
	}

	@Override
	public void writeOnFile() {
		UtilsPlayer.writeJSON(this);
	}
	
}
