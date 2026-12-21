package jp.co.smfl.second.dto;

import java.util.List;

import jp.co.smfl.base.dto.CTSDto;
import lombok.Data;

/**
 * 概要： A006ResponseDto.java (契約内容照会レスポンスDTO)
 * 作成者： wd807033
 * 作成日: 2026/12/08
 * 変更履歴： 
 *   2026/12/08 wd807033 新規作成
 * 
 */
@Data
public class A006ResponseDto {
	/**検索結果レコード件数  **/
	private int itemsCount;
	/**  検索ページ  **/
	private int pageCountNum;
	/**  検索ページ(MIN) **/
	private int minPageNum;
	/**  検索ページ(MAX) **/
	private int maxPageNum;
	/**  ページ(MAX) **/
	private int maxPageCount;
	/** 表示件数 **/
	private int pageSize;
	
	/* 検索一覧リスト */
	List<A006Dto> a006List;
	/* 完了予定月 */
	private CTSDto[] kanryoNengetsuCollectionSelect = null;
	/* 都道府県 */
	private CTSDto[] knjTdkanjiCollectionSelect = null;
	/* ステータス */
	private CTSDto[] stateListCollectionSelect = null;
	/* 電子契約区分 */
	private CTSDto[] digitalcontractListCollectionSelect = null;
	/* 電子注文区分 */
	private CTSDto[] digitalorderfileListCollectionSelect = null;
	/* ストア検索 */
	private CTSDto[] storeListCollectionSelect = null;
	/* ログインサプライヤCD */
	private String loginCD_hasKeiyaku;
	/* 部署選択リストの件数 */
	private String storeListSize;
	/* 検索条件「メンテナンス業務手数料」の入力欄が表示要否フラグ（1：表示要、0：表示不要） */
	private String searchInput_mf;
	/* 検索条件「手数料等」の入力欄が表示要否フラグ（1：表示要、0：表示不要） */
	private String searchInput_hdl;
	/* 検索条件「他請求」の入力欄が表示要否フラグ（1：表示要、0：表示不要） */
	private String searchInput_cxl;
	/* csvボタンflag */
	private String csvFlag = "0";
	/* 引用ボタンflag */
	private String flag = "0";
	/* テーブル更新日付 */
	private String ankTblksnymd;
	/* 支払完了 */
	private String kanryoNengetsu;
	/* 検索契約者名 */
	private String kensakuKeiyakusyaName;
	/* 検索用都道府県 */
	private String knjTdkanji;
	/* 検索用市区郡町村 */
	private String knjSkkanji;
	/* ステータス */
	private String contractState;
	/* 検索結果 */
	private String searchDataResult;
	/* 電子ダウンロードコード */
	private String digitalorderfileId;
	/* 1：電子注文利用＝可、0：電子注文利用＝不可 */
	private String OrderFileFlag;
	
	/* ステータス */
	private boolean state;
	/* メッセージフラグ */
	private String msgflg;
	
	/** 実体bean「A027Dto01」 */
	private A027Dto01 a027Dto01 = new A027Dto01();
	

}
