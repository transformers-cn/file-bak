package jp.co.smfl.base.util;

/**
 * 概要： AcosToPcUtility.java
 * 作成者： wd807033
 * 作成日: 2026/09/20
 * 変更履歴： 
 *   2026/09/20 wd807033 新規作成
 * 
 */
public class AcosToPcUtility {
	private static final String[] ZENKAKU = { "　", "！", "”", "＃", "＄", "％", "＆", "’", "（", "）", "＊", "＋", "，", "－", "．",
			"／", "０", "１", "２", "３", "４", "５", "６", "７", "８", "９", "：", "；", "＜", "＝", "＞", "？", "＠", "Ａ", "Ｂ", "Ｃ",
			"Ｄ", "Ｅ", "Ｆ", "Ｇ", "Ｈ", "Ｉ", "Ｊ", "Ｋ", "Ｌ", "Ｍ", "Ｎ", "Ｏ", "Ｐ", "Ｑ", "Ｒ", "Ｓ", "Ｔ", "Ｕ", "Ｖ", "Ｗ", "Ｘ",
			"Ｙ", "Ｚ", "［", "￥", "］", "＾", "＿", "｀", "ａ", "ｂ", "ｃ", "ｄ", "ｅ", "ｆ", "ｇ", "ｈ", "ｉ", "ｊ", "ｋ", "ｌ", "ｍ",
			"ｎ", "ｏ", "ｐ", "ｑ", "ｒ", "ｓ", "ｔ", "ｕ", "ｖ", "ｗ", "ｘ", "ｙ", "ｚ", "｛", "｜", "｝", "～", "。", "「", "」", "、",
			"・", "ヲ", "ァ", "ィ", "ゥ", "ェ", "ォ", "ャ", "ュ", "ョ", "ッ", "ー", "ア", "イ", "ウ", "エ", "オ", "カ", "キ", "ク", "ケ",
			"コ", "サ", "シ", "ス", "セ", "ソ", "タ", "チ", "ツ", "テ", "ト", "ナ", "ニ", "ヌ", "ネ", "ノ", "ハ", "ヒ", "フ", "ヘ", "ホ",
			"マ", "ミ", "ム", "メ", "モ", "ヤ", "ユ", "ヨ", "ラ", "リ", "ル", "レ", "ロ", "ワ", "ン", "゛", "゜" };

	private static final String[] HANKAKU = { " ", "!", "\"", "#", "$", "%", "&", "'", "(", ")", "*", "+", ",", "-",
			".", "/", "0", "1", "2", "3", "4", "5", "6", "7", "8", "9", ":", ";", "<", "=", ">", "?", "@", "A", "B",
			"C", "D", "E", "F", "G", "H", "I", "J", "K", "L", "M", "N", "O", "P", "Q", "R", "S", "T", "U", "V", "W",
			"X", "Y", "Z", "[", "\\", "]", "^", "_", "`", "a", "b", "c", "d", "e", "f", "g", "h", "i", "j", "k", "l",
			"m", "n", "o", "p", "q", "r", "s", "t", "u", "v", "w", "x", "y", "z", "{", "|", "}", "~", "｡", "｢", "｣",
			"､", "･", "ｦ", "ｧ", "ｨ", "ｩ", "ｪ", "ｫ", "ｬ", "ｭ", "ｮ", "ｯ", "ｰ", "ｱ", "ｲ", "ｳ", "ｴ", "ｵ", "ｶ", "ｷ", "ｸ",
			"ｹ", "ｺ", "ｻ", "ｼ", "ｽ", "ｾ", "ｿ", "ﾀ", "ﾁ", "ﾂ", "ﾃ", "ﾄ", "ﾅ", "ﾆ", "ﾇ", "ﾈ", "ﾉ", "ﾊ", "ﾋ", "ﾌ", "ﾍ",
			"ﾎ", "ﾏ", "ﾐ", "ﾑ", "ﾒ", "ﾓ", "ﾔ", "ﾕ", "ﾖ", "ﾗ", "ﾘ", "ﾙ", "ﾚ", "ﾛ", "ﾜ", "ﾝ", "ﾞ", "ﾟ" };

	// *****************************************************************
	// コンストラクタ
	// *****************************************************************
	/**
	 * デフォルトコンストラクタ.
	 */
	public AcosToPcUtility() {
	}

	// *****************************************************************
	// プライベートメソッド
	// *****************************************************************
	/**
	 * 半角カナの濁点(半濁点)付きの文字を、全角に変換
	 */
	private static String mergeConvert(String s1, String s2) {
		if (s2.equals("ﾞ")) {
			if (s1.equals("ｶ")) {
				return "ガ";
			} else if (s1.equals("ｷ")) {
				return "ギ";
			} else if (s1.equals("ｸ")) {
				return "グ";
			} else if (s1.equals("ｹ")) {
				return "ゲ";
			} else if (s1.equals("ｺ")) {
				return "ゴ";
			} else if (s1.equals("ｻ")) {
				return "ザ";
			} else if (s1.equals("ｼ")) {
				return "ジ";
			} else if (s1.equals("ｽ")) {
				return "ズ";
			} else if (s1.equals("ｾ")) {
				return "ゼ";
			} else if (s1.equals("ｿ")) {
				return "ゾ";
			} else if (s1.equals("ﾀ")) {
				return "ダ";
			} else if (s1.equals("ﾁ")) {
				return "ヂ";
			} else if (s1.equals("ﾂ")) {
				return "ヅ";
			} else if (s1.equals("ﾃ")) {
				return "デ";
			} else if (s1.equals("ﾄ")) {
				return "ド";
			} else if (s1.equals("ﾊ")) {
				return "バ";
			} else if (s1.equals("ﾋ")) {
				return "ビ";
			} else if (s1.equals("ﾌ")) {
				return "ブ";
			} else if (s1.equals("ﾍ")) {
				return "ベ";
			} else if (s1.equals("ﾎ")) {
				return "ボ";
			} else if (s1.equals("ｳ")) {
				return "ヴ";
			}
		} else if (s2.equals("ﾟ")) {
			if (s1.equals("ﾊ")) {
				return "パ";
			} else if (s1.equals("ﾋ")) {
				return "ピ";
			} else if (s1.equals("ﾌ")) {
				return "プ";
			} else if (s1.equals("ﾍ")) {
				return "ペ";
			} else if (s1.equals("ﾎ")) {
				return "ポ";
			}
		}
		return s1;
	}

	// *****************************************************************
	// パブリックメソッド
	// *****************************************************************
	/**
	 * ACOSから届いた半角カナを全角カナに変換する
	 */
	public static String acosToPc(String str) {
		StringBuffer sb = new StringBuffer(str);
		StringBuffer cvtStr = new StringBuffer("");
		String cvt = "";
		String originalStr = "";
		String originalStr2 = "";
		boolean cvtFlg = false;
		int i = 0;

		if (str.length() == 0) {
			return str;
		} else {
			for (i = 0; i < sb.length() - 1; i++) {
				originalStr = String.valueOf(sb.charAt(i));
				originalStr2 = String.valueOf(sb.charAt(i + 1));
				cvtFlg = false;
				cvt = mergeConvert(originalStr, originalStr2);
				if (cvt.equals(originalStr)) {
					for (int j = 0; j < HANKAKU.length; j++) {
						if (originalStr.equals(HANKAKU[j])) {
							cvtFlg = true;
							cvtStr.append(ZENKAKU[j]);
							break;
						}
					}
				} else {
					cvtFlg = true;
					i++;
					cvtStr.append(cvt);
				}
				if (!cvtFlg) {
					cvtStr.append(originalStr);
				}
			}
			if (i < sb.length()) {
				cvtFlg = false;
				originalStr = String.valueOf(sb.charAt(i));
				for (int j = 0; j < HANKAKU.length; j++) {
					if (originalStr.equals(HANKAKU[j])) {
						cvtFlg = true;
						cvtStr.append(ZENKAKU[j]);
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
}
