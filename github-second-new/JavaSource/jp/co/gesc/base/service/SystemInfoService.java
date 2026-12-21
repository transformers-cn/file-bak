package jp.co.gesc.base.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import jp.co.gesc.base.valueobject.CTSVO;
import jp.co.gesc.base.valueobject.UserAppVO;

import org.springframework.dao.DataAccessException;

/**
 * ビジネス以外のシステム共用のサービス層のインタフェーズ
 */
public interface SystemInfoService {
	/**
	 * <p>登録ユーザーのIDによって、ユーザーの情報を取る</p>
	 * 
	 * @param userid			登録ユーザーID
	 * @param userpwd			登録ユーザーパスワード
	 */
	UserAppVO getUserInfoByID(String userid, String userpwd) throws DataAccessException;

	/**
	 * <p>登録ユーザーのアクセス権限を読み取る</p>
	 * 
	 * @param userid			登録ユーザーID
	 */
	Map getUserAccessInfoByID(String userid) throws DataAccessException;

	/**
	 *getCTSCommonTable()メソッドをコールして、取ったCollectionを配列に変換する。
	 *
	 *@param collectionID 共通マスタの区分ID
	 */
	CTSVO[] getALLElements(String collectionID);
	
	/**
	 *getCTSCommonTable()メソッドをコールして、取ったCollectionを配列に変換する。
	 *与えられた配列を取り除く作用をする機能をもつ
	 *
	 *@param collectionID 共通マスタの区分ID
	 *@param filterArray フィルタしよう配列
	 */
	CTSVO[] getALLElements(String collectionID, String[] filterArray);

	/**
	 *getCTSCommonTable()メソッドをコールして、取ったCollectionを配列に変換する。
	 *与えられた配列を取り除く作用をする機能をもつ
	 *
	 *@param collectionID 共通マスタの区分ID
	 *@param filterString フィルタしよう文字列（カンマで分割）
	 */
	CTSVO[] getALLElements(String collectionID, String filterString);
	/**
	 *アプリケーション起動の初期、DBに存在しているテーブルIDをすべて読み出す。
	 *そうすると、Ibatisが提供したキャッシュ機能を利用して、
	 *その後の処理では、メモリから直接的にデータを取得することが出来る
	 */
	void loadAllData();

	/**
	 *アプリケーション起動の初期、都道府県DBに存在しているデータをすべて読み出す。
	 *そうすると、Ibatisが提供したキャッシュ機能を利用して、
	 *その後の処理では、メモリから直接的にデータを取得することが出来る
	 */
	public void loadKnjtdkanjiList() ;
	
	/**
	 *Ibatisが提供したキャッシュ機能を利用して、都道府県データを検索する
	 *
	 */
	public CTSVO[] getKnjtdkanjiList() ;
	
	/**
	 * <p>指定フィールドとCTSコードでCTS名称を取得</p>
	 * 
	 */	
	public String getCodeName(String field,String code);
	
	/**
	 * <p>Secondシステムお知らせ内容を取る</p>
	 * 
	 */
	public List getSIInformationList();	
	
	//ADD 2014/03/26 Jiangmq For 契約照会画面で、検索条件「ステータス」を追加します Start
	/**
	 *契約照会画面で、検索条件「ステータス」を取得します
	 */
	public CTSVO[] getStateListForContractSearch();
	//ADD 2014/03/26 Jiangmq For 契約照会画面で、検索条件「ステータス」を追加します End
	
	/**
	 *ストアコードで、同じの取り纏めの全部支店を取得
	 */
	public CTSVO[] getAllCompanyStoresByStoreCode(String storeCode);
	
	// add 2015/06/01 Jiangmq for second+
	public List getCommonInfoFromCommonMaster(String infoType);
	
	// 20160118 add by shanyi for Digital Marting start
	public CTSVO[] getTalkStateListForCampaign(String stateCd);
	// 20160118 add by shanyi for Digital Marting end
	
}
