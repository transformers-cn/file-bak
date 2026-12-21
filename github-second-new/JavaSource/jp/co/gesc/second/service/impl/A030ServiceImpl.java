//Classification: GE Confidential
package jp.co.gesc.second.service.impl;

import jp.co.gesc.base.service.impl.BaseBusinessServiceImpl;
import jp.co.gesc.second.service.A030Service;
import jp.co.gesc.second.valueobject.A026VO01;
import jp.co.gesc.second.valueobject.A027VO01;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

/**
*
* File Name: A030ServiceImpl.java (ＷＥＢ申込の完了サービス実装)
*　　　　 
* Created: 2008/7/28
* Original Author: TengXiaoJun(DHC)
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date: 2009/02/24 07:46:18 $
* Last Modify $Modtime: $
* $Workfile: $
* $Revision: 1.1 $
* $Author: dhconadmin $
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2008/7/28		TengXiaoJun		新規作成
**/
public class A030ServiceImpl extends BaseBusinessServiceImpl implements A030Service {

	/** Log4jの定義 */
	private final Log logger = LogFactory.getLog(getClass());
	private String className = getClass().getName();
	
	/**
	 * 処理を初期化します
	 * @param a027vo01
	 * @return A027VO01
	 */
	public A027VO01 init(A026VO01 a026vo01, A027VO01 a027vo01) {
		logger.debug("going into " + className + ".init");
		
		//日付（yyyymmdd）を年、月、日で区切り編集
		a027vo01.setWebMouYmdDisp(this.dateFormat2(a027vo01));
		// ＷＥＢ申込時刻を返却する.<br>
		a027vo01.setWebMouHmsDisp(this.getFormatWebMouHms(a027vo01));
			
		logger.debug("going out " + className + ".init");
		
		return a027vo01;
	}			
		
	/**
	 * 日付（yyyymmdd）を年、月、日で区切り編集
	 * @param a027vo01
	 * @return String  yyyy年mm月dd日（各先頭の0は削除）
	 */
	private String dateFormat2(A027VO01 a027vo01){
		logger.debug("going into " + className + ".dateFormat2");

		String argDate = a027vo01.getWebMouYmd();
		String argYear  = "";
		String argMonth = "";
		String argDay   = "";
		String argYMD = "";
		if (argDate != null && argDate.length()>0) {
			argYear  = argDate.substring(0,4);
			argMonth = argDate.substring(4,6);
			argDay   = argDate.substring(6,8);
			
			//先頭の0を削除する
			int argYearInt = Integer.parseInt(argYear);
			argYear = Integer.toString(argYearInt);
			int argMonthInt = Integer.parseInt(argMonth);
			argMonth = Integer.toString(argMonthInt);
			int argDayInt = Integer.parseInt(argDay);
			argDay = Integer.toString(argDayInt);
			
			argYMD = argYear + "年" + argMonth + "月" + argDay + "日";
		}

		logger.debug("going out " + className + ".dateFormat2");
		
		return argYMD;
	}
	
	/**
	 * ＷＥＢ申込時刻を返却する.<br>
	 * hh時mm分
	 * @param a027vo01
	 * @return String
	 */
	private String getFormatWebMouHms(A027VO01 a027vo01){
		logger.debug("going into " + className + ".getFormatWebMouHms");
		
		String ret = "";
		String webMouHms = a027vo01.getWebMouHms();

		if (webMouHms != null && webMouHms.length() > 0) {
			ret = webMouHms.substring(0, 2) + "時" + webMouHms.substring(2, 4) + "分";
		}

		logger.debug("going out " + className + ".getFormatWebMouHms");
		
		return ret;
	}				
}