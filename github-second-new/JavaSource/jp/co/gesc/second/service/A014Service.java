package jp.co.gesc.second.service;
import java.util.List;
import jp.co.gesc.second.valueobject.A014VO;

/**
*Classification: GE Confidential
* File Name: A014Service.java (担当者照会サービスインタフェース)
*　　　　 
* Created: 2008/7/8
* Original Author: Sun Yao(DHC)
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
*	1.0		2008/7/8		Sun Yao		新規作成
**/
public interface A014Service {

	//担当者情報照会 
	public List getSerachList(A014VO a014vo);
	
	/**
	 * セットメセッジ
	 */ 
	public void setMessage(String err);
	
	/**
	 * セットメセッジ
	 */ 	
	public void setMessage(String messageID, String replaceValue[]);

	public List getSerachListA(A014VO a014vo);
	
	// 20170303 Add by ShanYi for S+アカウント一覧EXCELの作成 start
	/**
	 * EXCEL作成
	 * @param hontenCd 本店コード
	 */
	public void createExcel(String hontenCd);
	// 20170303 Add by ShanYi for S+アカウント一覧EXCELの作成 end
}