//Classification: GE Confidential
package jp.co.gesc.second.service.impl;

import java.util.List;

import jp.co.gesc.base.service.impl.BaseBusinessServiceImpl;
import jp.co.gesc.second.dao.CampaignDao;
import jp.co.gesc.second.service.CampaignService;
import jp.co.gesc.second.valueobject.UN1M053VO;
import jp.co.gesc.second.valueobject.UN1M054VO;
import jp.co.gesc.second.valueobject.UN1M056VO;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

/**
*
* File Name: CampaignServiceImpl (アクセス履歴作成＆特別キャンペーンのご案内画面サービス実装)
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
public class CampaignServiceImpl extends BaseBusinessServiceImpl implements CampaignService {

	private final Log logger = LogFactory.getLog(getClass());
	private String className = getClass().getName();	
	
	private CampaignDao campaigndao;
	
	public CampaignDao getCampaignDao() {
		return campaigndao;
	}


	public void setCampaignDao(CampaignDao campaigndao) {
		this.campaigndao = campaigndao;
	}
	
	@Override
	public int insertUn1m052(String accessUrl, String accessPra1, String accessPra2, String clientIPAddress, String clientBrowser) {
		logger.debug("going into " + className + ".insertUn1m052");
		
		int insCnt = campaigndao.insertUn1m052(accessUrl, accessPra1, accessPra2, clientIPAddress, clientBrowser);
		
		logger.debug("going out " + className + ".insertUn1m052");
		
		return insCnt;
	}


	@Override
	public void init() {}


	@Override
	public int insertUn1m053(UN1M053VO un1m053vo) {
		return campaigndao.insertUn1m053(un1m053vo);
	}


	@Override
	public List getStoreByAplNo(String aplNo) {
		return campaigndao.getStoreByAplNo(aplNo);
	}


	/**
	 * メールの宛先を取得
	 */
	@Override
	public List getEmailFromUn1m054() {
		return campaigndao.getEmailFromUn1m054();
	}


	@Override
	public List getHtmlBody(String htmlCls) {
		return campaigndao.getHtmlBody(htmlCls);
	}


	@Override
	public List getMailFromITO(String aplNo) {
		return campaigndao.getMailFromITO(aplNo);
	}


	@Override
	public int insertUn1m053FromCampaign009(UN1M053VO un1m053vo) {
		return campaigndao.insertUn1m053FromCampaign009(un1m053vo);
	}


	@Override
	public List getTalkStateDisp(UN1M053VO un1m053VO) {
		return campaigndao.getTalkStateDisp(un1m053VO);
	}
	@Override
	public int insertUn1m056(UN1M056VO un1m056VO){
		return campaigndao.insertUn1m056(un1m056VO);
	}

	@Override
	public int insertIntoUn1m053(UN1M053VO un1m053vo) {
		return campaigndao.insertIntoUn1m053(un1m053vo);
	}

	@Override
	public String getUn1m053(UN1M053VO un1m053vo) {
		return campaigndao.getUn1m053(un1m053vo);
	}

	@Override
	public List getEmailByMailType(UN1M054VO un1m054vo) {
		return campaigndao.getEmailByMailType(un1m054vo);
	}

}