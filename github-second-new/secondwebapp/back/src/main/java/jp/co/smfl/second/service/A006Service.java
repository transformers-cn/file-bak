package jp.co.smfl.second.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import jp.co.smfl.base.dto.CTSDto;
import jp.co.smfl.second.dto.A006Dto;
import jp.co.smfl.second.dto.A027Dto01;
import jp.co.smfl.second.dto.UpdateDateDto;

/**
 * 概要： A006Service.java (契約内容照会サービスインタフェース)
 * 作成者： wd807033
 * 作成日: 2026/10/15
 * 変更履歴： 
 *   2026/10/15 wd807033 新規作成
 * 
 */
public interface A006Service {

	/**
	 * <p>検索条件により、一覧検索</p>
	 * 
	 * @param a006Dto
	 * @param mode
	 * @return List
	 */
	public List<A006Dto> getSerachList(A006Dto a006Dto, String mode) throws Exception;		
	
	/**
	 * エラーメッセージを出力
	 * 
	 * @param errMsg　エラーメッセージ
	 */
	public void setMessage(String errMsg);
	
	/**
	 * @param dataBean
	 * @return 0/1 正常/エァー 
	 * @throws Exception
	 */
	public Map<String, Object> checkErrorInput(A006Dto dataBean) throws Exception;
	
	/**
	 * 変えてグループを数えます
	 * @param selectCollection 
	 * @return CTSDto[]
	 */
	public CTSDto[] convertSelectCollection(CTSDto[] selectCollection);
	
	// 廃止
//	/**
//	 * <p>本店集計）検索条件により、一覧検索</p>
//	 * 
//	 * @param a006Dto
//	 * @return List
//	 */
//	public List<A006Dto> getSearchShiten(A006Dto a006Dto);
	
	// 廃止
//	/**
//	 * 解約したい契約を取得する
//	 * 
//	 * @param a006Dto
//	 * @return List
//	 */
//	public List<A006Dto> getKaiyaku(A006Dto a006Dto) throws Exception;
	
	public int getDate(String ankKanym);
	
	public String getSouteiZandaka(A006Dto a006Dto, UpdateDateDto updateDateDto);
	
	public  String convertName(String strName);

	//個人基本情報チェック
	public HashMap<String, Object> checkDataNotNull(A027Dto01 checkDto);
	
	/**
	 * <p>検索条件</p>
	 * 
	 * @param a006Dto
	 * @param mode
	 * @return A006Dto
	 */
	public A006Dto editDataForSearch(A006Dto a006Dto,String mode);
	
	public String getZengoMsg(A006Dto a006Dto, UpdateDateDto updateDateDto, String zango);
	
	public String getOrderFileFlag(String honhanCd, String buegyCd);

	public List<String> getSecomOrderSplCode(String infoType);
	
	public String getDigitalorderfileId(String aplNo);

	/**
	 * サプライヤの電子注文利用可否を判断
	 * 
	 * @param searchSplCd
	 * @return
	 */
	public boolean getDigitalOrderfileFlagIsON(List<String> searchSplCdList);

	/**
	 * DB検索用サプライヤコードへ変換。 
	 * 例： 002110000_SJ01,002110000_SJ02 ⇒ '002110000SJ01','002110000SJ02'
	 * 
	 * @param selectedSplCodes 画面「サプライヤ検索」プルダウンに選択するCD
	 * @return
	 */
	public String editSearchSplCdForDB(String selectedSplCodes);

	/**
	 * 契約件数を取得
	 * @param a006Dto
	 * @return
	 */
	public String getKeiyakuCount(A006Dto a006Dto);

	/**
	 * 本社範囲内、電子注文利用可否を取得
	 * 
	 * @param ankSplHonhanCd 本社コード
	 * @return
	 */
	public int getDigitalOrderfileFlag_Honsya(String ankSplHonhanCd);

	/**
	 * 保守料ある契約データの件数を取得
	 * 
	 * @param ankSplHonhanCd
	 * @param ankSplbuegyCd
	 * @param ankRange
	 * @return
	 */
	public int getCnt_mf(String ankSplHonhanCd, String ankSplbuegyCd, String ankRange);

	/**
	 * 手数料ある契約データの件数を取得
	 * 
	 * @param ankSplHonhanCd
	 * @param ankSplbuegyCd
	 * @param ankRange
	 * @return
	 */
	public int getCnt_hdl(String ankSplHonhanCd, String ankSplbuegyCd, String ankRange);

	/**
	 * 他請求ある契約データの件数を取得
	 * 
	 * @param ankSplHonhanCd
	 * @param ankSplbuegyCd
	 * @param ankRange
	 * @return
	 */
	public int getCnt_cxl(String ankSplHonhanCd, String ankSplbuegyCd, String ankRange);
}
