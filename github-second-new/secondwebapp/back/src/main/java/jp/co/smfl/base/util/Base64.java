package jp.co.smfl.base.util;

import jp.co.smfl.base.constant.MessageConstant;
import jp.co.smfl.base.exception.LocalRuntimeException;

/**
 * 概要： Base64.java
 * 作成者： wd807033
 * 作成日: 2026/09/20
 * 変更履歴： 
 *   2026/09/20 wd807033 新規作成
 * 
 */
public class Base64 {

	// プライベートメンバ
	/** BASE64文字（0から63）のコードキャラクタ（padding文字も含む）を順に代入した文字配列 **/
	private static final char[] alphabet = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-/="
			.toCharArray();

	/** 0から63までの数字に変換されたBase64方式の文字を代入するための配列 **/
	private static byte[] codes = new byte[256];

	static {
		for (int i = 0; i < 256; i++) {
			codes[i] = -1;
		}
		for (int i = 'A'; i <= 'Z'; i++) {
			codes[i] = (byte) (i - 'A');
		}
		for (int i = 'a'; i <= 'z'; i++) {
			codes[i] = (byte) (26 + i - 'a');
		}
		for (int i = '0'; i <= '9'; i++) {
			codes[i] = (byte) (52 + i - '0');
		}
		codes['-'] = 62;
		codes['/'] = 63;
	}

	/**
	 * Base64方式でエンコードするメソッド。 3文字バイトから4文字に変換させる。
	 *
	 * @param byte[] data エンコード対象のバイナリーデータ
	 * @return char[] テキスト形式データ
	 */
	public static char[] encodeFromByteToChar(byte[] data) {

		// 渡されたbyte型配列がNullな場合の処理
		if (data == null) {
			throw new LocalRuntimeException(MessageConstant.ERROR010, "引数がnullです。");
		}

		char[] out = new char[((data.length + 2) / 3) * 4];

		for (int i = 0, index = 0; i < data.length; i += 3, index += 4) {
			boolean quad = false;
			boolean trip = false;

			int val = (0xFF & (int) data[i]);
			val <<= 8;

			if ((i + 1) < data.length) {
				val |= (0xFF & (int) data[i + 1]);
				trip = true;
			}

			val <<= 8;
			if ((i + 2) < data.length) {
				val |= (0xFF & (int) data[i + 2]);
				quad = true;
			}

			out[index + 3] = alphabet[(quad ? (val & 0x3F) : 64)];
			val >>= 6;
			out[index + 2] = alphabet[(trip ? (val & 0x3F) : 64)];
			val >>= 6;
			out[index + 1] = alphabet[val & 0x3F];
			val >>= 6;
			out[index + 0] = alphabet[val & 0x3F];

		}
		return out;
	}

	/**
	 * Base64方式でデコードするメソッド。 4文字から3文字バイトに変換させる。
	 *
	 * @param char[] char エンコードされたテキスト形式データ
	 * @return byte[] バイナリーデータ
	 */
	public static byte[] decodeFromCharToByte(char[] data) {
		if (data == null) {
			throw new LocalRuntimeException(MessageConstant.ERROR010, "引数がnullです。");
		}

		int len = ((data.length + 3) / 4) * 3;

		if (data.length > 0 && data[data.length - 1] == '=') {
			--len;
		}
		if (data.length > 1 && data[data.length - 2] == '=') {
			--len;
		}

		byte[] out = new byte[len];

		int shift = 0; // accumに格納されている余分なビット
		int accum = 0; // 余分なビット
		int index = 0;

		for (int ix = 0; ix < data.length; ix++) {
			int value = codes[data[ix] & 0xFF];
			if (value >= 0) {
				accum <<= 6;
				shift += 6;
				accum |= value;
				if (shift >= 8) {
					shift -= 8;
					out[index++] = (byte) ((accum >> shift) & 0xff);
				}
			}
		}

		if (index != out.length) {
			throw new LocalRuntimeException(MessageConstant.ERROR010, "バイト文字列が不正です。");
		}
		return out;
	}
}
