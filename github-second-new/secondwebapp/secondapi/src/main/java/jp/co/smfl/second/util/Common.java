package jp.co.smfl.second.util;

import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import jp.co.smfl.base.service.SystemInfoService;
import jp.co.smfl.base.util.StringUtil;
import jp.co.smfl.second.constant.APIConstant;
import jp.co.smfl.second.dto.StoreDto;

public class Common {

	// mod 20190129 by wangwm 統合対応 Start
    //private static String INTERAL_USER_USERID_REX="^[A-Z0-9]{5}$";
    private static String INTERAL_USER_USERID_REX="^[0-9]{6}$";
    // mod 20190129 by wangwm 統合対応 End
	// mod 20190610 by liuali 統合対応 Start
//  private static String INTERAL_USER_SSO_REX="^[0-9]{9}$";
    private static String INTERAL_USER_OKT_REX="^w[0-9]{6}$";
	// mod 20190610 by liuali 統合対応 End
    private static String EXTERAL_USER_USERID_REX="^[A-Z]{6}[A-Z0-9]{3}$";
    // add 20190129 by wangwm 統合対応 Start
    private static String EXTERAL_USER_USERID16_REX="^[A-Z0-9]{16}$";
    // add 20190129 by wangwm 統合対応 End
    private static final String DATE_FORMAT = "yyyyMMdd";
    private static String PASSWORD_REX="^(?![0-9]+$)(?![a-zA-Z]+$)[0-9A-Za-z]{8,12}$";
    // add 20200428 by LD パスワード変更の入力チェックの修正 統合対応 Start
    private static String PASSWORD_REX_LENGTH = "^[a-zA-Z0-9]{8,12}$";
    private static String PASSWORD_REX_FORMAT_LETTER = "^([a-zA-Z]+$)";
    private static String PASSWORD_REX_FORMAT_NUMBER = "^([0-9]+$)";
    // add 20200428 by LD パスワード変更の入力チェックの修正 統合対応 End

    private static final String KEINAME_HANKANA
    = " !\"#$%&'()*+,-./0123456789:;<=>?"
    + "@[\\]^_`"
    + "{|}~｡｢｣､"
    + "ｦｧｨｩｪｫｬｭｮｯｰｱｲｳｴｵｶｷｸｹｺｻｼｽｾｿﾀﾁﾂﾃﾄﾅﾆﾇﾈﾉ"
    + "ﾊﾋﾌﾍﾎﾏﾐﾑﾒﾓﾔﾕﾖﾗﾘﾙﾚﾛﾜﾝﾞﾟ";

    public static String userType(String userId) {

        //Pattern smflcregex = Pattern.compile("^[0-9]{9}$");
        //Matcher smflcmatcher = smflcregex.matcher(userId);

        //Pattern storeregex = Pattern.compile("^[A-Z]{6}[0-9]{3}$");
        //Matcher storematcher = storeregex.matcher(userId);
    	
    	if (userId.contains("@")) {
    		return APIConstant.API_USER_TYPE_EXTERNAL;//社外
    	}

        Pattern regex = Pattern.compile(EXTERAL_USER_USERID_REX);
        Matcher matcher = regex.matcher(userId);
        // mod 20190129 by wangwm 統合対応 Start
        Pattern regex16 = Pattern.compile(EXTERAL_USER_USERID16_REX);
        Matcher matcher16 = regex16.matcher(userId);
//      if (matcher.matches()) {
        if (matcher.matches() || matcher16.matches()) {
            return APIConstant.API_USER_TYPE_EXTERNAL;//社外
        }
        // mod 20190129 by wangwm 統合対応 End

        regex = Pattern.compile(INTERAL_USER_USERID_REX);
        matcher = regex.matcher(userId);
        if (matcher.matches()) {
            return APIConstant.API_USER_TYPE_INTERNAL;//社内社員
        }

        // mod 20190610 by liuali 統合対応 Start
//      regex = Pattern.compile(INTERAL_USER_SSO_REX);
        regex = Pattern.compile(INTERAL_USER_OKT_REX);
        // mod 20190610 by liuali 統合対応 End
        matcher = regex.matcher(userId);
        if (matcher.matches()) {
            return APIConstant.API_USER_TYPE_INTERNAL;//社内SSO
        }

         return "00";

    }

    // add 20200428 by LD パスワード変更の入力チェックの修正 Start
    public static boolean checkPassWordLenght(String passWord) {

        Pattern regex = Pattern.compile(PASSWORD_REX_LENGTH);
        Matcher matcher = regex.matcher(passWord);
        return matcher.matches();
    }
    public static boolean checkPassWordFormatLetter(String passWord) {

        Pattern regex = Pattern.compile(PASSWORD_REX_FORMAT_LETTER);
        Matcher matcher = regex.matcher(passWord);
        return matcher.matches();
    }
    public static boolean checkPassWordFormatNumber(String passWord) {

        Pattern regex = Pattern.compile(PASSWORD_REX_FORMAT_NUMBER);
        Matcher matcher = regex.matcher(passWord);
        return matcher.matches();
    }
    // add 20200428 by LD パスワード変更の入力チェックの修正 End
    public static boolean checkPassword(String password) {

        Pattern regex = Pattern.compile(PASSWORD_REX);
        Matcher matcher = regex.matcher(password);
        return matcher.matches();

    }

    public static boolean isRightKeiNam(String s) {

        StringBuffer stringbuffer = new StringBuffer(s);
        boolean flag = true;

        int charPosition = 0;
        for (int i = 0; i < stringbuffer.length(); i++) {
            charPosition = KEINAME_HANKANA.indexOf(stringbuffer.charAt(i));
            if ( charPosition < 0 ) {
                flag = false;
                break;
            }
        }

        return flag;
    }

    public static String createPassCode() {
        String[] beforeShuffle = new String[] {
                "2", "3", "4", "5", "6", "7","8", "9",
                "A", "B", "C", "D", "E", "F", "G",
                "H", "I", "J", "K", "L", "M", "N",
                     "P", "Q", "R", "S", "T", "U",
                "V","W", "X", "Y", "Z"};

         List list = Arrays.asList(beforeShuffle);
         Collections.shuffle(list);
         StringBuilder sb = new StringBuilder();
         for (int i = 0; i < list.size(); i++) {
             sb.append(list.get(i));
         }
         String afterShuffle = sb.toString();
         String result = afterShuffle.substring(0, 6);
        return result;
    }

    public static String createUUID(){
        String uuid = UUID.randomUUID().toString();
        return uuid.replaceAll("-", "");
    }

    public static void main(String[] args){
        System.out.println(userType("SSGXXGAAA"));
    }


    public static StoreDto setStoreLeaseLoan(StoreDto store){
        String styles = store.getStyleNo01()+","+
                store.getStyleNo02()+","+
                store.getStyleNo03()+","+
                store.getStyleNo04()+","+
                store.getStyleNo05()+","+
                store.getStyleNo06()+","+
                store.getStyleNo07()+","+
                store.getStyleNo08()+","+
                store.getStyleNo09()+","+
                store.getStyleNo10();

       String[] styleArr = StringUtil.split(styles, ",");
       for (String style:styleArr) {
    	   //mod 20190129 by wangwm 統合対応 Start
    	  //if (APIConstant.API_APP_STYLE_LEASE.equals(style))
    	   if ("1".equals(style))
               store.setLeaseFlag("1");
    	   //if (APIConstant.API_APP_STYLE_LOAN.equals(style))
    	   //store.setLoanFlag("1");
           //if (APIConstant.API_APP_STYLE_NOBEFLAG.equals(style))
    	   if ("2".equals(style))
               store.setNobeFlag("1");
    	   //if (APIConstant.API_APP_STYLE_TATEFLAG.equals(style))
    	   if ("3".equals(style))
               store.setTateFlag("1");
           // mod 20190129 by wangwm 統合対応 End
       }

       if (!"1".equals(store.getLeaseFlag()))
           store.setLeaseFlag("0");
       // mod 20190129 by wangwm 統合対応 Start
       //if (!"1".equals(store.getLoanFlag()))
       //store.setLoanFlag("0");
       if (!"1".equals(store.getNobeFlag()))
           store.setNobeFlag("0");
       if (!"1".equals(store.getTateFlag()))
           store.setTateFlag("0");
       // mod 20190129 by wangwm 統合対応 End

       store.setStyleNo01(null);
       store.setStyleNo02(null);
       store.setStyleNo03(null);
       store.setStyleNo04(null);
       store.setStyleNo05(null);
       store.setStyleNo06(null);
       store.setStyleNo07(null);
       store.setStyleNo08(null);
       store.setStyleNo09(null);
       store.setStyleNo10(null);

       return store;
    }

    public static String concatString(String first,String middle,String last) {
        String tempMid = (middle==null?"":middle);

        if (StringUtil.isBlank(first)) {
            if (StringUtil.isBlank(last)) {
                return "";
            }else {
                return last;
            }
        }else {
            if (StringUtil.isBlank(last)) {
                return first;
            }else {
                return first+tempMid+last;
            }
        }
    }
    
    public static String maskName(String name) {
		if (StringUtil.isBlank(name))return name;
		if (name.length() == 1)	return name;
		String newName = "";
		for (int i = 0; i < name.length(); i++) {
			if (i % 2 == 0) {
				newName = newName + name.charAt(i);
			} else {
				newName = newName + "■";
			}
		}
		return newName;
    }
    
    public static String getFirstName(String fullName) {
    		String rtnStr = "";
    		int index;
    		// 「申込者氏名漢字」の前後スペースは、削除する。
    		fullName = fullName.replace("　", " ").trim();
    		index = fullName.indexOf(" ");

    		// スペースある場合
    		if (index > 0) {
    			// スペース（全角、半角）の前まで取得し、 申込者の姓を編集
    			rtnStr = fullName.substring(0, index);
    		} else {
    			// 先頭から文字数が偶数の場合 先頭から文字数÷２の文字数を取得し、申込者の姓を編集
    			rtnStr = fullName;
    		}
    		return rtnStr;
    	}
    /**
	 * サービス有効性チェック
	 * @return true:有効／false:無効
	 * @throws Exception
	 */
	public static boolean isBelongRunTime (SystemInfoService systemInfoService) throws Exception {
		Boolean isBelongFlg = false;
		SimpleDateFormat format = new SimpleDateFormat(DATE_FORMAT);
		Date time = new Date();
		String timeStr = format.format(time);
		Calendar date = Calendar.getInstance();
		date.setTime(time);
		if (date.get(Calendar.HOUR_OF_DAY) >= 22) {
			isBelongFlg = false;
		} else {
			//mod 20191106 by LD 統合対応 Start
			//if (date.get(Calendar.DAY_OF_WEEK)==1 || date.get(Calendar.DAY_OF_WEEK)==7) {
			if (date.get(Calendar.DAY_OF_WEEK)==0 || date.get(Calendar.DAY_OF_WEEK)==6) {	
			//mod 20191106 by LD 統合対応 End
				isBelongFlg = false;
			}else{
				Boolean isHolidayDateFlg = systemInfoService.isHolidayDate(timeStr);
				if (!isHolidayDateFlg) {
					isBelongFlg = true;
				}else {
					isBelongFlg = false;
				}
			}
		}
		return isBelongFlg;
	} 
    
    
}
