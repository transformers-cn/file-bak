package jp.co.smfl.base.util;

/**
 * 概要： PcToAcosUtility.java
 * 作成者： wd807033
 * 作成日: 2026/09/20
 * 変更履歴： 
 *   2026/09/20 wd807033 新規作成
 * 
 */
public class PcToAcosUtility {
	private static final String[] ZENKAKU = { "　", "！", "”", "＃", "＄", "％", "＆", "’", "（", "）", "＊", "＋", "，", "－", "．",
			"／", "０", "１", "２", "３", "４", "５", "６", "７", "８", "９", "：", "；", "＜", "＝", "＞", "？", "＠", "Ａ", "Ｂ", "Ｃ",
			"Ｄ", "Ｅ", "Ｆ", "Ｇ", "Ｈ", "Ｉ", "Ｊ", "Ｋ", "Ｌ", "Ｍ", "Ｎ", "Ｏ", "Ｐ", "Ｑ", "Ｒ", "Ｓ", "Ｔ", "Ｕ", "Ｖ", "Ｗ", "Ｘ",
			"Ｙ", "Ｚ", "［", "￥", "］", "＾", "＿", "｀", "ａ", "ｂ", "ｃ", "ｄ", "ｅ", "ｆ", "ｇ", "ｈ", "ｉ", "ｊ", "ｋ", "ｌ", "ｍ",
			"ｎ", "ｏ", "ｐ", "ｑ", "ｒ", "ｓ", "ｔ", "ｕ", "ｖ", "ｗ", "ｘ", "ｙ", "ｚ", "｛", "｜", "｝", "～", "。", "「", "」", "、",
			"・", "ヲ", "ァ", "ィ", "ゥ", "ェ", "ォ", "ャ", "ュ", "ョ", "ッ", "ー", "ア", "イ", "ウ", "エ", "オ", "カ", "キ", "ク", "ケ",
			"コ", "サ", "シ", "ス", "セ", "ソ", "タ", "チ", "ツ", "テ", "ト", "ナ", "ニ", "ヌ", "ネ", "ノ", "ハ", "ヒ", "フ", "ヘ", "ホ",
			"マ", "ミ", "ム", "メ", "モ", "ヤ", "ユ", "ヨ", "ラ", "リ", "ル", "レ", "ロ", "ワ", "ン", "゛", "゜", "ガ", "ギ", "グ", "ゲ",
			"ゴ", "ザ", "ジ", "ズ", "ゼ", "ゾ", "ダ", "ヂ", "ヅ", "デ", "ド", "バ", "ビ", "ブ", "ベ", "ボ", "パ", "ピ", "プ", "ペ", "ポ",
			"ヴ" };

	private static final String[] HANKAKU = { " ", "!", "\"", "#", "$", "%", "&", "'", "(", ")", "*", "+", ",", "-",
			".", "/", "0", "1", "2", "3", "4", "5", "6", "7", "8", "9", ":", ";", "<", "=", ">", "?", "@", "A", "B",
			"C", "D", "E", "F", "G", "H", "I", "J", "K", "L", "M", "N", "O", "P", "Q", "R", "S", "T", "U", "V", "W",
			"X", "Y", "Z", "[", "\\", "]", "^", "_", "`", "A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L",
			"M", "N", "O", "P", "Q", "R", "S", "T", "U", "V", "W", "X", "Y", "Z", "{", "|", "}", "~", "｡", "｢", "｣",
			"､", "･", "ｦ", "ｱ", "ｲ", "ｳ", "ｴ", "ｵ", "ﾔ", "ﾕ", "ﾖ", "ﾂ", "ｰ", "ｱ", "ｲ", "ｳ", "ｴ", "ｵ", "ｶ", "ｷ", "ｸ",
			"ｹ", "ｺ", "ｻ", "ｼ", "ｽ", "ｾ", "ｿ", "ﾀ", "ﾁ", "ﾂ", "ﾃ", "ﾄ", "ﾅ", "ﾆ", "ﾇ", "ﾈ", "ﾉ", "ﾊ", "ﾋ", "ﾌ", "ﾍ",
			"ﾎ", "ﾏ", "ﾐ", "ﾑ", "ﾒ", "ﾓ", "ﾔ", "ﾕ", "ﾖ", "ﾗ", "ﾘ", "ﾙ", "ﾚ", "ﾛ", "ﾜ", "ﾝ", "ﾞ", "ﾟ", "ｶﾞ", "ｷﾞ", "ｸﾞ",
			"ｹﾞ", "ｺﾞ", "ｻﾞ", "ｼﾞ", "ｽﾞ", "ｾﾞ", "ｿﾞ", "ﾀﾞ", "ﾁﾞ", "ﾂﾞ", "ﾃﾞ", "ﾄﾞ", "ﾊﾞ", "ﾋﾞ", "ﾌﾞ", "ﾍﾞ", "ﾎﾞ", "ﾊﾟ",
			"ﾋﾟ", "ﾌﾟ", "ﾍﾟ", "ﾎﾟ", "ｳﾞ" };

	private static final String[] HANKAKU2 = { " ", "!", "\"", "#", "$", "%", "&", "'", "(", ")", "*", "+", ",", "-",
			".", "/", "0", "1", "2", "3", "4", "5", "6", "7", "8", "9", ":", ";", "<", "=", ">", "?", "@", "A", "B",
			"C", "D", "E", "F", "G", "H", "I", "J", "K", "L", "M", "N", "O", "P", "Q", "R", "S", "T", "U", "V", "W",
			"X", "Y", "Z", "[", "\\", "]", "^", "_", "`", "a", "b", "c", "d", "e", "f", "g", "h", "i", "j", "k", "l",
			"m", "n", "o", "p", "q", "r", "s", "t", "u", "v", "w", "x", "y", "z", "{", "|", "}", "~", "｡", "｢", "｣",
			"､", "･", "ｦ", "ｧ", "ｨ", "ｩ", "ｪ", "ｫ", "ｬ", "ｭ", "ｮ", "ｯ", "ヶ", "ｰ", "ｱ", "ｲ", "ｳ", "ｴ", "ｵ", "ｶ", "ｷ",
			"ｸ", "ｹ", "ｺ", "ｻ", "ｼ", "ｽ", "ｾ", "ｿ", "ﾀ", "ﾁ", "ﾂ", "ﾃ", "ﾄ", "ﾅ", "ﾆ", "ﾇ", "ﾈ", "ﾉ", "ﾊ", "ﾋ", "ﾌ",
			"ﾍ", "ﾎ", "ﾏ", "ﾐ", "ﾑ", "ﾒ", "ﾓ", "ﾔ", "ﾕ", "ﾖ", "ﾗ", "ﾘ", "ﾙ", "ﾚ", "ﾛ", "ﾜ", "ﾝ", "ﾞ", "ﾟ" };

	private static final String[] HANKAKU3 = { " ", "!", "\"", "#", "$", "%", "&", "'", "(", ")", "*", "+", ",", "-",
			".", "/", "0", "1", "2", "3", "4", "5", "6", "7", "8", "9", ":", ";", "<", "=", ">", "?", "@", "A", "B",
			"C", "D", "E", "F", "G", "H", "I", "J", "K", "L", "M", "N", "O", "P", "Q", "R", "S", "T", "U", "V", "W",
			"X", "Y", "Z", "[", "\\", "]", "^", "_", "`", "A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L",
			"M", "N", "O", "P", "Q", "R", "S", "T", "U", "V", "W", "X", "Y", "Z", "{", "|", "}", "~", "｡", "｢", "｣",
			"､", "･", "ｦ", "ｱ", "ｲ", "ｳ", "ｴ", "ｵ", "ﾔ", "ﾕ", "ﾖ", "ﾂ", "ｹ", "-", "ｱ", "ｲ", "ｳ", "ｴ", "ｵ", "ｶ", "ｷ",
			"ｸ", "ｹ", "ｺ", "ｻ", "ｼ", "ｽ", "ｾ", "ｿ", "ﾀ", "ﾁ", "ﾂ", "ﾃ", "ﾄ", "ﾅ", "ﾆ", "ﾇ", "ﾈ", "ﾉ", "ﾊ", "ﾋ", "ﾌ",
			"ﾍ", "ﾎ", "ﾏ", "ﾐ", "ﾑ", "ﾒ", "ﾓ", "ﾔ", "ﾕ", "ﾖ", "ﾗ", "ﾘ", "ﾙ", "ﾚ", "ﾛ", "ﾜ", "ﾝ", "ﾞ", "ﾟ" };

	private static final String[] HANKAKU4 = { " ", "ｧ", "ｨ", "ｩ", "ｪ", "ｫ", "ｬ", "ｭ", "ｮ", "ｯ", "ヶ", "ｰ" };

	private static final String[] HANKAKU5 = { " ", "ｱ", "ｲ", "ｳ", "ｴ", "ｵ", "ﾔ", "ﾕ", "ﾖ", "ﾂ", "ｹ", "-" };

	private static final String[] ZENKAKU_OTSUKA = { "　", "！", "”", "＃", "＄", "％", "＆", "’", "（", "）", "＊", "＋", "，",
			"－", "．", "／", "０", "１", "２", "３", "４", "５", "６", "７", "８", "９", "：", "；", "＜", "＝", "＞", "？", "＠", "Ａ",
			"Ｂ", "Ｃ", "Ｄ", "Ｅ", "Ｆ", "Ｇ", "Ｈ", "Ｉ", "Ｊ", "Ｋ", "Ｌ", "Ｍ", "Ｎ", "Ｏ", "Ｐ", "Ｑ", "Ｒ", "Ｓ", "Ｔ", "Ｕ", "Ｖ",
			"Ｗ", "Ｘ", "Ｙ", "Ｚ", "［", "￥", "］", "＾", "＿", "｀", "ａ", "ｂ", "ｃ", "ｄ", "ｅ", "ｆ", "ｇ", "ｈ", "ｉ", "ｊ", "ｋ",
			"ｌ", "ｍ", "ｎ", "ｏ", "ｐ", "ｑ", "ｒ", "ｓ", "ｔ", "ｕ", "ｖ", "ｗ", "ｘ", "ｙ", "ｚ", "｛", "｜", "｝", "～", "。", "「",
			"」", "、", "・", "ヲ", "ァ", "ィ", "ゥ", "ェ", "ォ", "ャ", "ュ", "ョ", "ッ", "ー", "ア", "イ", "ウ", "エ", "オ", "カ", "キ",
			"ク", "ケ", "コ", "サ", "シ", "ス", "セ", "ソ", "タ", "チ", "ツ", "テ", "ト", "ナ", "ニ", "ヌ", "ネ", "ノ", "ハ", "ヒ", "フ",
			"ヘ", "ホ", "マ", "ミ", "ム", "メ", "モ", "ヤ", "ユ", "ヨ", "ラ", "リ", "ル", "レ", "ロ", "ワ", "ン", "゛", "゜", "ガ", "ギ",
			"グ", "ゲ", "ゴ", "ザ", "ジ", "ズ", "ゼ", "ゾ", "ダ", "ヂ", "ヅ", "デ", "ド", "バ", "ビ", "ブ", "ベ", "ボ", "パ", "ピ", "プ",
			"ペ", "ポ", "ヴ", "‐", "―" };

	private static final String[] HANKAKU_OTSUKA = { " ", "!", "\"", "#", "$", "%", "&", "'", "(", ")", "*", "+", ",",
			"-", ".", "/", "0", "1", "2", "3", "4", "5", "6", "7", "8", "9", ":", ";", "<", "=", ">", "?", "@", "A",
			"B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L", "M", "N", "O", "P", "Q", "R", "S", "T", "U", "V",
			"W", "X", "Y", "Z", "[", "\\", "]", "^", "_", "`", "A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K",
			"L", "M", "N", "O", "P", "Q", "R", "S", "T", "U", "V", "W", "X", "Y", "Z", "{", "|", "}", "~", "｡", "｢",
			"｣", "､", "･", "ｦ", "ｱ", "ｲ", "ｳ", "ｴ", "ｵ", "ﾔ", "ﾕ", "ﾖ", "ﾂ", "-", "ｱ", "ｲ", "ｳ", "ｴ", "ｵ", "ｶ", "ｷ",
			"ｸ", "ｹ", "ｺ", "ｻ", "ｼ", "ｽ", "ｾ", "ｿ", "ﾀ", "ﾁ", "ﾂ", "ﾃ", "ﾄ", "ﾅ", "ﾆ", "ﾇ", "ﾈ", "ﾉ", "ﾊ", "ﾋ", "ﾌ",
			"ﾍ", "ﾎ", "ﾏ", "ﾐ", "ﾑ", "ﾒ", "ﾓ", "ﾔ", "ﾕ", "ﾖ", "ﾗ", "ﾘ", "ﾙ", "ﾚ", "ﾛ", "ﾜ", "ﾝ", "ﾞ", "ﾟ", "ｶﾞ", "ｷﾞ",
			"ｸﾞ", "ｹﾞ", "ｺﾞ", "ｻﾞ", "ｼﾞ", "ｽﾞ", "ｾﾞ", "ｿﾞ", "ﾀﾞ", "ﾁﾞ", "ﾂﾞ", "ﾃﾞ", "ﾄﾞ", "ﾊﾞ", "ﾋﾞ", "ﾌﾞ", "ﾍﾞ", "ﾎﾞ",
			"ﾊﾟ", "ﾋﾟ", "ﾌﾟ", "ﾍﾟ", "ﾎﾟ", "ｳﾞ", "-", "-" };

	// *****************************************************************
	// コンストラクタ
	// *****************************************************************
	/**
	 * デフォルトコンストラクタ.
	 */
	public PcToAcosUtility() {
	}

	// *****************************************************************
	// プライベートメソッド
	// *****************************************************************

	// *****************************************************************
	// パブリックメソッド
	// *****************************************************************
	/**
	 * PCから入力された全角カナを半角カナに変換する
	 */
	public static String pcToAcos(String str) {
		StringBuffer sb = new StringBuffer(str);
		StringBuffer cvtStr = new StringBuffer("");
		String originalStr = "";
		boolean cvtFlg = false;
		int i = 0;

		if (str.length() == 0) {
			return str;
		} else {
			for (i = 0; i < sb.length(); i++) {
				originalStr = Character.valueOf(sb.charAt(i)).toString();
				cvtFlg = false;
				for (int j = 0; j < ZENKAKU.length; j++) {
					if (originalStr.equals(ZENKAKU[j])) {
						cvtFlg = true;
						cvtStr.append(HANKAKU[j]);
						break;
					}
				}
				if (!cvtFlg) {
					cvtStr.append(originalStr);
				}
			}
			return cvtStr.toString();
		}
	}

	public static String pcToAcosHan(String str) {
		StringBuffer sb = new StringBuffer(str);
		StringBuffer cvtStr = new StringBuffer("");
		String originalStr = "";
		boolean cvtFlg = false;
		int i = 0;

		if (str.length() == 0) {
			return str;
		} else {
			for (i = 0; i < sb.length(); i++) {
				originalStr = Character.valueOf(sb.charAt(i)).toString();
				cvtFlg = false;
				for (int j = 0; j < HANKAKU2.length; j++) {
					if (originalStr.equals(HANKAKU2[j])) {
						cvtFlg = true;
						cvtStr.append(HANKAKU3[j]);
						break;
					}
				}
				if (!cvtFlg) {
					cvtStr.append(originalStr);
				}
			}
			return cvtStr.toString();
		}
	}

	public static String pcToAcosHan2(String str) {
		StringBuffer sb = new StringBuffer(str);
		StringBuffer cvtStr = new StringBuffer("");
		String originalStr = "";
		boolean cvtFlg = false;
		int i = 0;

		if (str.length() == 0) {
			return str;
		} else {
			for (i = 0; i < sb.length(); i++) {
				originalStr = Character.valueOf(sb.charAt(i)).toString();
				cvtFlg = false;
				for (int j = 0; j < HANKAKU4.length; j++) {
					if (originalStr.equals(HANKAKU4[j])) {
						cvtFlg = true;
						cvtStr.append(HANKAKU5[j]);
						break;
					}
				}
				if (!cvtFlg) {
					cvtStr.append(originalStr);
				}
			}
			return cvtStr.toString();
		}
	}

	public static int isUseable(String str, String itemName) {
		String[] code = null;
		String[] st16 = null;
		int ret = -1;
		int j = 0;

		try {

			byte[] bytes = str.getBytes("Windows-31J");

			if (str.length() == 0) {

			} else {
				code = new String[bytes.length / 2];
				st16 = new String[bytes.length];
				for (int i = 0; i < bytes.length; i++) {
					int n = bytes[i];
					if (n < 0) {
						n += 256;
					}
					st16[i] = Integer.toString(n, 16);
					if (i % 2 != 0) {
						code[j] = st16[i - 1] + st16[i];
						if ((code[j].compareTo("8140") >= 0) && (code[j].compareTo("819e") <= 0)) {
							// この範囲はOK
						} else {
							if ((code[j].compareTo("8240") >= 0) && (code[j].compareTo("839e") <= 0)) {
								// この範囲はOK
							} else {
								if ((code[j].compareTo("889f") >= 0) && (code[j].compareTo("ea9e") <= 0)) {
									// この範囲はOK
								} else {
									ret = j;
									break;
								}
							}
						}
						j++;
					}
				}
			}
		} catch (Exception e) {
			ret = j;
			e.printStackTrace();
		}

		return ret;
	}

	/**
	 * PCから入力された全角カナを半角カナに変換する
	 */
	public static String pcToAcosForOtsuka(String str) {
		StringBuffer sb = new StringBuffer(str);
		StringBuffer cvtStr = new StringBuffer("");
		String originalStr = "";
		boolean cvtFlg = false;
		int i = 0;

		if (str.length() == 0) {
			return str;
		} else {
			for (i = 0; i < sb.length(); i++) {
				originalStr = Character.valueOf(sb.charAt(i)).toString();
				cvtFlg = false;
				for (int j = 0; j < ZENKAKU_OTSUKA.length; j++) {
					if (originalStr.equals(ZENKAKU_OTSUKA[j])) {
						cvtFlg = true;
						cvtStr.append(HANKAKU_OTSUKA[j]);
						break;
					}
				}
				if (!cvtFlg) {
					cvtStr.append(originalStr);
				}
			}
			return cvtStr.toString();
		}
	}

	public static void main(String[] arg) {
		// pcToAcosHan2 テスト
		String str = "aｧｨｩｪｫヶｯｬｭｮｰ";
		System.out.println(pcToAcosHan2(str));
	}

}
