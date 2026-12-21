package jp.co.gesc.base.util;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Random;

import jp.co.gesc.base.constant.SystemConstant;

import org.apache.commons.lang.StringUtils;

/**
 * 文字列編集用クラス
 *
 */
public class StringUtil extends StringUtils{

	// ADD BY HUDONG FOR SBK[0006100053] START
	
    /**
     * ストア名称マッピング
     */	
	public static HashMap arrAnkHokoMark;
	
	static {
		arrAnkHokoMark = new HashMap();
		arrAnkHokoMark.put("01", "株");
		arrAnkHokoMark.put("02", "有");
		arrAnkHokoMark.put("03", "合");
		arrAnkHokoMark.put("04", "合");
		arrAnkHokoMark.put("05", "財");
		arrAnkHokoMark.put("06", "社");
		arrAnkHokoMark.put("07", "宗");
		arrAnkHokoMark.put("08", "医");
		arrAnkHokoMark.put("09", "学");
		arrAnkHokoMark.put("10", "社");
		arrAnkHokoMark.put("11", "相");		
	}
	// ADD BY HUDONG FOR SBK[0006100053] END	
	
    /**
     * 検査対象文字列がNULLまたは””かどうかチェックする
     * 
     * <pre>
     * 例）
     * StringUtils.isEmpty(null)      = true
     * StringUtils.isEmpty("")        = true
     * StringUtils.isEmpty(" ")       = false
     * StringUtils.isEmpty("bob")     = false
     * StringUtils.isEmpty("  bob  ") = false
     * </pre>
     * @param obj　チェック対象
     * @return ブランク場合true、ブランクではない場合false
     */
    public static boolean isEmpty(String str) {
        return str == null || str.length() == 0;
    }

    /**
     * 検査対象文字列がブランクかどうかチェックする
     * 
     * <pre>
     * 例）
     * StringUtils.isBlank(null)      = true
     * StringUtils.isBlank("")        = true
     * StringUtils.isBlank(" ")       = true
     * StringUtils.isBlank("bob")     = false
     * StringUtils.isBlank("  bob  ") = false
     * </pre>
     * @param obj　チェック対象
     * @return ブランク場合true、ブランクではない場合false
     */
	public static boolean isBlank(Object obj){
		if(obj == null){
			return true;
		}
		return isBlank(obj.toString());
	}
	
	
    /**
     * 検査対象文字列が指定桁以内かどうかチェックする
     * (2byteを考慮しない)
     * 
     * <pre>
     * 例）
     * StringUtils.isUnderLength("bob", 1)      = false
     * StringUtils.isUnderLength("bob", 3)      = true
     * StringUtils.isUnderLength("bob", 5)      = true
     * </pre>
     * @param input
     * @param length 指定桁
     * @return 桁以内の場合true、指定桁以上の場合false
     */
    public static boolean isUnderLength(String input, int length) {
        if (input.length() <= length)
            return true;
        else
            return false;
    }
    /**
     * 指定桁数に達するまでchar編集します。
     * <pre>
     * 例）
     * StringUtil.zeroPadding(null,3,"A")  = "AAA"
     * StringUtil.defaultString("1",3,"A") = "1AA"
     * StringUtil.defaultString("1234",3,"A") = "1234"
     * </pre>
     * @param argString     文字列
     * @param argWidth     指定桁数
     * @param target     	指定文字列
     * @return char編集された文字列
     */
    public static String charRightPadding(String argString, int argWidth, String target) {
		if (argString == null) argString = "";
        if (argString.length() < argWidth) {
            for (int i = argString.length(); i < argWidth; i++) {
              argString = argString + String.valueOf(target);
            }
        }
        return argString;
    }    
    /**
     * 検査対象文字列が指定桁以内かどうかチェックする
     * (2byteを考慮)
     * 
     * <pre>
     * 例）
     * StringUtils.isUnderLengthMulti("テスト", 5)      = false
     * StringUtils.isUnderLengthMulti("テスト", 6)      = true
     * StringUtils.isUnderLengthMulti("テスト", 10)      = true
     * </pre>
     * @param input
     * @param length 指定桁
     * @return 桁以内の場合true、指定桁以上の場合false
     */
    public static boolean isUnderLengthMulti(String input, int length) {
        byte[] bytes = input.getBytes();
        if (bytes.length <= length)
            return true;
        else
            return false;
    }
	
	/**
     * 文字列の後方ブランクを除去する
     * 
     * <pre>
     * 例）
     * StringUtils.rtrim("")		= ""
     * StringUtils.rtrim("bob ")	= "bob"
     * StringUtils.rtrim(" bob")    = " bob"
     * </pre>
     * @param input 入力文字列
     * @return 後方ブランクが除去された文字列
     */
    public static String rtrim(String input) {
        if (input == null || input.equals(EMPTY)){
            return EMPTY;
        }
        int length = input.length();
        while ((0 < length) && input.charAt(length - 1) == ' ') {
            length--;
        }
        return (length < input.length()) ? input.substring(0, length) : input;
    }
    
    /**
     * 文字列の前方ブランクを除去する
     * 
     * <pre>
     * 例）
     * StringUtils.ltrim("")		= ""
     * StringUtils.ltrim("bob ")	= "bob "
     * StringUtils.ltrim(" bob")    = "bob"
     * </pre>
     * @param input 入力文字列
     * @return 前方ブランクが除去された文字列
     */
    public static String ltrim(String input){
    	return ltrimer(' ', input);
    }
    
    /**
     * 文字列の前方にある対象文字を除去する
     * 
     * <pre>
     * 例）
     * StringUtils.ltrimer('|', "")		= ""
     * StringUtils.ltrimer('|', "bob|")	= "bob|"
     * StringUtils.ltrimer('|', "||bob")    = "bob"
     * StringUtils.ltrimer('|', "||bo|b")    = "bo|b"
     * </pre>
     * @param input 入力文字列
     * @return 前方ブランクが除去された文字列
     */
    private static String ltrimer(char target, String input) {
        if (input == null || input.equals(EMPTY)){
            return EMPTY;
        }
        int length = 0;
        while ((length < input.length()) && input.charAt(length) == target) {
            length++;
        }
        return (length > 0 ) ? input.substring(length, input.length()) : input ;
    }
    
	/**
	 * 文字列をキーを元にフォーマット通りにフォーマットする
	 * (TestCode/S-PartNo/C-PartNoフォーマット用に使用する)
	 * 
     * <pre>
     * 例）
     * strFormat("123456789", "111,111,11", ',')		= "123,456,78"
     * </pre>
	 * @param param 変換対象文字列
	 * @param format フォーマットデータ
	 * @param splitKey フォーマットに対する分割文字列
	 * @return
	 */
    public static String strFormat(String param, String format, char splitKey) {
		if (param == null || param.equals(EMPTY)) {
			return EMPTY;
		}
		String[] splitRst = StringUtils.split(format, splitKey);
		StringBuffer buf = new StringBuffer();
		int index = 0;

		for (int i = 0; i < splitRst.length; i++) {
			if(param.length() <= (splitRst[i].length() + index)){
				buf.append(param.substring(index, param.length()));
				break;
			}
			
			buf.append(param.substring(index, splitRst[i].length() + index));
			if (i != splitRst.length - 1) {
				buf.append(splitKey);
			}
			index = index + splitRst[i].length();
		}
		return buf.toString();
	}

    /**
     * 特殊文字のフィルタ　（<>&"\' ）
     * 
     * <pre>
     * 例）
     * StringUtils.filter("<bob>")		= "&lt;bob&gt;"
     * StringUtils.filter("b&o"b")	= "b&amp;o&quot;b"
     * </pre>
     * @param value
     * @return String
     */
    public static String filter(String value) {
        if (value == null || value.length() == 0) {
            return value;
        }
        StringBuffer result = null;
        String filtered = null;
        for (int i = 0; i < value.length(); i++) {
            filtered = null;
            switch (value.charAt(i)) {
                case '<':
                    filtered = "&lt;";
                    break;
                case '>':
                    filtered = "&gt;";
                    break;
                case '&':
                    filtered = "&amp;";
                    break;
                case '"':
                    filtered = "&quot;";
                    break;
                case '\'':
                    filtered = "&#39;";
                    break;
                case ' ':
                	filtered = "&nbsp;";
                	break;
            }

            if (result == null) {
                if (filtered != null) {
                    result = new StringBuffer(value.length() + 50);
                    if (i > 0) {
                        result.append(value.substring(0, i));
                    }
                    result.append(filtered);
                }
            } else {
                if (filtered == null) {
                    result.append(value.charAt(i));
                } else {
                    result.append(filtered);
                }
            }
        }
        return result == null ? value : result.toString();
    }
    
    /**
	 * 第一引数の文字列が、第二引数のint型で指定されたバイト以上の長さを持つ場合に
	 * 余分な部分を削除するメソッド
     * 
     * <pre>
     * 例）
     * StringUtils.deleteFromTail("123456789", 10)	= "123456789"
     * StringUtils.deleteFromTail("123456789", 5)	= "12345"
     * </pre>
	 * @param		String			name			文字列
	 * @param		int				maxLength		最大バイト数を示す数字
	 * @return		String			nayoseName		文字列から余分な文字列を削除した文字列
     */
	public static String deleteFromTail(String value, int maxLength) {
		// 文字列がnullの場合、そのまま返す
        if (value == null || value.length() == 0) {
            return value;
        }

		// 文字列の整形を行う
		StringBuffer strBuf = new StringBuffer(value);

		// 第二引数で指定された以上の余分な文字列を削除する
		if (strBuf.length() > maxLength) {
			strBuf = strBuf.delete(maxLength,strBuf.length());
		}

		return strBuf.toString();
	}

    /**
     * 指定された文字列を指定された区切り文字で分割する
     *
     * <pre>
     * 例）
     * split(null, *)         = null
     * split("", *)           = []
     * split("a.b.c", '.')    = ["a", "b", "c"]
     * split("a..b.c", '.')   = ["a", "b", "c"]
     * split("a:b:c", '.')    = ["a:b:c"]
     * split("a\tb\nc", null) = ["a", "b", "c"]
     * split("a b c", ' ')    = ["a", "b", "c"]
     * </pre>
     *
     * @param str  		解析文字列
     * @param separatorChar  分割符
     * @return 文字列配列
     */
    public static String[] split(String str, char separatorChar) {
        return StringUtils.split(str, separatorChar);
    }
    
    public static String[] split(String str, String separatorChar) {
        return StringUtils.splitByWholeSeparator(str, separatorChar);
    }
    /**
     * 指定された文字列を指定された区切り文字で分割する
     *
     * <pre>
     * 例）
     * splitPreserveAllTokens(null, *)         = null
     * splitPreserveAllTokens("", *)           = []
     * splitPreserveAllTokens("a.b.c", '.')    = ["a", "b", "c"]
     * splitPreserveAllTokens("a..b.c", '.')   = ["a", "", "b", "c"]
     * splitPreserveAllTokens("a:b:c", '.')    = ["a:b:c"]
     * splitPreserveAllTokens("a\tb\nc", null) = ["a", "b", "c"]
     * splitPreserveAllTokens("a b c", ' ')    = ["a", "b", "c"]
     * splitPreserveAllTokens("a,b,c,", ',')    = ["a", "b", "c", ""]
     * </pre>
     *
     * @param str  		解析文字列
     * @param separatorChar  分割符
     * @return 文字列配列
     */
    public static String[] splitPreserveAllTokens(String str, char separatorChar) {
        return StringUtils.splitPreserveAllTokens(str, separatorChar);
    }

    /**
     * 指定された配列オブジェクトの文字列表現を指定された区切り文字を挟んで連結する
     *
     * <pre>
     * 例）
     * join(null, *)                = null
     * join([], *)                  = ""
     * join(["a", "b", "c"], "--")  = "a--b--c"
     * join(["a", "b", "c"], null)  = "abc"
     * join(["a", "b", "c"], "")    = "abc"
     * join([null, "", "a"], ',')   = ",,a"
     * </pre>
     *
     * @param array  連結されよう配列
     * @param separator  連結文字列
     * @return 連接される文字列
     */
    public static String join(Object[] array, String separator) {
        return StringUtils.join(array, separator);
    }

    /**
     * 指定されたIteratorオブジェクトの文字列表現を指定された区切り文字を挟んで連結する
     *
     * <pre>
     * 例）
     * join(Object[] array, String separator)のサンプルを参照して
     * </pre>
     *
     * @param iterator  連結されよう配列
     * @param separator  連結文字列
     * @return 連接される文字列
     */
    public static String join(Iterator iterator, String separator) {
        return StringUtils.join(iterator, separator);
    }

    /**
     * 定された文字列中の小文字をすべて大文字にする
     *
     * <pre>
     * 例）
     * StringUtil.upperCase(null)  = null
     * StringUtil.upperCase("")    = ""
     * StringUtil.upperCase("aBc") = "ABC"
     * </pre>
     *
     * @param str
     * @return the upper cased String, 
     */
    public static String upperCase(String str) {
        if (str == null) {
            return null;
        }
        return str.toUpperCase();
    }

    /**
     * 指定された文字列中の大文字をすべて小文字にする
     *
     * <pre>
     * 例）
     * StringUtil.lowerCase(null)  = null
     * StringUtil.lowerCase("")    = ""
     * StringUtil.lowerCase("aBc") = "abc"
     * </pre>
     *
     * @param str  the String to lower case, may be null
     * @return the lower cased String
     */
    public static String lowerCase(String str) {
        if (str == null) {
            return null;
        }
        return str.toLowerCase();
    }

    /**
     * 指定された文字列をそのまま返すが、nullの場合は指定されたデフォルト文字列を返す
     *
     * <pre>
     * 例）
     * StringUtil.defaultString(null)  = ""
     * StringUtil.defaultString("")    = ""
     * StringUtil.defaultString("bat") = "bat"
     * </pre>
     *
     * @param str  the String to check, may be null
     * @return the passed in String, or the empty String if it
     *  was <code>null</code>
     */
    public static String defaultString(String str) {
        return str == null ? EMPTY : str;
    }

    /**
     * 指定桁数に達するまで前ゼロ編集します。
     * <pre>
     * 例）
     * StringUtil.zeroPadding(null,3)  = "000"
     * StringUtil.defaultString("1",3) = "001"
     * StringUtil.defaultString("1234",3) = "1234"
     * </pre>
     * @param argString     文字列
     * @param argWidth     指定桁数
     * @return 前ゼロ編集された文字列
     */
    public static String zeroPadding(String argString, int argWidth) {
		if (argString == null) argString = "";
        if (argString.length() < argWidth) {
            for (int i = argString.length(); i < argWidth; i++) {
              argString = "0" + argString;
            }
        }
        return argString;
    }

    /**
     * 文字列を３桁カンマ区切りします。
     * <pre>
     * 例）
     * StringUtil.insComma("123")  = "123"
     * StringUtil.insComma("1234")  = "1,234"
     * StringUtil.insComma("1234567")  = "1,234,567"
     * </pre>
     * @param val 文字列
     * @return ３桁カンマ区切りされた文字列
     * @return 前ゼロ編集された文字列
     */    
    public static String  insComma(String val) {
        byte wk[] = val.getBytes();
        StringBuffer ret = new StringBuffer();
        int cnt = 0;
        for(int lp = wk.length - 1; lp >= 0 ; lp--) {
            if((cnt != 0) && (cnt % 3) == 0) {
                ret.insert(0, ',');
            }
            ret.insert(0, (char)wk[lp]);
            cnt++;
        }
        return ret.toString();
    }

    /**
     * 文字列の後方にある対象文字を除去する
     * 
     * <pre>
     * 例）
     * StringUtils.rtrimer('|', "")		= ""
     * StringUtils.rtrimer('|', "|bob")	= "|bob"
     * StringUtils.rtrimer('|', "bob||")    = "bob"
     * StringUtils.rtrimer('|', "bo|b||")    = "bo|b"
     * </pre>
     * @param input 入力文字列
     * @return 前方ブランクが除去された文字列
     */
    public static String rtrimer(char target, String input) {
        if (input == null || input.equals(EMPTY)){
            return EMPTY;
        }
        int length = input.length();
        while ((length > 0) && input.charAt(length -1) == target) {
            length--;
        }
        return (length < input.length()) ? input.substring(0, length) : input ;
    }

    /**
     * 文字列の前方と後方にある対象文字を除去する
     * 
     * <pre>
     * 例）
     * StringUtils.lrtrimer('|', "")		= ""
     * StringUtils.lrtrimer('|', "|bob|")	= "bob"
     * StringUtils.lrtrimer('|', "||bob||")    = "bob"
     * StringUtils.lrtrimer('|', "||bo|b||")    = "bo|b"
     * </pre>
     * @param input 入力文字列
     * @return 前方ブランクが除去された文字列
     */
    public static String trimer(char target, String input) {
        if (input == null || input.equals(EMPTY)){
            return EMPTY;
        }
        return ltrimer(target, rtrimer(target, input));
    }
    /**
     * 指定桁数に達するまで前ゼロ編集します。
     * <pre>
     * 例）
     * StringUtil.zeroPadding(null,3,"A")  = "AAA"
     * StringUtil.defaultString("1",3,"A") = "AA1"
     * StringUtil.defaultString("1234",3,"A") = "1234"
     * </pre>
     * @param argString     文字列
     * @param argWidth     指定桁数
     * @param target     	指定文字列
     * @return 前ゼロ編集された文字列
     */
    public static String charPadding(String argString, int argWidth, String target) {
		if (argString == null) argString = "";
        if (argString.length() < argWidth) {
            for (int i = argString.length(); i < argWidth; i++) {
              argString = String.valueOf(target) + argString;
            }
        }
        return argString;
    }    


	/**
	 * ヌル値をセロに変更する
	 * 
	 * <pre>
     * 例）
     * StringUtil.nullToBlank(null)  = ""
     * StringUtil.nullToBlank("")  = ""
     * StringUtil.nullToBlank(" ")  = ""
     * </pre>
     * 
	 * 対象：CHAR型テキストボックス
	 * @param strValue
	 * @return strValue
	 */	
	public static String nullToBlank(String strValue) {
        if (StringUtil.isEmpty(strValue)) {
        	strValue  = "";
        }else {
        	strValue  = strValue.trim();
        }
        return strValue;
    }

	/**
	 * ヌル値をセロに変更する
	 * 対象：すべての数値型,フラグ、チェックボックス
	 * 
	 * StringUtil.nullToZero(null)  = "0"
	 * StringUtil.nullToZero("")  = "0"
	 * StringUtil.nullToZero(" ")  = "0"
	 * StringUtil.nullToZero("1 ")  = "1"
     * 
	 * @param strValue
	 * @return strValue
	 */	 
	public static String nullToZero(String strValue) {
		if (strValue == null || strValue.trim().length() == 0) {
			strValue = "0";
		} else {
			strValue = strValue.trim();
		}
		return strValue;
	}
	/**
	 * ヌル値をセロに変更する
	 * 対象：すべての数値型,フラグ、チェックボックス
	 * 
	 * StringUtil.nullToZero(null)  = "-1"
	 * StringUtil.nullToZero("")  = "-1"
	 * StringUtil.nullToZero(" ")  = "-1"
	 * StringUtil.nullToZero("1 ")  = "1"
     * 
	 * @param strValue
	 * @return strValue
	 */	 
	public static String nullToNegative(String strValue) {
		if (strValue == null || strValue.trim().length() == 0) {
			strValue = "-1";
		} else {
			strValue = strValue.trim();
		}
		return strValue;
	}
	
	/**
	 * '' 時刻 がnull場合、""を設定する。
	 * 
	 * StringUtil.setTimeDefalutVal(null)  = ""
	 * StringUtil.setTimeDefalutVal("")  = ""
	 * StringUtil.setTimeDefalutVal("111")  = "111"
	 * 
	 * @param strValue
	 * @return strValue
	 */
	public static String setTimeDefalutVal(String strValue) {
        if (StringUtil.isEmpty(strValue)) {
        	strValue  = "";
        }
        return strValue;
    }
	
	/**
	 * 文字列型をLong型に変換する
	 * 
	 * StringUtil.StringToLong(null)  = 0
	 * StringUtil.StringToLong("")  = 0
	 * StringUtil.StringToLong("111")  = 111
	 * 
	 * @param strValue
	 * @return long
	 */
	public static long StringToLong(String strValue) {
        try {
            if (StringUtil.isEmpty(strValue)) {
            	return 0;
            } else {
            	return Long.parseLong(strValue);
            }        	
        } catch (Exception e) {
        	return 0;
        }        
    }	
	
    public static void main(String args[]) {
    	try {
	    	System.out.println("###################################### StringUtilのテスト #########################################");
	        System.out.println("isEmpty(null)			= " + isEmpty(null));
	    	System.out.println("isEmpty(\"\")			= " + isEmpty(""));
	    	System.out.println("isEmpty(\" \")			= " + isEmpty(" "));
	    	System.out.println("isEmpty(\"bob\")		= " + isEmpty("bob"));
	    	System.out.println("isEmpty(\"  bob  \")	= " + isEmpty("  bob  "));
	    	System.out.println("");
	        System.out.println("isBlank(null)			= " + isBlank(null));
	    	System.out.println("isBlank(\"\")			= " + isBlank(""));
	    	System.out.println("isBlank(\" \")			= " + isBlank(" "));
	    	System.out.println("isBlank(\"bob\")		= " + isBlank("bob"));
	    	System.out.println("isBlank(\"  bob  \")	= " + isBlank("  bob  "));
	    	System.out.println("");
	    	System.out.println("isUnderLength(\"bob\", 1)		= " + isUnderLength("bob", 1));
	    	System.out.println("isUnderLength(\"bob\", 3)		= " + isUnderLength("bob", 3));
	    	System.out.println("isUnderLength(\"bob\", 5)		= " + isUnderLength("bob", 5));
	    	System.out.println("");
	    	System.out.println("isUnderLengthMulti(\"テスト\", 5)		= " + isUnderLengthMulti("テスト", 5));
	    	System.out.println("isUnderLengthMulti(\"テスト\", 6)		= " + isUnderLengthMulti("テスト", 6));
	    	System.out.println("isUnderLengthMulti(\"テスト\", 10)		= " + isUnderLengthMulti("テスト", 10));
	    	System.out.println("");
	    	System.out.println("rtrim(\"\")			= " + rtrim(""));
	    	System.out.println("rtrim(\"bob \")		= " + rtrim("bob "));
	    	System.out.println("rtrim(\" bob\")		= " + rtrim(" bob"));
	    	System.out.println("");
	    	System.out.println("ltrim(\"\")			= " + ltrim(""));
	    	System.out.println("ltrim(\"bob \")		= " + ltrim("bob "));
	    	System.out.println("ltrim(\" bob\")		= " + ltrim(" bob"));
	    	System.out.println("");
	    	System.out.println("ltrimer('|', \"\")			= " + ltrimer('|', ""));
	    	System.out.println("ltrimer('|', \"bob|\")		= " + ltrimer('|', "bob|"));
	    	System.out.println("ltrimer('|', \"||bob\")		= " + ltrimer('|', "||bob"));
	    	System.out.println("ltrimer('|', \"||bo|b\")	= " + ltrimer('|', "||bo|b"));
	    	System.out.println("");
	    	System.out.println("strFormat(\"123456789\", \"111,111,11\", ',') = " + strFormat("123456789", "111,111,11", ','));
	    	System.out.println("");
	    	System.out.println("filter(\"<bob>\")			= " + filter("<bob>"));
	    	System.out.println("filter(\"b&o\"b\")		= " + filter("b&o\"b"));
	    	System.out.println("");
	    	System.out.println("deleteFromTail(\"123456789\", 10)	= " + deleteFromTail("123456789", 10));
	    	System.out.println("deleteFromTail(\"123456789\", 5)	= " + deleteFromTail("123456789", 5));
	    	System.out.println("");
	    	System.out.println("split(null, '')			= " + split(null, ' '));
	    	System.out.println("split(\"\", '')			= " + split("", ' '));
	    	System.out.println("split(\"a.b.c\", '.')	= " + split("a.b.c", ".")[1]);
	    	System.out.println("split(\"a..b.c\", '.')	= " + split("a..b.c", '.'));
	    	System.out.println("split(\"a:b:c\", '.')	= " + split("a:b:c", '.'));
	    	System.out.println("split(\"a\tb\nc\", null)	= " + split("a\tb\nc", ' '));
	    	System.out.println("split(\"a b c\", ' ')	= " + split("a b c", ' '));
	    	System.out.println("");
	    	System.out.println("splitPreserveAllTokens(null, '')			= " + splitPreserveAllTokens(null, ' '));
	    	System.out.println("splitPreserveAllTokens(\"\", '')			= " + splitPreserveAllTokens("", ' '));
	    	System.out.println("splitPreserveAllTokens(\"a.b.c\", '.')	= " + splitPreserveAllTokens("a.b.c", '.').length);
	    	System.out.println("splitPreserveAllTokens(\"a..b.c\", '.')	= " + splitPreserveAllTokens("a..b.c", '.'));
	    	System.out.println("splitPreserveAllTokens(\"a:b:c\", '.')	= " + splitPreserveAllTokens("a:b:c", '.'));
	    	System.out.println("splitPreserveAllTokens(\"a\tb\nc\", null)	= " + splitPreserveAllTokens("a\tb\nc", ' '));
	    	System.out.println("splitPreserveAllTokens(\"a b c\", ' ')	= " + splitPreserveAllTokens("a b c", ' '));
	    	System.out.println("splitPreserveAllTokens(\"a,b,c,\", ',')	= " + splitPreserveAllTokens("a,b,c,", ','));
	    	System.out.println("");
	    	String[] array0 = null;
	    	System.out.println("join(null, *)						= " + join(array0, ""));
	    	String[] array1 = new String[0];
	    	System.out.println("join([], *)							= " + join(array1, ""));
	    	String[] array2 = {"a", "b", "c"};
	    	System.out.println("join([\"a\", \"b\", \"c\"], \"--\")	= " + join(array2, "--"));
	    	String[] array3 = {"a", "b", "c"};
	    	System.out.println("join([\"a\", \"b\", \"c\"], null)	= " + join(array3, null));
	    	String[] array4 = {"a", "b", "c"};
	    	System.out.println("join([\"a\", \"b\", \"c\"], \"\")	= " + join(array4, ""));
	    	String[] array5 = {null, "", "a"};
	    	System.out.println("join([null, \"\", \"a\"], \",\")	= " + join(array5, ","));
	    	System.out.println("");
	    	System.out.println("upperCase(null)		= " + upperCase(null));
	    	System.out.println("upperCase(\"\")		= " + upperCase(""));
	    	System.out.println("upperCase(\"abc\")	= " + upperCase("abc"));
	    	System.out.println("");
	    	System.out.println("lowerCase(null)		= " + lowerCase(null));
	    	System.out.println("lowerCase(\"\")		= " + lowerCase(""));
	    	System.out.println("lowerCase(\"aBc\")	= " + lowerCase("aBc"));
	    	System.out.println("");
	    	System.out.println("defaultString(null)	= " + defaultString(null));
	    	System.out.println("defaultString(\"\")	= " + defaultString(""));
	    	System.out.println("defaultString(\"bat\")	= " + defaultString("bat"));
	    	System.out.println("zeroPadding(null,3)		= " + zeroPadding(null,3));
	    	System.out.println("zeroPadding(\"1\",3)	= " + zeroPadding("1",3));
	    	System.out.println("zeroPadding(\"1234\",3)	= " + zeroPadding("1234",3));
	    	System.out.println("insComma(\"123\")	= " + insComma("123"));
	    	System.out.println("insComma(\"1234\")	= " + insComma("1234"));
	    	System.out.println("insComma(\"1234567\")	= " + insComma("1234567"));
	    	System.out.println("rtrimer('|', \"\")			= " + rtrimer('|', ""));
	    	System.out.println("rtrimer('|', \"|bob\")		= " + rtrimer('|', "|bob"));
	    	System.out.println("rtrimer('|', \"bob||\")		= " + rtrimer('|', "bob||"));
	    	System.out.println("rtrimer('|', \"bo|b||\")	= " + rtrimer('|', "bo|b||"));
	    	System.out.println("trimer('|', \"\")			= " + trimer('|', ""));
	    	System.out.println("trimer('|', \"|bob|\")		= " + trimer('|', "|bob|"));
	    	System.out.println("trimer('|', \"||bob||\")		= " + trimer('|', "||bob||"));
	    	System.out.println("trimer('|', \"||bo|b||\")	= " + trimer('|', "||bo|b||"));
	    	System.out.println("charPadding(null,3,\"A\")		= " + charPadding(null,3,"A"));
	    	System.out.println("charPadding(\"1\",3,\"A\")	= " + charPadding("1",3,"A"));
	    	System.out.println("charPadding(\"1234\",3,\"A\")	= " + charPadding("1234",3,"A"));
	    	System.out.println("");
	    	System.out.println("nullToBlank(null)		= " + nullToBlank(null));
	    	System.out.println("nullToBlank(\"\")		= " + nullToBlank(""));
	    	System.out.println("nullToBlank(\" \")		= " + nullToBlank(" "));
	    	System.out.println("");
	    	System.out.println("nullToZero(null)		= " + nullToZero(null));
	    	System.out.println("nullToZero(\"\")		= " + nullToZero(""));
	    	System.out.println("nullToZero(\" \")		= " + nullToZero(" "));
	    	System.out.println("nullToZero(\"1 \")		= " + nullToZero("1 "));
	    	System.out.println("");
	    	System.out.println("setTimeDefalutVal(null)		= " + setTimeDefalutVal(null));
	    	System.out.println("setTimeDefalutVal(\"\")		= " + setTimeDefalutVal(""));
	    	System.out.println("setTimeDefalutVal(\"111\")		= " + setTimeDefalutVal("111"));
	    	ArrayList list = new ArrayList();
	    	list.add("f");
	    	list.add("a");
	    	String[] str = replaceFirstStringOnlyOnce("aabcda", list, "!");
	    	for (String str1 : str) {
	    		System.out.println("@@@@@@@" + str1);

	    	}
	    	System.out.println("@@@@@@@trimAll(　　緑町３－１０－９９)" + trimAll("　緑町３－　１０－９９　"));
	    	System.out.println("");
	    	System.out.println("###################################### StringUtilのテスト #########################################");
    	} catch(Exception e) {
    		e.printStackTrace();
    	}
    } 
 
	//ファイル存在判断 ,0は不存在,1は存在
	public static String isFileExist(String fileName){
		File dir = new File(fileName); 
    	if (dir.exists()) {
    		return "1";
    	}else{
    		return "0";
    	}
	}
	
	public static String trimAll (String param) {
		if (param != null) {
			param = param.trim(); 
			while(param.startsWith("　")) { 
				param = param.substring(1,param.length()).trim(); 
			} 
			while(param.endsWith("　")) { 
				param = param.substring(0,param.length()-1).trim(); 
			} 
		}else{
			param = "";
		}
		return param;
	}
	
	/**
	 * replacementで、replaceStringの中regexsをに入れ替わる(一つ入替のみ)
	 * @param replaceString
	 * @param regexs
	 * @param replacement
	 * @return String[]
	 * @throws Exception
	 */
	public static String[] replaceFirstStringOnlyOnce (String replaceString, ArrayList regexs, String replacement) throws Exception {
		String boforeRepalceStr = replaceString;
		String[] retArrayStr = {replaceString, SystemConstant.STRING_BLANK};
		//replacementで、replaceStringの中regexをに入れ替わる
		for (int index = 0 ; index < regexs.size(); index ++) {
			retArrayStr[0] = boforeRepalceStr.replaceFirst((String)regexs.get(index), replacement);
			
			if (!boforeRepalceStr.equals(retArrayStr[0])) {
				retArrayStr[1] = String.valueOf(index);
				break;
			}
		}
		return retArrayStr;
	}

	/**
	 * 指定桁数のランダム英数字を取得する。
	 * @param length
	 * @return　String
	 * @author ShanYi 20170411
	 */
	public static String getRandomCharAndNum(int length) {
		String val = "";
		Random random = new Random();
		boolean existNumFlag = false;
		while(!existNumFlag){
			val = "";
			for (int i = 0; i < length; i++) {
				String charOrNum = random.nextInt(2) % 2 == 0 ? "char" : "num";
				if ("char".equalsIgnoreCase(charOrNum)) {
					int choice = random.nextInt(2) % 2 == 0 ? 65 : 97;
					val += (char) (choice + random.nextInt(26));
				} else if ("num".equalsIgnoreCase(charOrNum)) {
					val += String.valueOf(random.nextInt(10));
					existNumFlag = true;
				}
			}
		}
		return val;
	}
}
