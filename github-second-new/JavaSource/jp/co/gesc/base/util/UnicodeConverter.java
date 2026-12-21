//Classification: GE Confidential
package jp.co.gesc.base.util;

/**
*
* File Name: UtlElementConverterForNayose.java (Unicode code converting)
*　　　　 
* Created: 2013/01/30
* Original Author: SUNJIAYANG(DHC)
* 
* Classification: GE Confidential
*-----------------------------------------------------------
*　Version       When                 Who                     Why
*-----------------------------------------------------------
*	1.0		    2013/01/30			SUNJIAYANG(DHC)    　	新規作成
**/

/***********************************************************

* 文字化け対処

************************************************************/
public class UnicodeConverter {
	//エンコーディング名
	
    //MS932
    public static final String MS932_ENCODING_NAME = "MS932";
    //CP943C
    public static final String CP943C_ENCODING_NAME = "CP943C";
    //EUC-JP
    public static final String EUCJP_ENCODING_NAME = "EUC_JP";
	//IBM-943C
	public static final String IBM943C_ENCODING_NAME = "IBM-943C";

    private final static String THIS_CLASS = "UnicodeConverter";



    /******************************************************
     * 文字化け対処
     *
     * @param 対象文字列
     * @param 置き換え文字列
     * @return  結果文字列
     *******************************************************/
    public static String toEncodedString(String target, String dstEnc) {
    
	if (target == null || target.equals("")) {
	    return "";
	}

	String dstEncUpper = dstEnc.toUpperCase();
	
	return convertString(target, dstEncUpper);
    }

    /******************************************************
     * 内部変換エンジン
     *
     * @param String 対象文字列
     * @param String 置き換え文字列
     * @return String 結果文字列
     *******************************************************/
    private static String convertString(String target, String dstEnc) {
	
	if (target == null || target.equals("")) {
	    return "";
	}
	
	StringBuffer sb = new StringBuffer(target);
	int inStrlen = sb.length();
	char[] chr = new char[inStrlen];
	sb.getChars(0, inStrlen, chr, 0);
	
	for (int i = 0; i < inStrlen; i++ ) {

	    // '～' [MS932_ENCODING_NAME: 0xff5e EUC: 0x301c CP943C:0x301c]
	    if (chr[i] == 0x301C || chr[i] == 0xFF5E) {
		if (dstEnc.equals(EUCJP_ENCODING_NAME)) {
		    sb.setCharAt(i, (char)0x301C);
		}
		else if (dstEnc.equals(MS932_ENCODING_NAME)) {
		    sb.setCharAt(i, (char)0xFF5E);
		}
		else if (dstEnc.equals(CP943C_ENCODING_NAME)) {
		    sb.setCharAt(i, (char)0x301C);
		}
		else {
		    ;
		}
	    }
	    
	    // '￢' [MS932: 0x00AC EUC: 0xFFE2 CP943C:0x00AC]
	    else if (chr[i] == 0x00AC || chr[i] == 0xFFE2) {
		if (dstEnc.equals(EUCJP_ENCODING_NAME)) {
		    sb.setCharAt(i, (char)0xFFE2);
		}
		else if (dstEnc.equals(MS932_ENCODING_NAME)) {
		    sb.setCharAt(i, (char)0x00AC);
		}
		else if (dstEnc.equals(CP943C_ENCODING_NAME)) {
		    sb.setCharAt(i, (char)0x00AC);
		}
		else {
		    ;
		}
	    }
	    
	    // '∥' [MS932: 0x2225 EUC: 0x2016 CP943C:0x2016]
	    else if (chr[i] == 0x2016 || chr[i] == 0x2225) {
		if (dstEnc.equals(EUCJP_ENCODING_NAME)) {
		    sb.setCharAt(i, (char)0x2016);
		}
		else if (dstEnc.equals(MS932_ENCODING_NAME)) {
		    sb.setCharAt(i, (char)0x2225);
		}
		else if (dstEnc.equals(CP943C_ENCODING_NAME)) {
		    sb.setCharAt(i, (char)0x2016);
		}
		else {
		    ;
		}
	    }

	    // '－' [MS932: 0xFF0D EUC: 0x2212 CP943C: 0x2212]
	    else if (chr[i] == 0x2212 || chr[i] == 0xFF0D) {
		if (dstEnc.equals(EUCJP_ENCODING_NAME)) {
		    sb.setCharAt(i, (char)0x2212);
		}
		else if (dstEnc.equals(MS932_ENCODING_NAME)) {
		    sb.setCharAt(i, (char)0xFF0D);
		}
		else if (dstEnc.equals(CP943C_ENCODING_NAME)) {
		    sb.setCharAt(i, (char)0x2212);
		}
		else {
		    ;
		}
		
	    }
	    // '￡' [MS932: 0x00A3 EUC: 0xFFE1 CP943C: 0x00A3]
	    else if (chr[i] == 0x00A3 || chr[i] == 0xFFE1) {
		if (dstEnc.equals(EUCJP_ENCODING_NAME)) {
		    sb.setCharAt(i, (char)0xFFE1);
		}
		else if (dstEnc.equals(MS932_ENCODING_NAME)) {
		    sb.setCharAt(i, (char)0x00A3);
		}
		else if (dstEnc.equals(CP943C_ENCODING_NAME)) {
		    sb.setCharAt(i, (char)0x00A3);
		}
		else {
		    ;
		}
	    }

	    // '￠' [MS932: 0x00A2 EUC: 0xFFE0 CP943C:0x00A2]
	    else if (chr[i] == 0x00A2 || chr[i] == 0xFFE0) {
		if (dstEnc.equals(EUCJP_ENCODING_NAME)) {
		    sb.setCharAt(i, (char)0xFFE0);
		}
		else if (dstEnc.equals(MS932_ENCODING_NAME)) {
		    sb.setCharAt(i, (char)0x00A2);
		}
		else if (dstEnc.equals(CP943C_ENCODING_NAME)) {
		    sb.setCharAt(i, (char)0x00A2);
		}
	    }

	    // '―' [MS932: 0x2015 EUC: 0x2014 CP943C:0x2014]
	    else if (chr[i] == 0x2015 || chr[i] == 0x2014) {
		if (dstEnc.equals(EUCJP_ENCODING_NAME)) {
		    sb.setCharAt(i, (char)0x2014);
		}
		else if (dstEnc.equals(MS932_ENCODING_NAME)) {
		    sb.setCharAt(i, (char)0x2015);
		}
		else if (dstEnc.equals(CP943C_ENCODING_NAME)) {
		    sb.setCharAt(i, (char)0x2014);
		}
	    }
	    // '￤' [MS932: 0xFFE4 EUC: - CP943C:00A6 CP943C:0x00A6]
	    else if (chr[i] == 0xFFE4 || chr[i] == 0x00A6) {
		if (dstEnc.equals(EUCJP_ENCODING_NAME)) {
		    ;
		}
		else if (dstEnc.equals(MS932_ENCODING_NAME)) {
		    sb.setCharAt(i, (char)0xFFE4);
		}
		else if (dstEnc.equals(CP943C_ENCODING_NAME)) {
		    sb.setCharAt(i, (char)0x00A6);
		}
	    }
	    else {
		;
	    }
	    
	}
	return sb.toString();
    }

}
