//Classification: GE Confidential
package jp.co.gesc.second.dao;

/**
*
* File Name: OtsukaCampaignDao (開封履歴作成Daoインタフェース)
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
public interface OtsukaCampaignDao {

	public int insertUn1m051(String mailOpenURL,String mailOpenPra1, String mailOpenPra2,  String clientIPAddress);
}