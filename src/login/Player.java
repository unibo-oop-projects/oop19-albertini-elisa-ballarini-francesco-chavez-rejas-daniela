package login;

import java.util.Optional;

public interface Player {

	static Player of(String name,String password, String country, int age) {
		return new PlayerImpl(name, password, country, age);
	}
	
	void addCustomPiece(Custom customPiece);
	
	void setCustomPiece(Optional<CustomPieces> customList);

	Optional<CustomPieces> getCustomPiece();

	Integer getBestScore();

	void setBestScore(Integer bestScore);

	String getName();
	
	void setName(String name);
	
	String getCountry();
	
	void setCountry(String country);
	
	void writeOnFile();

	void setAge(int age);

	int getAge();

	String getEncryptedPassword();

	void setEncryptedPassword(String encryptedPassword);

	String getSalt();

	void setSalt(String salt);
	
}
