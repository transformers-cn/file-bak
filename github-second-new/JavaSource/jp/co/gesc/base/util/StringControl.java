//Classification: GE Confidential
package jp.co.gesc.base.util;

import java.math.BigDecimal;
import java.util.*;


public class StringControl
{

    public StringControl()
    {
    }

    public static String ntrim(String s)
    {
        try
        {
            return s.trim();
        }
        catch(Exception exception)
        {
            return "";
        }
    }

    public static String setRightPadFormat(int i, String s, String s1)
    {
        String s2 = new String();
        if(i <= s.length())
            return s;
        s2 = s;
        int j = i - s.length();
        for(int k = 0; k < j; k++)
            s2 = s2 + s1;

        return s2;
    }

    public static String setRightPadFormat2(int i, String s, String s1)
    {
        String s2 = new String();
        if(i <= s.length())
            return s;
        s2 = s;
        int j = i - s.getBytes().length;
        for(int k = 0; k < j; k++)
            s2 = s2 + s1;

        return s2;
    }

    public static String setLeftPadFormat(int i, String s, String s1)
    {
        String s2 = new String();
        if(i <= s.length())
            return s;
        s2 = s;
        int j = i - s.length();
        for(int k = 0; k < j; k++)
            s2 = s1 + s2;

        return s2;
    }

    public static String setStringAddition(int i, String s, int j, String s1)
    {
        String s2 = new String();
        if(!StringCheck.isNumberCheck(s))
            return s;
        if(!StringCheck.isNumberCheck(s1))
        {
            return s1;
        } else
        {
            int k = Integer.parseInt(s);
            int l = Integer.parseInt(s1);
            int i1 = k + l;
            String s3 = Long.toString(i1);
            return s3;
        }
    }

    public static String setStringSubtraction(int i, String s, int j, String s1)
    {
        String s2 = new String();
        if(!StringCheck.isNumberCheck(s))
            return s;
        if(!StringCheck.isNumberCheck(s1))
        {
            return s1;
        } else
        {
            int k = Integer.parseInt(s);
            int l = Integer.parseInt(s1);
            long l1 = k - l;
            String s3 = Long.toString(l1);
            return s3;
        }
    }

    public static void hashTrim(HashMap hashmap)
    {
        HashMap hashmap1 = new HashMap();
        Set set = hashmap.keySet();
        if(set != null)
        {
            String s;
            String s1;
            for(Iterator iterator = set.iterator(); iterator.hasNext(); hashmap1.put(s, s1))
            {
                s = (String)iterator.next();
                s1 = hashmap.get(s).toString().trim();
            }

        }
        hashmap = hashmap1;
    }

    public static String getKaiBirth(String s, String s1, String s2, String s3)
    {
        int ai[] = {
            8, 10, 13, 16, 19, 22, 25, 28, 31, 34, 
            38, 43, 48, 53, 58, 63, 68, 71
        };
        int i = 0;
        int j = 0;
        int k = 0;
        if(s1 == null || s1.equals(""))
        {
            if(s == null || s.equals(""))
                i = Calendar.getInstance().get(1);
            else
            if((new Integer(s.trim())).intValue() > 18)
            {
                i = Calendar.getInstance().get(1);
            } else
            {
                i = ai[(new Integer(s.trim())).intValue() - 1];
                i = Calendar.getInstance().get(1) - i;
            }
        } else
        {
            i = (new Integer(s1.trim())).intValue();
        }
        if(s2 == null || s2.equals(""))
            j = Calendar.getInstance().get(2) + 1;
        else
            j = (new Integer(s2.trim())).intValue();
        if(s3 == null || s3.equals(""))
            k = Calendar.getInstance().get(5);
        else
            k = (new Integer(s3.trim())).intValue();
        return (new Integer(i)).toString() + setLeftPadFormat(2, (new Integer(j)).toString(), "0") + setLeftPadFormat(2, (new Integer(k)).toString(), "0");
    }

    public static String getTels(String s, int i)
    {
        int j = 0;
        int k = 0;
        k = s.indexOf("-", 0);
        if(k == -1)
            return s;
        String s1 = s.substring(0, k);
        j = k + 1;
        k = s.indexOf("-", j);
        if(k == -1)
            return s;
        String s2 = s.substring(j, k);
        j = k + 1;
        String s3 = s.substring(j, s.length());
        if(i == 0)
            return s1;
        if(i == 1)
            return s2;
        if(i == 2)
            return s3;
        else
            return s;
    }

    public static String getTels(String s, String s1, String s2)
    {
        if((s + s1 + s2).trim().equals(""))
            return "";
        else
            return s + "-" + s1 + "-" + s2;
    }

    public static String getMailAddrs(String s, int i)
    {
        int j = 0;
        j = s.indexOf("@", 0);
        if(j == -1)
            return s;
        String s1 = s.substring(0, j);
        String s2 = s.substring(j, s.length());
        if(i == 0)
            return s1;
        if(i == 1)
            return s2;
        else
            return s;
    }

    public static String getHiduke(String s, String s1, String s2)
    {
        String s3 = "";
        s3 = setLeftPadFormat(4, s, " ");
        s3 = s3 + setLeftPadFormat(2, s1, "0");
        s3 = s3 + setLeftPadFormat(2, s2, "0");
        return s3;
    }

    public static String moveSlash(String s)
    {
        String s1 = "";
        String s2 = "";
        String s3 = "";
        if(s.equals(""))
            return s;
        s1 = s.substring(0, 4);
        s2 = s.substring(4, 6);
        s3 = s.substring(6, 8);
        if(s1.trim().length() != 0)
            return s1 + "/" + s2 + "/" + s3;
        else
            return s2 + "/" + s3;
    }

    public static String moveSlash(String s, int i)
    {
        String s1 = "";
        String s4 = "";
        String s7 = "";
        if(s.equals(""))
            return s;
        if(i == 8)
        {
            String s2 = s.substring(0, 4);
            String s5 = s.substring(4, 6);
            String s8 = s.substring(6, 8);
            return s2 + "/" + s5 + "/" + s8;
        }
        if(i == 6)
        {
            String s3 = s.substring(0, 4);
            String s6 = s.substring(4, 6);
            return s3 + "/" + s6;
        } else
        {
            return s;
        }
    }

    public static String removeSlash(String s)
    {
        String s1 = new String();
        if(s.equals(""))
            return s;
        for(int i = 0; i < s.length(); i++)
            if(!s.substring(i, i + 1).equals("/"))
                s1 = s1 + s.substring(i, i + 1);

        return s1;
    }

    public static String roundDecimal(String s, int i)
    {
        if(s == null || s.equals(""))
        {
            return s;
        } else
        {
            BigDecimal bigdecimal = (new BigDecimal(s)).setScale(i, 4);
            return bigdecimal.toString();
        }
    }

    public static String getHostName(String s)
    {
        String s1 = s;
        try
        {
            s1 = s.substring(0, s.indexOf(":", 0));
        }
        catch(Exception exception) { }
        return s1;
    }

    public static String roundDownDecimal(String s, int i)
    {
        if(s == null || s.equals(""))
        {
            return s;
        } else
        {
            BigDecimal bigdecimal = (new BigDecimal(s)).setScale(i, 1);
            return bigdecimal.toString();
        }
    }
}
