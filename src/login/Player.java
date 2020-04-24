package login;

import java.util.Optional;

public interface Player {

	static Player of(String name, String country, int age) {
		return new PlayerImpl(name, country, age);
	}
	
//	void addCustomPiece(Custom customPiece);
	
//	Optional<CustomPieces> getCustomPiece();

	Integer getBestScore();

	void setBestScore(Integer bestScore);

	String getName();
	
	void setName(String name);
	
	String getCountry();
	
	void setCountry(String country);
	
	void writeOnFile();

	void setAge(int age);

	int getAge();
	
//	void setCustomPiece(Optional<CustomPieces> customList);

}
