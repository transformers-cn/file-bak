package jp.co.smfl.base.util;

import java.sql.Date;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.GregorianCalendar;

/**
 * 概要： DateControl.java（日付型ユーティリティークラス）
 * 作成者： wd807033
 * 作成日: 2026/09/20
 * 変更履歴： 
 *   2026/09/20 wd807033 新規作成
 * 
 */
public class DateControl {

	/** 令和 */
	public static final String REIWA = "R";
	/** 平成 */
	static public final String HEISEI = "H";
	/** 昭和 */
	static public final String SHOWA = "S";
	/** 大正 */
	static public final String TAISHO = "T";
	/** 明治 */
	static public final String MEIJI = "M";
	/** 未サポート */
	static public final String UNSUPPORTED = "";

	/** 明治の和暦算出用の西暦 */
	static public final int YEAR_MEIJI = 1867;
	/** 大正の和暦算出用の西暦 */
	static public final int YEAR_TAISHO = 1911;
	/** 昭和の和暦算出用の西暦 */
	static public final int YEAR_SHOWA = 1925;
	/** 平成の和暦算出用の西暦 */
	static public final int YEAR_HEISEI = 1988;
	/** 令和の和暦算出用の西暦 */
	static public final int YEAR_REIWA = 2018;

	/**
	 * コンストラクター
	 */
	public DateControl() {
	}

	/**
	 * java.sql.Dateに変換します。
	 * 
	 * @param String DATE
	 * @return Date
	 */
	public static Date toDate(String strDate) {

		// インスタンス生成
		GregorianCalendar calendar = new GregorianCalendar(Integer.parseInt(strDate.substring(0, 4)),
				Integer.parseInt(strDate.substring(4, 6)) - 1, Integer.parseInt(strDate.substring(6, 8)));

		return new Date(calendar.getTime().getTime());
	}

	/**
	 * java.sql.Dateに変換します。
	 * 
	 * @param String YEAR
	 * @param String MONTH
	 * @param String DAY
	 * @return Date
	 */
	public static Date toDate(String strYear, String strMonth, String strDay) {

		return toDate(StringControl.setLeftPadFormat(4, strYear, "0") + StringControl.setLeftPadFormat(2, strMonth, "0")
				+ StringControl.setLeftPadFormat(2, strDay, "0"));
	}

	/**
	 * java.sql.Dateに変換します。
	 * 
	 * @param String DATE
	 * @return Date
	 */
	public static Date toDate(Timestamp timestamp) {

		return new Date(timestamp.getTime());
	}

	/**
	 * java.sql.Timestampに変換します。
	 * 
	 * @param String DATE
	 * @return Timestamp
	 */
	public static Timestamp toTimestamp(String strDate) {

		// 年月日時分
		if (strDate.length() == 12) {
			// インスタンス生成
			GregorianCalendar calendar = new GregorianCalendar(Integer.parseInt(strDate.substring(0, 4)),
					Integer.parseInt(strDate.substring(4, 6)) - 1, Integer.parseInt(strDate.substring(6, 8)),
					Integer.parseInt(strDate.substring(8, 10)), Integer.parseInt(strDate.substring(10, 12)));

			return new Timestamp(calendar.getTime().getTime());
		}
		// 年月日
		else {
			// インスタンス生成
			GregorianCalendar calendar = new GregorianCalendar(Integer.parseInt(strDate.substring(0, 4)),
					Integer.parseInt(strDate.substring(4, 6)) - 1, Integer.parseInt(strDate.substring(6, 8)));

			return new Timestamp(calendar.getTime().getTime());
		}

	}

	/**
	 * java.sql.Timestampに変換します。
	 * 
	 * @param String DATE
	 * @return Timestamp
	 */
	public static Timestamp toTimestamp(java.util.Date date) {

		return new Timestamp(date.getTime());
	}

	/**
	 * 日付を編集します。
	 * 
	 * @param String
	 * @return String
	 */
	public static String format(java.util.Date date, String Option) {

		// nullのときは、空文字を返却
		if (date == null) {
			return "";
		}

		String pattern = "";

		if (Option.equals("YYYY")) {
			pattern = "yyyy";
		} else if (Option.equals("MM")) {
			pattern = "MM";
		} else if (Option.equals("DD")) {
			pattern = "dd";
		} else if (Option.equals("YYYYMM")) {
			pattern = "yyyyMM";
		} else if (Option.equals("MMDD")) {
			pattern = "MMdd";
		} else if (Option.equals("YYYYMMDD")) {
			pattern = "yyyyMMdd";
		} else if (Option.equals("YYYY/MM")) {
			pattern = "yyyy/MM";
		} else if (Option.equals("YYYY/MM/DD")) {
			pattern = "yyyy/MM/dd";
		} else if (Option.equals("M/D E H:M")) {
			pattern = "M/d(E) H:mm";
		} else if (Option.equals("YYYY/MM/DD E HH:MM")) {
			pattern = "yyyy/MM/dd(E) HH:mm";
		} else if (Option.equals("YYYY/MM/DD HH:MM")) {
			pattern = "yyyy/MM/dd HH:mm";
		} else if (Option.equals("H:MM")) {
			pattern = "H:mm";
		} else if (Option.equals("HHMM")) {
			pattern = "HHmm";
		} else if (Option.equals("HH:MM")) {
			pattern = "HH:mm";
		} else if (Option.equals("HHMMSS")) {
			pattern = "HHmmss";
		} else {
			pattern = Option;
		}

		// フォーマットパターンを設定
		SimpleDateFormat sdf = new SimpleDateFormat(pattern);
		return sdf.format(date);
	}

	/**
	 * 日付を一ヶ月単位で加減算します。
	 * 
	 * @param Date date
	 * @param int  term
	 * @return Date
	 */
	public static Date addMonth(java.util.Date date, int term) {

		// インスタンス生成
		GregorianCalendar calendar = new GregorianCalendar();
		// 初期化
		calendar.clear();

		// 日付を設定
		calendar.setTime(date);

		// 月を加減算
		calendar.add(GregorianCalendar.MONTH, term);

		return new Date(calendar.getTime().getTime());
	}

	/**
	 * 日付を一日単位で加減算します。
	 * 
	 * @param Date date
	 * @param int  term
	 * @return Date
	 */
	public static Date addDay(java.util.Date date, int term) {

		// インスタンス生成
		GregorianCalendar calendar = new GregorianCalendar();
		// 初期化
		calendar.clear();

		// 日付を設定
		calendar.setTime(date);

		// 月を加減算
		calendar.add(GregorianCalendar.DATE, term);

		return new Date(calendar.getTime().getTime());
	}

	/**
	 * 日付を時間単位で加減算します。
	 * 
	 * @param Date date
	 * @param int  term
	 * @return Date
	 */
	public static Date addHour(java.util.Date date, int term) {

		// インスタンス生成
		GregorianCalendar calendar = new GregorianCalendar();
		// 初期化
		calendar.clear();

		// 日付を設定
		calendar.setTime(date);

		// 月を加減算
		calendar.add(GregorianCalendar.HOUR_OF_DAY, term);

		return new Date(calendar.getTime().getTime());
	}

	/**
	 * 日付を分単位で加減算します。
	 * 
	 * @param Date date
	 * @param int  term
	 * @return Date
	 */
	public static Date addMinute(java.util.Date date, int term) {

		// インスタンス生成
		GregorianCalendar calendar = new GregorianCalendar();
		// 初期化
		calendar.clear();

		// 日付を設定
		calendar.setTime(date);

		// 月を加減算
		calendar.add(GregorianCalendar.MINUTE, term);

		return new Date(calendar.getTime().getTime());
	}

	/**
	 * 指定された日付の曜日を取得
	 * 
	 * @param Date 西暦(YYYY/MM/DD)
	 * @return int 曜日(日曜日:１～土曜日:７、エラー:-1)
	 */
	public static int getDayOfWeek(java.util.Date date) {

		// nullのときは、空文字を返却
		if (date == null) {
			return -1;
		}

		// 対象年月の１日の曜日を取得
		GregorianCalendar calendar = new GregorianCalendar(Integer.parseInt(format(date, "YYYY")),
				Integer.parseInt(format(date, "MM")) - 1, Integer.parseInt(format(date, "DD")));

		// １日の曜日
		return calendar.get(GregorianCalendar.DAY_OF_WEEK);
	}

	/**
	 * 西暦を和暦に変換します。
	 * 
	 * @param String 和暦(GYYMMDD)
	 * @return Date 西暦
	 */
	public static Date getADDate(String date) {

		Date ret = null;

		try {
			// nullのときは、空文字を返却
			if (date == null || date.equals("")) {
				return null;
			}

			// 和暦年+年月
			ret = toDate(getADYear(date.substring(0, 1), date.substring(1, 3)) + date.substring(3, 7));

		} catch (Exception ex) {
			return null;
		}

		return ret;
	}

	/**
	 * 和暦年を西暦年に変換します。
	 * 
	 * @param String 元号
	 * @param int    年
	 * @return String(YYYY)
	 */
	public static String getADYear(String eraName, String year) {

		int ret = 0;

		if (eraName.equals(REIWA)) {
			ret = Integer.parseInt(year) + YEAR_REIWA;
		} else if (eraName.equals(HEISEI)) {
			ret = Integer.parseInt(year) + YEAR_HEISEI;
		} else if (eraName.equals(SHOWA)) {
			ret = Integer.parseInt(year) + YEAR_SHOWA;
		} else if (eraName.equals(TAISHO)) {
			ret = Integer.parseInt(year) + YEAR_TAISHO;
		} else if (eraName.equals(MEIJI)) {
			ret = Integer.parseInt(year) + YEAR_MEIJI;
		}

		return String.valueOf(ret);
	}

	/**
	 * 和暦年月日をチェックします。
	 * 
	 * @param String 和暦(GYYMMDD)
	 * @return booealn
	 */
	public static boolean isJapaneseDate(String date) {

		// 文字数チェック
		if (date.length() != 7) {
			return false;
		}

		try {
			// 元号
			String eraName = date.substring(0, 1);
			// 年
			String year = date.substring(1, 3);
			// 月
			String month = date.substring(3, 5);
			// 日
			String day = date.substring(5, 7);

			// 元号チェック
			if (!isJapaneseYear(eraName + year)) {
				return false;
			}

			// 西暦を取得
			String adYear = getADYear(eraName, year);

			if (!StringCheck.isDateCheck(adYear + month + day)) {
				return false;
			}
		} catch (Exception ex) {
			return false;
		}

		return true;
	}

	/**
	 * 和暦年をチェックします。
	 * 
	 * @param String 和暦(GYY)
	 * @return booealn
	 */
	public static boolean isJapaneseYear(String date) {

		// 文字数チェック
		if (date.length() != 3) {
			return false;
		}

		try {
			// 元号
			String eraName = date.substring(0, 1);
			// 年
			int year = Integer.parseInt(date.substring(1, 3));

			if (eraName.equals(REIWA) && (year < 1)) { // 2019~
				return false;
			} else if (eraName.equals(HEISEI) && (year < 1 || year > 31)) { // 1989~2019
				return false;
			} else if (eraName.equals(SHOWA) && (year < 1 || year > 64)) {
				return false;
			} else if (eraName.equals(TAISHO) && (year < 1 || year > 15)) {
				return false;
			} else if (eraName.equals(MEIJI) && (year < 1 || year > 45)) {
				return false;
			}
		} catch (Exception ex) {
			return false;
		}
		return true;
	}

	/**
	 * 
	 * @param dt1
	 * @param dt2
	 * @return
	 */
	public static int compareDate(Date dt1, Date dt2) {
		int result = 0;

		SimpleDateFormat sf = new SimpleDateFormat("yyyyMMdd");
		String strdt1 = sf.format(dt1);
		String strdt2 = sf.format(dt2);

		long lngdt1 = Long.parseLong(strdt1);
		long lngdt2 = Long.parseLong(strdt2);

		if (lngdt1 < lngdt2) {
			result = -1;
		} else if (lngdt1 == lngdt2) {
			result = 0;
		} else {
			result = 1;
		}

		return result;
	}

	/**
	 * 現在日時を取得
	 */
	public static Date getCurrentDate() {

		GregorianCalendar gcal = new GregorianCalendar();

		return new Date(gcal.getTime().getTime());
	}

	/**
	 * 和暦日付妥当性チェック
	 */
	public static boolean chkWarekiRange(String warekiYear) {

		// 文字数チェック
		if (warekiYear.length() == 0) {
			return true;
		}
		if (warekiYear.length() != 7) {
			return false;
		}

		try {
			// 元号
			String eraName = warekiYear.substring(0, 1);
			// 年
			String year = warekiYear.substring(1, 3);
			// 月日
			String monthday = warekiYear.substring(3);

			if (eraName.equals(REIWA)) {
				// 令和
				if (year.equals("01")) {
					// 05月01日から
					if ((monthday.compareTo("0501") >= 0) && (monthday.compareTo("1231") <= 0)) {
						return true;
					} else {
						return false;
					}
				} else {
					if ((monthday.compareTo("0101") >= 0) && (monthday.compareTo("1231") <= 0)) {
						return true;
					} else {
						return false;
					}
				}
			} else if (eraName.equals(HEISEI)) {
				// 平成
				if (year.equals("01")) {
					// 01月08日から
					if ((monthday.compareTo("0108") >= 0) && (monthday.compareTo("1231") <= 0)) {
						return true;
					} else {
						return false;
					}
				} else if (year.equals("31")) {
					// 04月30日まで
					if ((monthday.compareTo("0101") >= 0) && (monthday.compareTo("0430") <= 0)) {
						return true;
					} else {
						return false;
					}
				} else {
					if ((monthday.compareTo("0101") >= 0) && (monthday.compareTo("1231") <= 0)) {
						return true;
					} else {
						return false;
					}
				}
			} else if (eraName.equals(SHOWA)) {
				// 昭和
				if (year.equals("01")) {
					// 12月25日から
					if ((monthday.compareTo("1225") >= 0) && (monthday.compareTo("1231") <= 0)) {
						return true;
					} else {
						return false;
					}
				} else if (year.equals("64")) {
					// 01月07日まで
					if ((monthday.compareTo("0101") >= 0) && (monthday.compareTo("0107") <= 0)) {
						return true;
					} else {
						return false;
					}
				} else {
					if ((monthday.compareTo("0101") >= 0) && (monthday.compareTo("1231") <= 0)) {
						return true;
					} else {
						return false;
					}
				}
			} else if (eraName.equals(TAISHO)) {
				// 大正
				if (year.equals("01")) {
					// 07月30日から
					if ((monthday.compareTo("0730") >= 0) && (monthday.compareTo("1231") <= 0)) {
						return true;
					} else {
						return false;
					}
				} else if (year.equals("15")) {
					// 12月25日まで
					if ((monthday.compareTo("0101") >= 0) && (monthday.compareTo("1225") <= 0)) {
						return true;
					} else {
						return false;
					}
				} else {
					if ((monthday.compareTo("0101") >= 0) && (monthday.compareTo("1231") <= 0)) {
						return true;
					} else {
						return false;
					}
				}
			} else if (eraName.equals(MEIJI)) {
				// 明治
				if (year.equals("01")) {
					// 09月08日から
					if ((monthday.compareTo("0908") >= 0) && (monthday.compareTo("1231") <= 0)) {
						return true;
					} else {
						return false;
					}
				} else if (year.equals("45")) {
					// 07月30日まで
					if ((monthday.compareTo("0101") >= 0) && (monthday.compareTo("0730") <= 0)) {
						return true;
					} else {
						return false;
					}
				} else {
					if ((monthday.compareTo("0101") >= 0) && (monthday.compareTo("1231") <= 0)) {
						return true;
					} else {
						return false;
					}
				}
			} else {
				// これ以外は駄目
				return false;
			}
		} catch (Exception ex) {
			return false;
		}
	}

	public static String getGengou(String gengouKbn) {
		String ret = "";

		// 令和
		if (REIWA.equals(gengouKbn)) {
			ret = DateUtil.GENGO_REIWA_J;

			// 平成
		} else if (HEISEI.equals(gengouKbn)) {
			ret = DateUtil.GENGO_HEISEI_J;

			// 昭和
		} else if (SHOWA.equals(gengouKbn)) {
			ret = DateUtil.GENGO_SHOWA_J;

			// 大正
		} else if (TAISHO.equals(gengouKbn)) {
			ret = DateUtil.GENGO_TAISHO_J;

			// 明治
		} else if (MEIJI.equals(gengouKbn)) {
			ret = DateUtil.GENGO_MEIJI_J;
		}

		return ret;
	}

	/**
	 * 創業年月 和暦日付妥当性チェック
	 */
	public static boolean chksowuGyowuYm(String warekiYear) {

		// 文字数チェック
		if (warekiYear.length() == 0) {
			return true;
		}
		if (warekiYear.length() != 5) {
			return false;
		}

		try {
			// 元号
			String eraName = warekiYear.substring(0, 1);
			// 年
			String year = warekiYear.substring(1, 3);
			// 月
			String monthday = warekiYear.substring(3, 5);

			if (eraName.equals(REIWA)) {
				// 令和
				if (year.equals("01")) {
					// 05月01日から
					if ((monthday.compareTo("05") >= 0) && (monthday.compareTo("12") <= 0)) {
						return true;
					} else {
						return false;
					}
				} else {
					if ((monthday.compareTo("01") >= 0) && (monthday.compareTo("12") <= 0)) {
						return true;
					} else {
						return false;
					}
				}
			} else if (eraName.equals(HEISEI)) {
				// 平成
				if (year.equals("31")) {
					// 04月30日まで
					if ((monthday.compareTo("01") >= 0) && (monthday.compareTo("04") <= 0)) {
						return true;
					} else {
						return false;
					}
				} else {
					if ((monthday.compareTo("01") >= 0) && (monthday.compareTo("12") <= 0)) {
						return true;
					} else {
						return false;
					}
				}
			} else if (eraName.equals(SHOWA)) {
				// 昭和
				if (year.equals("01")) {
					// 12月25日から
					if ((monthday.compareTo("12") == 0)) {
						return true;
					} else {
						return false;
					}
				} else if (year.equals("64")) {
					// 01月07日まで
					if ((monthday.compareTo("01") == 0)) {
						return true;
					} else {
						return false;
					}
				} else {
					if ((monthday.compareTo("01") >= 0) && (monthday.compareTo("12") <= 0)) {
						return true;
					} else {
						return false;
					}
				}
			} else if (eraName.equals(TAISHO)) {
				// 大正
				if (year.equals("01")) {
					if ((monthday.compareTo("07") >= 0) && (monthday.compareTo("12") <= 0)) {
						return true;
					} else {
						return false;
					}
				} else if (year.equals("15")) {
					if ((monthday.compareTo("01") >= 0) && (monthday.compareTo("12") <= 0)) {
						return true;
					} else {
						return false;
					}
				} else {
					if ((monthday.compareTo("0101") >= 0) && (monthday.compareTo("1231") <= 0)) {
						return true;
					} else {
						return false;
					}
				}
			} else if (eraName.equals(MEIJI)) {
				// 明治
				if (year.equals("01")) {
					if ((monthday.compareTo("09") >= 0) && (monthday.compareTo("12") <= 0)) {
						return true;
					} else {
						return false;
					}
				} else if (year.equals("45")) {
					if ((monthday.compareTo("01") >= 0) && (monthday.compareTo("07") <= 0)) {
						return true;
					} else {
						return false;
					}
				} else {
					if ((monthday.compareTo("01") >= 0) && (monthday.compareTo("12") <= 0)) {
						return true;
					} else {
						return false;
					}
				}
			} else {
				// これ以外は駄目
				return false;
			}
		} catch (Exception ex) {
			return false;
		}
	}
}
