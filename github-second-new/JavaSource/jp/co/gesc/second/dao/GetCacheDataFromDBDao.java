package jp.co.gesc.second.dao;

import java.util.List;

import jp.co.gesc.second.valueobject.CropListVO;
import jp.co.gesc.second.valueobject.EOTGridKeiyakuListVO;
import jp.co.gesc.second.valueobject.EOTGridListVO;

/**
* 
* File Name: GetCacheDataFromDBDao.java (DBからデータを抽出)
*-----------------------------------------------------------
* When        CHG.NUM  		Who            Why
*-----------------------------------------------------------
*　1.0		2013/11/12		liq   　     新規作成
*　2.0		2014/04/22		Sunjiayang   GEA3-SECOND No.11:見做し法人は引用申込（営業支援＋契約照会＋申込メニュー）できないようにする
*　3.0		2015/06/02		Jiangmq   　    GUP
* 4.0		2015/06/16		Jiangmq second GUP
**/
public interface GetCacheDataFromDBDao {
	
	/**
	 * 満了予定契約集計情報を取得する
	 *
	 * @param storeId ストアコード
	 * @return List 満了予定契約集計情報
	 */
	public List getEOTList(String storeId);
	
	/**
	 * 申込件数・承認率を取得する
	 *
	 * @param storeId ストアコード
	 * @return List　申込件数・承認率
	 */
	public List getApproveData(String storeId);
	
	/**
	 * 成約件数、金額を取得する
	 *
	 * @param storeId ストアコード
	 * @return List 成約件数、金額
	 */
	public List getWinData(String storeId);

	/**
	 * 契約/物件情報リストを取得する
	 * 
	 * @param storeId ストアコード
	 * @return List 契約/物件情報リスト
	 */
	//mod 2015/06/02 Jiangmq for GUP
	public List<EOTGridListVO> getEOTGridKeiyakuList(String storeId, String searchFlg);
	// Add By Sunjiayang 2014/04/22 for GEA3-SECOND No.11:見做し法人は引用申込（営業支援＋契約照会＋申込メニュー）できないようにする Start
	/**
	 * 法人格リストを取得する
	 * 
	 * @param storeId ストアコード
	 * @return List 法人格リスト
	 */
	public List<CropListVO> getCropList();
	// Add By Sunjiayang 2014/04/22 for GEA3-SECOND No.11:見做し法人は引用申込（営業支援＋契約照会＋申込メニュー）できないようにする End
	// add 2015/06/16 Jiangmq for second GUP Start
	//ITOから、契約番号でITO機種コ－ドを取得します
	public EOTGridListVO getitoModelCdByContractCd(String contractCd);
	// add 2015/06/16 Jiangmq for second GUP end
}
