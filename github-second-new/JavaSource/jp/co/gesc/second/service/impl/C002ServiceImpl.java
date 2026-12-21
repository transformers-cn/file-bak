package jp.co.gesc.second.service.impl;

import java.util.List;

import jp.co.gesc.base.constant.MessageConstant;
import jp.co.gesc.base.constant.SystemConstant;
import jp.co.gesc.base.service.impl.BaseBusinessServiceImpl;
import jp.co.gesc.base.util.StringCheck;
import jp.co.gesc.base.util.StringUtil;
import jp.co.gesc.second.dao.C002Dao;
import jp.co.gesc.second.service.C002Service;
import jp.co.gesc.second.valueobject.C002VO;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
/**
*
* File Name: C002ServiceImpl.java(社員ログイン)
*　　　　 
* Created: 2008/07/17
* Original Author: Will(DHC)
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date: 
* Last Modify $Modtime: 
* $Workfile:
* $Revision: 
* $Author: 
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*　    1.0        2008/07/17   Will    　新規作成
*　    2.0        2013/01/21	   SJY     　サーバのチェックメッセジー内容表示位置調整
*-----------------------------------------------------------
**/
public class C002ServiceImpl extends BaseBusinessServiceImpl implements
		C002Service {

	/** Log4jの定義 */
	private final Log logger = LogFactory.getLog(getClass());

	
	
	private C002Dao c002dao;

	/**
	 * <p>ストアマスタの情報を取得する</p>
	 * 
	 * @param C002VO c002vo
	 * INパラメーター:
	 * ANKSTRCD				ストアコード
	 * OUT:
	 * KNJSTRNAM			ストア名(カナ)
	 * KNJSTRNAMN			ストア名(漢字)
	 * ANKHIKIUKE			引受書有無
	 * ANKTKSYMD			取消日
	 * ANKHOKOKBN			法人呼称区分
	 * ANKHOKOZGKBN			法人呼称前後区分
	 */
	public List getC002VOList(C002VO c002vo){
		return c002dao.getC002VOList(c002vo);
	}

	// ADD BY CHENXF FOR 電話申込対応  START  2009/10/12
	/**
	 * <p>ストアマスタの情報を検索する</p>
	 * 
	 * @param C002VO c002vo
	 * INパラメーター:
	 * ANKHONTENCD			本店コード
	 * KNJKENSTRNAM			ストア名（カナ）
	 * ANKKENTELNO			電話番号
	 * OUT:
	 * ANKSTRCD				ストアコード
	 * KNJSTRNAMN			ストア名(漢字)
	 */
	public List getSearchList(C002VO c002vo){
		// 開発用ログを出力
		if (logger.isDebugEnabled()) {
			logger.debug(c002vo);
		}
		List rsList = c002dao.getSearchList(c002vo);
		// 検索対象ﾃﾞｰﾀが存在しない場合は、"ERR008"のメッセージを表示する
		if (rsList.size()==0) {
			addBusinessMessage(MessageConstant.ERR008);
		}
		
		return rsList ;
	}
	/**
	 * <p>検索条件の入力チェック関数</p>
	 * 
	 * @param C002VO
	 * @return String
	 */
	public String checkInput(C002VO c002VO) {
		
		String flag = "0";
		
		if (!StringUtil.isEmpty(c002VO.getAnkHontencd())) {
			//本店コード 桁数チェック （0桁以上6桁以下入力チェック
			if (c002VO.getAnkHontencd().getBytes().length > SystemConstant.MAX_HONTENCD) {
				addBusinessMessage(MessageConstant.ERR083, new String[]{String.valueOf(SystemConstant.MAX_HONTENCD)},SystemConstant.Error_HONTENCD);
				flag = "1";
			}
			//MOD BY SUNP 20100701 FOR ストア桁数8⇒6対応   変更 START
			//本店コード半角英数字チェック
			//else if (!StringCheck.isNumberCheck(c002VO.getAnkHontencd())) {
			else if (!StringCheck.isANKAlphaNumCheck(c002VO.getAnkHontencd())) {
				//addBusinessMessage(MessageConstant.ERR044, new String[]{SystemConstant.STRMSG_HONTENCD});
				addBusinessMessage(MessageConstant.ERR095,SystemConstant.Error_HONTENCD);
				//MOD BY SUNP 20100701 FOR ストア桁数8⇒6対応   変更 END
				flag = "1";
			}
		}
		
		if (!StringUtil.isEmpty(c002VO.getKnjStrnam())){
			//検索用ストア名（カナ） 桁数チェック （0桁以上30桁以下入力チェック）
			if(c002VO.getKnjStrnam().getBytes().length > SystemConstant.MAX_KENSTRNAME) {
				addBusinessMessage(MessageConstant.ERR081, new String[]{String.valueOf(SystemConstant.MAX_KENSTRNAME)},SystemConstant.Error_KENSTORENAME);
				flag = "1";
			}
			//検索用ストア名（カナ） カナチェック
			else if (!StringCheck.isHanKanaCheck(c002VO.getKnjStrnam())) {
				addBusinessMessage(MessageConstant.ERR090, SystemConstant.Error_KENSTORENAME);
				flag = "1";
			}
		}
		
		if (!StringUtil.isEmpty(c002VO.getAnkTelno1()) && !StringUtil.isEmpty(c002VO.getAnkTelno2()) && !StringUtil.isEmpty(c002VO.getAnkTelno3())) {
			//検索用電話番号 桁数チェック （0桁以上14桁以下入力チェック
			if ((c002VO.getAnkTelno1().getBytes().length + c002VO.getAnkTelno2().getBytes().length + c002VO.getAnkTelno3().getBytes().length) > SystemConstant.MAX_ANKKENTELNO) {
				addBusinessMessage(MessageConstant.ERR083, new String[]{String.valueOf(SystemConstant.MAX_ANKKENTELNO)},SystemConstant.Error_ANKKENTELNO);
				flag = "1";
			}
		}

		//検索用電話番号 半角数字チェック
		if (!StringUtil.isEmpty(c002VO.getAnkTelno1()) || !StringUtil.isEmpty(c002VO.getAnkTelno2()) || !StringUtil.isEmpty(c002VO.getAnkTelno3())) {
			if (!StringCheck.isNumberCheck(c002VO.getAnkTelno1()) || !StringCheck.isNumberCheck(c002VO.getAnkTelno2()) || !StringCheck.isNumberCheck(c002VO.getAnkTelno3())) {
				addBusinessMessage(MessageConstant.ERR079, SystemConstant.Error_ANKKENTELNO);
				flag = "1";
			}
		}
		return flag;
		
	}
	// ADD BY CHENXF FOR 電話申込対応 END  2009/10/12
	/**
	 * @return c002dao
	 */
	public C002Dao getC002dao() {
		return c002dao;
	}

	/**
	 * @param c002dao 設定する c002dao
	 */
	public void setC002dao(C002Dao c002dao) {
		this.c002dao = c002dao;
	}

}