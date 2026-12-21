//Classification: GE Confidential
package jp.co.gesc.second.dao.impl;

import jp.co.gesc.second.dao.OtsukaCampaignDao;
import jp.co.gesc.second.valueobject.UN1M051VO01;

import org.springframework.orm.ibatis.support.SqlMapClientDaoSupport;
/**
*
* File Name: OtsukaCampaignDaoImpl (開封履歴作成Dao実装)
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
public class OtsukaCampaignDaoImpl  extends SqlMapClientDaoSupport implements OtsukaCampaignDao {

	@Override
	public int insertUn1m051(String mailOpenURL,String mailOpenPra1, String mailOpenPra2,  String clientIPAddress) {
		UN1M051VO01 vo = new UN1M051VO01();
		vo.setMailOpenURL(mailOpenURL);
		vo.setMailOpenPra1(mailOpenPra1);
		vo.setMailOpenPra2(mailOpenPra2);
		vo.setClientIPAddress(clientIPAddress);
		return getSqlMapClientTemplate().update("insertUn1m051", vo);
	}
}