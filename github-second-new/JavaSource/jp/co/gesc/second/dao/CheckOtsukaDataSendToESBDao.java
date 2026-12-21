//Classification: GE Confidential
package jp.co.gesc.second.dao;

import java.util.List;

import jp.co.gesc.second.valueobject.ErrorLogVo;
import jp.co.gesc.second.valueobject.GetDataFromOtsukaVo;
import jp.co.gesc.second.valueobject.SalesISRAdminMailInfoVO;
import jp.co.gesc.second.valueobject.SendOtsukaVo;

/**
*
* File Name: CheckOtsukaDataSendToESBDao.java (大塚側へ受信結果を返信する)
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2013/03/12		Pang DeYong		新規作成
*	2.0		2013/06/07		Jiangmq			SBK:0009900023 既存申込チェック
**/
public interface CheckOtsukaDataSendToESBDao {
	
	/**
	 * 
	 * @param iraiNo
	 * @return
	 */
	public List getOtsukaRequestByIraiNo(String iraiNo);
	
	/**
	 * 
	 * @param zipcd
	 * @return
	 */
	public int countZipList(String zipcd);
	
	/**
	 * 
	 * @param vo
	 * @return
	 */
	public int updateOtsukaFlag(GetDataFromOtsukaVo vo);
	//ADD BY WANGSHUAI 2013/03/28 FOR 与信依頼データＥＳＢ送信処理 START
	/**
	 * 
	 * @param vo
	 * @return
	 */
	public int updateOtsukaSendEsbFLG(GetDataFromOtsukaVo vo);
	
	/**
	 * 
	 * @param vo
	 * @return
	 */
	public void insertIntoErrorLogSql(ErrorLogVo vo);
	
	/**
	 * 
	 * @param vo
	 * @return
	 */
	public SalesISRAdminMailInfoVO getSalesISRMailAddr(SalesISRAdminMailInfoVO vo);
	//ADD BY WANGSHUAI 2013/03/28 FOR 与信依頼データＥＳＢ送信処理 END
	
	/**
	 * @param sendOtsukaVo
	 */
	public void insertIntoOtsukaResult(SendOtsukaVo sendOtsukaVo);
	
	/**
	 * 
	 * @param sendOtsukaVo
	 */
	public void updateSendinfostatus(SendOtsukaVo sendOtsukaVo);
	
	/**
	 * 
	 * @param sendOtsukaVo
	 */
	public void updateRecinfostatus(SendOtsukaVo sendOtsukaVo);
	
	//ADD 2013/06/07 Jiangmq SBK:0009900023 既存申込チェック Start
	/**
	 * ITO既存申込チェック
	 * @param sendOtsukaVo
	 */
	public List isExistInITO(GetDataFromOtsukaVo vo);
	//ADD 2013/06/07 Jiangmq SBK:0009900023 既存申込チェック End
}