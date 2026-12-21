//Classification: GE Confidential
package jp.co.gesc.second.service.impl;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import jp.co.gesc.base.constant.MessageConstant;
import jp.co.gesc.base.constant.SystemConstant;
import jp.co.gesc.base.service.impl.BaseBusinessServiceImpl;
import jp.co.gesc.base.util.HtmlUtility;
import jp.co.gesc.base.util.StringCheck;
import jp.co.gesc.base.valueobject.CTSVO;
import jp.co.gesc.second.dao.A02602Dao;
import jp.co.gesc.second.service.A02602Service;
import jp.co.gesc.second.valueobject.A026VO01;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

/**
*
* File Name: A02602ServiceImpl.java (お問い合わせ窓口)
*　　　　 
* Created: 2012/9/7
* Original Author: CuiShunlin(DHC)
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
*	1.0		2008/7/15		CuiShunlin		新規作成
*	2.0		2015/06/30		Jiangmq 		seocnd+000アカウント無視
**/
public class A02602ServiceImpl extends BaseBusinessServiceImpl implements
		A02602Service {

	/** Log4jの定義 */
	private final Log logger = LogFactory.getLog(getClass());

	private String className = getClass().getName();

	
	private A02602Dao a02602dao;


	public A02602Dao getA02602dao() {
		return a02602dao;
	}

	public void setA02602dao(A02602Dao a02602dao) {
		this.a02602dao = a02602dao;
	}

	/**
	 * <p>
	 * 案件担当者名によって登録済担当者情報を取得する
	 * </p>
	 * 
	 * @param storeCode ストアCD
	 * @param userName 案件担当者名
	 * @return List
	 */
	// mod 2015/06/30 Jiangmq for second+000アカウント無視
	public List getStoreUserMailsList(String storeCode, String userName, String ankacars) {
		logger.debug("going into " + className + ".getStoreUserMailsList");
		A026VO01 searchCondition = new A026VO01();

		//セッションから取得されたストアコード
		searchCondition.setStoreCode(storeCode);
		
		//案件担当者名
		searchCondition.setUserName(userName);

		// ADD 2015/06/30 Jiangmq for second+000アカウント無視 Start
		// second+flg
		searchCondition.setAnkacars(ankacars);
		// ADD 2015/06/30 Jiangmq for second+000アカウント無視 End
		//担当者情報を検索しだす。
		List storeUserList = a02602dao.getStoreUserMailsList(searchCondition);
		if(storeUserList == null || storeUserList.size() == 0){
			addBusinessMessage(MessageConstant.ERR008);
		}

		logger.debug("going out " + className + ".getStoreUserMailsList");
		return storeUserList;
	}
	
}