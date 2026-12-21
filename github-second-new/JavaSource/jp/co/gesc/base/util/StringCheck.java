//Classification: GE Confidential
package jp.co.gesc.base.util;

import java.util.GregorianCalendar;

// Referenced classes of package jp.co.gesc.base.util:
//            StringControl

public class StringCheck
{
	/** 全角カナチェック用文字. */
	private static final String ZENKANA
			= "　！”＃＄％＆’（）＊＋，－．／：；＜＝＞？＠［￥］＾＿｀｛｜｝～。「」、・"
			+ "ヲァィゥェォャュョッーアイウエオカキクケコサシスセソタチツテトナニヌネノ"
			+"ハヒフヘホマミムメモヤユヨラリルレロワン゛゜ガギグゲゴザジズゼゾダヂヅデドバビブベボパピプペポヴ";
	/** 半角カナチェック用文字. */
	private static final String HANKANA
			= " !\"#$%&'()*+,-./0123456789:;<=>?"
			+ "@ABCDEFGHIJKLMNOPQRSTUVWXYZ[\\]^_`"
			+ "abcdefghijklmnopqrstuvwxyz{|}~｡｢｣､･"
			+ "ｦｧｨｩｪｫｬｭｮｯｰｱｲｳｴｵｶｷｸｹｺｻｼｽｾｿﾀﾁﾂﾃﾄﾅﾆﾇﾈﾉ"
			+ "ﾊﾋﾌﾍﾎﾏﾐﾑﾒﾓﾔﾕﾖﾗﾘﾙﾚﾛﾜﾝﾞﾟ";

    public StringCheck()
    {
    }

    public static boolean isANKAlphaNumCheck(String s)
    {
        try
        {
            if(!isANKCheck(s))
                return false;
            byte abyte0[] = s.getBytes("Windows-31J");
            for(int i = 0; i < abyte0.length; i++)
                if((48 > abyte0[i] || abyte0[i] > 57) && (65 > abyte0[i] || abyte0[i] > 90) && (97 > abyte0[i] || abyte0[i] > 122) && abyte0[i] != 45)
                    return false;

            return true;
        }
        catch(Exception exception)
        {
            return false;
        }
    }

    public static boolean isANKCheck(String s)
    {
        try
        {
            int i = s.length();
            int j = s.getBytes("Windows-31J").length;
            return i == j;
        }
        catch(Exception exception)
        {
            return false;
        }
    }
	/**
	 * 全て2バイト文字かチェックする (改行無視)
	 * */
	public static boolean isANKCheck2(String s){
		if(s.equals("")){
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

        if (strLength == bytes.length) {
            return true;
        } else {
            return false;
        }
	}
    public static boolean isDateCheck(String s)
    {
        try
        {
            boolean flag = false;
            boolean flag1 = false;
            boolean flag2 = false;
            if(s.substring(0, 4).trim().equals(""))
            {
                int j = Integer.parseInt(s.substring(4, 6));
                if(j < 1)
                    return false;
                if(j > 12)
                    return false;
                int l = Integer.parseInt(s.substring(6, 8));
                if(l < 1)
                    return false;
                if(j == 2 && l > 29)
                    return false;
                if((j == 4 || j == 6 || j == 9 || j == 11) && l > 30)
                    return false;
                if((j == 1 || j == 3 || j == 5 || j == 7 || j == 8 || j == 10 || j == 12) && l > 31)
                    return false;
            } else
            {
                int i = Integer.parseInt(s.substring(0, 4));
                int k = Integer.parseInt(s.substring(4, 6)) - 1;
                int i1 = Integer.parseInt(s.substring(6, 8));
                GregorianCalendar gregoriancalendar = new GregorianCalendar();
                gregoriancalendar.setLenient(false);
                gregoriancalendar.set(i, k, i1);
                java.util.Date date = gregoriancalendar.getTime();
            }
            return true;
        }
        catch(IllegalArgumentException illegalargumentexception)
        {
            return false;
        }
        catch(Exception exception)
        {
            return false;
        }
    }

    public static boolean isDateCheck(String s, String s1, String s2)
    {
        try
        {
            boolean flag = false;
            boolean flag1 = false;
            boolean flag2 = false;
            String s3 = s + s1 + s2;
            if(s1.trim().equals(""))
                return false;
            if(s2.trim().equals(""))
                return false;
            if(s.trim().equals(""))
            {
                int j = Integer.parseInt(s1);
                if(j < 1)
                    return false;
                if(j > 12)
                    return false;
                int l = Integer.parseInt(s3.substring(6, 8));
                if(l < 1)
                    return false;
                if(j == 2 && l > 29)
                    return false;
                if((j == 4 || j == 6 || j == 9 || j == 11) && l > 30)
                    return false;
                if((j == 1 || j == 3 || j == 5 || j == 7 || j == 8 || j == 10 || j == 12) && l > 31)
                    return false;
            } else
            {
                int i = Integer.parseInt(s);
                int k = Integer.parseInt(s1) - 1;
                int i1 = Integer.parseInt(s2);
                GregorianCalendar gregoriancalendar = new GregorianCalendar();
                gregoriancalendar.setLenient(false);
                gregoriancalendar.set(i, k, i1);
                java.util.Date date = gregoriancalendar.getTime();
            }
            return true;
        }
        catch(IllegalArgumentException illegalargumentexception)
        {
            return false;
        }
        catch(Exception exception)
        {
            return false;
        }
    }

    public static boolean isNumberCheck(String s)
    {
        try
        {
            Double double1 = new Double(s);
            int i = s.indexOf(46, 0);
            int j = s.indexOf(43, 0);
            int k = s.indexOf(45, 0);
            return i == -1 && j == -1 && k == -1;
        }
        catch(NumberFormatException numberformatexception)
        {
            return false;
        }
    }

    public static boolean isNumberCheck(String s, boolean flag)
    {
        Integer integer;
        try
        {
            integer = new Integer(s);
        }
        catch(NumberFormatException numberformatexception)
        {
            return false;
        }
        return true;
    }

    public static boolean isDecimalCheck(String s)
    {
        try
        {
            Double double1 = new Double(s);
            int i = s.indexOf(43, 0);
            int j = s.indexOf(45, 0);
            return i == -1 && j == -1;
        }
        catch(NumberFormatException numberformatexception)
        {
            return false;
        }
    }

    public static boolean isDecimalNumberCheck(String s)
    {
        try
        {
            if(s.length() > 1 && (s.substring(0, 1).equals(".") || s.substring(0, 2).equals("+.") || s.substring(0, 2).equals("-.") || s.substring(s.length() - 1, s.length()).equals(".")))
            {
                return false;
            } else
            {
                Double double1 = new Double(s);
                return true;
            }
        }
        catch(NumberFormatException numberformatexception)
        {
            return false;
        }
    }

    public static boolean isNumberCompare(String s, String s1)
    {
        if(s.equals("") || s1.equals(""))
            return false;
        int i = Integer.parseInt(s);
        int j = Integer.parseInt(s1);
        return i < j;
    }

    public static boolean isTimeCompare(String s, String s1)
    {
        if(s.equals("") || s1.equals(""))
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

    public static boolean isMailAddr(String s)
    {
        String s1 = "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ-@._/?+";
        if(s.equals(""))
            return false;
        boolean flag = false;
        for(int i = 0; i < s.length(); i++)
        {
            char c = s.charAt(i);
            int k = s1.indexOf(c, 0);
            if(k == -1)
                return false;
        }

        int j = s.indexOf(64, 0);
        if(j == -1)
            return false;
        if(j == 0)
            return false;
        if(j == s.length() - 1)
            return false;
        j = s.indexOf(64, j + 1);
        return j == -1;
    }

    public static boolean isInPutCheck(String s)
    {
        try
        {
            return !StringControl.ntrim(s).equals("");
        }
        catch(IllegalArgumentException illegalargumentexception)
        {
            return false;
        }
        catch(Exception exception)
        {
            return false;
        }
    }

    public static boolean isInPutCheck(String s, String s1)
    {
        try
        {
            if(StringControl.ntrim(s).equals(""))
                return false;
            return !StringControl.ntrim(s1).equals("");
        }
        catch(IllegalArgumentException illegalargumentexception)
        {
            return false;
        }
        catch(Exception exception)
        {
            return false;
        }
    }

    public static boolean isInPutCheck(String s, String s1, String s2)
    {
        try
        {
            if(StringControl.ntrim(s).equals(""))
                return false;
            if(StringControl.ntrim(s1).equals(""))
                return false;
            return !StringControl.ntrim(s2).equals("");
        }
        catch(IllegalArgumentException illegalargumentexception)
        {
            return false;
        }
        catch(Exception exception)
        {
            return false;
        }
    }

    public static boolean isLenCheck(String s, int i)
    {
        try
        {
            return s.length() <= i;
        }
        catch(IllegalArgumentException illegalargumentexception)
        {
            return false;
        }
        catch(Exception exception)
        {
            return false;
        }
    }

    public static boolean isKanaChecker(String s)
    {
        StringBuffer stringbuffer = new StringBuffer(s);
        for(int i = 0; i < stringbuffer.length(); i++)
        {
            char c = stringbuffer.charAt(i);
            if(Character.UnicodeBlock.of(c) != Character.UnicodeBlock.KATAKANA && c != ' ' && c != '\u3000')
                return false;
        }

        return true;
    }
	/**
	 * 全角カナ文字チェック.<br>
	 * 全角で、カタカナ、空文字列は合格。
	 * それ以外はエラーとスローする。
	 * @param s      チェックする文字列
	 * @return 　　　　　   チェック結果
	 */
	public static boolean isZenKanaCheck(String s) {
		return isKanaCheck(s,ZENKANA);
	}
	/**
	 * 半角カナ文字チェック.<br>
	 * 半角で、カタカナ、アルファベット（大小文字）、数字、空文字列は合格。
	 * それ以外はエラーとする。
	 * @param s      チェックする文字列
	 * @return 　　　　　   チェック結果
	 */
	public static boolean isHanKanaCheck(String s) {
		return isKanaCheck(s,HANKANA);
	}
	/**
	 * カナ（全角と半角）文字チェック.<br>
	 * 全角と半角のカタカナ、アルファベット（大小文字）、数字、空文字列は合格。
	 * それ以外はエラーとする。
	 * @param s      チェックする文字列
	 * @return 　　　　　   チェック結果
	 */
	public static boolean isKanaCheck(String s) {
		return isKanaCheck(s,ZENKANA+HANKANA);
	}
	private static boolean isKanaCheck(String s,String kana) {

		StringBuffer stringbuffer = new StringBuffer(s);
		boolean flag = true;
		
		int charPosition = 0;
		for (int i = 0; i < stringbuffer.length(); i++) {
			charPosition = kana.indexOf(stringbuffer.charAt(i));
			if ( charPosition < 0 ) {
				flag = false;
				break;
			}
		}
		
		return flag;
	}
     public static boolean isTimeCheck(String s)
    {
        try
        {
            int i = -1;
            int j = -1;
            if(s.length() == 3)
            {
                i = Integer.parseInt(s.substring(0, 1));
                j = Integer.parseInt(s.substring(1, 3));
            } else
            if(s.length() == 4)
            {
                i = Integer.parseInt(s.substring(0, 2));
                j = Integer.parseInt(s.substring(2, 4));
            }
            if(i < 0 || i > 23)
                return false;
            return j >= 0 && j <= 59;
        }
        catch(IllegalArgumentException illegalargumentexception)
        {
            return false;
        }
        catch(Exception exception)
        {
            return false;
        }
    }
}
