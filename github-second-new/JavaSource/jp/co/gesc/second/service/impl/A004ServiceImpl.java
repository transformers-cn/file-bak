package jp.co.gesc.second.service.impl;

import java.util.List;

import jp.co.gesc.base.service.impl.BaseBusinessServiceImpl;
import jp.co.gesc.second.dao.A004Dao;
import jp.co.gesc.second.service.A004Service;
import jp.co.gesc.second.valueobject.A004VO;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

/**
*
* File Name: A004ServiceImpl.java (初期情報入力)
*　　　　 
* Created: 2008/7/15
* Original Author: WangJiaQiang(DHC)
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
*	1.0		2008/7/15		WangJiaQiang		新規作成
*	2.0		2011/08/02		HUDONG		SBK[0008200016]SECOND 　パスワードセキュリティー指摘事項対応
*	3.0		2012/06/28		HUDONG		A004問題の調査用
*	4.0		2014/11/12		SunJiaYang	アカウント管理の簡素化
**/
public class A004ServiceImpl extends BaseBusinessServiceImpl implements A004Service {
	
	/** Log4jの定義 */
	private final Log logger = LogFactory.getLog(getClass());
	
	private A004Dao sedA004dao;


	public A004Dao getSedA004dao() {
		return sedA004dao;
	}


	public void setSedA004dao(A004Dao sedA004dao) {
		this.sedA004dao = sedA004dao;
	}
	
	/**
	 * ユーザ情報の更新
	 */
	public void updateA004VO(A004VO sedA004VO) {
		logger.info("**** A004ServiceImpl---->updateA004VO Start!");
		logger.info("**** A004ServiceImpl(updateA004VO)---->A004DaoImpl(updateA004VO)");
		int flg = sedA004dao.updateA004VO(sedA004VO);
		
		if (flg == 0) {
			logger.info("**** ユーザ情報の更新のメッセージ ====> この対象は既にほかのユーザーに更新されました。");
			addBusinessMessage("この対象は既にほかのユーザーに更新されました。");
			
		}
		
		logger.info("**** A004ServiceImpl---->updateA004VO End!");
	}
	
	/**
	 * 同意期日の更新
	 * @param sedA004VO
	 */
	public void updateAgreeDate(A004VO sedA004VO) {
		
		this.sedA004dao.updateAgreeDate(sedA004VO);
		
	}

	// ADD BY HUDONG FOR SBK[0008200016] START
	//パスワード履歴を取得
	public A004VO getPWDHistories(A004VO sedA004VO) {
		logger.info("**** A004ServiceImpl(getPWDHistories)---->A004DaoImpl(getPWDHistories)");
		return sedA004dao.getPWDHistories(sedA004VO);	
	}
	// ADD BY HUDONG FOR SBK[0008200016] END
	
	// Add by SunJiaYang for アカウント管理の簡素化 2014/11/12 Start
	public List getANKEmail(A004VO sedA004VO){
		logger.info("**** A004ServiceImpl(getPWDHistories)---->A004DaoImpl(getANKEmail)");
		
		return sedA004dao.getANKEmail(sedA004VO);	
	}
	
	public int updateAnkUserPwdInitFlg(A004VO sedA004VO){
		logger.info("**** A004ServiceImpl(getPWDHistories)---->A004DaoImpl(getANKEmail)");
		
		return sedA004dao.updateAnkUserPwdInitFlg(sedA004VO);	
	}
	// Add by SunJiaYang for アカウント管理の簡素化 2014/11/12 End
}
