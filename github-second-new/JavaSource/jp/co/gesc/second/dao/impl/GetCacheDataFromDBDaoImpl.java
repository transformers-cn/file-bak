package jp.co.gesc.second.dao.impl;

import java.util.List;

import jp.co.gesc.base.util.StringUtil;
import jp.co.gesc.second.dao.GetCacheDataFromDBDao;
import jp.co.gesc.second.valueobject.CropListVO;
import jp.co.gesc.second.valueobject.EOTGridKeiyakuListVO;
import jp.co.gesc.second.valueobject.EOTGridListVO;

import org.springframework.orm.ibatis.support.SqlMapClientDaoSupport;
/**
* 
* File Name: GetCacheDataFromDBDaoImpl.java (DBからデータを抽出)
*-----------------------------------------------------------
* When        CHG.NUM  		Who            Why
*-----------------------------------------------------------
*　1.0		2013/11/12		liq   　     新規作成
*　2.0		2014/04/22		Sunjiayang   GEA3-SECOND No.11:見做し法人は引用申込（営業支援＋契約照会＋申込メニュー）できないようにする
*　3.0		2015/06/02		Jiangmq   　    GUP
* 4.0		2015/06/16		Jiangmq			second GUP
**/
public class GetCacheDataFromDBDaoImpl extends SqlMapClientDaoSupport implements GetCacheDataFromDBDao {
	
	/**
	 * 満了予定契約集計情報を取得する
	 *
	 * @param storeId ストアコード
	 * @return List 満了予定契約集計情報
	 */
	public List getEOTList(String storeId) {	
		List list = null;
		list = getSqlMapClientTemplate().queryForList("getEOTList",storeId);
		return list;
	}

	/**
	 * 申込件数・承認率を取得する
	 *
	 * @param storeId ストアコード
	 * @return List　申込件数・承認率
	 */
	public List getApproveData(String storeId) {
		List list = null;
		list = getSqlMapClientTemplate().queryForList("getApproveData",storeId);
		return list;
	}
 
	/**
	 * 成約件数、金額を取得する
	 *
	 * @param storeId ストアコード
	 * @return List 成約件数・金額
	 */
	public List getWinData(String storeId) {
		List list = null;
		list = getSqlMapClientTemplate().queryForList("getWinData",storeId);
		return list;
	}
	
	/**
	 * 契約/物件情報リストを取得する
	 * 
	 * @param storeId
	 *            ストアコード
	 * @return 契約/物件情報リスト
	 */
	//mod 2015/06/02 Jiangmq for GUP Start
	public List<EOTGridListVO> getEOTGridKeiyakuList(String storeId, String searchFlg) {
		EOTGridListVO eOTGridListVO = new EOTGridListVO();
		eOTGridListVO.setAnkstrcd(storeId);
		eOTGridListVO.setSearchFlg(searchFlg);
		
		if (!StringUtil.isBlank(searchFlg) && searchFlg.startsWith("GUP")) {
			if ("GUPGE".equals(searchFlg)){
				eOTGridListVO.setGeFlg("GE");
			} else {
				eOTGridListVO.setGeFlg("");
			}
			eOTGridListVO.setSearchFlg("GUP");
		} 
		// 契約/物件情報リストを取得する
		List<EOTGridListVO> list = null;
		if ("GUPGE".equals(searchFlg)){
			list = getSqlMapClientTemplate().queryForList("getEOTGridKeiyakuListGE", eOTGridListVO);
		} else {
			list = getSqlMapClientTemplate().queryForList("getEOTGridKeiyakuList", eOTGridListVO);
		}
		
		return list;
	}
	//mod 2015/06/02 Jiangmq for GUP End

// Add By Sunjiayang 2014/04/22 for GEA3-SECOND No.11:見做し法人は引用申込（営業支援＋契約照会＋申込メニュー）できないようにする Start
	/**
	 * 法人格リストを取得する
	 * 
	 * @param storeId
	 *            ストアコード
	 * @return 法人格リスト
	 */
	public List<CropListVO> getCropList() {
		// 契約/物件情報リストを取得する
		List<CropListVO> list = getSqlMapClientTemplate().queryForList("getCropList",null);
		return list;
	}
// Add By Sunjiayang 2014/04/22 for GEA3-SECOND No.11:見做し法人は引用申込（営業支援＋契約照会＋申込メニュー）できないようにする End

	// add 2015/06/16 Jiangmq for second GUP Start
	public EOTGridListVO getitoModelCdByContractCd(String contractCd) {
		return (EOTGridListVO) getSqlMapClientTemplate().queryForObject("getitoModelCdByContractCd", contractCd);
	}
	// add 2015/06/16 Jiangmq for second GUP End
}
