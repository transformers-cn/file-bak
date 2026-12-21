package jp.co.gesc.second.service;
import java.util.List;

import jp.co.gesc.second.valueobject.GuideInfoVO;
import jp.co.gesc.second.valueobject.SecondVO;

/**
*Classification: GE Confidential
* File Name: SecondService.java (閉塞処理インタフェース)
*　　　　 
* Created: 2008/7/30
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
*	1.0		2008/7/30		Sun Yao		新規作成
*	2.0		2013/11/14		Jiangmq		GEA2_SECOND-ログイン制御-ストア権限の取得
*	3.0		2014/04/22		Sunjiayang	GEA3-SECOND No.11:見做し法人は引用申込（営業支援＋契約照会＋申込メニュー）できないようにする
**/
public interface SecondService {

	//テーブル情報照会 
	public List getSerachList(SecondVO secondvo);

	//
	public int IsDBEnale(List tableNameString);
	
	//ADD 2013/11/14 Jiangmq For GEA2_SECOND-ログイン制御 Start
	/**
	 * ログインの場合、データを取得した、CACHEへ保存する
	 * 
	 * @param storeCd ストアコード
	 * @param userId ユーザーID
	 */
	public void getCacheDataFromDB(String storeCd, String userId);
	
	/**
	 * 日本GEからの案内情報を取得する
	 * 
	 * @param storeCd ストアコード
	 * @return guideInfoVO 案内情報
	 */
	public GuideInfoVO getGuideInfo(String storeCd);
	//ADD 2013/11/14 Jiangmq For GEA2_SECOND-ログイン制御 End
	
	//Add By Sunjiayang 2014/04/22 for GEA3-SECOND No.11:見做し法人は引用申込（営業支援＋契約照会＋申込メニュー）できないようにする Start
	/**
	 * ログインの場合、法人格のデータを取得した、CACHEへ保存する
	 * 
	 * @param storeCd ストアコード
	 * @param userId ユーザーID
	 */
	public void getCropCacheDataFromDB(String storeCd, String userId);
	
	/**
	 * 満了予定契約を取得する
	 *
	 * @param storeId　ストアコード
	 * @return List 満了予定契約
	 */
	public List getCropList(String storeId);
	//Add By Sunjiayang 2014/04/22 for GEA3-SECOND No.11:見做し法人は引用申込（営業支援＋契約照会＋申込メニュー）できないようにする End

}