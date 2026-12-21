//Classification: GE Confidential
package jp.co.gesc.second.service;

/**
*
* File Name: OtsukaCampaignService (開封履歴作成サービスインタフェース)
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
public interface OtsukaCampaignService {		
	
	public void init();
	public int insertUn1m051(String mailOpenURL,String mailOpenPra1, String mailOpenPra2,  String clientIPAddress);
}