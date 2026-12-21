//Classification: GE Confidential
package jp.co.gesc.second.dao.impl;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import jp.co.gesc.second.dao.CheckOtsukaDataSendToESBDao;
import jp.co.gesc.second.valueobject.ErrorLogVo;
import jp.co.gesc.second.valueobject.GetDataFromOtsukaVo;
import jp.co.gesc.second.valueobject.SalesISRAdminMailInfoVO;
import jp.co.gesc.second.valueobject.SendOtsukaVo;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.orm.ibatis.support.SqlMapClientDaoSupport;
/**
*
* File Name: CheckOtsukaDataSendToESBDaoImpl.java (大塚側へ受信結果を返信する)
*　　　　 
* Created: 2013/03/12
* Original Author: Pang DeYong(DHC)
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date: 2009/11/03 22:44:35 $
* Last Modify $Modtime: $
* $Workfile: $
* $Revision: 1.2 $
* $Author: dhconadmin $
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2013/03/12		Pang DeYong		新規作成
*	2.0		2013/06/07		Jiangmq			SBK:0009900023 既存申込チェック
**/
public class CheckOtsukaDataSendToESBDaoImpl extends SqlMapClientDaoSupport implements CheckOtsukaDataSendToESBDao {

	/** Log4jの定義 */
	private final Log logger = LogFactory.getLog(getClass());
	
	/**
	 * 
	 * @param iraiNo
	 * @return
	 */
	public List getOtsukaRequestByIraiNo(String iraiNo) {
		logger.debug("CheckOtsukaDataSendToESBDaoImpl.getOtsukaRequestByIraiNo()--begin");
		Map<String, String> param = new HashMap<String, String>();
		param.put("iraino", iraiNo);
		List result = getSqlMapClientTemplate().queryForList("getOtsukaRequestByIraiNo" , param);
		
		logger.debug("CheckOtsukaDataSendToESBDaoImpl.getOtsukaRequestByIraiNo()--end");
		return result;
	}
	
	/**
	 * 
	 * @param zipcd
	 * @return
	 */
	public int countZipList(String zipcd) {
		logger.debug("CheckOtsukaDataSendToESBDaoImpl.countZipList()--begin");
		Map<String, String> param = new HashMap<String, String>();
		param.put("ankZip", zipcd);
		int result = (Integer) getSqlMapClientTemplate().queryForObject("countZipList" , param);
		
		logger.debug("CheckOtsukaDataSendToESBDaoImpl.countZipList()--end");
		return result;
	}
	
	/**
	 * 
	 * @param vo
	 * @return
	 */
	public int updateOtsukaFlag(GetDataFromOtsukaVo vo) {
		logger.debug("CheckOtsukaDataSendToESBDaoImpl.updateOtsukaFlag()--begin");
		int result = (Integer) getSqlMapClientTemplate().update("updateOtsukaFlag" , vo);
		
		logger.debug("CheckOtsukaDataSendToESBDaoImpl.updateOtsukaFlag()--end");
		return result;
	}
	//ADD BY WANGSHUAI 2013/03/28 FOR 与信依頼データＥＳＢ送信処理 START
	/**
	 * 
	 * @param vo
	 * @return
	 */
	public int updateOtsukaSendEsbFLG(GetDataFromOtsukaVo vo) {
		logger.debug("CheckOtsukaDataSendToESBDaoImpl.updateOtsukaSendEsbFLG()--begin");
		int result = (Integer) getSqlMapClientTemplate().update("updateOtsukaSendEsbFLG" , vo);
		
		logger.debug("CheckOtsukaDataSendToESBDaoImpl.updateOtsukaSendEsbFLG()--end");
		return result;
	}
	
	/**
	 * 
	 * @param vo
	 * @return
	 */
	public void insertIntoErrorLogSql(ErrorLogVo vo) {
		logger.debug("CheckOtsukaDataSendToESBDaoImpl.insertIntoErrorLogSql()--begin");
		getSqlMapClientTemplate().insert("insertIntoErrorLogSql", vo);
		
		logger.debug("CheckOtsukaDataSendToESBDaoImpl.insertIntoErrorLogSql()--end");
	}
	
	
	/**
	 * 
	 * @param vo
	 * @return
	 */
	public SalesISRAdminMailInfoVO getSalesISRMailAddr(SalesISRAdminMailInfoVO vo) {
		logger.debug("CheckOtsukaDataSendToESBDaoImpl.getSalesISRMailAddr()--begin");
		
		SalesISRAdminMailInfoVO retVo =  (SalesISRAdminMailInfoVO) getSqlMapClientTemplate().queryForObject("getSalesISRMailAddrByStoreCd", vo);
		
		logger.debug("CheckOtsukaDataSendToESBDaoImpl.getSalesISRMailAddr()--end");
		return retVo;
	}
	//ADD BY WANGSHUAI 2013/03/28 FOR 与信依頼データＥＳＢ送信処理 END

	/**
	 * @param sendOtsukaVo
	 */
	public void insertIntoOtsukaResult(SendOtsukaVo sendOtsukaVo) {
		logger.debug("CheckOtsukaDataSendToESBDaoImpl.insertIntoOtsukaResult()--begin");
		
		getSqlMapClientTemplate().insert("insertIntoOtsukaResult", sendOtsukaVo);
		
		logger.debug("CheckOtsukaDataSendToESBDaoImpl.insertIntoOtsukaResult()--end");
	}
	
	/**
	 * 
	 * @param sendOtsukaVo
	 */
	public void updateSendinfostatus(SendOtsukaVo sendOtsukaVo) {
		logger.debug("CheckOtsukaDataSendToESBDaoImpl.updateSendinfostatus()--begin");
		
		getSqlMapClientTemplate().update("updateSendinfostatus", sendOtsukaVo);
		
		logger.debug("CheckOtsukaDataSendToESBDaoImpl.updateSendinfostatus()--end");
	}
	
	/**
	 * 
	 * @param sendOtsukaVo
	 */
	public void updateRecinfostatus(SendOtsukaVo sendOtsukaVo) {
		logger.debug("CheckOtsukaDataSendToESBDaoImpl.updateRecinfostatus()--begin");
		
		getSqlMapClientTemplate().update("updateRecinfostatus", sendOtsukaVo);
		
		logger.debug("CheckOtsukaDataSendToESBDaoImpl.updateRecinfostatus()--end");
	}

	//ADD 2013/06/07 Jiangmq SBK:0009900023 既存申込チェック Start
	/**
	 * ITO既存申込チェック
	 * @param sendOtsukaVo
	 */
	public List isExistInITO(GetDataFromOtsukaVo vo) {
		logger.debug("CheckOtsukaDataSendToESBDaoImpl.isExistInITO()--begin");
		
		List retList = getSqlMapClientTemplate().queryForList("isExistInITOSql", vo);
		
		if (retList == null) {
			retList = new ArrayList();
		}
		
		logger.debug("CheckOtsukaDataSendToESBDaoImpl.isExistInITO()--end");
		return retList;
	}
	//ADD 2013/06/07 Jiangmq SBK:0009900023 既存申込チェック End
}