//Classification: GE Confidential
package jp.co.gesc.second.dao.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import jp.co.gesc.second.dao.CampaignDao;
import jp.co.gesc.second.valueobject.UN1M052VO01;
import jp.co.gesc.second.valueobject.UN1M053VO;
import jp.co.gesc.second.valueobject.UN1M054VO;
import jp.co.gesc.second.valueobject.UN1M056VO;

import org.springframework.orm.ibatis.support.SqlMapClientDaoSupport;
/**
*
* File Name: CampaignDaoImpl (アクセス履歴作成＆特別キャンペーンのご案内画面Dao実装)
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
public class CampaignDaoImpl  extends SqlMapClientDaoSupport implements CampaignDao {

	@Override
	public int insertUn1m052(String accessUrl, String accessPra1, String accessPra2, String clientIPAddress, String clientBrowser) {
		UN1M052VO01 vo = new UN1M052VO01();
		vo.setAccessUrl(accessUrl);
		vo.setAccessPra1(accessPra1);
		vo.setAccessPra2(accessPra2);
		vo.setClientIPAddress(clientIPAddress);
		vo.setClientBrowser(clientBrowser);
		return getSqlMapClientTemplate().update("insertUn1m052", vo);
	}

	@Override
	public int insertUn1m053(UN1M053VO un1m053vo) {
		return getSqlMapClientTemplate().update("insertUn1m053", un1m053vo);
	}

	@Override
	public List getStoreByAplNo(String aplNo) {
		Map<String, String> param = new HashMap<String, String>();
		param.put("aplNo", aplNo);
		return getSqlMapClientTemplate().queryForList("getStoreByAplNo",param);
	}

	@Override
	public List getEmailFromUn1m054() {
		return getSqlMapClientTemplate().queryForList("getEmailFromUn1m054", null);
	}
	
	@Override
	public List getEmailByMailType(UN1M054VO un1m054vo) {
		return getSqlMapClientTemplate().queryForList("getEmailByMailType", un1m054vo);
	}

	@Override
	public List getHtmlBody(String htmlCls) {
		Map<String, String> param = new HashMap<String, String>();
		param.put("htmlCls", htmlCls);
		return getSqlMapClientTemplate().queryForList("getHtmlBody", param);
	}

	@Override
	public List getMailFromITO(String aplNo) {
		Map<String, String> param = new HashMap<String, String>();
		param.put("aplNo", aplNo);
		return getSqlMapClientTemplate().queryForList("getMailFromITO", param);
	}

	@Override
	public int insertUn1m053FromCampaign009(UN1M053VO un1m053vo) {
		return getSqlMapClientTemplate().update("insertUn1m053FromCampaign009", un1m053vo);
	}

	@Override
	public List getTalkStateDisp(UN1M053VO un1m053vo) {
		return getSqlMapClientTemplate().queryForList("getTalkStateDisp", un1m053vo);
	}
	@Override
	public int insertUn1m056(UN1M056VO un1m056vo) {
		return getSqlMapClientTemplate().update("insertUn1m056", un1m056vo);
	}

	@Override
	public int insertIntoUn1m053(UN1M053VO un1m053VO){
		return getSqlMapClientTemplate().update("insertIntoUn1m053", un1m053VO);
	}

	@Override
	public String getUn1m053(UN1M053VO un1m053vo) {
		return getSqlMapClientTemplate().queryForObject("getUn1m053", un1m053vo).toString();
	}
}