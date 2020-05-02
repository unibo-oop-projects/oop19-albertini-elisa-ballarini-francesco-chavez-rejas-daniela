package utility;

import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.spec.InvalidKeySpecException;
import java.util.Arrays;
import java.util.Base64;

import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

public final class UtilsPassword {

	private static final String PASS_ALGORITHM = "PBKDF2WithHmacSHA512";
	private static final String RAND_ALGORITHM = "SHA1PRNG";
	private static final int ITERATIONS = 65536;
	private static final int KEY_LENGTH = 512;

	public static boolean authenticate(String attemptedPassword, String encryptedPassword, String salt)
			throws NoSuchAlgorithmException, InvalidKeySpecException {

		String encryptedAttemptedPassword = getEncryptedPassword(attemptedPassword, salt);
		return encryptedPassword.equals(encryptedAttemptedPassword);
		
	}

	public static String getEncryptedPassword(String password, String salt)
			throws NoSuchAlgorithmException, InvalidKeySpecException {

		char[] chars = password.toCharArray();
		byte[] bytes = salt.getBytes();

		PBEKeySpec spec = new PBEKeySpec(chars, bytes, ITERATIONS, KEY_LENGTH);

		Arrays.fill(chars, Character.MIN_VALUE);

		SecretKeyFactory fac = SecretKeyFactory.getInstance(PASS_ALGORITHM);
		byte[] securePassword = fac.generateSecret(spec).getEncoded();
		spec.clearPassword();
		return Base64.getEncoder().encodeToString(securePassword);

	}

	public static String generateSalt() throws NoSuchAlgorithmException {
		// VERY important to use SecureRandom instead of just Random
		SecureRandom random = SecureRandom.getInstance(RAND_ALGORITHM);
		byte[] salt = new byte[16];
		random.nextBytes(salt);

		return Base64.getEncoder().encodeToString(salt);
		
	}
}