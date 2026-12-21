package jp.co.smfl.base.service;

import java.util.List;
import java.util.Map;

import org.springframework.dao.DataAccessException;

import jp.co.smfl.base.dto.CTSDto;
import jp.co.smfl.base.dto.CommonMasterDto;
import jp.co.smfl.base.dto.ISinforDto;
import jp.co.smfl.base.dto.IndyoshiKiDto;
import jp.co.smfl.base.dto.UserAppDto;

/**
 * 概要： ビジネス以外のシステム共用のサービス層のインタフェーズ
 * 作成者： wd807033
 * 作成日: 2026/09/17
 * 変更履歴： 
 *   2026/09/17 wd807033 新規作成
 * 
 */
public interface SystemInfoService {
	/**
	 * <p>
	 * 登録ユーザーのIDによって、ユーザーの情報を取る
	 * </p>
	 * 
	 * @param userid  登録ユーザーID
	 * @param userpwd 登録ユーザーパスワード
	 */
	UserAppDto getUserInfoByID(String userid, String userpwd) throws DataAccessException;

	// 現行では使っていないため、コメントアウト
//	/**
//	 * <p>
//	 * 登録ユーザーのアクセス権限を読み取る
//	 * </p>
//	 * 
//	 * @param userid 登録ユーザーID
//	 */
//	Map getUserAccessInfoByID(String userid) throws DataAccessException;

	/**
	 * getCTSCommonTable()メソッドをコールして、取ったCollectionを配列に変換する。
	 *
	 * @param collectionID 共通マスタの区分ID
	 */
	CTSDto[] getALLElements(String collectionID);

	/**
	 * getCTSCommonTable()メソッドをコールして、取ったCollectionを配列に変換する。 与えられた配列を取り除く作用をする機能をもつ
	 *
	 * @param collectionID 共通マスタの区分ID
	 * @param filterArray  フィルタしよう配列
	 */
	CTSDto[] getALLElements(String collectionID, String[] filterArray);

	/**
	 * getCTSCommonTable()メソッドをコールして、取ったCollectionを配列に変換する。 与えられた配列を取り除く作用をする機能をもつ
	 *
	 * @param collectionID 共通マスタの区分ID
	 * @param filterString フィルタしよう文字列（カンマで分割）
	 */
	CTSDto[] getALLElements(String collectionID, String filterString);

	/**
	 * アプリケーション起動の初期、DBに存在しているテーブルIDをすべて読み出す。 そうすると、Ibatisが提供したキャッシュ機能を利用して、
	 * その後の処理では、メモリから直接的にデータを取得することが出来る
	 */
	void loadAllData();

	/**
	 * アプリケーション起動の初期、都道府県DBに存在しているデータをすべて読み出す。 そうすると、Ibatisが提供したキャッシュ機能を利用して、
	 * その後の処理では、メモリから直接的にデータを取得することが出来る
	 */
	public void loadKnjtdkanjiList();

	/**
	 * Ibatisが提供したキャッシュ機能を利用して、都道府県データを検索する
	 *
	 */
	public CTSDto[] getKnjtdkanjiList();

	/**
	 * <p>
	 * 指定フィールドとCTSコードでCTS名称を取得
	 * </p>
	 * 
	 */
	public String getCodeName(String field, String code);

	/**
	 * <p>
	 * Secondシステムお知らせ内容を取る
	 * </p>
	 * 
	 */
	public List<ISinforDto> getSIInformationList();

	/**
	 * 契約照会画面で、検索条件「ステータス」を取得します
	 */
	public CTSDto[] getStateListForContractSearch();

	/**
	 * ストアコードで、同じの取り纏めの全部支店を取得
	 */
	public CTSDto[] getAllCompanyStoresByStoreCode(String anksplcd);

	/**
	 * A006契約照会と既契約引用Popup画面の「サプライヤ検索」Listを取得。 9桁本社CDで、同じの取り纏めの契約データがある支店を取得
	 * 
	 * @param anksplcd
	 * @return
	 */
	public CTSDto[] getAllCompanyStoresByStoreCode2(String ankSplhonhancd);

	public List<CommonMasterDto> getCommonInfoFromCommonMaster(String infoType);

	public CTSDto[] getTalkStateListForCampaign(String stateCd);

	public Map<String, IndyoshiKiDto> getIndyoshiKiMap();

	public boolean isHolidayDate(String param);

	public CTSDto[] getCompanyStoresByStoreCode(List<CTSDto> list);

}
