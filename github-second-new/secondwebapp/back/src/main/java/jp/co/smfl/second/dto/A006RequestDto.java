package jp.co.smfl.second.dto;

import java.io.Serializable;

import jp.co.smfl.base.dto.CTSDto;
import lombok.Data;

/**
 * 概要： A006Dto.java (契約内容照会DTO)
 * 作成者： wd807033
 * 作成日: 2026/12/08
 * 変更履歴： 
 *   2026/12/08 wd807033 新規作成
 * 
 */
@Data
public class A006RequestDto implements Serializable {
	
	private static final long serialVersionUID = 1L;
	
	/** 最大検索件数 */
	private int maxRows;
	
	/** 検索ページ */
	private int searchPage;
	
	/****************A027から検索用パラメータ、A006Popup用Start***********************/
	/** 検索契約者名 */
	private String searchHojin;
	/** 検索電話番号１ */
	private String searchDenwa1;
	/** 検索電話番号２ */
	private String searchDenwa2;
	/** 検索電話番号３ */
	private String searchDenwa3;
	private String searchData;
	/****************A027から検索用パラメータ、A006Popup用End***********************/
	
	/** ログイン情報 */
	private LoginResponseDto loginInfo;
	/** 申込区分 */
	private String mowuSikomiKbSelect;
	/** 遷移元フラグ（isContractFlg　1： A006契約照会画面、2：A006既契約引用Popup） */
	private String isContractFlg;
	/** 承認番号 */
	private String aplNo;
	/** 画面選択するサプライヤCD */
	private String searchStoreCD;
	/** モード */
	private String mode;
	/** 完了予定月 */
	private String kanryoNengetsu;
	/** 都道府県 */
	private String knjTdkanji;
	/** 申込年月 */
	private String ankMouym;
	/** 整理番号 */
	private String ankSeino;
	/** 電話番号１ */
	private String ankTelno1;
	/** 電話番号２ */
	private String ankTelno2;
	/** 電話番号３ */
	private String ankTelno3;
	/** 注文番号 */
	private String ankTyumonNo;
	/** 電子注文日From */
	private String orderfileIssueDateFrom;
	/** 電子注文日To */
	private String orderfileIssueDateTo;
	/** 電子注文日From */
	private String orderfileAmountFrom;
	/** 電子注文日To */
	private String orderfileAmountTo;
	/** 電子契約区分 */
	private String digitalcontractFlag;
	/** 電子注文区分 */
	private String digitalorderfileFlag;
	/** サプライヤの電子注文区分 */
	private String storeDigitalorderfileFlag;
	/** メンテナンス業務手数料From */
	private String mfSubtotalFrom;
	/** メンテナンス業務手数料To */
	private String mfSubtotalTo;
	/** 手数料From */
	private String hdlSubtotalFrom;
	/** 手数料To */
	private String hdlSubtotalTo;
	/** 他請求From */
	private String cxlSubtotalFrom;
	/** 他請求To */
	private String cxlSubtotalTo;
	/** ステータス */
	private String contractState;
	/** 顧客取引先番号 */
	private String cuspayNo;
	/** 顧客取引先部署番号 */
	private String cuspayDepNo;
	
	/**
	 *  サプライヤ検索POP選択したCD
	 *  例：002110000_SJ01,002110000_SJ02
	 */
	private String selectedSplCd;

	/** サプライヤ検索POP選択した内容 */
	private String chooseStoreArea;

	/** サプライヤ検索POPの「確定」ボタンがクリックされたかどうか*/
	private String popupSubmitFlg;

	/** 引用ボタンflag */
	private String flag = "0";
	/** 解約フラグ */
	private String kaiFlg;
	/** csvボタンflag */
	private String csvFlag = "0";

	/** テーブル更新日付 */
	private String ankTblksnymd;
	
	/** 検索用契約者名 */
	private String kensakuKeiyakusyaName;
	
	/** 検索用法人名 */
	private String knjKenkeinam;
	
	/** 検索用市区郡町村 */
	private String knjSkkanji;	
	
	/** 検索用電話番号 */
	private String ankKentelno;
			
	/** 契約照会の新規審査申込のフラグ */
	private String sinkiFlg = "";
	
	/** 判断用契約者名（フリカナ） */
	private String knjKenkeinamFlg;
	
	/*完了予定月*/
	private CTSDto[] kanryoNengetsuCollectionSelect = null;
	/*都道府県*/
	private CTSDto[] knjTdkanjiCollectionSelect = null;
	/*ステータス*/
	private CTSDto[] stateListCollectionSelect = null;
	/*ストア検索*/
	private CTSDto[] storeListCollectionSelect = null;
	/* 電子契約区分 */
	private CTSDto[] digitalcontractListCollectionSelect = null;
	/* 電子注文区分 */
	private CTSDto[] digitalorderfileListCollectionSelect = null;
	
	/** 契約内容照会Dto */
	private A006Dto a006Dto = new A006Dto();
	
	/** 実体bean「A027Dto01」 */
	private A027Dto01 a027Dto01 = new A027Dto01();
	
	/** 実体bean「A026Dto01」 */
	private A026Dto01 a026Dto01 = new A026Dto01();
	
	private A006ResponseDto previousResponse = new A006ResponseDto();
	
}
