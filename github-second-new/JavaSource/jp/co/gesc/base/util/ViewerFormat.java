//Classification: GE Confidential
/**
 * Ｖｉｅｗｅｒ用フォーマットクラス
 *
 * @author  SFT
 * @version 1.0     2002.12.24
 */
package jp.co.gesc.base.util;

import java.text.DecimalFormat;

public class ViewerFormat {

	/**
	 * コンストラクタ
	 * 	 *
	 */
	public ViewerFormat(){
	}

	/**
	 * カンマで３桁区切り編集
	 *
	 * @param   String  argString
	 * @return  String  
	 **/
	public static String cammaFormat(String argString){

		int argInt = Integer.parseInt(argString);

		return cammaFormat(argInt);
	}

	/**
	 * カンマで３桁区切り編集
	 *
	 * @param   int     argInt
	 * @return  String  
	 **/
	public static String cammaFormat(int argInt){

		Integer integer = new Integer(argInt);

		long argLong = integer.longValue();

		return cammaFormat(argLong);
	}

	/**
	 * カンマで３桁区切り編集
	 *
	 * @param   long    argLong
	 * @return  String  
	 **/
	public static String cammaFormat(long argLong){

		String pattern = "###,###;-###,###";

		DecimalFormat form = new DecimalFormat(pattern);

		return form.format(argLong);
	}

	/**
	 * 日付をスラッシュで区切り編集
	 *
	 * @param  String  argDate
	 * @return String  argDateが8桁のとき、yyyy/mm/dd
	 * 			String  argDateが6桁のとき、yyyy/mm
	 * 			String  argDateが4桁のとき、mm/dd
	 */
	public static String dateSlashFormat(String argDate){

		String ret = "";

		/** YYYY/MM/DD **/
		if(argDate.length() == 8){
			ret = argDate.substring(0,4) + "/" + argDate.substring(4,6) + "/" + argDate.substring(6,8);
		}
		/** YYYY/MM **/
		else if(argDate.length() == 6){
			ret = argDate.substring(0,4) + "/" + argDate.substring(4,6);
		}
		/** MM/DD **/
		else if(argDate.length() == 4){
			ret = argDate.substring(0,2) + "/" + argDate.substring(4,6);
		}

		return ret;
	}

	/**
	 * 日付（yyyymmdd）をスラッシュで区切り編集
	 *
	 * @param   String  argDate(yyyymmdd)
	 * @return  String  yyyy/mm/dd
	 */
	public static String dateFormat(String argDate){

		String argYear  = argDate.substring(0,4);
		String argMonth = argDate.substring(4,6);
		String argDay   = argDate.substring(6,8);

		if(argYear.equals("    ") && !argMonth.equals("  ")){
			return argMonth + "/" + argDay;
		}else if(argMonth.equals("  ")){
			return "";
		}else{
			return argYear + "/" + argMonth + "/" + argDay;
		}
	}

	/**
	 * 日付（yyyymmdd）を年、月、日で区切り編集
	 *
	 * @param   String  argDate(yyyymmdd)
	 * @return  String  yyyy年mm月dd日（各先頭の0は削除）
	 */
	public static String dateFormat2(String argDate){

		String argYear  = argDate.substring(0,4);
		String argMonth = argDate.substring(4,6);
		String argDay   = argDate.substring(6,8);

		//先頭の0を削除する
		int argYearInt = Integer.parseInt(argYear);
		argYear = Integer.toString(argYearInt);
		int argMonthInt = Integer.parseInt(argMonth);
		argMonth = Integer.toString(argMonthInt);
		int argDayInt = Integer.parseInt(argDay);
		argDay = Integer.toString(argDayInt);

		return argYear + "年" + argMonth + "月" + argDay + "日";
	}

	/**
	 * 年月日を８桁の文字列にします
	 *
	 * @param   String  year
	 * @param   String  month
	 * @param   String  day
	 * @param   return  
	 */
	public static String dateFormat(String year,String month,String day){

		String _year  = "    ";  //(４桁)
		String _month = "  ";    //(２桁)
		String _day   = "  ";    //(２桁)

		if(!year.equals("")){
			_year = year;
		}
		if(!month.equals("")){
			_month = StringControl.setLeftPadFormat(2,month,"0");
		}
		if(!day.equals("")){
			_day = StringControl.setLeftPadFormat(2,day,"0");
		}

		return _year + _month + _day;
	}

	/**
	 * 日付（yyyymm）を年、月で区切り編集
	 *
	 * @param   String  argDate(yyyymm)
	 * @return  String  yyyy年mm月（各先頭の0は削除）
	 */
	public static String monthFormat(String argDate){

		String argYear  = argDate.substring(0,4);
		String argMonth = argDate.substring(4,6);

		//先頭の0を削除する
		int argYearInt = Integer.parseInt(argYear);
		argYear = Integer.toString(argYearInt);
		int argMonthInt = Integer.parseInt(argMonth);
		argMonth = Integer.toString(argMonthInt);

		return argYear + "年" + argMonth + "月";
	}

	/**
	 * 日付（mmdd）を月、日で区切り編集
	 *
	 * @param   String  argDate(mmdd)
	 * @return  String  mm月dd日（各先頭の0は削除）
	 */
	public static String dayFormat(String argDate){

		String argMonth = argDate.substring(0,2);
		String argDay   = argDate.substring(2,4);

		//先頭の0を削除する
		int argMonthInt = Integer.parseInt(argMonth);
		argMonth = Integer.toString(argMonthInt);
		int argDayhInt = Integer.parseInt(argDay);
		argDay = Integer.toString(argDayhInt);

		return argMonth + "月" + argDay + "日";
	}

	/**
	 * 郵便番号をXXX-XXXXに編集
	 *
	 * @param   String  PostCode1
	 * @param   String  PostCode2
	 * @return  String  
	 */
	public static String postCodeFormat(String PostCode1,String PostCode2){

		return PostCode1 + "-" + PostCode2;
	}

	/**
	 * 郵便番号をXXX-XXXXに編集.<br>
	 * 引数がnullや、７桁以外の場合は空文字を返却する。
	 * @param  postCode 編集前郵便番号
	 * @return 編集後郵便番号
	 */
	public static String postCodeFormat(String postCode) {
		String ret = "";

		if (postCode != null && postCode.length() == 7) {
			ret = postCodeFormat(postCode.substring(0, 3), postCode.substring(3, 7));
		}
		return ret;
	}

	/**
	 * 数字をゼロ詰編集する
	 *
	 * @param   int     文字列長
	 * @param   String  ゼロ詰め対象文字列
	 */
	public static String padZero(int argLength, String argStr) {

		String outString = new String();

		// 文字列長チェック
		if(argLength <= argStr.length()){
			return argStr;
		}

		// 指定数inPadを付加する
		outString = argStr;
		int count = argLength - (argStr.getBytes()).length;
		for(int i = 0; i < count; i++){
			outString = "0" + outString;
		}
		return outString;
	}

	/**
	 * 数字をゼロ詰編集する
	 *
	 * @param   int     文字列長
	 * @param   int     ゼロ詰め対象数値
	 */
	public static String padZero(int argLength, int argInt) {

		return padZero(argLength,Integer.toString(argInt));
	}

}
