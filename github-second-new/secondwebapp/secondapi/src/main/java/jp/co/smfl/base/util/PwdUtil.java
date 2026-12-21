package jp.co.smfl.base.util;

import java.io.UnsupportedEncodingException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.util.Arrays;

import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

import org.apache.commons.codec.DecoderException;
import org.apache.commons.codec.binary.Base64;
import org.apache.commons.codec.net.URLCodec;

import jp.co.smfl.base.constant.SystemConstant;

//import sun.misc.BASE64Encoder;

/**
 * 概要： PwdUtil.java
 * 作成者： wd807033
 * 作成日: 2026/09/21
 * 変更履歴： 
 *   2026/09/21 wd807033 新規作成
 * 
 */
public class PwdUtil {

	/** 鍵ビット数 */
	private static final int KEY_LENGTH = 128;

	/** 暗号化/復号鍵情報 */
	private static final String keyString = SystemConstant.PWD_ENCRYPTKEY;

	/** 初期化ベクトル(IV) */
	private static final String ivString = "5";

	/** ロガー */

	/**
	 * 指定された元文字列パラメータ情報に対して、AESでの暗号化およびBase64エンコードを行います。
	 * 
	 * @param strParam 元文字列パラメータ情報
	 * @return 暗号化＋Base64エンコード結果
	 * @throws Exception
	 */
	public static String encryptB64(String strParam) throws Exception {
		// 暗号化/復号鍵情報
		byte[] key = adjustLength(keyString.getBytes());

		// 初期化ベクトル(IV)
		byte[] iv = adjustLength(ivString.getBytes());

		// エンコード
		String encoding = "Windows-31J";

		byte[] inData = null;
		try {
			inData = strParam.getBytes(encoding);
		} catch (UnsupportedEncodingException e) {
			throw new UnsupportedEncodingException();
		} catch (Exception e) {

			throw new Exception(e);
		}

		// 入力データをAESで暗号化
		byte[] outData = null;
		try {

			SecretKey sKey = new SecretKeySpec(key, "AES");
			IvParameterSpec ivSpec = new IvParameterSpec(iv);

			Cipher cipher = Cipher
			// .getInstance("AES/CBC/PKCS5Padding", "SunJCE"); //Weblogicの場合は使う
//			.getInstance("AES/CBC/PKCS5Padding", "IBMJCE");		//Websphereの場合は使う
					.getInstance("AES/CBC/PKCS5Padding");
			cipher.init(Cipher.ENCRYPT_MODE, sKey, ivSpec);
			outData = cipher.doFinal(inData);

		} catch (NoSuchAlgorithmException e) {

			throw new NoSuchAlgorithmException(e);
		} catch (NoSuchPaddingException e) {

			throw new NoSuchPaddingException();
		} catch (InvalidKeyException e) {

			throw new InvalidKeyException(e);
		} catch (IllegalBlockSizeException e) {

			throw new IllegalBlockSizeException();
		} catch (BadPaddingException e) {

			throw new BadPaddingException();
		} catch (InvalidAlgorithmParameterException e) {

			throw new InvalidAlgorithmParameterException(e);
//		} catch (NoSuchProviderException e) {
//			
//			throw new NoSuchProviderException();
		}

		// Base64エンコード
		Base64 base = new Base64();
		byte[] outDataB64 = base.encode(outData);

		// resultを文字列化
		String result = null;
		try {
			result = new String(outDataB64, encoding);
		} catch (UnsupportedEncodingException e) {

			throw new UnsupportedEncodingException();
		}

		return result;
	}

	/**
	 * 指定された暗号パラメータ情報のBase64デコードおよび復号を行います。
	 * 
	 * @param strParam 暗号パラメータ情報
	 * @return Base64デコード＋復号結果
	 * @throws Exception
	 */
	public static String decryptB64(String strParam) throws Exception {
		// 暗号化/復号鍵情報
		byte[] key = adjustLength(keyString.getBytes());

		// 初期化ベクトル(IV)
		byte[] iv = adjustLength(ivString.getBytes());

		// エンコード
		String encoding = "Windows-31J";

		if (!(strParam.indexOf(" ") < 0)) {
			strParam = strParam.replace(" ", "+");
		}

		// Base64デコード
		byte[] inDataB64 = null;
		try {
			inDataB64 = strParam.getBytes(encoding);
		} catch (UnsupportedEncodingException e) {

			throw new UnsupportedEncodingException();
		} catch (Exception e) {

			throw new Exception(e);
		}

		Base64 base = new Base64();
		byte[] inData = base.decode(inDataB64);
		String result = null;
		// 入力データをAESで復号
		byte[] outData = null;
		try {

			SecretKey sKey = new SecretKeySpec(key, "AES");
			IvParameterSpec ivSpec = new IvParameterSpec(iv);

			Cipher cipher = Cipher
			// .getInstance("AES/CBC/PKCS5Padding", "SunJCE"); //Weblogicの場合は使う
//			.getInstance("AES/CBC/PKCS5Padding", "IBMJCE");		//Websphereの場合は使う
					.getInstance("AES/CBC/PKCS5Padding");
			cipher.init(Cipher.DECRYPT_MODE, sKey, ivSpec);
			outData = cipher.doFinal(inData);

		} catch (NoSuchAlgorithmException e) {

			throw new NoSuchAlgorithmException(e);
		} catch (NoSuchPaddingException e) {

			throw new NoSuchPaddingException();
		} catch (InvalidKeyException e) {

			throw new InvalidKeyException(e);
		} catch (IllegalBlockSizeException e) {

			throw new IllegalBlockSizeException();
		} catch (BadPaddingException e) {

			throw new BadPaddingException();
		} catch (InvalidAlgorithmParameterException e) {

			throw new InvalidAlgorithmParameterException(e);
//		} catch (NoSuchProviderException e) {
//			
//			throw new NoSuchProviderException();
		}

		// outDataを文字列化

		try {
			result = new String(outData, encoding);
		} catch (UnsupportedEncodingException e) {

			throw new UnsupportedEncodingException();
		}

		return result;
	}

	/**
	 * ハッシュ値を返す
	 * 
	 * @param org       計算元文字列
	 * @param algorithm ハッシュアルゴリズム名(Encrypter.ALG_xxxで取得できる)
	 * @return ハッシュ値
	 * @throws UnsupportedEncodingException
	 */
	public static String ConvertToHash(String userID, String Password, String algorithm)
			throws UnsupportedEncodingException {
		String result = "";
		// エンコード
		String encoding = "Windows-31J";
		// 引数・アルゴリズム指定が無い場合は計算しない
		if ((userID == null) || (algorithm == null)) {
			return null;
		}

		// 初期化
		MessageDigest md = null;
		try {
			md = MessageDigest.getInstance(algorithm);
		} catch (NoSuchAlgorithmException e) {
			return null;
		}
		md.reset();
		try {
			md.update(userID.getBytes(encoding));
		} catch (UnsupportedEncodingException e) {
			e.printStackTrace();
		}
		byte[] hash = md.digest();
//		result = (new BASE64Encoder()).encodeBuffer(hash).trim();
		result = java.util.Base64.getEncoder().encodeToString(hash);
		result = result + Password;

		for (int i = 0; i < 1000; i++) {
			md.reset();
			md.update(result.getBytes());
			byte[] hash1 = md.digest();
//			result = (new BASE64Encoder()).encodeBuffer(hash1).trim();
			result = java.util.Base64.getEncoder().encodeToString(hash1);
		}
		return result;
	}

	/**
	 * 配列の長さを（KEY_LENGTH/8）に調整します。
	 * 
	 * @param data 入力配列
	 * @return 出力配列
	 */
	private static byte[] adjustLength(byte[] data) {

		int length = KEY_LENGTH / 8;

		byte[] result = new byte[length];
		Arrays.fill(result, (byte) 0);

		if (data != null) {
			System.arraycopy(data, 0, result, 0, Math.min(data.length, length));
		}

		return result;
	}

	public static void main(String[] args) throws Exception {
		String strPsw = "DE7894561230ASD";
		String strPswA = "";

		System.out.println("初期　パスワード = " + strPsw);

		strPswA = PwdUtil.encryptB64(strPsw);

		System.out.println("暗号化 = " + strPswA);

		System.out.println("復号 = " + PwdUtil.decryptB64(strPswA));
	}

	/**
	 * パスワード暗号化区分の通り、パスワードを取得
	 * 
	 * @param userAesPwd 復号化できるの暗号化した値
	 * @return
	 */
	public static String decryptPassword(String userAesPwd) {
		String pwdDecoded = null;
		try {
			pwdDecoded = PwdUtil.decryptB64(userAesPwd);
		} catch (Exception e) {
			return "";
		}
		return pwdDecoded;
	}

	public static String getEncoded(String target) {
		URLCodec codec = new URLCodec("UTF-8");
		// エンコード
		String encodedResult = "";
		try {
			encodedResult = codec.encode(target, "UTF-8");
		} catch (UnsupportedEncodingException e) {
			e.printStackTrace();
		}
		return encodedResult;
	}

	public static String getDecoded(String target) {
		URLCodec codec = new URLCodec("UTF-8");
		// デコード
		String decodedResult = "";
		try {
			decodedResult = codec.decode(target, "UTF-8");
		} catch (UnsupportedEncodingException e) {
			e.printStackTrace();
		} catch (DecoderException e) {
			e.printStackTrace();
		}
		return decodedResult;
	}
}
