package jp.co.smfl.base.util;

/**
 * 概要： Converter.java
 * 作成者： wd807033
 * 作成日: 2026/09/20
 * 変更履歴： 
 *   2026/09/20 wd807033 新規作成
 * 
 */
public class Converter {
	private static final String[] reg1 = { "ァ", "ィ", "ゥ", "ェ", "ォ", "ヵ", "ヶ", "ッ", "ャ", "ュ", "ョ", "ヮ" };
	private static final String[] reg2 = { "ア", "イ", "ウ", "エ", "オ", "カ", "ケ", "ツ", "ヤ", "ユ", "ヨ", "ワ" };

	private static final String[] num1 = { "1", "2", "3", "4", "5", "6", "7", "8", "9", "0" };
	private static final String[] num2 = { "１", "２", "３", "４", "５", "６", "７", "８", "９", "０" };

	// 現行では使っていないため、コメントアウト
//	private static String[] kanjiNumberArr = { "零", "一", "二", "三", "四", "五", "六", "七", "八", "九" };
//	private static String[] unitArrs = { "", "十", "百", "千" };
//	private static String[] unit = { "", "万", "億" };
//
//	private static boolean lin = false;

	/**
	 * 半角数字を全角数字に変換
	 * 
	 * @param 半角数字
	 * @return 全角数字
	 */
	public static String toZenNumber(String str) {
		if (!StringUtil.isBlank(str)) {
			for (int i = 0; i < num1.length; i++) {
				str = str.replace(num1[i], num2[i]);
			}
		}
		return str;
	}

	// 現行では使っていないため、コメントアウト
//	/**
//	 * 全角数字を半角数字に変換
//	 * 
//	 * @param 全角数字
//	 * @return 半角数字
//	 */
//	private static String toHanNumber(String str) {
//		if (!StringUtil.isBlank(str)) {
//			for (int i = 0; i < num2.length; i++) {
//				str = str.replace(num2[i], num1[i]);
//			}
//		}
//		return str;
//	}

	/**
	 * 漢字数字を取得する。
	 * 
	 * @param str
	 * @return
	 */
	public static String getKanjiNumber(String str) {
		String val = "";
		for (int i = 0; i < str.length(); i++) {
			String str2 = str.substring(i, i + 1);
			switch (str2) {
			case "一":
				val = val + "一";
				break;
			case "二":
				val = val + "二";
				break;
			case "三":
				val = val + "三";
				break;
			case "四":
				val = val + "四";
				break;
			case "五":
				val = val + "五";
				break;
			case "六":
				val = val + "六";
				break;
			case "七":
				val = val + "七";
				break;
			case "八":
				val = val + "八";
				break;
			case "九":
				val = val + "九";
				break;
			case "十":
				val = val + "十";
				break;
			default:
				if ("".equals(val)) {
					break;
				} else {
					return val;
				}
			}
		}
		return val;
	}

	/**
	 * 漢数字（正の整数）（をアラビア数字(int型)に変換する
	 * 
	 * @param targetValue 対象値（漢字・正の整数）
	 * @return 正の整数（int型）
	 */
	public static String convertKanjiNumberToIntNumber(String targetValue) {
		if (targetValue == null || "".equals(targetValue)) {
			throw new IllegalArgumentException("Empty");
		}

		if ("零".equals(targetValue)) {
			return "0";
		}

		int firstDegit = 1;
		int fourthDegit = 0;
		int total = 0;
		for (int i = 0; i < targetValue.length(); i++) {
			char kanjiNumber = targetValue.charAt(i);
			switch (kanjiNumber) {
			case '一':
				firstDegit = 1;
				break;
			case '二':
				firstDegit = 2;
				break;
			case '三':
				firstDegit = 3;
				break;
			case '四':
				firstDegit = 4;
				break;
			case '五':
				firstDegit = 5;
				break;
			case '六':
				firstDegit = 6;
				break;
			case '七':
				firstDegit = 7;
				break;
			case '八':
				firstDegit = 8;
				break;
			case '九':
				firstDegit = 9;
				break;
			case '十':
				fourthDegit += (firstDegit != 0 ? firstDegit : 1) * 10;
				firstDegit = 0;
				break;
			case '百':
				fourthDegit += (firstDegit != 0 ? firstDegit : 1) * 100;
				firstDegit = 0;
				break;
			case '千':
				fourthDegit += (firstDegit != 0 ? firstDegit : 1) * 1_000;
				firstDegit = 0;
				break;
			case '万':
				fourthDegit += firstDegit;
				total += (fourthDegit != 0 ? fourthDegit : 1) * 10_000;
				fourthDegit = 0;
				firstDegit = 0;
				break;
			case '億':
				fourthDegit += firstDegit;
				total += (fourthDegit != 0 ? fourthDegit : 1) * 100_000_000;
				fourthDegit = 0;
				firstDegit = 0;
				break;
			default:
				return "";
			}
		}
		return toZenNumber(String.valueOf(total + fourthDegit + firstDegit));
	}

	/**
	 * 全角数字取得
	 * 
	 * @param baseNumStr
	 * @return
	 */
	public static String getIntNumber(String baseNumStr) {
		String val = "";
		for (int i = 0; i < baseNumStr.length(); i++) {
			String str2 = baseNumStr.substring(i, i + 1);
			switch (str2) {
			case "１":
				val = val + "１";
				break;
			case "２":
				val = val + "２";
				break;
			case "３":
				val = val + "３";
				break;
			case "４":
				val = val + "４";
				break;
			case "５":
				val = val + "５";
				break;
			case "６":
				val = val + "６";
				break;
			case "７":
				val = val + "７";
				break;
			case "８":
				val = val + "８";
				break;
			case "９":
				val = val + "９";
				break;
			case "０":
				val = val + "０";
				break;
			default:
				if ("".equals(val)) {
					break;
				} else {
					return val;
				}
			}
		}
		return val;
	}

	// 現行では使っていないため、コメントアウト
//	/**
//	 * int数字を漢字数字に変換 （例：206 → 二零六）
//	 * 
//	 * @param intNumber
//	 * @param top
//	 * @return
//	 */
//	private static String toKnjiNumber(String intNumber, boolean top) {
//		String result = "";
//		lin = false;
//		int numLen = intNumber.length();
//		for (int i = 0; i < numLen; i++) {
//			int num = intNumber.charAt(i) - 48;
//			if (i != 0 && num == 0 && num == (intNumber.charAt(i - 1) - 48)) {
//				if (i == numLen - 1) {
//					lin = true;
//					if (!"".equals(result)) {
//						result = result.substring(0, result.length() - 1);
//					}
//				}
//				continue;
//			} else if (i == 0 && num == 0 && top) {
//				continue;
//			}
//			if (num != 0 || i != numLen - 1) {
//				result += kanjiNumberArr[num];
//			}
//			if (num != 0) {
//				result += unitArrs[numLen - 1 - i];
//			}
//
//		}
//		if (Long.valueOf(intNumber) >= 10 && Long.valueOf(intNumber) < 20) {
//			result = result.substring(1);
//		}
//		return result;
//	}

	// 現行では使っていないため、コメントアウト
//	/**
//	 * add単位 unit = { "", "万", "億" };
//	 * 
//	 * @param number
//	 * @return
//	 */
//	private static String convertIntNumberToKanjiNumber(String zenNumber) {
//		String intNumber = toHanNumber(zenNumber);
//		int numLen = intNumber.length();
//		if (numLen > 9 || "0".equals(intNumber)) {
//			return "";
//		}
//		String result = "";
//		int num = numLen / 4;
//		int n = numLen % 4;
//		if (n != 0) {
//			result = toKnjiNumber(intNumber.substring(0, n), lin) + unit[num];
//			if (lin) {
//				result += kanjiNumberArr[0];
//			}
//			intNumber = intNumber.substring(n);
//		}
//		for (int i = 0; i < num && Long.valueOf(intNumber) != 0; i++) {
//			result += toKnjiNumber(intNumber.substring(i * 4, (i + 1) * 4), lin);
//			if (Long.valueOf(intNumber.substring(i * 4, (i + 1) * 4)) != 0) {
//				result += unit[num - i - 1];
//				if (lin) {
//					result += kanjiNumberArr[0];
//				}
//			}
//		}
//		if (kanjiNumberArr[0].equals(result.substring(result.length() - 1))) {
//			result = result.substring(0, result.length() - 1);
//		}
//		return result;
//	}

	public static String smallToBig(String str) {
		if (!StringUtil.isBlank(str)) {
			for (int i = 0; i < reg1.length; i++) {
				str = str.replace(reg1[i], reg2[i]);
			}
		}
		return str;
	}

	public static String getSmallStr(String str) {
		String val = "";
		for (int i = 0; i < str.length(); i++) {
			String str2 = str.substring(i, i + 1);
			switch (str2) {
			case "ァ":
				val = val + "ァ";
				break;
			case "ィ":
				val = val + "ィ";
				break;
			case "ゥ":
				val = val + "ゥ";
				break;
			case "ェ":
				val = val + "ェ";
				break;
			case "ォ":
				val = val + "ォ";
				break;
			case "ヵ":
				val = val + "ヵ";
				break;
			case "ヶ":
				val = val + "ヶ";
				break;
			case "ッ":
				val = val + "ッ";
				break;
			case "ャ":
				val = val + "ャ";
				break;
			case "ュ":
				val = val + "ュ";
				break;
			case "ョ":
				val = val + "ョ";
				break;
			case "ヮ":
				val = val + "ヮ";
				break;
			default:
				if ("".equals(val)) {
					break;
				} else {
					return val;
				}
			}
		}
		return val;
	}

}
