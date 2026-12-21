// Classification: GE Confidential
package jp.co.gesc.base.util;

public class HtmlUtility
{

    public HtmlUtility()
    {
    }

    public static String htmlEncode(String s)
    {
        if(s == null)
            s = "";
        StringBuffer stringbuffer = new StringBuffer(s);
        for(int i = 0; i < htmlEncChar.length; i++)
        {
            for(int j = stringbuffer.toString().indexOf(htmlEncChar[i]); j != -1; j = stringbuffer.toString().indexOf(htmlEncChar[i], j))
            {
                stringbuffer.setCharAt(j, htmlEncStr[i].charAt(0));
                stringbuffer.insert(j + 1, htmlEncStr[i].substring(1));
                j += htmlEncStr[i].length();
            }

        }

        return stringbuffer.toString();
    }

    public static String linkEncode(String s)
    {
        StringBuffer stringbuffer = new StringBuffer(s.length());
        StringBuffer stringbuffer1 = new StringBuffer();
        int i = 0;
        int j = 0;
        byte byte0 = 0;
        while(i < s.length()) 
            if(i + linkTag1.length() <= s.length() && linkTag1.equals(s.substring(i, i + linkTag1.length())))
            {
                if(byte0 != 0)
                    stringbuffer.append(s.substring(j, i));
                byte0 = 1;
                j = i;
                stringbuffer1 = new StringBuffer("<A href=\"");
                i += linkTag1.length();
            } else
            if(i + linkTag2.length() <= s.length() && linkTag2.equals(s.substring(i, i + linkTag2.length())))
            {
                if(byte0 == 0)
                    stringbuffer.append(s.substring(i, i + linkTag2.length()));
                else
                if(byte0 == 1)
                {
                    byte0 = 2;
                    stringbuffer1.append("\" addID=\"false\">");
                } else
                {
                    stringbuffer.append(s.substring(j, i));
                    stringbuffer.append(s.substring(i, i + linkTag2.length()));
                    byte0 = 0;
                    j = 0;
                    stringbuffer1 = new StringBuffer();
                }
                i += linkTag2.length();
            } else
            if(i + linkTag3.length() <= s.length() && linkTag3.equals(s.substring(i, i + linkTag3.length())))
            {
                if(byte0 == 0)
                    stringbuffer.append(s.substring(i, i + linkTag3.length()));
                else
                if(byte0 == 1)
                {
                    stringbuffer.append(s.substring(j, i));
                    stringbuffer.append(s.substring(i, i + linkTag3.length()));
                } else
                if(byte0 == 2)
                {
                    stringbuffer.append(stringbuffer1.toString());
                    stringbuffer.append("</A>");
                }
                byte0 = 0;
                j = 0;
                stringbuffer1 = new StringBuffer();
                i += linkTag3.length();
            } else
            {
                if(byte0 != 0)
                    stringbuffer1.append(s.charAt(i));
                else
                    stringbuffer.append(s.charAt(i));
                i++;
            }
        if(byte0 != 0)
            stringbuffer.append(s.substring(j, i));
        return stringbuffer.toString();
    }

    public static String encode(String s)
    {
        String s1 = getEncodeString(s, "<BR/>");
        return s1;
    }

    public static String encode(String s, String s1)
    {
        String s2 = "";
        if(s1.equals("2"))
            s2 = getEncodeString(s, "<BR/>");
        else
            s2 = getEncodeString(s, "<BR>");
        return s2;
    }

    private static String getEncodeString(String s, String s1)
    {
        String s2 = htmlEncode(s);
        String s3 = linkEncode(s2);
        StringBuffer stringbuffer = new StringBuffer(s3);
        do
        {
            int i = 0;
            i = stringbuffer.toString().indexOf("\r\n");
            if(i < 0)
                break;
            stringbuffer.replace(i, i + 2, "\n");
        } while(true);
        do
        {
            int j = 0;
            j = stringbuffer.toString().indexOf("\r");
            if(j < 0)
                break;
            stringbuffer.replace(j, j + 1, "\n");
        } while(true);
        do
        {
            int k = 0;
            k = stringbuffer.toString().indexOf("\n");
            if(k >= 0)
                stringbuffer.replace(k, k + 1, s1);
            else
                return stringbuffer.toString();
        } while(true);
    }

    static char htmlEncChar[] = {
        '&', '"', '<', '>'
    };
    static String htmlEncStr[] = {
        "&amp;", "&quot;", "&lt;", "&gt;"
    };
    static String linkTag1 = "%1";
    static String linkTag2 = "%2";
    static String linkTag3 = "%3";
    public static final String RETURN_NORMAL = "1";
    public static final String RETURN_MOIRE = "2";

}
