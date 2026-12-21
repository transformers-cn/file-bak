package jp.co.smfl.base.util;

import java.io.UnsupportedEncodingException;

/**
 * 概要： StringUtility.java(文字列型ユーティリティークラス)
 * 作成者： wd807033
 * 作成日: 2026/09/20
 * 変更履歴： 
 *   2026/09/20 wd807033 新規作成
 * 
 */
public class StringUtility {

	/**
	 * コンストラクター
	 */
	public StringUtility() {
	}

	/**
	 * 指定されたByte数の部分文字列を取得します。
	 * 
	 * @param String targetString
	 * @param int    maxLength
	 * @return String
	 */
	public static String getSubstring(String targetString, int maxLength) {

		String ret = "";

		if (targetString == null) {
			return "";
		}

		if (targetString.getBytes().length <= maxLength) {
			return targetString;
		}

		// 変換可能な文字数を探す
		for (int i = maxLength; i > 0; i--) {

			ret = new String(targetString.getBytes(), 0, i);

			// 文字列が返ってきたら変換可能
			if (!ret.equals("")) {
				break;
			}
		}

		return ret;
	}

	/**
	 * 指定されたバイト数以下の文字列を返す
	 * 
	 * @param String 対象文字列
	 * @param int    文字数
	 * @return String
	 */
	public static String parseSubstring(String value, int length) {

		if (value.getBytes().length <= length) {
			return value;
		}

		return StringUtility.getSubstring(value, length);
	}

	/**
	 * 改行コードを省いて文字列を返す
	 * 
	 * @param String 対象文字列
	 * @return String
	 */
	public static String parseLineFeed(String value) {

		// HTMLエンコード処理
		StringBuffer retBuf = new StringBuffer(value);

		// '\r\n'があれば'\n'に変換
		while (true) {
			int idx = 0;
			idx = retBuf.toString().indexOf("\r\n");
			if (idx < 0) {
				break;
			}
			retBuf.replace(idx, idx + 2, "\n");
		}

		// '\r'があれば'\n'に変換
		while (true) {
			int idx = 0;
			idx = retBuf.toString().indexOf("\r");
			if (idx < 0) {
				break;
			}
			retBuf.replace(idx, idx + 1, "\n");
		}

		// '\n'があれば空文字に変換
		while (true) {
			int idx = 0;
			idx = retBuf.toString().indexOf("\n");
			if (idx < 0) {
				break;
			}
			retBuf.replace(idx, idx + 1, "");
		}

		return (retBuf.toString());
	}

	/**
	 * 文字列内にある全てのoldStringをnewStringに置き換えます
	 *
	 * @param String targetString 対象文字列
	 * @param String oldString 以前の文字列
	 * @param String newString 新しい文字列
	 * @return String
	 */
	public static String replace(String targetString, String oldString, String newString) {

		// 対象文字列をStringBufferに
		StringBuffer sb = new StringBuffer(targetString);
		int idx = 0;

		if (newString.indexOf(oldString) >= 0) {
			return sb.toString();
		}
		// 該当するキーワードがなくなるまで置換を行う
		while (idx >= 0) {
			// Stringに変換
			targetString = sb.toString();

			// キーワードがあるか検索（ない場合は-1を返す）
			idx = targetString.indexOf(oldString, 0);
			sb = new StringBuffer(targetString);

			// キーワードが存在する場合、置換
			if (idx >= 0) {
				// 置換
				sb.replace(idx, idx + oldString.length(), newString);
			}
		}

		return sb.toString();
	}

	/**
	 * 全角カナを半角カナに変換します
	 * 
	 * @param String 対象文字列
	 * @return String 半角数字文字列
	 * @throws Exception
	 */
	public static String changeHalfKana(String targetValue) {

		String[] checkChar = { "ア", "イ", "ウ", "エ", "オ", "カ", "キ", "ク", "ケ", "コ", "サ", "シ", "ス", "セ", "ソ", "タ", "チ", "ツ",
				"テ", "ト", "ナ", "ニ", "ヌ", "ネ", "ノ", "ハ", "ヒ", "フ", "ヘ", "ホ", "マ", "ミ", "ム", "メ", "モ", "ヤ", "ユ", "ヨ", "ラ",
				"リ", "ル", "レ", "ロ", "ワ", "ヲ", "ン", "ガ", "ギ", "グ", "ゲ", "ゴ", "ザ", "ジ", "ズ", "ゼ", "ゾ", "ダ", "ヂ", "ヅ", "デ",
				"ド", "バ", "ビ", "ブ", "ベ", "ボ", "ヴ", "パ", "ピ", "プ", "ペ", "ポ", "ァ", "ィ", "ゥ", "ェ", "ォ", "ッ", "ャ", "ュ", "ョ",
				"ー", "－", "゛", "゜", "０", "１", "２", "３", "４", "５", "６", "７", "８", "９" };

		String[] changeChar = { "ｱ", "ｲ", "ｳ", "ｴ", "ｵ", "ｶ", "ｷ", "ｸ", "ｹ", "ｺ", "ｻ", "ｼ", "ｽ", "ｾ", "ｿ", "ﾀ", "ﾁ",
				"ﾂ", "ﾃ", "ﾄ", "ﾅ", "ﾆ", "ﾇ", "ﾈ", "ﾉ", "ﾊ", "ﾋ", "ﾌ", "ﾍ", "ﾎ", "ﾏ", "ﾐ", "ﾑ", "ﾒ", "ﾓ", "ﾔ", "ﾕ", "ﾖ",
				"ﾗ", "ﾘ", "ﾙ", "ﾚ", "ﾛ", "ﾜ", "ｦ", "ﾝ", "ｶﾞ", "ｷﾞ", "ｸﾞ", "ｹﾞ", "ｺﾞ", "ｻﾞ", "ｼﾞ", "ｽﾞ", "ｾﾞ", "ｿﾞ",
				"ﾀﾞ", "ﾁﾞ", "ﾂﾞ", "ﾃﾞ", "ﾄﾞ", "ﾊﾞ", "ﾋﾞ", "ﾌﾞ", "ﾍﾞ", "ﾎﾞ", "ｳﾞ", "ﾊﾟ", "ﾋﾟ", "ﾌﾟ", "ﾍﾟ", "ﾎﾟ", "ｧ",
				"ｨ", "ｩ", "ｪ", "ｫ", "ｯ", "ｬ", "ｭ", "ｮ", "ｰ", "-", "ﾞ", "ﾟ", "0", "1", "2", "3", "4", "5", "6", "7", "8",
				"9" };

		// 文字列を１文字ずつ検索する
		for (int i = 0; i < checkChar.length; i++) {
			targetValue = StringUtility.replace(targetValue, checkChar[i], changeChar[i]);
		}

		return targetValue;
	}

	/**
	 * 全角アルファベットを半角アルファベットに変換します
	 * 
	 * @param String 対象文字列
	 * @return String 半角英数字文字列
	 * @throws Exception
	 */
	public static String changeHalfAlphabet(String targetValue) {

		String[] checkChar = { "Ａ", "Ｂ", "Ｃ", "Ｄ", "Ｅ", "Ｆ", "Ｇ", "Ｈ", "Ｉ", "Ｊ", "Ｋ", "Ｌ", "Ｍ", "Ｎ", "Ｏ", "Ｐ", "Ｑ", "Ｒ",
				"Ｓ", "Ｔ", "Ｕ", "Ｖ", "Ｗ", "Ｘ", "Ｙ", "Ｚ", "ａ", "ｂ", "ｃ", "ｄ", "ｅ", "ｆ", "ｇ", "ｈ", "ｉ", "ｊ", "ｋ", "ｌ", "ｍ",
				"ｎ", "ｏ", "ｐ", "ｑ", "ｒ", "ｓ", "ｔ", "ｕ", "ｖ", "ｗ", "ｘ", "ｙ", "ｚ", "－", "＠", "．", "＿", "／", "？", "＋", "ー",
				"０", "１", "２", "３", "４", "５", "６", "７", "８", "９" };

		String[] changeChar = { "A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L", "M", "N", "O", "P", "Q",
				"R", "S", "T", "U", "V", "W", "X", "Y", "Z", "a", "b", "c", "d", "e", "f", "g", "h", "i", "j", "k", "l",
				"m", "n", "o", "p", "q", "r", "s", "t", "u", "v", "w", "x", "y", "z", "-", "@", ".", "_", "/", "?", "+",
				"-", "0", "1", "2", "3", "4", "5", "6", "7", "8", "9" };

		// 文字列を１文字ずつ検索する
		for (int i = 0; i < checkChar.length; i++) {
			targetValue = StringUtility.replace(targetValue, checkChar[i], changeChar[i]);
		}

		return targetValue;
	}

	/**
	 * ハイフンを省いて文字列を返す
	 * 
	 * @param String 対象文字列
	 * @return String
	 */
	public static String parseHyphen(String value) {
		value = replace(value, "-", "");
		value = replace(value, "ｰ", "");
		return value;

	}

	/**
	 * 全ての空白を省いて文字列を返す
	 * 
	 * @param String 対象文字列
	 * @return String
	 */
	public static String trimAll(String value) {
		value = replace(value, "　", "");
		value = replace(value, " ", "");
		return value;

	}

	/**
	 * paramデータがnullか空文字の場合、valに置き換えたデータを返す.
	 * 
	 * @param param 比較文字列
	 * @param val   置き換え文字列
	 * @return 結果文字列
	 */
	public static String nvl(String param, String val) {
		String ret = val;

		if (param != null && param.length() > 0) {
			ret = param;
		}

		return ret;
	}

	/**
	 * 町域漢字地名の文字化け対処
	 * 
	 * @param String 対象文字列
	 * @return String
	 */
	public static String formatKnjMckanji(String oraKnjMckanji) {
		String newKnjMckanji = "";
		String strHankakuHayifun = "-";
		String strZankakuHayifun = "－";

		try {
			if (oraKnjMckanji.indexOf(strZankakuHayifun) != -1) {
				oraKnjMckanji = oraKnjMckanji.replaceAll(strZankakuHayifun, strHankakuHayifun);

				oraKnjMckanji = new String(oraKnjMckanji.getBytes("shift_jis"), "windows-31j");

				oraKnjMckanji = oraKnjMckanji.replaceAll(strHankakuHayifun, strZankakuHayifun);
			} else {
				oraKnjMckanji = new String(oraKnjMckanji.getBytes("shift_jis"), "windows-31j");
			}
		} catch (UnsupportedEncodingException e) {
			e.printStackTrace();
		}
		newKnjMckanji = oraKnjMckanji;
		return newKnjMckanji;
	}

}
