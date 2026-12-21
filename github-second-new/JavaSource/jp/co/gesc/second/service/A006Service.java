package jp.co.gesc.second.service;

import java.util.List;

import jp.co.gesc.base.valueobject.BaseCTSVO;
import jp.co.gesc.second.valueobject.A006VO;
import jp.co.gesc.second.valueobject.UpdateDateVO;

/**
*
* File Name: A006Service.java (契約内容照会サービスインタフェース)
*　　　　 
* Created: 2008/7/8
* Original Author: AiHui(DHC)
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date: 2009/02/24 07:45:59 $
* Last Modify $Modtime: $
* $Workfile: $
* $Revision: 1.1 $
* $Author: dhconadmin $
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2008/7/8		AiHui		新規作成
*	2.0		2013/6/21		SunJiaYang	S0130002 本店集計
*	3.0		2013/11/25		JiangHaoRan	 GU_OPTION
*	4.0		2014/10/23		Jiangmq		light second 既契約API
**/
public interface A006Service {
	/**
	 * <p>検索条件により、一覧検索</p>
	 * 
	 * @param a006VO
	 * @param mode
	 * @return List
	 */
	//MOD 2014/10/23 Jiangmq For 既契約API
	public List getSerachList(A006VO a006VO, String mode) throws Exception;		
	
	/**
	 * エラーメッセージを出力
	 * 
	 * @param errMsg　エラーメッセージ
	 */
	public void setMessage(String errMsg);
	
	/**
	 * @param dataBean
	 * @return 0/1 正常/エァー 
	 * @throws Exception
	 */
	public String checkErrorInput(A006VO dataBean) throws Exception;
	
	/**
	 * 変えてグループを数えます
	 * @param selectCollection 
	 * @return BaseCTSVO[]
	 */
	public BaseCTSVO[] convertSelectCollection(BaseCTSVO[] selectCollection);
	
	// ADD BY SUNJIAYANG FOR S013002 本店集計　2013/06/21 start
	/**
	 * <p>本店集計）検索条件により、一覧検索</p>
	 * 
	 * @param a006VO
	 * @return List
	 */
	public List getSearchShiten(A006VO a006vo);
	// ADD BY SUNJIAYANG FOR S013002 本店集計　2013/06/21 end
	
	// ADD BY JIANGHAORAN FOR GU_OPTION 2013/11/25 start
	/**
	 * 解約したい契約を取得する
	 * 
	 * @param a006VO
	 * @return List
	 */
	public List getKaiyaku(A006VO a006VO) throws Exception;
	// ADD BY JIANGHAORAN FOR GU_OPTION 2013/11/25 end
	
	//ADD 2014/10/23 Jiangmq For 既契約API Start
	public int getDate(String ankKanym);
	
	public String getSouteiZandaka(A006VO a006VO, UpdateDateVO updateDateVO);
	
	public  String convertName(String strName);
	//ADD 2014/10/23 Jiangmq For 既契約API End
}