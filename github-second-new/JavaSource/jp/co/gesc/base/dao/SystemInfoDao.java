package jp.co.gesc.base.dao;

import java.util.List;
import java.util.Map;

import jp.co.gesc.base.valueobject.UserAppVO;

/**
 * 業務処理以外の対象のDAOインタフェーズ
 */
public interface SystemInfoDao {
	/**
	 * <p>登録ユーザーのアクセス権限を読み取る</p>
	 * 
	 * @param userid			登録ユーザーID
	 */
	Map getUserAccessInfoByID(String userid);

	/**
	 * <p>登録ユーザーのIDによって、ユーザーの情報を取る</p>
	 * 
	 * @param userid			登録ユーザーID
	 * @param userpwd			登録ユーザーパスワード
	 */
	UserAppVO getUserInfoByID(String userid, String userpwd);


	/**
	 * <p>TableIdとシステムデフォルト時間で、DBからCTS情報を読み取る</p>
	 * 
	 * @param tableID TABLE区分
	 * @param appDate システム時間
	 */
	List getCTSCommonTable(String tableID);

	/**
	 * <p>DBに存在しているテーブルIDのリストを取る</p>
	 * 
	 */
	List getAllCTSCommonTable();
	
	/**
	 * <p>都道府県DBに存在しているデータリストを取る</p>
	 * 
	 */
	public List getKnjtdkanjiList();
	
	/**
	 * <p>Secondシステムお知らせ内容を取る</p>
	 * 
	 */
	public List getSIInformationList();
	
	/**
	 * <p>SECOND通用マスタから、情報を取得する</p>
	 * 
	 */
	public List getCommonInfoFromCommonMaster(String infoType);
	
	//ADD 2014/03/26 Jiangmq For 契約照会画面で、検索条件「ステータス」を追加します Start
	/**
	 * 検索条件「ステータス」データリストを取る</p>
	 */
	public List getStateListForContractSearch();
	//ADD 2014/03/26 Jiangmq For 契約照会画面で、検索条件「ステータス」を追加します End
	
	/**
	 * 検索条件「ストア検索」データリストを取る</p>
	 */
	public List getAllCompanyStoresByStoreCode(String storeCode);
	
	//20160118 add by shanyi for Digital Marting start
	public List getTalkStateListForCampaign(String stateCd);
	//20160118 add by shanyi for Digital Marting end

}
