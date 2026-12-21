//Classification: GE Confidential
package jp.co.gesc.second.service.impl;

import jp.co.gesc.base.service.impl.BaseBusinessServiceImpl;
import jp.co.gesc.second.dao.OtsukaCampaignDao;
import jp.co.gesc.second.service.OtsukaCampaignService;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

/**
*
* File Name: OtsukaCampaignServiceImpl (開封履歴作成サービス実装)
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
public class OtsukaCampaignServiceImpl extends BaseBusinessServiceImpl implements OtsukaCampaignService {

	private final Log logger = LogFactory.getLog(getClass());
	private String className = getClass().getName();	
	
	private OtsukaCampaignDao otsukacampaigndao;
	
	public OtsukaCampaignDao getOtsukaCampaignDao() {
		return otsukacampaigndao;
	}


	public void setOtsukaCampaignDao(OtsukaCampaignDao otsukacampaigndao) {
		this.otsukacampaigndao = otsukacampaigndao;
	}
	
	/**
	 * 処理を初期化します
	 * @param searchKey
	 */
	@Override
	public int insertUn1m051(String mailOpenURL,String mailOpenPra1, String mailOpenPra2,  String clientIPAddress) {
		logger.debug("going into " + className + ".init");
		
		int insCnt = otsukacampaigndao.insertUn1m051(mailOpenURL, mailOpenPra1, mailOpenPra2, clientIPAddress);
		
		logger.debug("going out " + className + ".init");
		
		return insCnt;
	}


	@Override
	public void init() {
		System.out.print("success");
	}
}