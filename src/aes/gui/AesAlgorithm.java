package aes.gui;

import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;
import javax.crypto.KeyGenerator;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;

/**
 * Implementation of the AES algorithm
 * Generates a random key for each object
 * Uses ECB mode
 */
public class AesAlgorithm {
	private SecretKey key;
	
	public AesAlgorithm(int n) throws NoSuchAlgorithmException {
		// Generate a secret key to be used for the cipher
		// n = bits 128, 192, 256
		KeyGenerator keyGenerator = KeyGenerator.getInstance("AES");
		keyGenerator.init(n);
		key = keyGenerator.generateKey();
	}
	
	public String encrypt(String input) throws InvalidKeyException, NoSuchAlgorithmException, NoSuchPaddingException, 
	IllegalBlockSizeException, BadPaddingException {
		// Encrypt text by creating a cipher, set as encrypt mode and provide key
		Cipher cipher = Cipher.getInstance("AES");
		cipher.init(Cipher.ENCRYPT_MODE, key);
		
		// Change String object to byte[] before encrypting then back to String
		byte[] cipherText = cipher.doFinal(input.getBytes());
		return Base64.getEncoder().encodeToString(cipherText);
	}
	
	public String decrypt(String cipherText) throws IllegalBlockSizeException, BadPaddingException, InvalidKeyException, 
	NoSuchAlgorithmException, NoSuchPaddingException {
		// Decrypt text by creating a cipher and set as decrypt mode
		Cipher cipher = Cipher.getInstance("AES");
		cipher.init(Cipher.DECRYPT_MODE, key);
		
		// Change String object to byte[] before decrypting then back to String
		byte[] plaintext = cipher.doFinal(Base64.getDecoder()
				.decode(cipherText));
		return new String(plaintext);
	}
}
