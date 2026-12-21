package jp.co.smfl.second.dto;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import jp.co.smfl.base.util.AutoArrayList;
import jp.gecapital.schema.ei.ito.apl.UpdAppendedfileOutTypeList;

/**
 * 概要： A031Dto.java (ＷＥＢ申込(申込情報変更-申込)DTO)
 * 作成者： wd807033
 * 作成日: 2026/10/20
 * 変更履歴： 
 *   2026/10/20 wd807033 新規作成
 * 
 */
public class A031Dto implements Serializable {

	private static final long serialVersionUID = 1L;

	/* 申込整理番号 */
	private String aplNo;

	/* 取引種類名称「表示のみ」 */
	private String styleNm;

	/* 取引種類「hidden」 */
	private String styleno;

	/* 契約法人名（申込者氏名漢字）「表示のみ」 */
	private String applicantKanjiNm;

	/* 契約法人名（申込者氏名カナ）「表示のみ」 */
	private String applicantKanaNm;

	/* 代表電話番号「表示のみ」 */
	private String phoneNo;

	/* 郵便番号「表示のみ」 */
	private String postalCd;

	/* 住所(市町村名称漢字＋住所漢字以下名)「表示のみ」 */
	private String municipalityKanjiNm;

	/* 住所カナ(市町村名称カナ＋住所カナ以下名)「表示のみ」 */
	private String municipalityKanaNm;

	// 頭金
	private String depositAmt;

	// 頭金請求方法OLD
	private String depositMethodClsOld;

	// 頭金請求方法
	private String depositMethodCls;

	// 頭金請求方法名
	private String depositMethodClsN;

	// ｢非代行→代行｣フラグ
	private String flowChangeFlg;

	// 賦払金総額
	private String cntAmt;

	/* リース期間（リース） */
	private String leaseKikan;

	/* 月額リース料（リース） */
	private String ketTak;

	/* 物件価額合計（契約額総額-リース） */
	private String knTak;

	/* 支払回数（ビジネスローン） */
	private String collecttimes;

	/* 物件価額合計（差引残高-ビジネスローン） */
	private String deductBalance;

	/* 再判定要否フラグ(確認画面用) */
	private String judgeFlag;

	/* 同意書不備フラグ */
	private String agreement_flag;

	/* 申込record_version */
	private String recordVersion;

	/* 変更時間(確認画面用) */
	private String updateTime;
	// smartSecond/second区分
	private String smartSecondKbn;

	/** 同意書不備フラグ(web送信用) */
	private String hiddenAgreementFlag;

	/**
	 * @return the hiddenAgreementFlag
	 */
	public String getHiddenAgreementFlag() {
		return hiddenAgreementFlag;
	}

	/**
	 * @param hiddenAgreementFlag the hiddenAgreementFlag to set
	 */
	public void setHiddenAgreementFlag(String hiddenAgreementFlag) {
		this.hiddenAgreementFlag = hiddenAgreementFlag;
	}

	List<UpdAppendedfileOutTypeList> appendList = new ArrayList<UpdAppendedfileOutTypeList>();

	/**
	 * @return the appendList
	 */
	public List<UpdAppendedfileOutTypeList> getAppendList() {
		return appendList;
	}

	/**
	 * @param appendList the appendList to set
	 */
	public void setAppendList(List<UpdAppendedfileOutTypeList> appendList) {
		this.appendList = appendList;
	}

	/** 入力チェックflag */
	private String errorflag;

	/**
	 * @return the errorflag
	 */
	public String getErrorflag() {
		return errorflag;
	}

	/**
	 * @param errorflag the errorflag to set
	 */
	public void setErrorflag(String errorflag) {
		this.errorflag = errorflag;
	}

	/** サプライヤ本社コード */
	private String ankSplHonhanCd;

	/** サプライヤ営業所コード */
	private String ankSplBuegyCd;

	/**
	 * @return the ankSplHonhanCd
	 */
	public String getAnkSplHonhanCd() {
		return ankSplHonhanCd;
	}

	/**
	 * @param ankSplHonhanCd the ankSplHonhanCd to set
	 */
	public void setAnkSplHonhanCd(String ankSplHonhanCd) {
		this.ankSplHonhanCd = ankSplHonhanCd;
	}

	/**
	 * @return the ankSplBuegyCd
	 */
	public String getAnkSplBuegyCd() {
		return ankSplBuegyCd;
	}

	/**
	 * @param ankSplBuegyCd the ankSplBuegyCd to set
	 */
	public void setAnkSplBuegyCd(String ankSplBuegyCd) {
		this.ankSplBuegyCd = ankSplBuegyCd;
	}

	/** ファイル添付資料フラグ */
	private String fileExistFlag = "";

	/**
	 * ファイル添付資料フラグを取得する
	 */
	public String getFileExistFlag() {
		return fileExistFlag;
	}

	/**
	 * ファイル添付資料フラグをセットする
	 */
	public void setFileExistFlag(String fileExistFlag) {
		this.fileExistFlag = fileExistFlag;
	}

	/**
	 * @return the agreement_flag
	 */
	public String getAgreement_flag() {
		return agreement_flag;
	}

	/**
	 * @param agreement_flag the agreement_flag to set
	 */
	public void setAgreement_flag(String agreement_flag) {
		this.agreement_flag = agreement_flag;
	}

	/* 変更担当者コード */
	private String updateUserId;

	/* 変更担当者名 */
	private String updateUserName;

	/* 変更ストアコード */
	private String updateStoreCd;

	/* 申込変更可否フラグ */
	private String enableUpdate;

	/* 契約書作成可否フラグ */
	private String enableOutput;

	private String enableOutputForPdf = "";

	/* 電子契約可否フラグ */
	private String denshiKeiyaKuFlag = "";

	/* (1-999)物件 */
	private List bukkenList = new AutoArrayList(A031Dto01.class);

	/* (1-999)グレードアップを含めての物件 */
	private List bukkenList_gureto = new AutoArrayList(A031Dto01.class);

	/* 営業部Ｃ */
	private String saledeptCd;

	/* 営業部名 */
	private String saledeptNm;

	/* 承認番号 */
	private String syoninBango;

	/* バージョン */
	private String version;

	/* 賃借人（甲） 郵便番号 */
	private String tinsyakuPostNo;

	/* 賃借人（甲） 住所（所在地）カナ 市町村名称カナ */
	private String tinsyakuAddressKana;

	/* 賃借人（甲） 住所（所在地）カナ 住所カナ以下名 */
	private String tinsyakuAddressKanaIka;

	/* 賃借人（甲） 住所（所在地）漢字 市町村名称漢字 */
	private String tinsyakuAddressKanzi;

	/* 賃借人（甲） 住所（所在地）漢字 住所漢字以下名 */
	private String tinsyakuAddressKanziIka;

	/* 賃借人（甲） 商号カナ 法人呼称カナ */
	private String tinsyakuZyogoKana;

	/* 賃借人（甲） 商号カナ 申込者氏名カナ */
	private String tinsyakuMosikomiKana;

	/* 賃借人（甲） 商号漢字 法人呼称漢字 */
	private String tinsyakuZyogoKanzi;

	/* 賃借人（甲） 商号漢字 申込者氏名漢字 */
	private String tinsyakuMosikomiKanzi;

	/* 賃借人（甲） 役職名カナ */
	private String yakusyokuKana;

	/* 賃借人（甲） 役職名漢字 */
	private String yakusyokuKanzi;

	/* 賃借人（甲） TEL */
	private String tinsyakuTel;

	/* 賃借人（甲） 会社Email */
	private String tinsyakuMail;

	/* 保証人区分 */
	private String guarantorCls;

	/* 連帯保証人１有／無フラグ */
	private String hosyo1ExistFlg = "0";

	/* 連帯保証人2有／無フラグ */
	private String hosyo2ExistFlg = "0";

	/* 連帯保証人3 有／無フラグ（1：あり、0：なし） */
	private String hosyo3ExistFlg = "0";

	/* 連帯保証人Ⅰ 郵便番号 */
	private String hosyo1PostNo;

	/* 連帯保証人Ⅰ 住所漢字 市町村名称漢字 */
	private String hosyo1AddressKanzi;

	/* 連帯保証人Ⅰ 住所漢字 住所漢字以下名 */
	private String hosyo1AddressKanziIka;

	/* 連帯保証人Ⅰ 住所カナ 市町村名称カナ */
	private String hosyo1AddressKana;

	/* 連帯保証人Ⅰ 住所カナ 住所カナ以下名 */
	private String hosyo1AddressKanaIka;

	/* 連帯保証人Ⅰ 自宅電話番号 */
	private String hosyo1Tel;

	/* 連帯保証人Ⅱ 郵便番号 */
	private String hosyo2PostNo;

	/* 連帯保証人Ⅱ 住所漢字 市町村名称漢字 */
	private String hosyo2AddressKanzi;

	/* 連帯保証人Ⅱ 住所漢字 住所漢字以下名 */
	private String hosyo2AddressKanziIka;

	/* 連帯保証人Ⅱ 住所カナ 市町村名称カナ */
	private String hosyo2AddressKana;

	/* 連帯保証人Ⅱ 住所カナ 住所カナ以下名 */
	private String hosyo2AddressKanaIka;

	/* 連帯保証人Ⅱ 自宅電話番号 */
	private String hosyo2Tel;

	/* 連帯保証人Ⅲ 郵便番号 */
	private String hosyo3PostNo;

	/* 連帯保証人Ⅲ 住所漢字 都道府県+市区町村+大字通称+字丁目 */
	private String hosyo3AddressKanzi;

	/* 連帯保証人Ⅲ 住所漢字 住所番地以降 */
	private String hosyo3AddressKanziIka;

	/* 連帯保証人Ⅲ 住所カナ 都道府県+市区町村+大字通称+字丁目 */
	private String hosyo3AddressKana;

	/* 連帯保証人Ⅲ 住所カナ 住所番地以降カナ */
	private String hosyo3AddressKanaIka;

	/* 連帯保証人Ⅲ 自宅電話番号 */
	private String hosyo3Tel;

	/* 物件情報1 物件名 */
	private String buken1Nm;

	/* 物件情報1 メーカー名 */
	private String buken1MakerNm;

	/* 物件情報1 型式 */
	private String buken1Katasiki;

	/* 物件情報1 台数 */
	private String buken1Daisu;

	/* 物件情報1 製造番号 */
	private String buken1MakeBango;

	/* 物件情報1 設置先区分 */
	private String buken1Kubun;

	/* 物件情報1 設置先郵便番号 */
	private String buken1PostNo;

	/* 物件情報1 設置先住所 設置先所在地以下名 */
	private String buken1AddressIka;

	/* 物件情報2 物件名 */
	private String buken2Nm;

	/* 物件情報2 メーカー名 */
	private String buken2MakerNm;

	/* 物件情報2 型式 */
	private String buken2Katasiki;

	/* 物件情報2 台数 */
	private String buken2Daisu;

	/* 物件情報2 製造番号 */
	private String buken2MakeBango;

	/* 物件情報2 設置先区分 */
	private String buken2Kubun;

	/* 物件情報2 設置先郵便番号 */
	private String buken2PostNo;

	/* 物件情報2 設置先住所 設置先所在地以下名 */
	private String buken2AddressIka;

	/* 物件情報3 物件名 */
	private String buken3Nm;

	/* 物件情報3 メーカー名 */
	private String buken3MakerNm;

	/* 物件情報3 型式 */
	private String buken3Katasiki;

	/* 物件情報3 台数 */
	private String buken3Daisu;

	/* 物件情報3 製造番号 */
	private String buken3MakeBango;

	/* 物件情報3 設置先区分 */
	private String buken3Kubun;

	/* 物件情報3 設置先郵便番号 */
	private String buken3PostNo;

	/* 物件情報3 設置先住所 設置先所在地以下名 */
	private String buken3AddressIka;

	/* 物件情報4 物件名 */
	private String buken4Nm;

	/* 物件情報4 メーカー名 */
	private String buken4MakerNm;

	/* 物件情報4 型式 */
	private String buken4Katasiki;

	/* 物件情報4 台数 */
	private String buken4Daisu;

	/* 物件情報4 製造番号 */
	private String buken4MakeBango;

	/* 物件情報4 設置先区分 */
	private String buken4Kubun;

	/* 物件情報4 設置先郵便番号 */
	private String buken4PostNo;

	/* 物件情報4 設置先住所 設置先所在地以下名 */
	private String buken4AddressIka;

	/* 物件情報5 物件名 */
	private String buken5Nm;

	/* 物件情報5 メーカー名 */
	private String buken5MakerNm;

	/* 物件情報5 型式 */
	private String buken5Katasiki;

	/* 物件情報5 台数 */
	private String buken5Daisu;

	/* 物件情報5 製造番号 */
	private String buken5MakeBango;

	/* 物件情報5 設置先区分 */
	private String buken5Kubun;

	/* 物件情報5 設置先郵便番号 */
	private String buken5PostNo;

	/* 物件情報5 設置先住所 設置先所在地以下名 */
	private String buken5AddressIka;

	/* 物件情報1 ITO機種コ－ド */
	private String buken1ItomodelCd;
	/* 物件情報2 ITO機種コ－ド */
	private String buken2ItomodelCd;
	/* 物件情報3 ITO機種コ－ド */
	private String buken3ItomodelCd;
	/* 物件情報4 ITO機種コ－ド */
	private String buken4ItomodelCd;
	/* 物件情報5 ITO機種コ－ド */
	private String buken5ItomodelCd;
	/* 契約条件 月額リース料（税抜） */
	private String keiyakuZyoukenLeaseMonth;

	/* 契約条件 リース期間 */
	private String keiyakuZyoukenLeaseTime;

	/* 契約条件 リース料総額（税抜） */
	private String keiyakuZyoukenLeaseTotal;

	/* 契約条件 再リース料（税抜） */
	private String keiyakuZyoukenReLeaseTotal;

	/* 取扱店 ストア名称 */
	private String storeNm;

	/* 取扱店 ストア担当者 */
	private String storeTantouNm;

	/* 取扱店 ストアコード */
	private String storeCd;

	/* 取扱店 郵便番号 */
	private String postCd;

	/* 取扱店 住所 */
	private String address;

	/* 取扱店 住所以下 */
	private String addressIka;

	/* 取扱店 電話番号 */
	private String telphone;

	/* 市町村漢字1 */
	private String buken1instalationmunicipalityKanjiNm;

	/* 市町村漢字2 */
	private String buken2instalationmunicipalityKanjiNm;

	/* 市町村漢字3 */
	private String buken3instalationmunicipalityKanjiNm;

	/* 市町村漢字4 */
	private String buken4instalationmunicipalityKanjiNm;

	/* 市町村漢字5 */
	private String buken5instalationmunicipalityKanjiNm;

	/* 法人呼称前後区分 */
	private String corporatedesignationbacls;

	/* 物件価格合計金額選択 */
	private String priceRadio = "";

	/* 金額入力値 */
	private String inputMoney;

	/* 社内・社外判断 */
	private String sanyoAgent;

	/* PDF区分 */
	private String pdfdistinguish;

	/* ユニークコード.<br>SEQ番号 */
	private int numSeq = 0;

	/* 番号 */
	private int ankNum = 0;

	/* ＷＥＢ申込番号 */
	private String webMouNo;

	/* 作成者ID */
	private String ankCreatorCd;

	/* 表示用ページ */
	private String Spage_hyouji;
	/* 契約者住所 */
	private String gu_knjjusho;

	/* 契約者商号 */
	private String gu_knjkeinam;

	/* 解約予定日 */
	private String gu_finaldate;

	/* 最終自動振替予定日 */
	private String gu_finalmonth;

	/* 契約日 */
	private String gu_ankkeiymd;

	/* 月額リース料（税別） */
	private String gu_numgetgak;

	/* および回数 */
	private String gu_numkeicnt;

	/* リース料総額（税別） */
	private String gu_cnt_amt;

	/* 解約契約番号 */
	private String gu_ankkeino;

	/* 代表リース物件 */
	private String gu_knjhinnam;

	/* 解約損害金（税抜） */
	private String gu_kaiyakukin;

	/* 清算金額合計 */
	private String gu_allfees;

	/* 消費税 */
	private String gu_kintax;

	/* 申込者氏名ガナ */
	private String gu_moushikananam;

	/* 解約出力フラグ */
	private String kaiyakuFlg;

	/* 金額ブランクフラグ */
	private String noMoneyFlg;

	/* 取引先CD */
	private String partners_cd;

	/* 解約契約番号 */
	private String gu_ankkeino1;

	/* 申込金額 */
	private String aplAmt;

	/* ステータス */
	private String anksts;

	/* 申込受付日 */
	private String ankmosymd;

	/* 取組条件 */
	private String torikumicondition;

	/* 納品予定日 */
	private String nouDt = "";

	/* コメント */
	private String busCmt = "";

	/* 予定管理レコードバージョン */
	private String itoSalesVersion = "";

	/* ストア控え出力 */
	private String pdfstoreFlg;

	/* カバーページ区分 */
	private String pdfcoverFlg;

	// 個人法人区分 1 個人 2 事業者 3 法人
	private String applicantcls;

	// 賃借人（甲） 住所（所在地）漢字 市町村コード
	private String tinsyakuAddressCD;
	// 賃借人（甲） 勤務先市町村名称の市区漢字
	private String tinsyakuAddressKanzi_shiku;
	// 賃借人（甲） 勤務先市町村名称の市区カナ
	private String tinsyakuAddressKana_shiku;

	// 賃借人（甲） 勤務先部署名漢字
	private String syakukinmuKanzi;
	// 賃借人（甲） 勤務先部署名カナ
	private String syakukinmuKana;
	// add by yinwuchen for day2.0 start
	// 賃借人（甲） 勤務先部署名漢字 (PDF)
	private String pdfSyakukinmuKanzi;
	// 賃借人（甲） 勤務先部署名カナ (PDF)
	private String pdfSyakukinmuKana;
	// add by yinwuchen for day2.0 end
	// 賃借人（甲） 勤務先郵便番号
	private String syakukinmuPostNo;
	// 賃借人（甲） 勤務先住所以下名
	private String syakukinmuAddressKanziIka;
	// 賃借人（甲） 勤務先住所カナ以下名
	private String syakukinmuAddressKanaIka;
	// 賃借人（甲） 勤務先市町村コード
	private String syakukinmuAddressCD;
	// 賃借人（甲） 勤務先市町村名称漢字
	private String syakukinmuAddressKanzi;
	// 賃借人（甲） 勤務先市町村名称カナ
	private String syakukinmuAddressKana;
	// 賃借人（甲） 勤務先本代電話番号
	private String syakukinmuTel;

	/* EM特約有無 */
	private String secomEmFlg;

	// 勤務先、申込者、保証人、物件の住所のエラーメッセージ
	private String addressErrmsg = "";
	// 電子契約送信先フラグ
	private String djtrSousinsenFlag;
	// 顧客メールアドレス
	private String customerMailaddress;
	// 顧客代表者名
	private String customerDaihyoushaName;
	// 顧客役職名
	private String customerYakusyokuName;
	// 顧客部署名
	private String customerBusyoName;
	/* 販売店名 */
	private String associatedsalestoreNm;
	/* 供給先名１ */
	private String associatedsupplierNm1;
	/* 供給先名２ */
	private String associatedsupplierNm2;

	/**
	 * @return the associatedsalestoreNm
	 */
	public String getAssociatedsalestoreNm() {
		return associatedsalestoreNm;
	}

	/**
	 * @param associatedsalestoreNm the associatedsalestoreNm to set
	 */
	public void setAssociatedsalestoreNm(String associatedsalestoreNm) {
		this.associatedsalestoreNm = associatedsalestoreNm;
	}

	/**
	 * @return the associatedsupplierNm1
	 */
	public String getAssociatedsupplierNm1() {
		return associatedsupplierNm1;
	}

	/**
	 * @param associatedsupplierNm1 the associatedsupplierNm1 to set
	 */
	public void setAssociatedsupplierNm1(String associatedsupplierNm1) {
		this.associatedsupplierNm1 = associatedsupplierNm1;
	}

	/**
	 * @return the associatedsupplierNm2
	 */
	public String getAssociatedsupplierNm2() {
		return associatedsupplierNm2;
	}

	/**
	 * @param associatedsupplierNm2 the associatedsupplierNm2 to set
	 */
	public void setAssociatedsupplierNm2(String associatedsupplierNm2) {
		this.associatedsupplierNm2 = associatedsupplierNm2;
	}

	/**
	 * @return itoSalesVersion
	 */
	public String getItoSalesVersion() {
		return itoSalesVersion;
	}

	/**
	 * @param itoSalesVersion 設定する itoSalesVersion
	 */
	public void setItoSalesVersion(String itoSalesVersion) {
		this.itoSalesVersion = itoSalesVersion;
	}

	/**
	 * @return busCmt
	 */
	public String getBusCmt() {
		return busCmt;
	}

	/**
	 * @param busCmt 設定する busCmt
	 */
	public void setBusCmt(String busCmt) {
		this.busCmt = busCmt;
	}

	/**
	 * @return nouDt
	 */
	public String getNouDt() {
		return nouDt;
	}

	/**
	 * @param nouDt 設定する nouDt
	 */
	public void setNouDt(String nouDt) {
		this.nouDt = nouDt;
	}

	public String getAnkmosymd() {
		return ankmosymd;
	}

	public void setAnkmosymd(String ankmosymd) {
		this.ankmosymd = ankmosymd;
	}

	public String getAnksts() {
		return anksts;
	}

	public void setAnksts(String anksts) {
		this.anksts = anksts;
	}

	public String getTorikumicondition() {
		return torikumicondition;
	}

	public void setTorikumicondition(String torikumicondition) {
		this.torikumicondition = torikumicondition;
	}

	public String getAplNo() {
		return aplNo;
	}

	public void setAplNo(String aplNo) {
		this.aplNo = aplNo;
	}

	public String getApplicantKanaNm() {
		return applicantKanaNm;
	}

	public void setApplicantKanaNm(String applicantKanaNm) {
		this.applicantKanaNm = applicantKanaNm;
	}

	public String getApplicantKanjiNm() {
		return applicantKanjiNm;
	}

	public void setApplicantKanjiNm(String applicantKanjiNm) {
		this.applicantKanjiNm = applicantKanjiNm;
	}

	public String getCollecttimes() {
		return collecttimes;
	}

	public void setCollecttimes(String collecttimes) {
		this.collecttimes = collecttimes;
	}

	public String getDeductBalance() {
		return deductBalance;
	}

	public void setDeductBalance(String deductBalance) {
		this.deductBalance = deductBalance;
	}

	public String getKetTak() {
		return ketTak;
	}

	public void setKetTak(String ketTak) {
		this.ketTak = ketTak;
	}

	public String getKnTak() {
		return knTak;
	}

	public void setKnTak(String knTak) {
		this.knTak = knTak;
	}

	// 頭金
	public String getDepositAmt() {
		return depositAmt;
	}

	public void setDepositAmt(String depositAmt) {
		this.depositAmt = depositAmt;
	}

	// 頭金請求方法OLD
	public String getDepositMethodClsOld() {
		return depositMethodClsOld;
	}

	public void setDepositMethodClsOld(String depositMethodClsOld) {
		this.depositMethodClsOld = depositMethodClsOld;
	}

	// 頭金請求方法
	public String getDepositMethodCls() {
		return depositMethodCls;
	}

	public void setDepositMethodCls(String depositMethodCls) {
		this.depositMethodCls = depositMethodCls;
	}

	// 頭金請求方法名
	public String getDepositMethodClsN() {
		return depositMethodClsN;
	}

	public void setDepositMethodClsN(String depositMethodClsN) {
		this.depositMethodClsN = depositMethodClsN;
	}

	// ｢非代行→代行｣フラグ
	public String getFlowChangeFlg() {
		return flowChangeFlg;
	}

	public void setFlowChangeFlg(String flowChangeFlg) {
		this.flowChangeFlg = flowChangeFlg;
	}

	// 賦払金総額
	public String getCntAmt() {
		return cntAmt;
	}

	public void setCntAmt(String cntAmt) {
		this.cntAmt = cntAmt;
	}

	public String getLeaseKikan() {
		return leaseKikan;
	}

	public void setLeaseKikan(String leaseKikan) {
		this.leaseKikan = leaseKikan;
	}

	public String getMunicipalityKanaNm() {
		return municipalityKanaNm;
	}

	public void setMunicipalityKanaNm(String municipalityKanaNm) {
		this.municipalityKanaNm = municipalityKanaNm;
	}

	public String getMunicipalityKanjiNm() {
		return municipalityKanjiNm;
	}

	public void setMunicipalityKanjiNm(String municipalityKanjiNm) {
		this.municipalityKanjiNm = municipalityKanjiNm;
	}

	public String getPhoneNo() {
		return phoneNo;
	}

	public void setPhoneNo(String phoneNo) {
		this.phoneNo = phoneNo;
	}

	public String getPostalCd() {
		return postalCd;
	}

	public void setPostalCd(String postalCd) {
		this.postalCd = postalCd;
	}

	public String getRecordVersion() {
		return recordVersion;
	}

	public void setRecordVersion(String recordVersion) {
		this.recordVersion = recordVersion;
	}

	public String getStyleNm() {
		return styleNm;
	}

	public void setStyleNm(String styleno) {
		this.styleNm = styleno;
	}

	public List getBukkenList() {
		return bukkenList;
	}

	public void setBukkenList(List bukkenList) {
		this.bukkenList = bukkenList;
	}

	/**
	 * @return bukkenList_gureto
	 */
	public List getBukkenList_gureto() {
		return bukkenList_gureto;
	}

	/**
	 * @param bukkenList_gureto 設定する bukkenList_gureto
	 */
	public void setBukkenList_gureto(List bukkenList_gureto) {
		this.bukkenList_gureto = bukkenList_gureto;
	}

	public String getUpdateStoreCd() {
		return updateStoreCd;
	}

	public void setUpdateStoreCd(String updateStoreCd) {
		this.updateStoreCd = updateStoreCd;
	}

	public String getUpdateTime() {
		return updateTime;
	}

	public void setUpdateTime(String updateTime) {
		this.updateTime = updateTime;
	}

	public String getUpdateUserId() {
		return updateUserId;
	}

	public void setUpdateUserId(String updateUserId) {
		this.updateUserId = updateUserId;
	}

	public String getUpdateUserName() {
		return updateUserName;
	}

	public void setUpdateUserName(String updateUserName) {
		this.updateUserName = updateUserName;
	}

	public String getStyleno() {
		return styleno;
	}

	public void setStyleno(String styleno) {
		this.styleno = styleno;
	}

	public String getJudgeFlag() {
		return judgeFlag;
	}

	public void setJudgeFlag(String judgeFlag) {
		this.judgeFlag = judgeFlag;
	}

	public String getEnableOutput() {
		return enableOutput;
	}

	public void setEnableOutput(String enableOutput) {
		this.enableOutput = enableOutput;
	}

	public String getEnableUpdate() {
		return enableUpdate;
	}

	public void setEnableUpdate(String enableUpdate) {
		this.enableUpdate = enableUpdate;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getBuken1AddressIka() {
		return buken1AddressIka;
	}

	public void setBuken1AddressIka(String buken1AddressIka) {
		this.buken1AddressIka = buken1AddressIka;
	}

	public String getBuken1Daisu() {
		return buken1Daisu;
	}

	public void setBuken1Daisu(String buken1Daisu) {
		this.buken1Daisu = buken1Daisu;
	}

	public String getBuken1Katasiki() {
		return buken1Katasiki;
	}

	public void setBuken1Katasiki(String buken1Katasiki) {
		this.buken1Katasiki = buken1Katasiki;
	}

	public String getBuken1Kubun() {
		return buken1Kubun;
	}

	public void setBuken1Kubun(String buken1Kubun) {
		this.buken1Kubun = buken1Kubun;
	}

	public String getBuken1MakeBango() {
		return buken1MakeBango;
	}

	public void setBuken1MakeBango(String buken1MakeBango) {
		this.buken1MakeBango = buken1MakeBango;
	}

	public String getBuken1MakerNm() {
		return buken1MakerNm;
	}

	public void setBuken1MakerNm(String buken1MakerNm) {
		this.buken1MakerNm = buken1MakerNm;
	}

	public String getBuken1Nm() {
		return buken1Nm;
	}

	public void setBuken1Nm(String buken1Nm) {
		this.buken1Nm = buken1Nm;
	}

	public String getBuken1PostNo() {
		return buken1PostNo;
	}

	public void setBuken1PostNo(String buken1PostNo) {
		this.buken1PostNo = buken1PostNo;
	}

	public String getBuken2AddressIka() {
		return buken2AddressIka;
	}

	public void setBuken2AddressIka(String buken2AddressIka) {
		this.buken2AddressIka = buken2AddressIka;
	}

	public String getBuken2Daisu() {
		return buken2Daisu;
	}

	public void setBuken2Daisu(String buken2Daisu) {
		this.buken2Daisu = buken2Daisu;
	}

	public String getBuken2Katasiki() {
		return buken2Katasiki;
	}

	public void setBuken2Katasiki(String buken2Katasiki) {
		this.buken2Katasiki = buken2Katasiki;
	}

	public String getBuken2Kubun() {
		return buken2Kubun;
	}

	public void setBuken2Kubun(String buken2Kubun) {
		this.buken2Kubun = buken2Kubun;
	}

	public String getBuken2MakeBango() {
		return buken2MakeBango;
	}

	public void setBuken2MakeBango(String buken2MakeBango) {
		this.buken2MakeBango = buken2MakeBango;
	}

	public String getBuken2MakerNm() {
		return buken2MakerNm;
	}

	public void setBuken2MakerNm(String buken2MakerNm) {
		this.buken2MakerNm = buken2MakerNm;
	}

	public String getBuken2Nm() {
		return buken2Nm;
	}

	public void setBuken2Nm(String buken2Nm) {
		this.buken2Nm = buken2Nm;
	}

	public String getBuken2PostNo() {
		return buken2PostNo;
	}

	public void setBuken2PostNo(String buken2PostNo) {
		this.buken2PostNo = buken2PostNo;
	}

	public String getBuken3AddressIka() {
		return buken3AddressIka;
	}

	public void setBuken3AddressIka(String buken3AddressIka) {
		this.buken3AddressIka = buken3AddressIka;
	}

	public String getBuken3Daisu() {
		return buken3Daisu;
	}

	public void setBuken3Daisu(String buken3Daisu) {
		this.buken3Daisu = buken3Daisu;
	}

	public String getBuken3Katasiki() {
		return buken3Katasiki;
	}

	public void setBuken3Katasiki(String buken3Katasiki) {
		this.buken3Katasiki = buken3Katasiki;
	}

	public String getBuken3Kubun() {
		return buken3Kubun;
	}

	public void setBuken3Kubun(String buken3Kubun) {
		this.buken3Kubun = buken3Kubun;
	}

	public String getBuken3MakeBango() {
		return buken3MakeBango;
	}

	public void setBuken3MakeBango(String buken3MakeBango) {
		this.buken3MakeBango = buken3MakeBango;
	}

	public String getBuken3MakerNm() {
		return buken3MakerNm;
	}

	public void setBuken3MakerNm(String buken3MakerNm) {
		this.buken3MakerNm = buken3MakerNm;
	}

	public String getBuken3Nm() {
		return buken3Nm;
	}

	public void setBuken3Nm(String buken3Nm) {
		this.buken3Nm = buken3Nm;
	}

	public String getBuken3PostNo() {
		return buken3PostNo;
	}

	public void setBuken3PostNo(String buken3PostNo) {
		this.buken3PostNo = buken3PostNo;
	}

	public String getBuken4AddressIka() {
		return buken4AddressIka;
	}

	public void setBuken4AddressIka(String buken4AddressIka) {
		this.buken4AddressIka = buken4AddressIka;
	}

	public String getBuken4Daisu() {
		return buken4Daisu;
	}

	public void setBuken4Daisu(String buken4Daisu) {
		this.buken4Daisu = buken4Daisu;
	}

	public String getBuken4Katasiki() {
		return buken4Katasiki;
	}

	public void setBuken4Katasiki(String buken4Katasiki) {
		this.buken4Katasiki = buken4Katasiki;
	}

	public String getBuken4Kubun() {
		return buken4Kubun;
	}

	public void setBuken4Kubun(String buken4Kubun) {
		this.buken4Kubun = buken4Kubun;
	}

	public String getBuken4MakeBango() {
		return buken4MakeBango;
	}

	public void setBuken4MakeBango(String buken4MakeBango) {
		this.buken4MakeBango = buken4MakeBango;
	}

	public String getBuken4MakerNm() {
		return buken4MakerNm;
	}

	public void setBuken4MakerNm(String buken4MakerNm) {
		this.buken4MakerNm = buken4MakerNm;
	}

	public String getBuken4Nm() {
		return buken4Nm;
	}

	public void setBuken4Nm(String buken4Nm) {
		this.buken4Nm = buken4Nm;
	}

	public String getBuken4PostNo() {
		return buken4PostNo;
	}

	public void setBuken4PostNo(String buken4PostNo) {
		this.buken4PostNo = buken4PostNo;
	}

	public String getBuken5AddressIka() {
		return buken5AddressIka;
	}

	public void setBuken5AddressIka(String buken5AddressIka) {
		this.buken5AddressIka = buken5AddressIka;
	}

	public String getBuken5Daisu() {
		return buken5Daisu;
	}

	public void setBuken5Daisu(String buken5Daisu) {
		this.buken5Daisu = buken5Daisu;
	}

	public String getBuken5Katasiki() {
		return buken5Katasiki;
	}

	public void setBuken5Katasiki(String buken5Katasiki) {
		this.buken5Katasiki = buken5Katasiki;
	}

	public String getBuken5Kubun() {
		return buken5Kubun;
	}

	public void setBuken5Kubun(String buken5Kubun) {
		this.buken5Kubun = buken5Kubun;
	}

	public String getBuken5MakeBango() {
		return buken5MakeBango;
	}

	public void setBuken5MakeBango(String buken5MakeBango) {
		this.buken5MakeBango = buken5MakeBango;
	}

	public String getBuken5MakerNm() {
		return buken5MakerNm;
	}

	public void setBuken5MakerNm(String buken5MakerNm) {
		this.buken5MakerNm = buken5MakerNm;
	}

	public String getBuken5Nm() {
		return buken5Nm;
	}

	public void setBuken5Nm(String buken5Nm) {
		this.buken5Nm = buken5Nm;
	}

	public String getBuken5PostNo() {
		return buken5PostNo;
	}

	public void setBuken5PostNo(String buken5PostNo) {
		this.buken5PostNo = buken5PostNo;
	}

	/**
	 * @return buken1ItomodelCd
	 */
	public String getBuken1ItomodelCd() {
		return buken1ItomodelCd;
	}

	/**
	 * @param buken1ItomodelCd 設定する buken1ItomodelCd
	 */
	public void setBuken1ItomodelCd(String buken1ItomodelCd) {
		this.buken1ItomodelCd = buken1ItomodelCd;
	}

	/**
	 * @return buken2ItomodelCd
	 */
	public String getBuken2ItomodelCd() {
		return buken2ItomodelCd;
	}

	/**
	 * @param buken2ItomodelCd 設定する buken2ItomodelCd
	 */
	public void setBuken2ItomodelCd(String buken2ItomodelCd) {
		this.buken2ItomodelCd = buken2ItomodelCd;
	}

	/**
	 * @return buken3ItomodelCd
	 */
	public String getBuken3ItomodelCd() {
		return buken3ItomodelCd;
	}

	/**
	 * @param buken3ItomodelCd 設定する buken3ItomodelCd
	 */
	public void setBuken3ItomodelCd(String buken3ItomodelCd) {
		this.buken3ItomodelCd = buken3ItomodelCd;
	}

	/**
	 * @return buken4ItomodelCd
	 */
	public String getBuken4ItomodelCd() {
		return buken4ItomodelCd;
	}

	/**
	 * @param buken4ItomodelCd 設定する buken4ItomodelCd
	 */
	public void setBuken4ItomodelCd(String buken4ItomodelCd) {
		this.buken4ItomodelCd = buken4ItomodelCd;
	}

	/**
	 * @return buken5ItomodelCd
	 */
	public String getBuken5ItomodelCd() {
		return buken5ItomodelCd;
	}

	/**
	 * @param buken5ItomodelCd 設定する buken5ItomodelCd
	 */
	public void setBuken5ItomodelCd(String buken5ItomodelCd) {
		this.buken5ItomodelCd = buken5ItomodelCd;
	}

	public String getGuarantorCls() {
		return guarantorCls;
	}

	public void setGuarantorCls(String guarantorCls) {
		this.guarantorCls = guarantorCls;
	}

	public String getHosyo1AddressKana() {
		return hosyo1AddressKana;
	}

	public void setHosyo1AddressKana(String hosyo1AddressKana) {
		this.hosyo1AddressKana = hosyo1AddressKana;
	}

	public String getHosyo1AddressKanaIka() {
		return hosyo1AddressKanaIka;
	}

	public void setHosyo1AddressKanaIka(String hosyo1AddressKanaIka) {
		this.hosyo1AddressKanaIka = hosyo1AddressKanaIka;
	}

	public String getHosyo1AddressKanzi() {
		return hosyo1AddressKanzi;
	}

	public void setHosyo1AddressKanzi(String hosyo1AddressKanzi) {
		this.hosyo1AddressKanzi = hosyo1AddressKanzi;
	}

	public String getHosyo1AddressKanziIka() {
		return hosyo1AddressKanziIka;
	}

	public void setHosyo1AddressKanziIka(String hosyo1AddressKanziIka) {
		this.hosyo1AddressKanziIka = hosyo1AddressKanziIka;
	}

	public String getHosyo1PostNo() {
		return hosyo1PostNo;
	}

	public void setHosyo1PostNo(String hosyo1PostNo) {
		this.hosyo1PostNo = hosyo1PostNo;
	}

	public String getHosyo1Tel() {
		return hosyo1Tel;
	}

	public void setHosyo1Tel(String hosyo1Tel) {
		this.hosyo1Tel = hosyo1Tel;
	}

	public String getHosyo2AddressKana() {
		return hosyo2AddressKana;
	}

	public void setHosyo2AddressKana(String hosyo2AddressKana) {
		this.hosyo2AddressKana = hosyo2AddressKana;
	}

	public String getHosyo2AddressKanaIka() {
		return hosyo2AddressKanaIka;
	}

	public void setHosyo2AddressKanaIka(String hosyo2AddressKanaIka) {
		this.hosyo2AddressKanaIka = hosyo2AddressKanaIka;
	}

	public String getHosyo2AddressKanzi() {
		return hosyo2AddressKanzi;
	}

	public void setHosyo2AddressKanzi(String hosyo2AddressKanzi) {
		this.hosyo2AddressKanzi = hosyo2AddressKanzi;
	}

	public String getHosyo2AddressKanziIka() {
		return hosyo2AddressKanziIka;
	}

	public void setHosyo2AddressKanziIka(String hosyo2AddressKanziIka) {
		this.hosyo2AddressKanziIka = hosyo2AddressKanziIka;
	}

	public String getHosyo2PostNo() {
		return hosyo2PostNo;
	}

	public void setHosyo2PostNo(String hosyo2PostNo) {
		this.hosyo2PostNo = hosyo2PostNo;
	}

	public String getHosyo2Tel() {
		return hosyo2Tel;
	}

	public void setHosyo2Tel(String hosyo2Tel) {
		this.hosyo2Tel = hosyo2Tel;
	}

	public String getHosyo3PostNo() {
		return hosyo3PostNo;
	}

	public void setHosyo3PostNo(String hosyo3PostNo) {
		this.hosyo3PostNo = hosyo3PostNo;
	}

	public String getHosyo3AddressKanzi() {
		return hosyo3AddressKanzi;
	}

	public void setHosyo3AddressKanzi(String hosyo3AddressKanzi) {
		this.hosyo3AddressKanzi = hosyo3AddressKanzi;
	}

	public String getHosyo3AddressKanziIka() {
		return hosyo3AddressKanziIka;
	}

	public void setHosyo3AddressKanziIka(String hosyo3AddressKanziIka) {
		this.hosyo3AddressKanziIka = hosyo3AddressKanziIka;
	}

	public String getHosyo3AddressKana() {
		return hosyo3AddressKana;
	}

	public void setHosyo3AddressKana(String hosyo3AddressKana) {
		this.hosyo3AddressKana = hosyo3AddressKana;
	}

	public String getHosyo3AddressKanaIka() {
		return hosyo3AddressKanaIka;
	}

	public void setHosyo3AddressKanaIka(String hosyo3AddressKanaIka) {
		this.hosyo3AddressKanaIka = hosyo3AddressKanaIka;
	}

	public String getHosyo3Tel() {
		return hosyo3Tel;
	}

	public void setHosyo3Tel(String hosyo3Tel) {
		this.hosyo3Tel = hosyo3Tel;
	}

	public String getKeiyakuZyoukenLeaseMonth() {
		return keiyakuZyoukenLeaseMonth;
	}

	public void setKeiyakuZyoukenLeaseMonth(String keiyakuZyoukenLeaseMonth) {
		this.keiyakuZyoukenLeaseMonth = keiyakuZyoukenLeaseMonth;
	}

	public String getKeiyakuZyoukenLeaseTime() {
		return keiyakuZyoukenLeaseTime;
	}

	public void setKeiyakuZyoukenLeaseTime(String keiyakuZyoukenLeaseTime) {
		this.keiyakuZyoukenLeaseTime = keiyakuZyoukenLeaseTime;
	}

	public String getKeiyakuZyoukenLeaseTotal() {
		return keiyakuZyoukenLeaseTotal;
	}

	public void setKeiyakuZyoukenLeaseTotal(String keiyakuZyoukenLeaseTotal) {
		this.keiyakuZyoukenLeaseTotal = keiyakuZyoukenLeaseTotal;
	}

	public String getKeiyakuZyoukenReLeaseTotal() {
		return keiyakuZyoukenReLeaseTotal;
	}

	public void setKeiyakuZyoukenReLeaseTotal(String keiyakuZyoukenReLeaseTotal) {
		this.keiyakuZyoukenReLeaseTotal = keiyakuZyoukenReLeaseTotal;
	}

	public String getPostCd() {
		return postCd;
	}

	public void setPostCd(String postCd) {
		this.postCd = postCd;
	}

	public String getSaledeptCd() {
		return saledeptCd;
	}

	public void setSaledeptCd(String saledeptCd) {
		this.saledeptCd = saledeptCd;
	}

	public String getSaledeptNm() {
		return saledeptNm;
	}

	public void setSaledeptNm(String saledeptNm) {
		this.saledeptNm = saledeptNm;
	}

	public String getStoreCd() {
		return storeCd;
	}

	public void setStoreCd(String storeCd) {
		this.storeCd = storeCd;
	}

	public String getStoreNm() {
		return storeNm;
	}

	public void setStoreNm(String storeNm) {
		this.storeNm = storeNm;
	}

	public String getStoreTantouNm() {
		return storeTantouNm;
	}

	public void setStoreTantouNm(String storeTantouNm) {
		this.storeTantouNm = storeTantouNm;
	}

	public String getSyoninBango() {
		return syoninBango;
	}

	public void setSyoninBango(String syoninBango) {
		this.syoninBango = syoninBango;
	}

	public String getTelphone() {
		return telphone;
	}

	public void setTelphone(String telphone) {
		this.telphone = telphone;
	}

	public String getTinsyakuAddressKana() {
		return tinsyakuAddressKana;
	}

	public void setTinsyakuAddressKana(String tinsyakuAddressKana) {
		this.tinsyakuAddressKana = tinsyakuAddressKana;
	}

	public String getTinsyakuAddressKanaIka() {
		return tinsyakuAddressKanaIka;
	}

	public void setTinsyakuAddressKanaIka(String tinsyakuAddressKanaIka) {
		this.tinsyakuAddressKanaIka = tinsyakuAddressKanaIka;
	}

	public String getTinsyakuAddressKanzi() {
		return tinsyakuAddressKanzi;
	}

	public void setTinsyakuAddressKanzi(String tinsyakuAddressKanzi) {
		this.tinsyakuAddressKanzi = tinsyakuAddressKanzi;
	}

	public String getTinsyakuAddressKanziIka() {
		return tinsyakuAddressKanziIka;
	}

	public void setTinsyakuAddressKanziIka(String tinsyakuAddressKanziIka) {
		this.tinsyakuAddressKanziIka = tinsyakuAddressKanziIka;
	}

	public String getTinsyakuMail() {
		return tinsyakuMail;
	}

	public void setTinsyakuMail(String tinsyakuMail) {
		this.tinsyakuMail = tinsyakuMail;
	}

	public String getTinsyakuMosikomiKana() {
		return tinsyakuMosikomiKana;
	}

	public void setTinsyakuMosikomiKana(String tinsyakuMosikomiKana) {
		this.tinsyakuMosikomiKana = tinsyakuMosikomiKana;
	}

	public String getTinsyakuMosikomiKanzi() {
		return tinsyakuMosikomiKanzi;
	}

	public void setTinsyakuMosikomiKanzi(String tinsyakuMosikomiKanzi) {
		this.tinsyakuMosikomiKanzi = tinsyakuMosikomiKanzi;
	}

	public String getTinsyakuPostNo() {
		return tinsyakuPostNo;
	}

	public void setTinsyakuPostNo(String tinsyakuPostNo) {
		this.tinsyakuPostNo = tinsyakuPostNo;
	}

	public String getTinsyakuTel() {
		return tinsyakuTel;
	}

	public void setTinsyakuTel(String tinsyakuTel) {
		this.tinsyakuTel = tinsyakuTel;
	}

	public String getTinsyakuZyogoKana() {
		return tinsyakuZyogoKana;
	}

	public void setTinsyakuZyogoKana(String tinsyakuZyogoKana) {
		this.tinsyakuZyogoKana = tinsyakuZyogoKana;
	}

	public String getTinsyakuZyogoKanzi() {
		return tinsyakuZyogoKanzi;
	}

	public void setTinsyakuZyogoKanzi(String tinsyakuZyogoKanzi) {
		this.tinsyakuZyogoKanzi = tinsyakuZyogoKanzi;
	}

	public String getVersion() {
		return version;
	}

	public void setVersion(String version) {
		this.version = version;
	}

	public String getYakusyokuKana() {
		return yakusyokuKana;
	}

	public void setYakusyokuKana(String yakusyokuKana) {
		this.yakusyokuKana = yakusyokuKana;
	}

	public String getYakusyokuKanzi() {
		return yakusyokuKanzi;
	}

	public void setYakusyokuKanzi(String yakusyokuKanzi) {
		this.yakusyokuKanzi = yakusyokuKanzi;
	}

	public String getAddressIka() {
		return addressIka;
	}

	public void setAddressIka(String addressIka) {
		this.addressIka = addressIka;
	}

	public String getBuken1instalationmunicipalityKanjiNm() {
		return buken1instalationmunicipalityKanjiNm;
	}

	public void setBuken1instalationmunicipalityKanjiNm(String buken1instalationmunicipalityKanjiNm) {
		this.buken1instalationmunicipalityKanjiNm = buken1instalationmunicipalityKanjiNm;
	}

	public String getBuken2instalationmunicipalityKanjiNm() {
		return buken2instalationmunicipalityKanjiNm;
	}

	public void setBuken2instalationmunicipalityKanjiNm(String buken2instalationmunicipalityKanjiNm) {
		this.buken2instalationmunicipalityKanjiNm = buken2instalationmunicipalityKanjiNm;
	}

	public String getBuken3instalationmunicipalityKanjiNm() {
		return buken3instalationmunicipalityKanjiNm;
	}

	public void setBuken3instalationmunicipalityKanjiNm(String buken3instalationmunicipalityKanjiNm) {
		this.buken3instalationmunicipalityKanjiNm = buken3instalationmunicipalityKanjiNm;
	}

	public String getBuken4instalationmunicipalityKanjiNm() {
		return buken4instalationmunicipalityKanjiNm;
	}

	public void setBuken4instalationmunicipalityKanjiNm(String buken4instalationmunicipalityKanjiNm) {
		this.buken4instalationmunicipalityKanjiNm = buken4instalationmunicipalityKanjiNm;
	}

	public String getBuken5instalationmunicipalityKanjiNm() {
		return buken5instalationmunicipalityKanjiNm;
	}

	public void setBuken5instalationmunicipalityKanjiNm(String buken5instalationmunicipalityKanjiNm) {
		this.buken5instalationmunicipalityKanjiNm = buken5instalationmunicipalityKanjiNm;
	}

	public String getCorporatedesignationbacls() {
		return corporatedesignationbacls;
	}

	public void setCorporatedesignationbacls(String corporatedesignationbacls) {
		this.corporatedesignationbacls = corporatedesignationbacls;
	}

	public String getPriceRadio() {
		return priceRadio;
	}

	public void setPriceRadio(String priceRadio) {
		this.priceRadio = priceRadio;
	}

	public String getInputMoney() {
		return inputMoney;
	}

	public void setInputMoney(String inputMoney) {
		this.inputMoney = inputMoney;
	}

	public String getSanyoAgent() {
		return sanyoAgent;
	}

	public void setSanyoAgent(String sanyoAgent) {
		this.sanyoAgent = sanyoAgent;
	}

	public String getPdfdistinguish() {
		return pdfdistinguish;
	}

	public void setPdfdistinguish(String pdfdistinguish) {
		this.pdfdistinguish = pdfdistinguish;
	}

	public int getNumSeq() {
		return numSeq;
	}

	public void setNumSeq(int numSeq) {
		this.numSeq = numSeq;
	}

	public int getAnkNum() {
		return ankNum;
	}

	public void setAnkNum(int ankNum) {
		this.ankNum = ankNum;
	}

	public String getWebMouNo() {
		return webMouNo;
	}

	public void setWebMouNo(String webMouNo) {
		this.webMouNo = webMouNo;
	}

	public String getAnkCreatorCd() {
		return ankCreatorCd;
	}

	public void setAnkCreatorCd(String ankCreatorCd) {
		this.ankCreatorCd = ankCreatorCd;
	}

	/**
	 * @return gu_allfees
	 */
	public String getGu_allfees() {
		return gu_allfees;
	}

	/**
	 * @param gu_allfees 設定する gu_allfees
	 */
	public void setGu_allfees(String gu_allfees) {
		this.gu_allfees = gu_allfees;
	}

	/**
	 * @return gu_ankkeino
	 */
	public String getGu_ankkeino() {
		return gu_ankkeino;
	}

	/**
	 * @param gu_ankkeino 設定する gu_ankkeino
	 */
	public void setGu_ankkeino(String gu_ankkeino) {
		this.gu_ankkeino = gu_ankkeino;
	}

	/**
	 * @return gu_ankkeiymd
	 */
	public String getGu_ankkeiymd() {
		return gu_ankkeiymd;
	}

	/**
	 * @param gu_ankkeiymd 設定する gu_ankkeiymd
	 */
	public void setGu_ankkeiymd(String gu_ankkeiymd) {
		this.gu_ankkeiymd = gu_ankkeiymd;
	}

	/**
	 * @return gu_cnt_amt
	 */
	public String getGu_cnt_amt() {
		return gu_cnt_amt;
	}

	/**
	 * @param gu_cnt_amt 設定する gu_cnt_amt
	 */
	public void setGu_cnt_amt(String gu_cnt_amt) {
		this.gu_cnt_amt = gu_cnt_amt;
	}

	/**
	 * @return gu_finaldate
	 */
	public String getGu_finaldate() {
		return gu_finaldate;
	}

	/**
	 * @param gu_finaldate 設定する gu_finaldate
	 */
	public void setGu_finaldate(String gu_finaldate) {
		this.gu_finaldate = gu_finaldate;
	}

	/**
	 * @return gu_finalmonth
	 */
	public String getGu_finalmonth() {
		return gu_finalmonth;
	}

	/**
	 * @param gu_finalmonth 設定する gu_finalmonth
	 */
	public void setGu_finalmonth(String gu_finalmonth) {
		this.gu_finalmonth = gu_finalmonth;
	}

	/**
	 * @return gu_kaiyakukin
	 */
	public String getGu_kaiyakukin() {
		return gu_kaiyakukin;
	}

	/**
	 * @param gu_kaiyakukin 設定する gu_kaiyakukin
	 */
	public void setGu_kaiyakukin(String gu_kaiyakukin) {
		this.gu_kaiyakukin = gu_kaiyakukin;
	}

	/**
	 * @return gu_kintax
	 */
	public String getGu_kintax() {
		return gu_kintax;
	}

	/**
	 * @param gu_kintax 設定する gu_kintax
	 */
	public void setGu_kintax(String gu_kintax) {
		this.gu_kintax = gu_kintax;
	}

	/**
	 * @return gu_moushikananam
	 */
	public String getGu_moushikananam() {
		return gu_moushikananam;
	}

	/**
	 * @param gu_moushikananam 設定する gu_moushikananam
	 */
	public void setGu_moushikananam(String gu_moushikananam) {
		this.gu_moushikananam = gu_moushikananam;
	}

	/**
	 * @return gu_knjhinnam
	 */
	public String getGu_knjhinnam() {
		return gu_knjhinnam;
	}

	/**
	 * @param gu_knjhinnam 設定する gu_knjhinnam
	 */
	public void setGu_knjhinnam(String gu_knjhinnam) {
		this.gu_knjhinnam = gu_knjhinnam;
	}

	/**
	 * @return spage_hyouji
	 */
	public String getSpage_hyouji() {
		return Spage_hyouji;
	}

	/**
	 * @param spage_hyouji 設定する spage_hyouji
	 */
	public void setSpage_hyouji(String spage_hyouji) {
		Spage_hyouji = spage_hyouji;
	}

	/**
	 * @return gu_knjjusho
	 */
	public String getGu_knjjusho() {
		return gu_knjjusho;
	}

	/**
	 * @param gu_knjjusho 設定する gu_knjjusho
	 */
	public void setGu_knjjusho(String gu_knjjusho) {
		this.gu_knjjusho = gu_knjjusho;
	}

	/**
	 * @return gu_knjkeinam
	 */
	public String getGu_knjkeinam() {
		return gu_knjkeinam;
	}

	/**
	 * @param gu_knjkeinam 設定する gu_knjkeinam
	 */
	public void setGu_knjkeinam(String gu_knjkeinam) {
		this.gu_knjkeinam = gu_knjkeinam;
	}

	/**
	 * @return gu_numgetgak
	 */
	public String getGu_numgetgak() {
		return gu_numgetgak;
	}

	/**
	 * @param gu_numgetgak 設定する gu_numgetgak
	 */
	public void setGu_numgetgak(String gu_numgetgak) {
		this.gu_numgetgak = gu_numgetgak;
	}

	/**
	 * @return gu_numkeicnt
	 */
	public String getGu_numkeicnt() {
		return gu_numkeicnt;
	}

	/**
	 * @param gu_numkeicnt 設定する gu_numkeicnt
	 */
	public void setGu_numkeicnt(String gu_numkeicnt) {
		this.gu_numkeicnt = gu_numkeicnt;
	}

	// ADD BY SUNJIAYANG FOR 解約書情報 2013/12/04 START

	/**
	 * @return kaiyakuFlg
	 */
	public String getKaiyakuFlg() {
		return kaiyakuFlg;
	}

	/**
	 * @param kaiyakuFlg 設定する kaiyakuFlg
	 */
	public void setKaiyakuFlg(String kaiyakuFlg) {
		this.kaiyakuFlg = kaiyakuFlg;
	}

	/**
	 * @return noMoneyFlg
	 */
	public String getNoMoneyFlg() {
		return noMoneyFlg;
	}

	/**
	 * @param noMoneyFlg 設定する noMoneyFlg
	 */
	public void setNoMoneyFlg(String noMoneyFlg) {
		this.noMoneyFlg = noMoneyFlg;
	}

	/**
	 * @return partners_cd
	 */
	public String getPartners_cd() {
		return partners_cd;
	}

	/**
	 * @param partners_cd 設定する partners_cd
	 */
	public void setPartners_cd(String partners_cd) {
		this.partners_cd = partners_cd;
	}

	/**
	 * @return enableOutputForPdf
	 */
	public String getEnableOutputForPdf() {
		return enableOutputForPdf;
	}

	/**
	 * @param enableOutputForPdf 設定する enableOutputForPdf
	 */
	public void setEnableOutputForPdf(String enableOutputForPdf) {
		this.enableOutputForPdf = enableOutputForPdf;
	}

	public String getGu_ankkeino1() {
		return gu_ankkeino1;
	}

	public void setGu_ankkeino1(String gu_ankkeino1) {
		this.gu_ankkeino1 = gu_ankkeino1;
	}

	public String getAplAmt() {
		return aplAmt;
	}

	public void setAplAmt(String aplAmt) {
		this.aplAmt = aplAmt;
	}

	/**
	 * @return pdfcoverFlg
	 */
	public String getPdfcoverFlg() {
		return pdfcoverFlg;
	}

	/**
	 * @param pdfcoverFlg 設定する pdfcoverFlg
	 */
	public void setPdfcoverFlg(String pdfcoverFlg) {
		this.pdfcoverFlg = pdfcoverFlg;
	}

	/**
	 * @return pdfstoreFlg
	 */
	public String getPdfstoreFlg() {
		return pdfstoreFlg;
	}

	/**
	 * @param pdfstoreFlg 設定する pdfstoreFlg
	 */
	public void setPdfstoreFlg(String pdfstoreFlg) {
		this.pdfstoreFlg = pdfstoreFlg;
	}

	/**
	 * @return applicantcls
	 */
	public String getApplicantcls() {
		return applicantcls;
	}

	/**
	 * @return tinsyakuAddressCD
	 */
	public String getTinsyakuAddressCD() {
		return tinsyakuAddressCD;
	}

	/**
	 * @param tinsyakuAddressCD 設定する tinsyakuAddressCD
	 */
	public void setTinsyakuAddressCD(String tinsyakuAddressCD) {
		this.tinsyakuAddressCD = tinsyakuAddressCD;
	}

	/**
	 * @return tinsyakuAddressKana_shiku
	 */
	public String getTinsyakuAddressKana_shiku() {
		return tinsyakuAddressKana_shiku;
	}

	/**
	 * @param tinsyakuAddressKana_shiku 設定する tinsyakuAddressKana_shiku
	 */
	public void setTinsyakuAddressKana_shiku(String tinsyakuAddressKana_shiku) {
		this.tinsyakuAddressKana_shiku = tinsyakuAddressKana_shiku;
	}

	/**
	 * @return tinsyakuAddressKanzi_shiku
	 */
	public String getTinsyakuAddressKanzi_shiku() {
		return tinsyakuAddressKanzi_shiku;
	}

	/**
	 * @param tinsyakuAddressKanzi_shiku 設定する tinsyakuAddressKanzi_shiku
	 */
	public void setTinsyakuAddressKanzi_shiku(String tinsyakuAddressKanzi_shiku) {
		this.tinsyakuAddressKanzi_shiku = tinsyakuAddressKanzi_shiku;
	}

	/**
	 * @param applicantcls 設定する applicantcls
	 */
	public void setApplicantcls(String applicantcls) {
		this.applicantcls = applicantcls;
	}

	/**
	 * @return syakukinmuKanzi
	 */
	public String getSyakukinmuKanzi() {
		return syakukinmuKanzi;
	}

	/**
	 * @return syakukinmuKana
	 */
	public String getSyakukinmuKana() {
		return syakukinmuKana;
	}

	/**
	 * @param syakukinmuKana 設定する syakukinmuKana
	 */
	public void setSyakukinmuKana(String syakukinmuKana) {
		this.syakukinmuKana = syakukinmuKana;
	}

	/**
	 * @return syakukinmuAddressKanziIka
	 */
	public String getSyakukinmuAddressKanziIka() {
		return syakukinmuAddressKanziIka;
	}

	/**
	 * @param syakukinmuAddressKanziIka 設定する syakukinmuAddressKanziIka
	 */
	public void setSyakukinmuAddressKanziIka(String syakukinmuAddressKanziIka) {
		this.syakukinmuAddressKanziIka = syakukinmuAddressKanziIka;
	}

	/**
	 * @param syakukinmuKanzi 設定する syakukinmuKanzi
	 */
	public void setSyakukinmuKanzi(String syakukinmuKanzi) {
		this.syakukinmuKanzi = syakukinmuKanzi;
	}

	/**
	 * @return syakukinmuAddressKanaIka
	 */
	public String getSyakukinmuAddressKanaIka() {
		return syakukinmuAddressKanaIka;
	}

	/**
	 * @param syakukinmuAddressKanaIka 設定する syakukinmuAddressKanaIka
	 */
	public void setSyakukinmuAddressKanaIka(String syakukinmuAddressKanaIka) {
		this.syakukinmuAddressKanaIka = syakukinmuAddressKanaIka;
	}

	/**
	 * @return syakukinmuPostNo
	 */
	public String getSyakukinmuPostNo() {
		return syakukinmuPostNo;
	}

	/**
	 * @param syakukinmuPostNo 設定する syakukinmuPostNo
	 */
	public void setSyakukinmuPostNo(String syakukinmuPostNo) {
		this.syakukinmuPostNo = syakukinmuPostNo;
	}

	/**
	 * @return syakukinmuAddressCD
	 */
	public String getSyakukinmuAddressCD() {
		return syakukinmuAddressCD;
	}

	/**
	 * @param syakukinmuAddressCD 設定する syakukinmuAddressCD
	 */
	public void setSyakukinmuAddressCD(String syakukinmuAddressCD) {
		this.syakukinmuAddressCD = syakukinmuAddressCD;
	}

	/**
	 * @return syakukinmuAddressKanzi
	 */
	public String getSyakukinmuAddressKanzi() {
		return syakukinmuAddressKanzi;
	}

	/**
	 * @param syakukinmuAddressKanzi 設定する syakukinmuAddressKanzi
	 */
	public void setSyakukinmuAddressKanzi(String syakukinmuAddressKanzi) {
		this.syakukinmuAddressKanzi = syakukinmuAddressKanzi;
	}

	/**
	 * @return syakukinmuAddressKana
	 */
	public String getSyakukinmuAddressKana() {
		return syakukinmuAddressKana;
	}

	/**
	 * @param syakukinmuAddressKana 設定する syakukinmuAddressKana
	 */
	public void setSyakukinmuAddressKana(String syakukinmuAddressKana) {
		this.syakukinmuAddressKana = syakukinmuAddressKana;
	}

	/**
	 * @return syakukinmuTel
	 */
	public String getSyakukinmuTel() {
		return syakukinmuTel;
	}

	/**
	 * @param syakukinmuTel 設定する syakukinmuTel
	 */
	public void setSyakukinmuTel(String syakukinmuTel) {
		this.syakukinmuTel = syakukinmuTel;
	}

	public String getSecomEmFlg() {
		return secomEmFlg;
	}

	public void setSecomEmFlg(String secomEmFlg) {
		this.secomEmFlg = secomEmFlg;
	}

	/** 提携マス番号 */
	private String teikeiCd;

	/** 保証人List */
	private List guarantList = new AutoArrayList(A027Dto04.class);

	/** 添付ファイル有無フラグ */
	private String attFilepreFlg;

	/** サプライヤ営業所コード */
	private String supplierEigyousyoCd;

	/** ファイルList */
	private List fileList;

	/** 取引種類区分 */
	private String dealkdkbn;

	/** 様式名称 */
	private String indYoshikiName;

	/**
	 * 提携マス番号を取得する
	 */
	public String getTeikeiCd() {
		return teikeiCd;
	}

	/**
	 * 提携マス番号をセットする
	 */
	public void setTeikeiCd(String teikeiCd) {
		this.teikeiCd = teikeiCd;
	}

	/**
	 * 保証人Listを取得する
	 */
	public List getGuarantList() {
		return guarantList;
	}

	/**
	 * 保証人Listをセットする
	 */
	public void setGuarantList(List guarantList) {
		this.guarantList = guarantList;
	}

	/**
	 * 添付ファイル有無フラグを取得する
	 */
	public String getAttFilepreFlg() {
		return attFilepreFlg;
	}

	/**
	 * 添付ファイル有無フラグをセットする
	 */
	public void setAttFilepreFlg(String attFilepreFlg) {
		this.attFilepreFlg = attFilepreFlg;
	}

	/**
	 * サプライヤ営業所コードを取得する
	 */
	public String getSupplierEigyousyoCd() {
		return supplierEigyousyoCd;
	}

	/**
	 * サプライヤ営業所コードをセットする
	 */
	public void setSupplierEigyousyoCd(String supplierEigyousyoCd) {
		this.supplierEigyousyoCd = supplierEigyousyoCd;
	}

	/**
	 * ファイルListを取得する
	 */
	public List getFileList() {
		return fileList;
	}

	/**
	 * ファイルListをセットする
	 */
	public void setFileList(List fileList) {
		this.fileList = fileList;
	}

	/**
	 * 取引種類区分を取得する
	 */
	public String getDealkdkbn() {
		return dealkdkbn;
	}

	/**
	 * 取引種類区分をセットする
	 */
	public void setDealkdkbn(String dealkdkbn) {
		this.dealkdkbn = dealkdkbn;
	}

	/**
	 * 様式名称を取得する
	 */
	public String getIndYoshikiName() {
		return indYoshikiName;
	}

	/**
	 * 様式名称をセットする
	 */
	public void setIndYoshikiName(String indYoshikiName) {
		this.indYoshikiName = indYoshikiName;
	}

	/**
	 * 賃借人（甲） 勤務先部署名漢字 (PDF)を取得する
	 */
	public String getPdfSyakukinmuKanzi() {
		return pdfSyakukinmuKanzi;
	}

	/**
	 * 賃借人（甲） 勤務先部署名漢字 (PDF)をセットする
	 */
	public void setPdfSyakukinmuKanzi(String pdfSyakukinmuKanzi) {
		this.pdfSyakukinmuKanzi = pdfSyakukinmuKanzi;
	}

	/**
	 * 賃借人（甲） 勤務先部署名カナ (PDF)を取得する
	 */
	public String getPdfSyakukinmuKana() {
		return pdfSyakukinmuKana;
	}

	/**
	 * 賃借人（甲） 勤務先部署名カナ (PDF)をセットする
	 */
	public void setPdfSyakukinmuKana(String pdfSyakukinmuKana) {
		this.pdfSyakukinmuKana = pdfSyakukinmuKana;
	}

	public String getHosyo1ExistFlg() {
		return hosyo1ExistFlg;
	}

	public void setHosyo1ExistFlg(String hosyo1ExistFlg) {
		this.hosyo1ExistFlg = hosyo1ExistFlg;
	}

	public String getHosyo2ExistFlg() {
		return hosyo2ExistFlg;
	}

	public void setHosyo2ExistFlg(String hosyo2ExistFlg) {
		this.hosyo2ExistFlg = hosyo2ExistFlg;
	}

	public String getHosyo3ExistFlg() {
		return hosyo3ExistFlg;
	}

	public void setHosyo3ExistFlg(String hosyo3ExistFlg) {
		this.hosyo3ExistFlg = hosyo3ExistFlg;
	}

	public String getAddressErrmsg() {
		return addressErrmsg;
	}

	public void setAddressErrmsg(String addressErrmsg) {
		this.addressErrmsg = addressErrmsg;
	}

	public String getDenshiKeiyaKuFlag() {
		return denshiKeiyaKuFlag;
	}

	public void setDenshiKeiyaKuFlag(String denshiKeiyaKuFlag) {
		this.denshiKeiyaKuFlag = denshiKeiyaKuFlag;
	}

	/**
	 * @return the djtrSousinsenFlag
	 */
	public String getDjtrSousinsenFlag() {
		return djtrSousinsenFlag;
	}

	/**
	 * @param djtrSousinsenFlag the djtrSousinsenFlag to set
	 */
	public void setDjtrSousinsenFlag(String djtrSousinsenFlag) {
		this.djtrSousinsenFlag = djtrSousinsenFlag;
	}

	/**
	 * @return the customerMailaddress
	 */
	public String getCustomerMailaddress() {
		return customerMailaddress;
	}

	/**
	 * @param customerMailaddress the customerMailaddress to set
	 */
	public void setCustomerMailaddress(String customerMailaddress) {
		this.customerMailaddress = customerMailaddress;
	}

	/**
	 * @return the customerDaihyoushaName
	 */
	public String getCustomerDaihyoushaName() {
		return customerDaihyoushaName;
	}

	/**
	 * @param customerDaihyoushaName the customerDaihyoushaName to set
	 */
	public void setCustomerDaihyoushaName(String customerDaihyoushaName) {
		this.customerDaihyoushaName = customerDaihyoushaName;
	}

	/**
	 * @return the customerYakusyokuName
	 */
	public String getCustomerYakusyokuName() {
		return customerYakusyokuName;
	}

	/**
	 * @param customerYakusyokuName the customerYakusyokuName to set
	 */
	public void setCustomerYakusyokuName(String customerYakusyokuName) {
		this.customerYakusyokuName = customerYakusyokuName;
	}

	/**
	 * @return the customerBusyoName
	 */
	public String getCustomerBusyoName() {
		return customerBusyoName;
	}

	/**
	 * @param customerBusyoName the customerBusyoName to set
	 */
	public void setCustomerBusyoName(String customerBusyoName) {
		this.customerBusyoName = customerBusyoName;
	}

	private String denshikeiyakushintyokujyotai;

	/**
	 * @return the denshikeiyakushintyokujyotai
	 */
	public String getDenshikeiyakushintyokujyotai() {
		return denshikeiyakushintyokujyotai;
	}

	/**
	 * @param denshikeiyakushintyokujyotai the denshikeiyakushintyokujyotai to set
	 */
	public void setDenshikeiyakushintyokujyotai(String denshikeiyakushintyokujyotai) {
		this.denshikeiyakushintyokujyotai = denshikeiyakushintyokujyotai;
	}

	/* 保証人表示フラグ */
	private String guarantorDispFlag;

	/* 代表名メールアドレス */
	private String guarantor_rep_mailaddress = "";

	/* 代表者名 */
	private String guarantor_rep_nm = "";

	/**
	 * @return the guarantorDispFlag
	 */
	public String getGuarantorDispFlag() {
		return guarantorDispFlag;
	}

	/**
	 * @param guarantorDispFlag the guarantorDispFlag to set
	 */
	public void setGuarantorDispFlag(String guarantorDispFlag) {
		this.guarantorDispFlag = guarantorDispFlag;
	}

	/**
	 * @return the guarantor_rep_mailaddress
	 */
	public String getGuarantor_rep_mailaddress() {
		return guarantor_rep_mailaddress;
	}

	/**
	 * @param guarantor_rep_mailaddress the guarantor_rep_mailaddress to set
	 */
	public void setGuarantor_rep_mailaddress(String guarantor_rep_mailaddress) {
		this.guarantor_rep_mailaddress = guarantor_rep_mailaddress;
	}

	/**
	 * @return the guarantor_rep_nm
	 */
	public String getGuarantor_rep_nm() {
		return guarantor_rep_nm;
	}

	/**
	 * @param guarantor_rep_nm the guarantor_rep_nm to set
	 */
	public void setGuarantor_rep_nm(String guarantor_rep_nm) {
		this.guarantor_rep_nm = guarantor_rep_nm;
	}

	/** レベルアップ */
	private String levelupRadio;
	/** 旧契約番号 */
	private String gukeiyakuNo;
	/** 旧契約会社 */
	private String gukeiyakuKaisya;
	/** 物件金額 */
	private String bknkingaku;
	/** 料率 */
	private String leaseRate;
	/** 旧契約残高 */
	private String gukeiyakuzan;
	/** 申込形態 */
	private String moukei;

	public String getLevelupRadio() {
		return levelupRadio;
	}

	public void setLevelupRadio(String levelupRadio) {
		this.levelupRadio = levelupRadio;
	}

	public String getGukeiyakuNo() {
		return gukeiyakuNo;
	}

	public void setGukeiyakuNo(String gukeiyakuNo) {
		this.gukeiyakuNo = gukeiyakuNo;
	}

	public String getGukeiyakuKaisya() {
		return gukeiyakuKaisya;
	}

	public void setGukeiyakuKaisya(String gukeiyakuKaisya) {
		this.gukeiyakuKaisya = gukeiyakuKaisya;
	}

	public String getBknkingaku() {
		return bknkingaku;
	}

	public void setBknkingaku(String bknkingaku) {
		this.bknkingaku = bknkingaku;
	}

	public String getLeaseRate() {
		return leaseRate;
	}

	public void setLeaseRate(String leaseRate) {
		this.leaseRate = leaseRate;
	}

	public String getGukeiyakuzan() {
		return gukeiyakuzan;
	}

	public void setGukeiyakuzan(String gukeiyakuzan) {
		this.gukeiyakuzan = gukeiyakuzan;
	}

	public String getMoukei() {
		return moukei;
	}

	public void setMoukei(String moukei) {
		this.moukei = moukei;
	}

	public String getSmartSecondKbn() {
		return smartSecondKbn;
	}

	public void setSmartSecondKbn(String smartSecondKbn) {
		this.smartSecondKbn = smartSecondKbn;
	}

	/** 画面旧契約会社情報欄表示フラグ */
	private String areadispFlag;
	/** 解約書PDF表示フラグ */
	private String canceldispFlag;
	/** 解約契約番号の上9桁 */
	private String cancelAnkkeino1;
	/** 解約契約番号の下2桁 */
	private String cancelAnkkeino2;
	/** 解約対象物件名 */
	private String cancelPropertyNm;
	/** 解約月額（税別） */
	private String cancelMonthAmt;
	/** 解約最終請求年月日 */
	private String cancelLastCollectYmd;
	/** 解約区分 */
	private String cancelCls;
	/** 解約備考 */
	private String cancelComment;
	/** 解約月額（税別） （表示用） */
	private String cancelMonthAmtDisp;

	/**
	 * @return the areadispFlag
	 */
	public String getAreadispFlag() {
		return areadispFlag;
	}

	/**
	 * @param areadispFlag the areadispFlag to set
	 */
	public void setAreadispFlag(String areadispFlag) {
		this.areadispFlag = areadispFlag;
	}

	/**
	 * @return the canceldispFlag
	 */
	public String getCanceldispFlag() {
		return canceldispFlag;
	}

	/**
	 * @param canceldispFlag the canceldispFlag to set
	 */
	public void setCanceldispFlag(String canceldispFlag) {
		this.canceldispFlag = canceldispFlag;
	}

	/**
	 * @return the cancelAnkkeino1
	 */
	public String getCancelAnkkeino1() {
		return cancelAnkkeino1;
	}

	/**
	 * @param cancelAnkkeino1 the cancelAnkkeino1 to set
	 */
	public void setCancelAnkkeino1(String cancelAnkkeino1) {
		this.cancelAnkkeino1 = cancelAnkkeino1;
	}

	/**
	 * @return the cancelAnkkeino2
	 */
	public String getCancelAnkkeino2() {
		return cancelAnkkeino2;
	}

	/**
	 * @param cancelAnkkeino2 the cancelAnkkeino2 to set
	 */
	public void setCancelAnkkeino2(String cancelAnkkeino2) {
		this.cancelAnkkeino2 = cancelAnkkeino2;
	}

	/**
	 * @return the cancelPropertyNm
	 */
	public String getCancelPropertyNm() {
		return cancelPropertyNm;
	}

	/**
	 * @param cancelPropertyNm the cancelPropertyNm to set
	 */
	public void setCancelPropertyNm(String cancelPropertyNm) {
		this.cancelPropertyNm = cancelPropertyNm;
	}

	/**
	 * @return the cancelMonthAmt
	 */
	public String getCancelMonthAmt() {
		return cancelMonthAmt;
	}

	/**
	 * @param cancelMonthAmt the cancelMonthAmt to set
	 */
	public void setCancelMonthAmt(String cancelMonthAmt) {
		this.cancelMonthAmt = cancelMonthAmt;
	}

	/**
	 * @return the cancelLastCollectYmd
	 */
	public String getCancelLastCollectYmd() {
		return cancelLastCollectYmd;
	}

	/**
	 * @param cancelLastCollectYmd the cancelLastCollectYmd to set
	 */
	public void setCancelLastCollectYmd(String cancelLastCollectYmd) {
		this.cancelLastCollectYmd = cancelLastCollectYmd;
	}

	/**
	 * @return the cancelCls
	 */
	public String getCancelCls() {
		return cancelCls;
	}

	/**
	 * @param cancelCls the cancelCls to set
	 */
	public void setCancelCls(String cancelCls) {
		this.cancelCls = cancelCls;
	}

	/**
	 * @return the cancelComment
	 */
	public String getCancelComment() {
		return cancelComment;
	}

	/**
	 * @param cancelComment the cancelComment to set
	 */
	public void setCancelComment(String cancelComment) {
		this.cancelComment = cancelComment;
	}

	/**
	 * @return the cancelMonthAmtDisp
	 */
	public String getCancelMonthAmtDisp() {
		return cancelMonthAmtDisp;
	}

	/**
	 * @param cancelMonthAmtDisp the cancelMonthAmtDisp to set
	 */
	public void setCancelMonthAmtDisp(String cancelMonthAmtDisp) {
		this.cancelMonthAmtDisp = cancelMonthAmtDisp;
	}

	// 20240102 add by xulongfei for JIRA_No1444 end
	// 20240327 add by xulongfei for JIRA_No1546 start
	/** 変更データ有無フラグ (1:有 、 1以外:無) */
	private String updDataFlg;

	/**
	 * @return the updDataFlg
	 */
	public String getUpdDataFlg() {
		return updDataFlg;
	}

	/**
	 * @param updDataFlg the updDataFlg to set
	 */
	public void setUpdDataFlg(String updDataFlg) {
		this.updDataFlg = updDataFlg;
	}

	/* 商品区分 (立替) */
	private String hinKbnRadio;
	/* 車両種類 (立替) */
	private String carType;
	/* 手数料 (立替) */
	private String subtotal;
	/* 立替金 (立替) */
	private String tatekaeAm;
	/* 第一回返済金(立替) */
	private String heisaiFstAm;
	/* 第二以降返済金月額(立替) */
	private String heisaikSecAm;

	/**
	 * @return the hinKbnRadio
	 */
	public String getHinKbnRadio() {
		return hinKbnRadio;
	}

	/**
	 * @param hinKbnRadio the hinKbnRadio to set
	 */
	public void setHinKbnRadio(String hinKbnRadio) {
		this.hinKbnRadio = hinKbnRadio;
	}

	/**
	 * @return the carType
	 */
	public String getCarType() {
		return carType;
	}

	/**
	 * @param carType the carType to set
	 */
	public void setCarType(String carType) {
		this.carType = carType;
	}

	/**
	 * @return the subtotal
	 */
	public String getSubtotal() {
		return subtotal;
	}

	/**
	 * @param subtotal the subtotal to set
	 */
	public void setSubtotal(String subtotal) {
		this.subtotal = subtotal;
	}

	/**
	 * @return the tatekaeAm
	 */
	public String getTatekaeAm() {
		return tatekaeAm;
	}

	/**
	 * @param tatekaeAm the tatekaeAm to set
	 */
	public void setTatekaeAm(String tatekaeAm) {
		this.tatekaeAm = tatekaeAm;
	}

	/**
	 * @return the heisaiFstAm
	 */
	public String getHeisaiFstAm() {
		return heisaiFstAm;
	}

	/**
	 * @param heisaiFstAm the heisaiFstAm to set
	 */
	public void setHeisaiFstAm(String heisaiFstAm) {
		this.heisaiFstAm = heisaiFstAm;
	}

	/**
	 * @return the heisaikSecAm
	 */
	public String getHeisaikSecAm() {
		return heisaikSecAm;
	}

	/**
	 * @param heisaikSecAm the heisaikSecAm to set
	 */
	public void setHeisaikSecAm(String heisaikSecAm) {
		this.heisaikSecAm = heisaikSecAm;
	}

	/** 前払リース料 */
	private String advleaseAmt;

	/** 保守先名 */
	private String pstoreNm;

	/** 物件件数 */
	private String bukkenListSize;

	/** 特約事項指定有無フラグ */
	private String tokuyakuFlg;

	/** 特約文言コード */
	private String tokuyakuCd;

	public String getAdvleaseAmt() {
		return advleaseAmt;
	}

	public void setAdvleaseAmt(String advleaseAmt) {
		this.advleaseAmt = advleaseAmt;
	}

	public String getPstoreNm() {
		return pstoreNm;
	}

	public void setPstoreNm(String pstoreNm) {
		this.pstoreNm = pstoreNm;
	}

	public String getBukkenListSize() {
		return bukkenListSize;
	}

	public void setBukkenListSize(String bukkenListSize) {
		this.bukkenListSize = bukkenListSize;
	}

	public String getTokuyakuFlg() {
		return tokuyakuFlg;
	}

	public void setTokuyakuFlg(String tokuyakuFlg) {
		this.tokuyakuFlg = tokuyakuFlg;
	}

	public String getTokuyakuCd() {
		return tokuyakuCd;
	}

	public void setTokuyakuCd(String tokuyakuCd) {
		this.tokuyakuCd = tokuyakuCd;
	}

}