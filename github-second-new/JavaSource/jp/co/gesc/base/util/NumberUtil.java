package jp.co.gesc.base.util;

import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.Locale;
import java.math.BigDecimal;

import org.apache.commons.lang.math.NumberUtils;

/**
 * 数値用Utility
 * 
 */
public class NumberUtil extends NumberUtils {

	/**
	 *　パラメータの数字を指定したロケールの標準フォーマットに変換するメソッド
	 *
     * <pre>
     * 例）
	 * getCurrencyString("1234567890") = "￥1,234,567,890"
     * </pre>
	 * @param currency
	 * @param localeString
	 * @return 受け取った数字をロケール標準フォーマットに変換した値
	 */
	public static String getCurrencyString(String currency) {
		String newCurrency = null;
		//ロケールに応じた通貨フォーマットを生成
		NumberFormat nf = NumberFormat.getCurrencyInstance(Locale.getDefault());
		//フォーマットの変換
		newCurrency = nf.format(Long.parseLong(currency));
		return newCurrency;
	}
	
	/**
	 * 数値文字列を指定したフォーマットで変換するメソッド
	 * 
     * <pre>
     * 例）
     * formatNumber("123456789", "###,###")  		= "123,456,789"
     * formatNumber("123456789.98765", "#,###.##")  = "123,456,789.99"
     * </pre>
	 * @param numberStr 数値文字列
	 * @param formatStr フォーマット定義文字列
	 * @return フォーマット変換後数値文字列
	 */
	public static String formatNumber(String numberStr, String formatStr) {
		if (numberStr == null || "".equals(numberStr)) {
			return "";
		}
		
		String newNumberStr = null;
		//フォーマット定義済みDecimalFormatオブジェクトの生成
		DecimalFormat df = new DecimalFormat(formatStr);
		//フォーマット
		newNumberStr = df.format(Double.parseDouble(numberStr));
		return newNumberStr;
	}
	
	/**
	 * 文字列をintに変換する、変換エラーの場合、0を返す
	 * 
     * <pre>
     * 例）
     *   toInt(null) = 0
     *   toInt("")   = 0
     *   toInt("1")  = 1
     * </pre>
	 * @param str
	 * @return int
	 */
	public static int toInt(String str){
		return NumberUtils.toInt(str);
	}
	/**
	 * 文字列をlongに変換する、変換エラーの場合、0を返す
	 * 
     * <pre>
     * 例）
     *   toLong(null) = 0L
     *   toLong("")   = 0L
     *   toLong("1")  = 1L
     * </pre>
	 * @param str
	 * @return long
	 */
	public static long toLong(String str){
		return NumberUtils.toLong(str);
	}
	/**
	 * 文字列をfloatに変換する、変換エラーの場合、0.0を返す
	 * 
     * <pre>
     * 例）
     *   toFloat(null)   = 0.0f
     *   toFloat("")     = 0.0f
     *   toFloat("1.5")  = 1.5f
     * </pre>
	 * @param str
	 * @return float
	 */
	public static float toFloat(String str){
		return NumberUtils.toFloat(str);
	}
	/**
	 * 文字列をdoubleに変換する、変換エラーの場合、0.0を返す
	 * 
     * <pre>
     * 例）
     *   toDouble(null)   = 0.0d
     *   toDouble("")     = 0.0d
     *   toDouble("1.5")  = 1.5d
     * </pre>
	 * @param str
	 * @return double
	 */
	public static double toDouble(String str){
		return NumberUtils.toDouble(str);
	}
	
	/**
	 * 文字列が数字の文字だけで構成されているかをチェックします
	 * 
     * <pre>
     * 例）
     *   isDigits(null)   = false
     *   isDigits("")     = false
     *   isDigits("1.5")  = false
     *   isDigits("15")   = true
     *   isDigits("abc")  = false
     * </pre>
	 * @param str
	 * @return null 、空の文字列が指定された場合には false を返す
	 */
	public static boolean isDigits(String str){
		return NumberUtils.isDigits(str);
	}
	
	/**
	 *文字列が数字の文字とJavaの数値リテラル表記だけで構成されているかをチェックする
	 * 
     * <pre>
     * 例）
     *   isNumber(null)   = false
     *   isNumber("")     = false
     *   isNumber("1.5")  = true
     *   isNumber("1-")   = false
     *   isNumber("-1")   = true
     *   isNumber("15")   = true
     *   isNumber("abc")  = false
     * </pre>
	 * @param str
	 * @return null 、空の文字列が指定された場合には false を返す
	 */
	public static boolean isNumber(String str){
		return NumberUtils.isNumber(str);
	}
	
	/**
	 * 文字列をBigDecimalに変換する、変換エラーの場合、0を返す
	 * 
     * <pre>
     * 例）
     *   toBigDecimal(null)   = 0
     *   toBigDecimal("")     = 0
     *   toBigDecimal("1.501",new BigDecimal(0))  = 1.501
     * </pre>
	 * @param str
	 * @return BigDecimal
	 */
	public static BigDecimal toBigDecimal(String str){
		return toBigDecimal(str, new BigDecimal(0));
	}
	/**
	 * 文字列をBigDecimalに変換する、変換エラーの場合、defaultValueを返す
   	 * <pre>
     * 例）
     *   toBigDecimal(null,new BigDecimal(0))   = 0
     *   toBigDecimal("",new BigDecimal(0))     = 0
     *   toBigDecimal("1.501",new BigDecimal(0))  = 1.501
     * </pre>
	 * @param str
 	 * @param defaultValue
	 * @return BigDecimal
	 */
	public static BigDecimal toBigDecimal(String str,BigDecimal defaultValue){
		try {
			return new BigDecimal(str);
		} catch (Exception nfe) {
			return defaultValue;
		}
	}
		
	/**
	 * 機能：小数のある場合、整数部分を取得する
	 * 対象：小数点つきDecimal型（金額など）
	 * <pre>
     * 例）
     *   clearDecimal(50.0031)   = 50
     *   clearDecimal("",new BigDecimal(0))     = 0
     *   clearDecimal("1.501",new BigDecimal(0))  = 1.501
     *   clearDecimal("5001") = 5001
     *   clearDecimal("5.00.1") = 5
     *   clearDecimal("5001.") = 500
     *    clearDecimal(".5001") = 
     * </pre>
	 * @param decValue
	 * @return decValue
	 */
	public static String clearDecimal(String decValue) {
		if (decValue != null && decValue.indexOf(".")>=0) {
			decValue = decValue.substring(0,decValue.indexOf("."));
		}
	    return decValue;
	}
	
//	*****************************************ZHANG ADD************************************************

	/**
     * １００単位に四捨五入
     * ex)10590円→10600円
     * @param   BigDecimal
     * @return  int  
     **/
    public static int round100(BigDecimal value){
    	
    	BigDecimal b_value1;
    	BigDecimal b_value2;

    	b_value1 = value.divide(new BigDecimal(100),0,BigDecimal.ROUND_HALF_UP);//100で割り算して四捨五入

    	b_value2 = b_value1.multiply(new BigDecimal(100));//100をかけて戻す

        int i_value = b_value2.intValue();
        return i_value;
    }

    /**
     * １０円単位を切捨て
     * ex)10590円→10500円
     * @param   BigDecimal
     * @return  int  
     **/
    public static int roundDown10(BigDecimal value){
    	
    	BigDecimal b_value1;
    	BigDecimal b_value2;

    	b_value1 = value.divide(new BigDecimal(100),0,BigDecimal.ROUND_DOWN);//100で割り算して切捨て

    	b_value2 = b_value1.multiply(new BigDecimal(100));//100をかけて戻す

        int i_value = b_value2.intValue();
        return i_value;
    }

    /**
     * １円単位を四捨五入
     * ex)10593円→10590円
     * @param   BigDecimal
     * @return  int  
     **/
    public static int roundHalfUp1(BigDecimal value){
    	
    	BigDecimal b_value1;
    	BigDecimal b_value2;

    	b_value1 = value.divide(new BigDecimal(10),0,BigDecimal.ROUND_HALF_UP);//100で割り算して切捨て

    	b_value2 = b_value1.multiply(new BigDecimal(10));//10をかけて戻す

        int i_value = b_value2.intValue();
        return i_value;
    }

    /**
     * 小数点以下切捨て
     * @param   BigDecimal
     * @return  int  
     **/
    public static int roundDownM1(BigDecimal value){
    	
    	BigDecimal b_value1;

    	b_value1 = value.divide(new BigDecimal(1),0,BigDecimal.ROUND_DOWN);//1で割り算して切捨て

        int i_value = b_value1.intValue();
        return i_value;
    }

    /**
     * 郵便番号の編集
     * @param   postNo
     * @return  String  
     **/
    public static String editPostNo (String postNo) {
    	if (postNo != null && postNo.length() > 3) {
    		return postNo.substring(0, 3) + "-" + postNo.substring(3);
    	} else {
    		return postNo;
    	}
    }

//	*****************************************ZHANG ADD************************************************
	public static void main(String args[]) {
    	try {
	    	System.out.println("###################################### NumberUtilのテスト ###########################################");
			System.out.println("getCurrencyString(\"1234567890\")			= " + getCurrencyString("1234567890"));
			System.out.println("");
	        System.out.println("formatNumber(\"123456789\", \"###.###\")			= " + formatNumber("123456789", "###,###"));
	        System.out.println("formatNumber(\"123456789.98765\", \"#,###.##\")		= " + formatNumber("123456789.98765", "#,###.##"));
	    	System.out.println("");
	    	System.out.println("toInt(null)			= " + toInt("null"));
	        System.out.println("toInt(\"\")			= " + toInt(""));
	        System.out.println("toInt(\"1\")		= " + toInt("1"));
	    	System.out.println("");
	        System.out.println("toLong(null)		= " + toLong("null"));
	        System.out.println("toLong(\"\")		= " + toLong(""));
	        System.out.println("toLong(\"1\")		= " + toLong("1"));
	    	System.out.println("");
	        System.out.println("toFloat(null)		= " + toFloat("null"));
	        System.out.println("toFloat(\"\")		= " + toFloat(""));
	        System.out.println("toFloat(\"1.5\")		= " + toFloat("1.5"));
	    	System.out.println("");
	        System.out.println("toDouble(null)		= " + toDouble("null"));
	        System.out.println("toDouble(\"\")		= " + toDouble(""));
	        System.out.println("toDouble(\"1.5\")	= " + toDouble("1.5"));
	    	System.out.println("");
	        System.out.println("isDigits(null)		= " + isDigits("null"));
	        System.out.println("isDigits(\"\")		= " + isDigits(""));
	        System.out.println("isDigits(\"1.5\")	= " + isDigits("1.5"));
	        System.out.println("isDigits(\"15\")		= " + isDigits("15"));
	        System.out.println("isDigits(\"abc\")	= " + isDigits("abc"));
	    	System.out.println("");
	        System.out.println("isNumber(null)		= " + isNumber("null"));
	        System.out.println("isNumber(\"\")		= " + isNumber(""));
	        System.out.println("isNumber(\"1.5\")	= " + isNumber("1.5"));
	        System.out.println("isNumber(\"1-\")	= " + isNumber("1-"));
	        System.out.println("isNumber(\"-1\")	= " + isNumber("-1"));
	        System.out.println("isNumber(\"15\")	= " + isNumber("15"));
	        System.out.println("isNumber(\"abc\")	= " + isNumber("abc"));
	    	System.out.println("");
	    	System.out.println("toBigDecimal(null)			= " + toBigDecimal(null));
	        System.out.println("toBigDecimal(\"\")			= " + toBigDecimal(""));
	        System.out.println("toBigDecimal(\"1.501\")		= " + toBigDecimal("1.501"));
	        System.out.println("clearDecimal(\"50.0031\")		= " + clearDecimal("50.0031"));
	        System.out.println("clearDecimal(\"5001\")		= " + clearDecimal("5001"));
	        System.out.println("clearDecimal(\"5001.\")		= " + clearDecimal("5001."));
	    	System.out.println("###################################### NumberUtilのテスト ###########################################");
    	} catch(Exception e) {
    		e.printStackTrace();
    	}
    } 
}
