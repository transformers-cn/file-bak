package jp.co.smfl.base.mapper;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Mapper;

import jp.co.smfl.base.dto.CTSDto;
import jp.co.smfl.base.dto.CommonMasterDto;
import jp.co.smfl.base.dto.ISinforDto;
import jp.co.smfl.base.dto.UserAppDto;

/**
 * 概要： SystemInfoMapper.java (業務処理以外の対象のMapperインタフェーズ)
 * 作成者： wd807033
 * 作成日: 2026/09/16
 * 変更履歴： 
 *   2026/09/16 wd807033 新規作成
 * 
 */
@Mapper
public interface SystemInfoMapper {

	// 現行では使っていないため、コメントアウト
//	/**
//	 * <p>登録ユーザーのアクセス権限を読み取る</p>
//	 * 
//	 * @param userid			登録ユーザーID
//	 */
//	public Map getUserAccessInfoByID(String userid) {
//		if (logger.isDebugEnabled()) {
//			try {
//				logger.debug("###分離レベル###："+getSqlMapClientTemplate().getDataSource().getConnection().getTransactionIsolation());
//			} catch (SQLException e) {
//				// TODO 自動生成された catch ブロック
//				e.printStackTrace();
//			}
//		}
//		Map para = new HashMap();
//		para.put("userid", userid);
//		return getSqlMapClientTemplate().queryForMap("getUserAccessInfoByID", para, "appliID");
//	}

	/**
	 * <p>
	 * 登録ユーザーのIDによって、ユーザーの情報を取る
	 * </p>
	 * 
	 * @param userid  登録ユーザーID
	 * @param userpwd 登録ユーザーパスワード
	 */
	UserAppDto getUserInfoByID(Map<String, String> para);

	/**
	 * <p>
	 * TableIdとシステムデフォルト時間で、DBからCTS情報を読み取る
	 * </p>
	 * 
	 * @param tableID TABLE区分
	 * @param appDate システム時間
	 */
	List<CTSDto> getCTSCommonTable(Map<String, String> para);

	/**
	 * <p>
	 * DBに存在しているテーブルIDのリストを取る
	 * </p>
	 * 
	 */
	List<String> getAllCTSCommonTable();

	/**
	 * <p>
	 * 都道府県DBに存在しているデータリストを取る
	 * </p>
	 * 
	 */
	List<CTSDto> getKnjtdkanjiList();

	/**
	 * <p>
	 * Secondシステムお知らせ内容を取る
	 * </p>
	 * 
	 */
	List<ISinforDto> getSIInformationList();

	/**
	 * <p>
	 * SECOND通用マスタから、情報を取得する
	 * </p>
	 * 
	 */
	List<CommonMasterDto> getCommonInfoFromCommonMaster(String infoType);

	/**
	 * 検索条件「ステータス」データリストを取る
	 * </p>
	 */
	List<CTSDto> getStateListForContractSearch();

	/**
	 * 検索条件「ストア検索」データリストを取る
	 * </p>
	 */
	List<CTSDto> getAllCompanyStoresByStoreCode(String anksplcd);

	List<CTSDto> getTalkStateListForCampaign(String stateCd);

	/**
	 * 検索様式マッピングリスト情報取得
	 * </p>
	 */
	List<Map<String, String>> getIndyoshiKiList();

	String HolidayDateCheck(String param);

}
