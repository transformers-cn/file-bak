//Classification: GE Confidential
package jp.co.gesc.second.service.impl;

import java.util.List;

import jp.co.gesc.base.constant.MessageConstant;
import jp.co.gesc.base.constant.SystemConstant;
import jp.co.gesc.base.service.impl.BaseBusinessServiceImpl;
import jp.co.gesc.base.util.DateUtil;
import jp.co.gesc.base.util.StringCheck;
import jp.co.gesc.base.util.StringUtil;
import jp.co.gesc.second.dao.A026Dao;
import jp.co.gesc.second.service.A026Service;
import jp.co.gesc.second.valueobject.A026VO01;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

/**
*
* File Name: A026ServiceImpl.java (ＷＥＢ申込(ご担当者情報確認)サービス実装)
*　　　　 
* Created: 2008/7/9
* Original Author: TengXiaoJun(DHC)
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date: 2009/11/03 22:37:28 $
* Last Modify $Modtime: $
* $Workfile: $
* $Revision: 1.2 $
* $Author: dhconadmin $
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2008/7/9		TengXiaoJun		新規作成
*	2.0		2009/9/18		WANGZHEN		電話申込（担当者情報確認）
*	3.0		2010/4/27		JiangYun		電話申込（受付日時項目追加対応）
*	4.0		2012/4/16		HUDONG			S0120006（WEB申込－取扱店担当者の追加）
*	5.0		2012/07/12		HUDONG			WEB申込-名称入力のチェック強化対応
*	6.0		2013/01/05		SunJiaYang		サーバのチェックメッセジー内容表示位置調整
*   7.0     2016/08/05      LiuChong        AutoComplete
**/
public class A026ServiceImpl extends BaseBusinessServiceImpl implements A026Service {

	/** Log4jの定義 */
	private final Log logger = LogFactory.getLog(getClass());
	private String className = getClass().getName();
	
	private A026Dao a026dao;
	
	public A026VO01 getUserInfo(A026VO01 a026vo01){
		logger.debug("going into " + className + ".getUserInfo");
		logger.debug("going out " + className + ".getUserInfo");
		return a026dao.getUserInfo(a026vo01); 
	}

	// ADD BY WANGZHEN FOR 電話申込（担当者情報確認） START
	/**
	 * <p>担当者入力情報のチェック関数</p>
	 * 
	 * @param A026VO01
	 * @return A026VO01
	 */
	public A026VO01 checkInput(A026VO01 a026vo01) {
		logger.debug("going into " + className + ".checkInput");
		String errFlag = "0";
		
		// 必須入力項目チェック
		// 取扱店担当者
		if (StringUtil.isBlank(a026vo01.getStoreUserName())) {
			// MOD BY HUDONG 20120416 FOR S0120006 START
			if (SystemConstant.ANKUKEHOU_WEB.equals(a026vo01.getAnkUkehou())) {
				// WEB申込
				addBusinessMessage(MessageConstant.ERR075,SystemConstant.Error_EIGYOUSERNAME);
			} else {
				// 電話申込
				addBusinessMessage(MessageConstant.ERR075,SystemConstant.Error_TORIASUKAIUSERNAME);
			}
			// MOD BY HUDONG 20120416 FOR S0120006 END
			errFlag = "1";
		}
		
		// 桁数チェック
		if ("0".equals(errFlag)) {
			// 取引店担当者―全角12文字以内
			if (a026vo01.getStoreUserName().getBytes().length > SystemConstant.MAX_TORIASUKAIUSERNAME) {
				// MOD BY HUDONG 20120416 FOR S0120006 START
				if (SystemConstant.ANKUKEHOU_WEB.equals(a026vo01.getAnkUkehou())) {
					// WEB申込
					addBusinessMessage(MessageConstant.ERR077, new String[]{String.valueOf(SystemConstant.MAX_TORIASUKAIUSERNAME / 2)},SystemConstant.Error_EIGYOUSERNAME);
				} else {
					// 電話申込
					addBusinessMessage(MessageConstant.ERR077, new String[]{String.valueOf(SystemConstant.MAX_TORIASUKAIUSERNAME / 2)},SystemConstant.Error_TORIASUKAIUSERNAME);
				}
				// MOD BY HUDONG 20120416 FOR S0120006 END
				errFlag = "1";
			}
		}
		
		// 入力格式チェック
		if ("0".equals(errFlag)) {
			// 取引店担当者―全角
			// MOD BY HUDONG 20120416 FOR S0120006 START
			//String message = "";
			String type = "";
			if (SystemConstant.ANKUKEHOU_WEB.equals(a026vo01.getAnkUkehou())) {
				// WEB申込
				//message = SystemConstant.STRMSG_EIGYOUSERNAME;
				type = SystemConstant.Error_EIGYOUSERNAME;
			} else {
				// 電話申込
				//message = SystemConstant.STRMSG_TORIASUKAIUSERNAME;
				type = SystemConstant.Error_TORIASUKAIUSERNAME;
			}
			if (!StringCheck.isANKCheck2(a026vo01.getStoreUserName())) {
				addBusinessMessage(MessageConstant.ERR075, type);
				errFlag = "1";
			}
			/* else{
				int ret = PcToAcosUtility.isUseable(a026vo01.getStoreUserName(), message);
				if (ret >= 0 ) {
					addBusinessMessage(MessageConstant.ERR017, new String[]{message, a026vo01.getStoreUserName().substring(ret, ret + 1)});
					errFlag = "1";
				}			
			}
			*/
			// MOD BY HUDONG 20120416 FOR S0120006 END
		}
		
		//ADD JIANGYUN 申込受付時間チェック　2010/04/15 START
		//申込受付時間チェック		
			if (StringUtil.isBlank(StringUtil.nullToBlank(a026vo01.getUkeMonth()))
				&& StringUtil.isBlank(StringUtil.nullToBlank(a026vo01.getUkeDay()))
				&& StringUtil.isBlank(StringUtil.nullToBlank(a026vo01.getUkeHour()))
				&& StringUtil.isBlank(StringUtil.nullToBlank(a026vo01.getUkeMinute()))) {// 月、日、時、分全部NULLの場合、チェックを実施しません。
		} else {
			//数字チェック
			if (!StringCheck.isNumberCheck(a026vo01.getUkeYear().trim())
					||!StringCheck.isNumberCheck(a026vo01.getUkeMonth().trim())
					||!StringCheck.isNumberCheck(a026vo01.getUkeDay().trim())
					||! StringCheck.isNumberCheck(a026vo01.getUkeHour().trim())
					||! StringCheck.isNumberCheck(a026vo01.getUkeMinute().trim())) {
				addBusinessMessage(MessageConstant.ERR079,SystemConstant.Error_UKETUKEYMDHHMM);
				errFlag = "1";
				a026vo01.setErrFlag(errFlag);
				logger.debug("going out " + className + ".checkInput");
				return a026vo01;
			}
			//日付妥当性チェック
			String strYYYY = a026vo01.getUkeYear().trim();
			String strMM = StringUtil.zeroPadding(a026vo01.getUkeMonth().trim(), 2);
			String strDD = StringUtil.zeroPadding(a026vo01.getUkeDay().trim(), 2);

			String strHH = StringUtil.zeroPadding(a026vo01.getUkeHour().trim(), 2);
			String strMit = StringUtil.zeroPadding(a026vo01.getUkeMinute().trim(), 2);

			String strUKEYmd = strYYYY + strMM + strDD;
			String strUKEHm = strHH + strMit;
			if (!StringCheck.isDateCheck(strUKEYmd)
					|| !StringCheck.isTimeCheck(strUKEHm)) {
				addBusinessMessage(MessageConstant.ERR086,SystemConstant.Error_UKETUKEYMDHHMM);
				errFlag = "1";
			} else {
			
				// ADD BY HUDONG 20120712 FOR S0120012 START
				String strUKEYmdhms = strUKEYmd + strUKEHm + "00";
				// 社内用で受付方法を選択し、受付時間を入力する際、未来日を入力したら、エラーとする
				if(Long.parseLong(strUKEYmdhms) > Long.parseLong(DateUtil.getNowTime())) {
					addBusinessMessage(MessageConstant.ERR087,SystemConstant.Error_UKETUKEYMDHHMM);
					errFlag = "1";
				}
				// ADD BY HUDONG 20120712 FOR S0120012 END
			}
			a026vo01.setUkeYear(strYYYY);
			a026vo01.setUkeMonth(strMM);
			a026vo01.setUkeDay(strDD);
			a026vo01.setUkeHour(strHH);
			a026vo01.setUkeMinute(strMit);
					
		}
			//	ADD JIANGYUN 申込受付時間チェック　2010/04/15 END
			
		// 様式チェック
		if("0".equals(errFlag)){
			//テーブル利用可能の場合
			if(a026vo01.getTableFlag()==1){
				a026vo01.setAnkyoshinoFlag(checkRadio(a026vo01).getAnkyoshinoFlag());
			}
			
			if (SystemConstant.ANKUKEHOU_WEB.equals(a026vo01.getAnkUkehou())){
				//WEB申込
			}else{
				//電話申込
				if(a026vo01.getAnkyoshinoFlag()=="2"||a026vo01.getAnkyoshinoFlag()=="3"){
					addBusinessMessage(MessageConstant.ERR072);
					errFlag = "1";
				}
			}
		}
		
		a026vo01.setErrFlag(errFlag);
		logger.debug("going out " + className + ".checkInput");
		return a026vo01;
	}
	
	// ADD BY WANGZHEN FOR 電話申込（担当者情報確認） END
	
	// ADD BY JiMinglu FOR S0120024 (様式による申し込み時のエラーチェック追加) START
	public A026VO01 checkRadio(A026VO01 a026vo01){
		logger.debug("going into " + className + ".checkRadio");
		
		A026VO01 a026vo01_Ankyoshino = new A026VO01();
			
		a026vo01_Ankyoshino = a026dao.getAnkyoshion(a026vo01);
		
		String list[] = new String[10];
		list[0]=a026vo01_Ankyoshino.getAnkyoshino1();
		list[1]=a026vo01_Ankyoshino.getAnkyoshino2();
		list[2]=a026vo01_Ankyoshino.getAnkyoshino3();
		list[3]=a026vo01_Ankyoshino.getAnkyoshino4();
		list[4]=a026vo01_Ankyoshino.getAnkyoshino5();
		list[5]=a026vo01_Ankyoshino.getAnkyoshino6();
		list[6]=a026vo01_Ankyoshino.getAnkyoshino7();
		list[7]=a026vo01_Ankyoshino.getAnkyoshino8();
		list[8]=a026vo01_Ankyoshino.getAnkyoshino9();
		list[9]=a026vo01_Ankyoshino.getAnkyoshino10();
		boolean ANKYOSHINO_701 = false;
		boolean ANKYOSHINO_504 = false;
		
		for(int i=0;i<10;i++){
			if(SystemConstant.ANKYOSHINO_701.equals(list[i])){
				ANKYOSHINO_701 = true;
			}else if(SystemConstant.ANKYOSHINO_504.equals(list[i])){
				ANKYOSHINO_504 = true;
			}
		}
		
		if(ANKYOSHINO_701){
			if(!ANKYOSHINO_504){
				// ビジネスローンが禁止の場合
				a026vo01_Ankyoshino.setAnkyoshinoFlag("1");
			}
		}else{
			if(ANKYOSHINO_504){
				// リースが禁止の場合
				a026vo01_Ankyoshino.setAnkyoshinoFlag("2");
			}else{
				// リースとビジネスローンが禁止の場合
				a026vo01_Ankyoshino.setAnkyoshinoFlag("3");
			}
		}
		logger.debug("going out " + className + ".checkRadio");
		return a026vo01_Ankyoshino;
	}
	// ADD BY JiMinglu FOR S0120024 (様式による申し込み時のエラーチェック追加) END
	
	//　2016/08/05 add by LiuChong for AutoComplete Start
	public List getAutoComList(String storeCode) {
		logger.debug("going into " + className + ".getAutoComList");
		A026VO01 searchCondition = new A026VO01();

		//セッションから取得されたストアコード
		searchCondition.setStoreCode(storeCode);

		//オートコンプリート情報を検索しだす。
		List autoComList = a026dao.getAutoComList(searchCondition);
		logger.debug("going out " + className + ".getAutoComList");
		return autoComList;
	}
	
	public List getAutoComListSales(String storeCode,String hontenCode) {
		logger.debug("going into " + className + ".getAutoComListSales");
		A026VO01 searchCondition = new A026VO01();

		//セッションから取得されたストアコード
		searchCondition.setStoreCode(storeCode);

		//セッションから取得されたストアコード
		searchCondition.setHontenCode(hontenCode);

		//オートコンプリート情報を検索しだす。
		List autoComListSales = a026dao.getAutoComListSales(searchCondition);
		logger.debug("going out " + className + ".getAutoComListSales");
		return autoComListSales;
	}
	//　2016/08/05 add by LiuChong for AutoComplete End

	public A026Dao getA026dao() {
		return a026dao;
	}

	public void setA026dao(A026Dao a026dao) {
		this.a026dao = a026dao;
	}		 
}