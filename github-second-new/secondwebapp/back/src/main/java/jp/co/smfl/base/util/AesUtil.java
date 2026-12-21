package jp.co.smfl.base.util;

import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import java.security.SecureRandom;
import java.util.Base64;

public class AesUtil {
    private static final String ALGORITHM = "AES/GCM/NoPadding";
    private static final int IV_LENGTH = 12;
    private static final int TAG_LENGTH = 128;
    private static final String SECRET_KEY = "AES_SECRET_KEY"; //System.getevn("AES_SECRET_KEY");
    
    // 暗号化
    public static String encrypt(String plainText) throws Exception {
        byte[] key = Base64.getDecoder().decode(SECRET_KEY);
        byte[] iv = new byte[IV_LENGTH];
        new SecureRandom().nextBytes(iv);
        Cipher cipher = Cipher.getInstance(ALGORITHM);
        SecretKeySpec secretKey = new SecretKeySpec(key, "AES");
        cipher.init(Cipher.ENCRYPT_MODE, secretKey, new GCMParameterSpec(TAG_LENGTH, iv));
        byte[] encrypted = cipher.doFinal(plainText.getBytes(java.nio.charset.StandardCharsets.UTF_8));
        byte[] result = new byte[iv.length + encrypted.length];
        System.arraycopy(iv, 0, result, 0, iv.length);
        System.arraycopy(encrypted, 0, result, iv.length, encrypted.length);
        return Base64.getEncoder().encodeToString(result);
    }
    
    // 複号化
	public static String decrypt(String encryptedText) throws Exception {
		byte[] key = Base64.getDecoder().decode(SECRET_KEY);
		byte[] input = Base64.getDecoder().decode(encryptedText);
		byte[] iv = java.util.Arrays.copyOfRange(input, 0, IV_LENGTH);
		byte[] encrypted = java.util.Arrays.copyOfRange(input, IV_LENGTH, input.length);
		Cipher cipher = Cipher.getInstance(ALGORITHM);
		SecretKeySpec secretKey = new SecretKeySpec(key, "AES");
		cipher.init(Cipher.DECRYPT_MODE, secretKey, new GCMParameterSpec(TAG_LENGTH, iv));
		byte[] decrypted = cipher.doFinal(encrypted);
		return new String(decrypted, java.nio.charset.StandardCharsets.UTF_8);
	}

	// テスト用
	public static void main(String args[]) {
		
	}
}
