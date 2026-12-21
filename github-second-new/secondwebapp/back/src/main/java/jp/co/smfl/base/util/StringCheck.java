package jp.co.smfl.base.util;

import java.io.UnsupportedEncodingException;
import java.util.GregorianCalendar;

/**
 * 概要： StringCheck.java
 * 作成者： wd807033
 * 作成日: 2026/09/20
 * 変更履歴： 
 *   2026/09/20 wd807033 新規作成
 * 
 */
public class StringCheck {
	/** 全角カナチェック用文字. */
	private static final String ZENKANA = "　！”＃＄％＆’（）＊＋，‐ー－．／：；＜＝＞？＠［￥］＾＿｀｛｜｝～。「」、・"
			+ "ヲァィゥェォャュョッーアイウエオカキクケコサシスセソタチツテトナニヌネノ" + "ハヒフヘホマミムメモヤユヨラリルレロワン゛゜ガギグゲゴザジズゼゾダヂヅデドバビブベボパピプペポヴ";
	/** 半角カナチェック用文字. */
	private static final String HANKANA = " !\"#$%&'()*+,-./0123456789:;<=>?" + "@ABCDEFGHIJKLMNOPQRSTUVWXYZ[\\]^_`"
			+ "abcdefghijklmnopqrstuvwxyz{|}~｡｢｣､･" + "ｦｧｨｩｪｫｬｭｮｯｰｱｲｳｴｵｶｷｸｹｺｻｼｽｾｿﾀﾁﾂﾃﾄﾅﾆﾇﾈﾉ" + "ﾊﾋﾌﾍﾎﾏﾐﾑﾒﾓﾔﾕﾖﾗﾘﾙﾚﾛﾜﾝﾞﾟ";
	private static final String ZENKANA01 = "　＆．’・，＃（）＊‐ー－／０１２３４５６７８９ＡＢＣＤＥＦＧＨＩＪＫＬＭＮＯＰＱＲＳＴＵＶＷＸＹＺａｂｃｄｅｆｇｈｉｊｋｌｍｎｏｐｑｒｓｔｕｖｗｘｙｚヲァィゥェォャュョッーアイウエオカキクケコサシスセソタチツテトナニヌネノハヒフヘホマミムメモヤユヨラリルレロワン゛゜ガギグゲゴザジズゼゾダヂヅデドバビブベボパピプペポヴヵヶ";
	/** SCRUM入力禁止文字 */
	public static String[] hardCode = { "\u2469", "\u246A", "\u246B", "\u246C", "\u246D", "\u246E", "\u246F", "\u2470",
			"\u2471", "\u2472", "\u2473", "\u2169", "\u3336", "\u330D", "\u334A", "\u339E", "\u338E", "\u337B",
			"\u301D", "\u301F", "\u2116", "\u33CD", "\u2121", "\u32A4", "\u32A5", "\u32A6", "\u32A7", "\u32A8",
			"\u3231", "\u3232", "\u3239", "\u337E", "\u337D", "\u337C", "\u2252", "\u2261", "\u222B", "\u222E",
			"\u2211", "\u221A", "\u22A5", "\u2220", "\u221F", "\u22BF", "\u2179", "\u338F", "\u33C4", "\u33A1",
			"\u2229", "\u222A", "\uFFE2", "\uFFE4", "\uFF07", "\uFF02", "\u2235" };

	public StringCheck() {
	}

	public static boolean isANKAlphaNumCheck(String s) {
		try {
			if (!isANKCheck(s))
				return false;
			byte abyte0[] = s.getBytes("Windows-31J");
			for (int i = 0; i < abyte0.length; i++)
				if ((48 > abyte0[i] || abyte0[i] > 57) && (65 > abyte0[i] || abyte0[i] > 90)
						&& (97 > abyte0[i] || abyte0[i] > 122) && abyte0[i] != 45)
					return false;

			return true;
		} catch (Exception exception) {
			return false;
		}
	}

	public static boolean isANKCheck(String s) {
		try {
			int i = s.length();
			int j = s.getBytes("Windows-31J").length;
			return i == j;
		} catch (Exception exception) {
			return false;
		}
	}

	/**
	 * 全て2バイト文字かチェックする (改行無視)
	 * 
	 * @throws UnsupportedEncodingException
	 */
	public static boolean isANKCheck2(String s) {
		if (s.equals("")) {
			return true;
		}
		byte[] bytes;
		int strLength = s.length() * 2;
		StringBuffer sb = new StringBuffer(s);

		try {
			bytes = s.getBytes("Windows-31J");
		} catch (Exception exception) {
			return false;
		}

		for (int i = 0; i < s.length(); i++) {
			if ('\n' == sb.charAt(i)) {
				strLength = strLength - 2;
			}
		}

		boolean flg = false;
		try {
			flg = getFullCheckErrStr(s);
			// エラーがなし場合
			if (flg) {
				if (strLength == bytes.length) {
					flg = true;
				} else {
					flg = false;
				}
			}
		} catch (UnsupportedEncodingException e) {
			e.printStackTrace();
		}

		return flg;
	}

	/**
	 * 全て1バイト及び2バイト文字かチェックする (改行無視)
	 * 
	 * @throws UnsupportedEncodingException
	 */
	public static boolean isANKCheck3(String s) {
		if (s.equals("")) {
			return true;
		}
		boolean flg = false;
		try {
			flg = getCommentCheckErrStr(s);
		} catch (UnsupportedEncodingException e) {
			e.printStackTrace();
		}

		return flg;
	}

	/**
	 * バイト文字 及び 文字チェック（全角）
	 * 
	 * @param str
	 * @return
	 * @throws UnsupportedEncodingException
	 */
	public static boolean getFullCheckErrStr(String str) throws UnsupportedEncodingException {
		char[] chars = str.toCharArray();

		for (char chr : chars) {
			// SCRUM入力禁止文字
			if (!checkDefaultCode(String.valueOf(chr))) {
				return false;
			}
			// バイト文字全角チェック
			if (!checkZenkakuFullCode(String.valueOf(chr))) {
				return false;
			}
		}
		return true;
	}

	/**
	 * コメント欄にバイト文字 及び 文字チェック（全角）
	 * 
	 * @param str
	 * @return
	 * @throws UnsupportedEncodingException
	 */
	public static boolean getCommentCheckErrStr(String str) throws UnsupportedEncodingException {
		char[] chars = str.toCharArray();

		for (char chr : chars) {
			// SCRUM入力禁止文字
			if (!checkDefaultCode(String.valueOf(chr))) {
				return false;
			}
			// バイト文字全角チェック
			if (!checkCommentFullCode(String.valueOf(chr))) {
				return false;
			}
		}
		return true;
	}

	/**
	 * コメント欄にバイト文字チェック
	 * 
	 * @param target
	 * @return
	 */
	public static boolean checkCommentFullCode(String target) {
		try {
			byte byteArray[] = target.getBytes("Windows-31J");
			int high, low;
			for (int i = 0; i < byteArray.length; i++) {
				high = byteArray[i] & 0xFF;
				if (checkOneByte(high)) {
					return true;
				} else if (byteArray.length > 1) {
					low = byteArray[++i] & 0xff;
					if (checkTwoByte(high, low)) {
						return true;
					}
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return false;
	}

	/**
	 * バイト全角文字チェック
	 * 
	 * @param target
	 * @return
	 */
	public static boolean checkZenkakuFullCode(String target) {
		try {
			byte byteArray[] = target.getBytes("shift-jis");
			int high, low;
			for (int i = 0; i < byteArray.length; i++) {
				high = byteArray[i] & 0xFF;
				if (checkOneByte(high)) {
					return true;
				} else if (byteArray.length > 1) {
					low = byteArray[++i] & 0xff;
					if (checkTwoByte(high, low)) {
						return true;
					}
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return false;
	}

	/**
	 * SCRUM入力禁止文字
	 * 
	 * @param str チェック対象
	 * @return チェック結果
	 */
	private static boolean checkDefaultCode(String str) {

		for (int i = 0; i < hardCode.length; i++) {
			if (hardCode[i].equals(str)) {
				return false;
			}
		}
		return true;
	}

	/**
	 * 1バイト文字全角チェック
	 * 
	 * @param charByte チェック対象
	 * @return チェック結果
	 */
	private static boolean checkOneByte(int charByte) {
		return ((0x20 <= charByte) && (charByte <= 0x2f)) || ((0x30 <= charByte) && (charByte <= 0x39))
				|| ((0x3a <= charByte) && (charByte <= 0x40)) || ((0x41 <= charByte) && (charByte <= 0x5a))
				|| ((0x5b <= charByte) && (charByte <= 0x60)) || ((0x61 <= charByte) && (charByte <= 0x7a))
				|| ((0x7b <= charByte) && (charByte <= 0x7e)) || ((0xa1 <= charByte) && (charByte <= 0xa5))
				|| (0xb0 == charByte) || ((0xde <= charByte) && (charByte <= 0xdf))
				|| ((0xa6 <= charByte) && (charByte <= 0xaf)) || ((0xb1 <= charByte) && (charByte <= 0xdd));
	}

	/**
	 * ２バイト文字全角チェック
	 * 
	 * @param high 高桁
	 * @param low  低桁
	 * @return チェック結果
	 */
	private static boolean checkTwoByte(int high, int low) {
		return (high == 0x82 && low >= 0x4f && low <= 0x58) || (high == 0x82 && low >= 0x9f && low <= 0xf1)
				|| (high == 0x83 && low >= 0x40 && low <= 0x96) || (high == 0x82 && low >= 0x81 && low <= 0x9a)
				|| (high == 0x81 && low >= 0x40 && low <= 0xfc) || (high == 0x82 && low >= 0x60 && low <= 0x79)
				// IBM拡張文字
				|| (high == 0xFA && low >= 0x40 && low <= 0x7E) || (high == 0xFA && low >= 0x80 && low <= 0xFC)
				|| (high == 0xFB && low >= 0x40 && low <= 0x7E) || (high == 0xFB && low >= 0x80 && low <= 0xFC)
				|| (high == 0xFC && low >= 0x40 && low <= 0x4B)
				// NEC特殊文字
				|| (high == 0x87 && low >= 0x40 && low <= 0x5D) || (high == 0x87 && low >= 0x5F && low <= 0x75)
				|| (high == 0x87 && low == 0x7E) || (high == 0x87 && low >= 0x80 && low <= 0x9C)
				// NEC IBM選定文字
				|| (high == 0xED && low >= 0x40 && low <= 0x7E) || (high == 0xED && low >= 0x80 && low <= 0xFC)
				|| (high == 0xEE && low >= 0x40 && low <= 0x7E) || (high == 0xEE && low >= 0x80 && low <= 0xEC)
				|| (high == 0xEE && low == 0xEF) || (high == 0xEE && low >= 0xF0 && low <= 0xFC)

				|| ((high == 0xF0 && low >= 0x40) || (high == 0xF9 && low <= 0xFC) || (high > 0xF0 && high < 0xF9))
				// 全角-JIS漢字
				|| ((high == 0x88 && low >= 0x9F) || (high == 0xEA && low <= 0xA4) || (high > 0x88 && high < 0xEA))
				// リシャ文字・キリル文字
				|| ((high == 0x83 && low >= 0x9F) || (high == 0x84 && low <= 0x91))
				// 罫線記号
				|| (high == 0x84 && low >= 0x9F && low <= 0xBE);
	}

	public static boolean isDateCheck(String s) {
		try {
			if (s.substring(0, 4).trim().equals("")) {
				int j = Integer.parseInt(s.substring(4, 6));
				if (j < 1)
					return false;
				if (j > 12)
					return false;
				int l = Integer.parseInt(s.substring(6, 8));
				if (l < 1)
					return false;
				if (j == 2 && l > 29)
					return false;
				if ((j == 4 || j == 6 || j == 9 || j == 11) && l > 30)
					return false;
				if ((j == 1 || j == 3 || j == 5 || j == 7 || j == 8 || j == 10 || j == 12) && l > 31)
					return false;
			} else {
				int i = Integer.parseInt(s.substring(0, 4));
				int k = Integer.parseInt(s.substring(4, 6)) - 1;
				int i1 = Integer.parseInt(s.substring(6, 8));
				GregorianCalendar gregoriancalendar = new GregorianCalendar();
				gregoriancalendar.setLenient(false);
				gregoriancalendar.set(i, k, i1);
			}
			return true;
		} catch (IllegalArgumentException illegalargumentexception) {
			return false;
		} catch (Exception exception) {
			return false;
		}
	}

	public static boolean isDateCheck(String s, String s1, String s2) {
		try {
			String s3 = s + s1 + s2;
			if (s1.trim().equals(""))
				return false;
			if (s2.trim().equals(""))
				return false;
			if (s.trim().equals("")) {
				int j = Integer.parseInt(s1);
				if (j < 1)
					return false;
				if (j > 12)
					return false;
				int l = Integer.parseInt(s3.substring(6, 8));
				if (l < 1)
					return false;
				if (j == 2 && l > 29)
					return false;
				if ((j == 4 || j == 6 || j == 9 || j == 11) && l > 30)
					return false;
				if ((j == 1 || j == 3 || j == 5 || j == 7 || j == 8 || j == 10 || j == 12) && l > 31)
					return false;
			} else {
				int i = Integer.parseInt(s);
				int k = Integer.parseInt(s1) - 1;
				int i1 = Integer.parseInt(s2);
				GregorianCalendar gregoriancalendar = new GregorianCalendar();
				gregoriancalendar.setLenient(false);
				gregoriancalendar.set(i, k, i1);
			}
			return true;
		} catch (IllegalArgumentException illegalargumentexception) {
			return false;
		} catch (Exception exception) {
			return false;
		}
	}

	public static boolean isNumberCheck(String s) {
		try {
			int i = s.indexOf(46, 0);
			int j = s.indexOf(43, 0);
			int k = s.indexOf(45, 0);
			return i == -1 && j == -1 && k == -1;
		} catch (NumberFormatException numberformatexception) {
			return false;
		}
	}

	public static boolean isNumberCheck(String s, boolean flag) {
		try {
			Integer.valueOf(s);
		} catch (NumberFormatException numberformatexception) {
			return false;
		}
		return true;
	}

	public static boolean isDecimalCheck(String s) {
		try {
			int i = s.indexOf(43, 0);
			int j = s.indexOf(45, 0);
			return i == -1 && j == -1;
		} catch (NumberFormatException numberformatexception) {
			return false;
		}
	}

	public static boolean isDecimalNumberCheck(String s) {
		try {
			if (s.length() > 1 && (s.substring(0, 1).equals(".") || s.substring(0, 2).equals("+.")
					|| s.substring(0, 2).equals("-.") || s.substring(s.length() - 1, s.length()).equals("."))) {
				return false;
			} else {
				return true;
			}
		} catch (NumberFormatException numberformatexception) {
			return false;
		}
	}

	public static boolean isNumberCompare(String s, String s1) {
		if (s.equals("") || s1.equals(""))
			return false;
		int i = Integer.parseInt(s);
		int j = Integer.parseInt(s1);
		return i < j;
	}

	public static boolean isTimeCompare(String s, String s1) {
		if (s.equals("") || s1.equals(""))
			return false;
		int i = s.indexOf(":");
		String s2 = s.substring(0, i);
		s2 = s2 + s.substring(i + 1);
		double d = Double.parseDouble(s2);
		i = s1.indexOf(":");
		String s3 = s1.substring(0, i);
		s3 = s3 + s1.substring(i + 1);
		double d1 = Double.parseDouble(s3);
		return d < d1;
	}

	public static boolean isMailAddr(String s) {
		String s1 = "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ-@._/?+";
		if (s.equals(""))
			return false;
		for (int i = 0; i < s.length(); i++) {
			char c = s.charAt(i);
			int k = s1.indexOf(c, 0);
			if (k == -1)
				return false;
		}

		int j = s.indexOf(64, 0);
		if (j == -1)
			return false;
		if (j == 0)
			return false;
		if (j == s.length() - 1)
			return false;
		j = s.indexOf(64, j + 1);
		return j == -1;
	}

	public static boolean isInPutCheck(String s) {
		try {
			return !StringControl.ntrim(s).equals("");
		} catch (IllegalArgumentException illegalargumentexception) {
			return false;
		} catch (Exception exception) {
			return false;
		}
	}

	public static boolean isInPutCheck(String s, String s1) {
		try {
			if (StringControl.ntrim(s).equals(""))
				return false;
			return !StringControl.ntrim(s1).equals("");
		} catch (IllegalArgumentException illegalargumentexception) {
			return false;
		} catch (Exception exception) {
			return false;
		}
	}

	public static boolean isInPutCheck(String s, String s1, String s2) {
		try {
			if (StringControl.ntrim(s).equals(""))
				return false;
			if (StringControl.ntrim(s1).equals(""))
				return false;
			return !StringControl.ntrim(s2).equals("");
		} catch (IllegalArgumentException illegalargumentexception) {
			return false;
		} catch (Exception exception) {
			return false;
		}
	}

	public static boolean isLenCheck(String s, int i) {
		try {
			return s.length() <= i;
		} catch (IllegalArgumentException illegalargumentexception) {
			return false;
		} catch (Exception exception) {
			return false;
		}
	}

	public static boolean isKanaChecker(String s) {
		StringBuffer stringbuffer = new StringBuffer(s);
		for (int i = 0; i < stringbuffer.length(); i++) {
			char c = stringbuffer.charAt(i);
			if (Character.UnicodeBlock.of(c) != Character.UnicodeBlock.KATAKANA && c != ' ' && c != '\u3000')
				return false;
		}

		return true;
	}

	/**
	 * 全角カナ文字チェック.<br>
	 * 全角で、カタカナ、空文字列は合格。 それ以外はエラーとスローする。
	 * 
	 * @param s チェックする文字列
	 * @return チェック結果
	 */
	public static boolean isZenKanaCheck(String s) {
		return isKanaCheck(s, ZENKANA);
	}

	/**
	 * 半角カナ文字チェック.<br>
	 * 半角で、カタカナ、アルファベット（大小文字）、数字、空文字列は合格。 それ以外はエラーとする。
	 * 
	 * @param s チェックする文字列
	 * @return チェック結果
	 */
	public static boolean isHanKanaCheck(String s) {
		return isKanaCheck(s, HANKANA);
	}

	/**
	 * カナ（全角と半角）文字チェック.<br>
	 * 全角と半角のカタカナ、アルファベット（大小文字）、数字、空文字列は合格。 それ以外はエラーとする。
	 * 
	 * @param s チェックする文字列
	 * @return チェック結果
	 */
	public static boolean isKanaCheck(String s) {
		return isKanaCheck(s, ZENKANA + HANKANA);
	}

	private static boolean isKanaCheck(String s, String kana) {

		StringBuffer stringbuffer = new StringBuffer(s);
		boolean flag = true;

		int charPosition = 0;
		for (int i = 0; i < stringbuffer.length(); i++) {
			charPosition = kana.indexOf(stringbuffer.charAt(i));
			if (charPosition < 0) {
				flag = false;
				break;
			}
		}

		return flag;
	}

	public static boolean isTimeCheck(String s) {
		try {
			int i = -1;
			int j = -1;
			if (s.length() == 3) {
				i = Integer.parseInt(s.substring(0, 1));
				j = Integer.parseInt(s.substring(1, 3));
			} else if (s.length() == 4) {
				i = Integer.parseInt(s.substring(0, 2));
				j = Integer.parseInt(s.substring(2, 4));
			}
			if (i < 0 || i > 23)
				return false;
			return j >= 0 && j <= 59;
		} catch (IllegalArgumentException illegalargumentexception) {
			return false;
		} catch (Exception exception) {
			return false;
		}
	}

	/**
	 * 全角カナ文字チェック.<br>
	 * 全角で、カタカナ、アルファベット（大小文字）、数字、空文字列は合格。 それ以外はエラーとする。
	 * 
	 * @param s チェックする文字列
	 * @return チェック結果
	 */
	public static boolean isZenkanaCheck(String s) {
		return isKanaCheck(s, ZENKANA01);
	}
}
