package jp.co.smfl.base.util;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

import org.apache.commons.lang3.time.DateFormatUtils;
import org.apache.commons.lang3.time.FastDateFormat;
import org.springframework.beans.factory.annotation.Autowired;

import jp.co.smfl.base.constant.SystemConstant;
import jp.co.smfl.base.constant.SystemConstantMessage;
import jp.co.smfl.base.dto.WithdrawalDateDto;
import jp.co.smfl.base.service.SystemInfoService;

/**
 * 概要： DateUtil.java（日付用Utility）
 * 作成者： wd807033
 * 作成日: 2026/09/20
 * 変更履歴： 
 *   2026/09/20 wd807033 新規作成
 * 
 */
public class DateUtil extends DateFormatUtils {

	@Autowired
	SystemInfoService systemInfoService;

	private static final String MONTH_FORMAT = "yyyyMM";
	private static final String DATE_FORMAT = "yyyyMMdd";
	private static final String TIME_FORMAT = "yyyyMMddHHmmss";
	private static final String SEC_FORMAT = "yyyyMMddHHmmssSSS";
	private static final String SECTIME_FORMAT = "HHmmssSSS";
	private static final String SECTIMES_FORMAT = "HHmmss";
	private static final Map<String, String> formatMap = new HashMap<>();
	private static final Map<String, String> formatMonthMap = new HashMap<>();
	/*-----------------------------------*/
	/* 日付フォーマットの定義 */
	/*-----------------------------------*/
	static {
		formatMap.put("0", "yyyy/MM/dd");
		formatMap.put("1", "dd/MM/yyyy");
		formatMap.put("2", "yyyy-MM-dd");
		formatMap.put("3", "yyyy.MM.dd");
		formatMap.put("4", "MM/dd/yyyy");
		formatMap.put("5", "dd.MM.yyyy");
		formatMap.put("6", "dd-MM-yyyy");
		formatMonthMap.put("0", "yyyy/MM");
		formatMonthMap.put("1", "MM/yyyy");
		formatMonthMap.put("2", "yyyy-MM");
		formatMonthMap.put("3", "yyyy.MM");
		formatMonthMap.put("4", "MM/yyyy");
		formatMonthMap.put("5", "MM.yyyy");
		formatMonthMap.put("6", "MM-yyyy");
	}
	/** 元号開始日付[明治] */
	public static final int GENGO_DATE_MEIJI = 18680908;
	/** 元号開始日付[大正] */
	public static final int GENGO_DATE_TAISHO = 19120730;
	/** 元号開始日付[昭和] */
	public static final int GENGO_DATE_SHOWA = 19261225;
	/** 元号開始日付[平成] */
	public static final int GENGO_DATE_HEISEI = 19890108;
	/** 元号開始日付[令和] */
	public static final int GENGO_DATE_REIWA = 20190501;

	/** 元号文字列(記号)[明治] */
	public static final String GENGO_MEIJI = "M";
	/** 元号文字列(記号)[大正] */
	public static final String GENGO_TAISHO = "T";
	/** 元号文字列(記号)[昭和] */
	public static final String GENGO_SHOWA = "S";
	/** 元号文字列(記号)[平成] */
	public static final String GENGO_HEISEI = "H";
	/** 元号文字列(記号)[令和] */
	public static final String GENGO_REIWA = "R";

	/** 元号文字列(漢字)[明治] */
	public static final String GENGO_MEIJI_J = "明治";
	/** 元号文字列(漢字)[大正] */
	public static final String GENGO_TAISHO_J = "大正";
	/** 元号文字列(漢字)[昭和] */
	public static final String GENGO_SHOWA_J = "昭和";
	/** 元号文字列(漢字)[平成] */
	public static final String GENGO_HEISEI_J = "平成";
	/** 元号文字列(漢字)[令和] */
	public static final String GENGO_REIWA_J = "令和";

	/** 年号文字列(数値)[明治] */
	public static final String GENGO_MEIJI_S = "1";
	/** 年号文字列(数値)[大正] */
	public static final String GENGO_TAISHO_S = "2";
	/** 年号文字列(数値)[昭和] */
	public static final String GENGO_SHOWA_S = "3";
	/** 年号文字列(数値)[平成] */
	public static final String GENGO_HEISEI_S = "4";
	/** 年号文字列(数値)[令和] */
	public static final String GENGO_REIWA_S = "5";

	/*-----------------------------------*/
	/* 現在時刻関連 */
	/*-----------------------------------*/
	/**
	 * 現在の年月を取得する
	 * 
	 * <pre>
	 * 例）
	 *   getNowMonth()   = 200608
	 * </pre>
	 * 
	 * @return 現在の年月
	 */
	public static String getNowMonth() {
		return DateFormatUtils.format(new Date(), MONTH_FORMAT);
	}

	/**
	 * 現在日付を年月日形式で取得する
	 * 
	 * <pre>
	 * 例）
	 *   getNowDate()   = 20060815
	 * </pre>
	 * 
	 * @return 現在の日付
	 */
	public static String getNowDate() {
		return DateFormatUtils.format(new Date(), DATE_FORMAT);
	}

	/**
	 * 現在日付を年月日時分秒形式で取得する
	 * 
	 * <pre>
	 * 例）
	 *   getNowTime()   = 20060815152502
	 * </pre>
	 * 
	 * @return 現在の日付時刻
	 */
	public static String getNowTime() {
		return DateFormatUtils.format(new Date(), TIME_FORMAT);
	}

	/**
	 * 現在日付を年月日時分秒ミリ秒形式で取得する
	 * 
	 * <pre>
	 * 例）
	 *   getNowMilSec()   = 20060815152502099
	 * </pre>
	 * 
	 * @return 現在の日付時刻
	 */
	public static String getNowMilSec() {
		return DateFormatUtils.format(new Date(), SEC_FORMAT);
	}

	/**
	 * 現在日付を時分秒ミリ秒形式で取得する
	 * 
	 * <pre>
	 * 例）
	 *   getNowTimeMilSec()   = 152502099
	 * </pre>
	 * 
	 * @return 現在の日付時刻
	 */
	public static String getNowTimeMilSec() {
		return DateFormatUtils.format(new Date(), SECTIME_FORMAT);
	}

	/**
	 * 現在日付を時分秒ミリ秒形式で取得する
	 * 
	 * <pre>
	 * 例）
	 *   getNowTimeMilSe()   = 15250209
	 * </pre>
	 * 
	 * @return 現在の日付時刻
	 */
	public static String getNowTimeMilSe() {
		return DateFormatUtils.format(new Date(), SECTIMES_FORMAT);
	}

	/**
	 * 指定した時間を加算した年月を取得する
	 * 
	 * <pre>
	 * 例）今は2006年8月だと
	 *   getLocalMonth(1)   = 200609
	 *   getLocalMonth(-1)   = 200607
	 * </pre>
	 * 
	 * @param difference 月間差分、マイナスの場合減算する
	 * @return 年月
	 */
	public static String getLocalMonth(int difference) {
		Calendar cal = Calendar.getInstance();
		cal.add(Calendar.MONTH, difference);
		return DateFormatUtils.format(cal.getTime(), MONTH_FORMAT);
	}

	/**
	 * 指定した時間を加算した日付を年月日形式で取得する
	 * 
	 * <pre>
	 * 例）今は2006年8月15日だと
	 *   getLocalDate(2)   = 20060817
	 *   getLocalDate(-2)  = 20060813
	 * </pre>
	 * 
	 * @param difference 日間差分、マイナスの場合減算する
	 * @return 日付
	 */
	public static String getLocalDate(int difference) {
		Calendar cal = Calendar.getInstance();
		cal.add(Calendar.DAY_OF_MONTH, difference);
		return DateFormatUtils.format(cal.getTime(), DATE_FORMAT);
	}

	/**
	 * 指定した時間を加算した日付を年月日時分秒形式で取得する
	 * 
	 * <pre>
	 * 例）今は2006年8月15日15時だと
	 *   getLocalTime(10)   = 20060816012502
	 *   getLocalTime(-10)  = 20060815052502
	 * </pre>
	 * 
	 * @param difference 時間差分(24時間形式)、マイナスの場合減算する
	 * @return 日付時刻
	 */
	public static String getLocalTime(int difference) {
		Calendar cal = Calendar.getInstance();
		cal.add(Calendar.HOUR_OF_DAY, difference);
		return DateFormatUtils.format(cal.getTime(), TIME_FORMAT);
	}

	/**
	 * 指定した時間を加算したDateオブジェクトを取得する
	 * 
	 * <pre>
	 * 例）今はWes Aug 15 15:31:07 JST 2006 だと
	 *   getLocalDateObj(1)   = Wed Aug 16 15:31:07 JST 2006
	 *   getLocalDateObj(-1)  = Mon Aug 14 15:31:07 JST 2006
	 * </pre>
	 * 
	 * @param difference 時間差分、マイナスの場合減算する
	 * @return Dateオブジェクト
	 */
	private static Date getLocalDateObj(int difference) {
		Calendar cal = Calendar.getInstance();
		cal.add(Calendar.DAY_OF_MONTH, difference);
		return cal.getTime();
	}

	/**
	 * 指定された日付オブジェクトから、該当する日付を年月日時分秒ミリ秒形式で取得する
	 * 
	 * <pre>
	 * 例）
	 *   getDateMilSec(new Date())   = 20060815153107487
	 * </pre>
	 * 
	 * @param date Dateオブジェクト
	 * @return 日付時刻
	 */
	public static String getDateMilSec(Date date) {
		return DateFormatUtils.format(date, SEC_FORMAT);
	}

	/**
	 * YYYYMMDDフォーマットの日付を指定したロケールの標準フォーマットに変換するメソッド
	 * 
	 * <pre>
	 * 例）
	 *   getDateString("20060815")   = 2006/08/15
	 * </pre>
	 * 
	 * @param date         YYYYMMDDフォーマットの日付
	 * @param localeString ロケールを表す文字列
	 * @return YYYYMMDDフォーマットの日付をロケール標準フォーマットに変換した値
	 */
	public static String getDateString(String date) {
		return getDateString(date, FastDateFormat.MEDIUM);
	}

	/**
	 * YYYYMMDDフォーマットの日付を指定したロケール、指定した日付スタイルのフォーマットに変換するメソッド
	 * 
	 * <pre>
	 * 例）
	 *   getDateString("20060815", FastDateFormat.FULL)	= 2006年8月15日 (火曜日)
	 *   getDateString("20060815", FastDateFormat.LONG)	= 2006/08/15
	 *   getDateString("20060815", FastDateFormat.MEDIUM)	= 2006/08/15
	 *   getDateString("20060815", FastDateFormat.SHORT)	= 06/08/15
	 * </pre>
	 * 
	 * @param date         YYYYMMDDフォーマットの日付
	 * @param localeString ロケールを表す文字列
	 * @param style        日付のスタイル:FastDateFormatのFULL、LONG、MEDIUM、SHORTを指定
	 * @return YYYYMMDDフォーマットの日付をロケールフォーマットに変換した値
	 */
	public static String getDateString(String date, int style) {
		String newDate = null;
		// カレンダーオブジェクトを生成
		Calendar cal = createCalender(date, Locale.getDefault());
		// ロケールに応じた日付フォーマットを生成
		FastDateFormat df = FastDateFormat.getDateInstance(style, Locale.getDefault());
		// フォーマットの変換
		newDate = df.format(cal.getTime());
		return newDate;
	}

	/**
	 * YYYYMMDDフォーマットの日付を指定したロケール、指定したパターンのフォーマットに変換するメソッド
	 * 
	 * <pre>
	 * 例）
	 *   getDateString("20060815", "EEEE-MMMM-dd-yyyy-HH-mm-ss")	= 火曜日-8月-15-2006-15-34-02
	 *   getDateString("20060815", "yyyy/MM/dd HH:mm:ss")	= 2006/08/15 15:34:02
	 *   getDateString("20060815", "yyyy-MM-dd")			= 2006-08-15
	 * </pre>
	 * 
	 * @param date         YYYYMMDDフォーマットの日付
	 * @param localeString ロケールを表す文字列
	 * @param pattern      SimpleDateFormatと互換性のあるパターン
	 * @return YYYYMMDDフォーマットの日付をロケールフォーマットに変換した値
	 */
	public static String getDateString(String date, String pattern) {
		String newDate = null;
		// カレンダーオブジェクトを生成
		Calendar cal = createCalender(date, Locale.getDefault());
		// ロケールに応じた日付フォーマットを生成
		FastDateFormat df = FastDateFormat.getInstance(pattern, Locale.getDefault());
		// フォーマットの変換
		newDate = df.format(cal.getTime());
		return newDate;
	}

	/**
	 * YYYYMMDDフォーマットの日付を指定したロケール、指定したパターンのフォーマットに変換するメソッド
	 * 
	 * @param strDate YYYYMMDDフォーマットの日付
	 * @param prex    区切り文字列
	 * @return YYYYMMDDフォーマットの日付をロケールフォーマットに変換した値
	 */
	public static String formatStringAsDate(String strDate, String prex) {
		String newDate = null;
		if (strDate == null || strDate.length() != 8) {
			return strDate;
		} else {
			if (prex == null) {
				prex = "";
			}
			newDate = strDate.substring(0, 4) + prex + strDate.substring(4, 6) + prex + strDate.substring(6, 8);
		}
		return newDate;
	}

	/**
	 * Calendar Objectを生成する。
	 * 
	 * @param date   YYYYMMDDフォーマットの日付
	 * @param locale ロケール
	 * @return Calendar Object
	 */
	public static Calendar createCalender(String date, Locale locale) {
		// 西暦、月、日に分割
		int year = Integer.parseInt(date.substring(0, 4));
		int month = Integer.parseInt(date.substring(4, 6)) - 1;
		int day = Integer.parseInt(date.substring(6, 8));
		// カレンダーオブジェクトを生成
		Calendar cal = Calendar.getInstance(locale);
		cal.set(year, month, day);
		return cal;
	}

	/**
	 * ロケールJAPANでCalendar Objectを生成する
	 * 
	 * @param date YYYYMMDDフォーマットの日付
	 * @return Calendar Object
	 */
	public static Calendar createCalender(String date) {
		return createCalender(date, Locale.JAPAN);
	}

	/**
	 * 年月を指定したフォーマットで変換するメソッド
	 * 
	 * <pre>
	 * 例）
	 *   formatMonth("200608", "MMMM-yyyy")	= 8月-2006
	 * </pre>
	 * 
	 * @see フォーマットはgetFormatString()を参照
	 * @param dateStr   YYYYMMフォーマットの年月
	 * @param formatStr フォーマット定義文字列
	 * @return フォーマット変換後年月
	 */
	public static String formatMonth(String dateStr, String formatStr) {
		String newDateStr = null;
		// 日付の取得
		int year = Integer.parseInt(dateStr.substring(0, 4));
		int month = Integer.parseInt(dateStr.substring(4, 6));
		// カレンダーオブジェクトの生成
		Calendar cal = Calendar.getInstance();
		cal.set(year, month, 0);
		// フォーマット
		newDateStr = DateFormatUtils.format(cal.getTime(), formatStr);
		return newDateStr;
	}

	/**
	 * 日付文字列を指定したフォーマットで変換するメソッド
	 * 
	 * <pre>
	 * 例）
	 *   formatDate("20060815", "MMMM-dd-yyyy")	= 8月-15-2006
	 * </pre>
	 * 
	 * @param dateStr   日付文字列
	 * @param formatStr フォーマット定義文字列
	 * @return フォーマット変換後日付文字列
	 */
	public static String formatDate(String dateStr, String formatStr) {
		String newDateStr = null;
		// 日付の取得
		int year = Integer.parseInt(dateStr.substring(0, 4));
		int month = Integer.parseInt(dateStr.substring(4, 6)) - 1;
		int day = Integer.parseInt(dateStr.substring(6, 8));
		// カレンダーオブジェクトの生成
		Calendar cal = Calendar.getInstance();
		cal.set(year, month, day);
		// フォーマット
		newDateStr = DateFormatUtils.format(cal.getTime(), formatStr);
		return newDateStr;
	}

	/**
	 * 日付文字列を指定したフォーマットで変換するメソッド
	 * 
	 * <pre>
	 * 例）
	 *   formatDateToSec("20060815123456", "MMMM-dd-yyyy-HH-mm-ss")	= 8月-15-2006-12-34-56
	 * </pre>
	 * 
	 * @param dateStr   YYYYMMDDHHMMSSフォーマットの日付文字列
	 * @param formatStr フォーマット定義文字列
	 * @return フォーマット変換後日付文字列
	 */
	public static String formatDateToSec(String dateStr, String formatStr) {
		String newDateStr = null;
		// 日付の取得
		int year = Integer.parseInt(dateStr.substring(0, 4));
		int month = Integer.parseInt(dateStr.substring(4, 6)) - 1;
		int day = Integer.parseInt(dateStr.substring(6, 8));
		int hour = Integer.parseInt(dateStr.substring(8, 10));
		int minute = Integer.parseInt(dateStr.substring(10, 12));
		int second = Integer.parseInt(dateStr.substring(12, 14));

		// カレンダーオブジェクトの生成
		Calendar cal = Calendar.getInstance();
		cal.set(year, month, day, hour, minute, second);
		// フォーマット
		newDateStr = DateFormatUtils.format(cal.getTime(), formatStr);
		return newDateStr;
	}

	/**
	 * 日付フォーマットの文字列を取得するメソッド<br>
	 * <li>0 yyyy/MM/dd
	 * <li>
	 * <li>1 dd/MM/yyyy
	 * <li>
	 * <li>2 yyyy-MM-dd
	 * <li>
	 * <li>3 yyyy.MM.dd
	 * <li>
	 * <li>4 MM/dd/yyyy
	 * <li>
	 * <li>5 dd.MM.yyyy
	 * <li>
	 * <li>6 dd-MM-yyyy
	 * <li>
	 * 
	 * @param pattern 日付フォーマットの文字列を指定するためのパターン
	 * @return 日付フォーマットの文字列
	 */
	public static String getFormatString(String pattern) {
		return (String) formatMap.get(pattern);
	}

	/**
	 * 年月フォーマットの文字列を取得するメソッド<br>
	 * <li>0 yyyy/MM
	 * <li>
	 * <li>1 MM/yyyy
	 * <li>
	 * <li>2 yyyy-MM
	 * <li>
	 * <li>3 yyyy.MM
	 * <li>
	 * <li>4 MM/yyyy
	 * <li>
	 * <li>5 MM.yyyy
	 * <li>
	 * <li>6 MM-yyyy
	 * <li>
	 * 
	 * @param pattern 年月フォーマットの文字列を指定するためのパターン
	 * @return 年月フォーマットの文字列
	 */
	public static String getFormatMonthString(String pattern) {
		return (String) formatMonthMap.get(pattern);
	}

	/**
	 * 基準日付のnヵ月後の日付文字列を取得する
	 * 
	 * <pre>
	 * 例）
	 *   addMonthDate("200608", 2)	= 200610
	 * </pre>
	 * 
	 * @param startDate YYYYMMフォーマットの基準日付
	 * @param n         基準日付にプラスする月数
	 * @return startDateのnヵ月後の日付
	 * @throws NumberFormatException
	 */
	public static String addMonthDate(String startDate, int n) {
		int year = Integer.parseInt(startDate.substring(0, 4));
		int month = Integer.parseInt(startDate.substring(4, 6));
		Calendar cal = Calendar.getInstance();
		cal.set(year, month, 0);
		cal.add(Calendar.MONTH, n);
		return DateFormatUtils.format(cal.getTime(), "yyyyMM");
	}

	/**
	 * 指定された日付にパラメータ月数を加算して日付を返却します
	 * 
	 * <pre>
	 * 例）
	 *   addMonth("20060128", 1)	= 20060228
	 *   addMonth("20060130", 1)	= 20060228
	 *   addMonth("20060329", -1)	= 20060228
	 * </pre>
	 * 
	 * @param strDate 依頼日付(YYYYMMDD)の8桁
	 * @param month   月数
	 * @return 指定日から、月数経過後の日付を返却する(※日数ではなく、月数によって、返す)
	 */
	public static String addMonth(String strDate, int n) {
		int year = Integer.parseInt(strDate.substring(0, 4));
		int month = Integer.parseInt(strDate.substring(4, 6)) - 1;
		int day = Integer.parseInt(strDate.substring(6, 8));
		Calendar cal = Calendar.getInstance();
		cal.set(year, month, day);
		// Ｎヶ月後の日付を取得
		cal.add(Calendar.MONTH, n);
		return DateFormatUtils.format(cal.getTime(), DATE_FORMAT);
	}

	/**
	 * 指定された日付にパラメータ月数を加算して日付を返却します
	 * 
	 * <pre>
	 * 例）
	 *   addDay("20060228", 1)	= 20060301
	 *   addDay("20060228", -1)= 20060227
	 *   addDay("20040228", 1)	=20040229
	 *   addDay("20040228", 2)	=20040301
	 *   addDay("20040301", -1)=20040229
	 * </pre>
	 * 
	 * @param strDate 依頼日付(YYYYMMDD)の8桁
	 * @param month   日数
	 * @return 指定日から、日数経過後の日付を返却する)
	 */
	public static String addDay(String strDate, int n) {
		int year = Integer.parseInt(strDate.substring(0, 4));
		int month = Integer.parseInt(strDate.substring(4, 6)) - 1;
		int day = Integer.parseInt(strDate.substring(6, 8));
		Calendar cal = Calendar.getInstance();
		cal.set(year, month, day);
		// Ｎヶ月後の日付を取得
		cal.add(Calendar.DATE, n);
		return DateFormatUtils.format(cal.getTime(), DATE_FORMAT);
	}

	/**
	 * 西暦→和暦変換
	 * 
	 * @param numDate 日付(YYYYMMDD)
	 * @return 和暦日付(元号YYMMDD)<br>
	 *         エラーの場合は、nullを返却する<br>
	 */
	public static String chgSeirekiToWareki(int numDate) {
		String sDate = Integer.toString(numDate);
		int nBase;
		String gengo;
		if (numDate < GENGO_DATE_MEIJI) {
			return null;
		} else if (numDate < GENGO_DATE_TAISHO) {
			nBase = 1867;
			gengo = GENGO_MEIJI;
		} else if (numDate < GENGO_DATE_SHOWA) {
			nBase = 1911;
			gengo = GENGO_TAISHO;
		} else if (numDate < GENGO_DATE_HEISEI) {
			nBase = 1925;
			gengo = GENGO_SHOWA;
		} else if (numDate < GENGO_DATE_REIWA) {
			nBase = 1988;
			gengo = GENGO_HEISEI;
		} else {
			nBase = 2018;
			gengo = GENGO_REIWA;
		}
		String sYear = String.valueOf((numDate / 10000) - nBase);
		if (sYear.length() < 2) {
			sYear = '0' + sYear;
		}
		return (gengo + sYear + sDate.substring(4, 6) + sDate.substring(6, 8));
	}

	/**
	 * 西暦→和暦変換２
	 * 
	 * @param sDate 日付(YYYYMMDD)<BR>
	 * @return 和暦日付(元号記号YYMMDD)<BR>
	 *         エラーの場合は、nullを返却する<BR>
	 *         元号番号 明治：M<BR>
	 *         大正：T<BR>
	 *         昭和：S<BR>
	 *         平成：H<BR>
	 *         令和：R<BR>
	 */
	public static String chgSeirekiToWareki2(String sDate) {
		String result = null;
		result = chgSeirekiToWareki(sDate);
		if (result == null) {
			return null;
		}
		result = result.replace("/", "");
		result = result.replace(".", "");
		return result;
	}

	/**
	 * 西暦→和暦変換２
	 * 
	 * @param sDate 日付(YYYYMMDD)<BR>
	 * @return 和暦日付(元号記号.YY/MM/DD)<BR>
	 *         エラーの場合は、nullを返却する<BR>
	 *         元号番号 明治：M<BR>
	 *         大正：T<BR>
	 *         昭和：S<BR>
	 *         平成：H<BR>
	 *         令和：R<BR>
	 */
	public static String chgSeirekiToWareki(String sDate) {
		if ("00000000".equals(sDate)) {
			return "";
		}
		int numDate = 0;
		try {
			numDate = Integer.parseInt(sDate);
		} catch (NumberFormatException e) {
			return "";
		}
		int nBase;
		String gengo;
		if (numDate < GENGO_DATE_MEIJI) {
			return null;
		} else if (numDate < GENGO_DATE_TAISHO) { // 明治
			nBase = 1867;
			gengo = "M";
		} else if (numDate < GENGO_DATE_SHOWA) { // 大正
			nBase = 1911;
			gengo = "T";
		} else if (numDate < GENGO_DATE_HEISEI) { // 昭和
			nBase = 1925;
			gengo = "S";
		} else if (numDate < GENGO_DATE_REIWA) { // 平成
			nBase = 1988;
			gengo = "H";
		} else { // 令和
			nBase = 2018;
			gengo = "R";
		}
		String sYear = String.valueOf((numDate / 10000) - nBase);
		if (sYear.length() < 2) {
			sYear = '0' + sYear;
		}
		return (gengo + sYear + "/" + sDate.substring(4, 6) + "/" + sDate.substring(6, 8));
	}

	/**
	 * 和暦→西暦変換２
	 * 
	 * @param src 日付(X.YY/MM/DD)
	 * @return 西暦日付<br>
	 *         エラーの場合は、nullを返却する<br>
	 */
	public static String toSeireki(String src) {
		if (src == null || src.length() != 10)
			return null;
		String stDate = src.substring(2, 4);
		stDate += src.substring(5, 7);
		stDate += src.substring(8, 10);
		String gengo = src.substring(0, 1);
		int ret = chgWarekiToSeireki(stDate, gengo);
		if (ret == -1)
			return null;
		return Integer.toString(ret);
	}

	/**
	 * 和暦→西暦変換
	 * 
	 * @param src 和暦日付(元号記号YYMMDD)
	 * @return 西暦日付<br>
	 *         エラーの場合は、nullを返却する<br>
	 */
	public static String chgWarekiToSeireki2(String src) {
		if (src == null) {
			return null;
		}
		try {
			String gengo = src.substring(0, 1);
			String stDate = src.substring(1, src.length());
			int iDate = chgWarekiToSeireki(stDate, gengo);
			if (iDate == -1) {
				return null;
			}
			return Integer.toString(iDate);
		} catch (NumberFormatException e) {
			return null;
		} catch (IndexOutOfBoundsException ie) {
			return null;
		}
	}

	/**
	 * 和暦→西暦変換
	 * 
	 * @param gengo 元号記号（1:明治,2:大正,3:昭和,4:平成,5:令和）
	 * @param date  和暦日付(YYMMDD)
	 * @return 西暦日付<br>
	 *         エラーの場合は、nullを返却する<br>
	 */
	public static String chgWarekiToSeireki3(String gengo, String date) {
		if (date == null) {
			return null;
		}
		if (gengo == null) {
			return null;
		}
		try {
			String kbn = "";
			if (gengo.equals(GENGO_MEIJI_S)) { // 1
				kbn = "M";
			} else if (gengo.equals(GENGO_TAISHO_S)) { // 2
				kbn = "T";
			} else if (gengo.equals(GENGO_SHOWA_S)) { // 3
				kbn = "S";
			} else if (gengo.equals(GENGO_HEISEI_S)) { // 4
				kbn = "H";
			} else if (gengo.equals(GENGO_REIWA_S)) { // 5
				kbn = "R";
			}
			int iDate = chgWarekiToSeireki(date, kbn);
			if (iDate == -1) {
				return null;
			}
			return Integer.toString(iDate);
		} catch (NumberFormatException e) {
			return null;
		} catch (IndexOutOfBoundsException ie) {
			return null;
		}
	}

	/**
	 * 和暦→西暦変換
	 * 
	 * @param stDate 日付(YYMMDD)
	 * @param gengo  元号(M,T,S,H)
	 * @return 西暦日付<br>
	 *         エラーの場合は、-1を返却する<br>
	 */
	public static int chgWarekiToSeireki(int stDate, String gengo) {
		int nBase;
		int nMinLim;
		int nMaxLim;
		// 西暦日付に変換
		if (GENGO_MEIJI.equals(gengo)) {
			nBase = 18670000;
			nMinLim = GENGO_DATE_MEIJI;
			nMaxLim = GENGO_DATE_TAISHO;
		} else if (GENGO_TAISHO.equals(gengo)) {
			nBase = 19110000;
			nMinLim = GENGO_DATE_TAISHO;
			nMaxLim = GENGO_DATE_SHOWA;
		} else if (GENGO_SHOWA.equals(gengo)) {
			nBase = 19250000;
			nMinLim = GENGO_DATE_SHOWA;
			nMaxLim = GENGO_DATE_HEISEI;
		} else if (GENGO_HEISEI.equals(gengo)) {
			nBase = 19880000;
			nMinLim = GENGO_DATE_HEISEI;
			nMaxLim = GENGO_DATE_REIWA;
		} else if (GENGO_REIWA.equals(gengo)) {
			nBase = 20180000;
			nMinLim = GENGO_DATE_REIWA;
			nMaxLim = 99991231;
		} else {
			return -1;
		}
		stDate += nBase;
		if ((stDate < nMinLim) || (stDate >= nMaxLim)) {
			return -1;
		}
		return stDate;
	}

	/**
	 * 和暦→西暦変換
	 * 
	 * @param stDate 日付(YYMMDD)
	 * @param gengo  元号(M,T,S,H)
	 * @return 西暦日付<br>
	 *         エラーの場合は、-1を返却する<br>
	 */
	public static int chgWarekiToSeireki(String stDate, String gengo) {
		try {
			int nDate = Integer.parseInt(stDate);
			return chgWarekiToSeireki(nDate, gengo);
		} catch (NumberFormatException e) {
			return -1;
		}
	}

	/**
	 * Timeに変換します。
	 * 
	 * @param String Time
	 * @return HH:MM
	 */
	public static String getTime(String strTime) {
		String hh = strTime.substring(0, 2);
		return hh + "：" + strTime.substring(2, 4);
	}

	/**
	 * Dateに変換します。
	 * 
	 * @param String Time
	 * @return YYYY/MM/DD
	 */
	public static String getYMD(String strYMD) {
		return formatStringAsDate(strYMD, "/");
	}

	/**
	 * java.sql.Dateに変換します。
	 * 
	 * @param String DATE
	 * @return Date
	 */
	public static java.sql.Date toDate(String strDate) {

		// インスタンス生成
		GregorianCalendar calendar = new GregorianCalendar(Integer.parseInt(strDate.substring(0, 4)),
				Integer.parseInt(strDate.substring(4, 6)) - 1, Integer.parseInt(strDate.substring(6, 8)));

		return new java.sql.Date(calendar.getTime().getTime());
	}

	/**
	 * 日付フォーマット
	 * 
	 * @param Date      西暦
	 * @param formatStr フォーマット定義文字列
	 * @return String 日付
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
	public static java.sql.Date addMonth(java.util.Date date, int term) {

		// インスタンス生成
		GregorianCalendar calendar = new GregorianCalendar();
		// 初期化
		calendar.clear();

		// 日付を設定
		calendar.setTime(date);

		// 月を加減算
		calendar.add(GregorianCalendar.MONTH, term);

		return new java.sql.Date(calendar.getTime().getTime());
	}

	/**
	 * 和暦に変換
	 * 
	 * @param Date 西暦(YYYY/MM)
	 * @return String 和暦(昭和xx年xx月)
	 */
	public static String formatJapaneseYearMonth(String sDate) {

		if (sDate == null) {
			return "";
		}

		// 西暦を和暦(GYYMMDD)に変換
		String jpnDate = chgSeirekiToWareki2(sDate);
		// 年号
		String eraName = jpnDate.substring(0, 1);
		// 年月日を編集
		String ret = Integer.parseInt(jpnDate.substring(1, 3)) + "年" + Integer.parseInt(jpnDate.substring(3, 5)) + "月";

		// 年号を編集
		if (eraName.equals(GENGO_REIWA)) {
			ret = GENGO_REIWA_J + ret;
		} else if (eraName.equals(GENGO_HEISEI)) {
			ret = GENGO_HEISEI_J + ret;
		} else if (eraName.equals(GENGO_SHOWA)) {
			ret = GENGO_SHOWA_J + ret;
		} else if (eraName.equals(GENGO_TAISHO)) {
			ret = GENGO_TAISHO_J + ret;
		} else if (eraName.equals(GENGO_MEIJI)) {
			ret = GENGO_MEIJI_J + ret;
		}

		return ret;
	}

	/**
	 * システム日付によって、引き落と年月を設定します
	 */
	public static WithdrawalDateDto getWithdrawalDateYYYYMM() {

		WithdrawalDateDto retDto = new WithdrawalDateDto();

		// システム日付
		String nowDate = DateUtil.getNowDate();

		// システム日付（年）
		String nowDateYear = StringUtil.substring(nowDate, 0, 4);

		// システム日付（月）
		String nowDateMonth = StringUtil.substring(nowDate, 4, 6);

		// システム日付（日）
		String nowDateDay = StringUtil.substring(nowDate, 6, 8);

		if (nowDateDay.compareTo(SystemConstant.GU_CHANGE_DAY) <= 0) {

			Object[] nowYYYYMM = { nowDateYear, "年", nowDateMonth, "月" };

			retDto.setHikiOtoshimonth01(StringUtil.join(nowYYYYMM, null));

			retDto.setMonth1("0");

			retDto.setHikiOtoshimonth01YYYYMM(nowDateYear + nowDateMonth);

			String nextDate = DateUtil.addMonthDate(nowDateYear + nowDateMonth, 1);

			String nextDateYear = StringUtil.substring(nextDate, 0, 4);

			String nextDateMonth = StringUtil.substring(nextDate, 4, 6);

			Object[] nextYYYYMM = { nextDateYear, "年", nextDateMonth, "月" };

			retDto.setHikiOtoshimonth02(StringUtil.join(nextYYYYMM, null));

			retDto.setMonth2("1");

			retDto.setHikiOtoshimonth02YYYYMM(nextDateYear + nextDateMonth);
		} else {

			String nextDate = DateUtil.addMonthDate(nowDateYear + nowDateMonth, 1);

			String nextDateYear = StringUtil.substring(nextDate, 0, 4);

			String nextDateMonth = StringUtil.substring(nextDate, 4, 6);

			Object[] nextYYYYMM = { nextDateYear, "年", nextDateMonth, "月" };

			retDto.setHikiOtoshimonth01(StringUtil.join(nextYYYYMM, null));

			retDto.setMonth1("1");

			retDto.setHikiOtoshimonth01YYYYMM(nextDateYear + nextDateMonth);

			String nextNDate = DateUtil.addMonthDate(nextDate, 1);

			String nextNDateYear = StringUtil.substring(nextNDate, 0, 4);

			String nextNDateMonth = StringUtil.substring(nextNDate, 4, 6);

			Object[] nextNYYYYMM = { nextNDateYear, "年", nextNDateMonth, "月" };

			retDto.setHikiOtoshimonth02(StringUtil.join(nextNYYYYMM, null));

			retDto.setMonth2("2");

			retDto.setHikiOtoshimonth02YYYYMM(nextNDateYear + nextNDateMonth);
		}

		return retDto;
	}

	/**
	 * 取引先照会有効性チェック
	 * 
	 * @return true:有効／false:無効
	 * @throws Exception
	 */
	public static boolean isBelongRunTime(SystemInfoService systemInfoService) throws Exception {
		// 取引先照会有効性チェックが不要の場合、trueに戻る
		if ("0".equals(SystemConstantMessage.getPropertyString("IS_CHECK_TORIHIKISAKI_VALID"))) {
			return true;
		}
		Boolean isBelongFlg = false;
		SimpleDateFormat format = new SimpleDateFormat(DateUtil.DATE_FORMAT);
		Date time = new Date();
		String timeStr = format.format(time);
		Calendar date = Calendar.getInstance();
		date.setTime(time);
		Boolean isHolidayDateFlg = systemInfoService.isHolidayDate(timeStr);
		if (!isHolidayDateFlg) {
			int dayofweek = date.get(Calendar.DAY_OF_WEEK);
			if (dayofweek != 1 && dayofweek != 7) {
				int current_time = date.get(Calendar.HOUR_OF_DAY) * 100 + date.get(Calendar.MINUTE);
				if (current_time >= SystemConstantPropertyUtil.getInstance()
						.getPropertyInt(SystemConstant.RUNNING_HOUR_FROM_HHMI)
						&& current_time < SystemConstantPropertyUtil.getInstance()
								.getPropertyInt(SystemConstant.RUNNING_HOUR_TO_HHMI)) {
					isBelongFlg = true;
				} else {
					isBelongFlg = false;
				}
			} else {
				isBelongFlg = false;
			}
		} else {
			isBelongFlg = false;
		}
		return isBelongFlg;
	}

	public static void main(String args[]) {
		try {
			System.out.println(
					"###################################### DateUtilのテスト ###########################################");
			System.out.println("getNowMonth()			= " + getNowMonth());
			System.out.println("getNowDate()			= " + getNowDate());
			System.out.println("getNowTime()			= " + getNowTime());
			System.out.println("getNowMilSec()			= " + getNowMilSec());
			System.out.println("getLocalMonth(1)		= " + getLocalMonth(1));
			System.out.println("getLocalMonth(-1)		= " + getLocalMonth(-1));
			System.out.println("getLocalDate(2)			= " + getLocalDate(2));
			System.out.println("getLocalDate(-2)		= " + getLocalDate(-2));
			System.out.println("getLocalTime(10)		= " + getLocalTime(10));
			System.out.println("getLocalTime(-10)		= " + getLocalTime(-10));
			System.out.println("getLocalDateObj(1)		= " + getLocalDateObj(1));
			System.out.println("getLocalDateObj(-1)	= " + getLocalDateObj(-1));
			System.out.println("getDateMilSec(new Date())	= " + getDateMilSec(new Date()));
			System.out.println("getDateString(\"20060815\")	= " + getDateString("20060815"));
			System.out.println("getDateString(\"20060815\", FastDateFormat.FULL)	= "
					+ getDateString("20060815150032", FastDateFormat.FULL));
			System.out.println("getDateString(\"20060815\", FastDateFormat.LONG)	= "
					+ getDateString("20060815150032", FastDateFormat.LONG));
			System.out.println("getDateString(\"20060815\", FastDateFormat.MEDIUM)	= "
					+ getDateString("20060815150032", FastDateFormat.MEDIUM));
			System.out.println("getDateString(\"20060815\", FastDateFormat.SHORT)	= "
					+ getDateString("20060815150032", FastDateFormat.SHORT));
			System.out.println("getDateString(\"20060815\", \"EEEE-MMMM-dd-yyyy-HH-mm-ss\")	= "
					+ getDateString("20060815", "EEEE-MMMM-dd-yyyy-HH-mm-ss"));
			System.out.println("getDateString(\"20060815\", \"yyyy/MM/dd HH:mm:ss\")	= "
					+ getDateString("20060815", "yyyy/MM/dd HH:mm:ss"));
			System.out.println("getDateString(\"20060815\", \"yyyy-MM-dd\")			= "
					+ getDateString("20060815", "yyyy-MM-dd"));
			System.out.println("createCalender(\"20060815\", Locale.getDefault())	= "
					+ createCalender("20060815", Locale.getDefault()));
			System.out.println("createCalender(\"20060815\")			= " + createCalender("20060815"));
			System.out.println(
					"formatMonth(\"200608\", \"MMMM-yyyy\")				= " + formatMonth("200608", "MMMM-yyyy"));
			System.out.println("formatDate(\"20060815\", \"MMMM-dd-yyyy\")				= "
					+ formatDate("20060815", "MMMM-dd-yyyy"));
			System.out.println("formatDateToSec(\"20060815123456\", \"MMMM-dd-yyyy-HH-mm-ss\")	= "
					+ formatDateToSec("20060815123456", "MMMM-dd-yyyy-HH-mm-ss"));
			System.out.println("addMonthDate(\"200608\", 2)	= " + addMonthDate("200608", 2));
			System.out.println("addMonth(\"20060128\", 1)	= " + addMonth("20060128", 1));
			System.out.println("addMonth(\"20060130\", 1)	= " + addMonth("20060130", 1));
			System.out.println("addMonth(\"20060329\", -1)	= " + addMonth("20060329", -1));
			System.out.println("addDay(\"20060228\", 1)	= " + addDay("20060228", 1));
			System.out.println("addDay(\"20060228\", -1)	= " + addDay("20060228", -1));
			System.out.println("addDay(\"20040228\", 1)	= " + addDay("20040228", 1));
			System.out.println("addDay(\"20040228\", 2)	= " + addDay("20040228", 2));
			System.out.println("addDay(\"20040301\", -1)	= " + addDay("20040301", -1));
			System.out.println(" ****** 西暦→和暦変換 ***** ");
			System.out.println("chgSeirekiToWareki(20040301)	= " + chgSeirekiToWareki(20040301));
			System.out.println("chgSeirekiToWareki(\"20040301\")	= " + chgSeirekiToWareki("20040301"));
			System.out.println("chgSeirekiToWareki2(\"20040301\")	= " + chgSeirekiToWareki2("20040301"));
			System.out.println(" ****** 和暦→西暦変換 ***** ");
			System.out.println("toSeireki(\"M.16/03/01\")	= " + toSeireki("M.16/03/01"));
			System.out.println("chgWarekiToSeireki2(\"S160301\")	= " + chgWarekiToSeireki2("S160301"));
			System.out.println("chgWarekiToSeireki3(\"3\", \"330301\")	= " + chgWarekiToSeireki3("3", "330301"));
			System.out.println(
					"###################################### DateUtilのテスト ###########################################");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}