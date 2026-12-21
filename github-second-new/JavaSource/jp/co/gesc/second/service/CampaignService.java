//Classification: GE Confidential
package jp.co.gesc.second.service;

import java.util.List;

import jp.co.gesc.second.valueobject.UN1M053VO;
import jp.co.gesc.second.valueobject.UN1M054VO;
import jp.co.gesc.second.valueobject.UN1M056VO;

/**
*
* File Name: CampaignService (アクセス履歴作成＆特別キャンペーンのご案内画面サービスインタフェース)
*　　　　 
* Created: 2015/11/02
* Original Author: taihui
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date: 2015/11/02 22:42:29 $
* Last Modify $Modtime: $
* $Workfile: $
* $Revision: 1.0 $
* $Author: dhconadmin $
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2015/11/02		   taihui		新規作成
**/
public interface CampaignService {		
	
	public void init();
	public int insertUn1m052(String accessUrl, String accessPra1, String accessPra2, String clientIPAddress, String clientBrowser);
	
	/**
	 * 料率特別対応申込履歴
	 * @param un1m053VO
	 * @return
	 */
	public int insertUn1m053(UN1M053VO un1m053VO);
	
	public List getStoreByAplNo(String aplNo);
	
	/**
	 * Marketing連絡先を取得
	 * @return
	 */
	public List getEmailFromUn1m054();
	
	/**
	 * Marketing連絡先を取得
	 * @param un1m054vo MailType
	 * @return
	 */
	public List getEmailByMailType(UN1M054VO un1m054vo);
	
	/**
	 * 画面レイアウトを取得する
	 * @param htmlCls(画面区分)
	 * @return
	 */
	public List getHtmlBody(String htmlCls);

	/**
	 * 画面で入力した「管理番号」よりITO DBからISR担当者と売上担当者のメールアドレスを取得する。
	 * @param aplNo
	 * @return
	 */
	public List getMailFromITO(String aplNo);
	
	public int insertUn1m053FromCampaign009(UN1M053VO un1m053VO);
	
	public List getTalkStateDisp(UN1M053VO un1m053VO);
	
	/**
	 * リース計算便利シート
	 * @param un1m056VO
	 * @return
	 */
	public int insertUn1m056(UN1M056VO un1m056VO);
	
	public int insertIntoUn1m053(UN1M053VO un1m053VO);
	
	public String getUn1m053(UN1M053VO un1m053VO);
}