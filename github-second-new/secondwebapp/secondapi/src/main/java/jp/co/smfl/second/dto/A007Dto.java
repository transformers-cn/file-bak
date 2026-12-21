package jp.co.smfl.second.dto;

import java.io.Serializable;
import java.util.List;

import jp.co.smfl.base.constant.SystemConstant;
import jp.co.smfl.base.util.AutoArrayList;

/**
 * 概要： A007Dto.java (申込内容一覧照会DTO)
 * 作成者： wd807033
 * 作成日: 2026/09/21
 * 変更履歴： 
 *   2026/09/21 wd807033 新規作成
 * 
 */
public class A007Dto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String ankSessionId;

	private String ankKey;

	private String ankRequestYmdHms;

	private String ankRequestNameKana;

	private String ankRequestNameKanji;

	private String knjStatus;

	private String ankRequestYmd;

	private String knjRequestName;

	private String knjShoHin;

	private String numRequestKin;

	private String knjSeido;

	private String knjStrTanTo;

	private String knjBiko;

	private String knjKinmuName;

	private String requestMonth;

	private String maxRows;

	private String seiRiNo;

	private String webMouNo;

	private String propertyNum;

	private String propertyNumNew;

	private String collectTimes;
	// 月額リース料
	private String monthAmt;
	// 金額/支払総額
	private String moneyAmt;

	// 頭金
	private String depositAmt;

	// 頭金請求方法
	private String depositMethodCls;

	// 頭金請求方法名
	private String depositMethodClsN;

	// 賦払金総額
	private String cntAmt;

	// 契約手続きフラグ
	private String keiyakutetsudukiFlg;

	// 取引先CD
	private String partners_cd;

	// 呼称（前・後） 区分CD
	private String corporatedesignationba_cls;

	// 呼称（前・後） 区分
	private String corporatedesignationba;

	// 法人呼称CD
	private String corporatedesignation_cls;

	// 法人呼称
	private String corporatedesignation;

	// 法人名
	private String applicantKanji_nm;

	// 法人名（フリガナ）
	private String applicantKana_nm;

	// 代表電話番号
	private String phone_no;

	// 郵便番号
	private String postal_cd;

	// 住所
	private String addressKanji_nm;

	// 住所
	private String municipality_kanji_nm;

	// 以下住所
	private String addressKanjiDetail_nm;

	// 住所（フリガナ）
	private String addressKana_nm;

	// 住所（フリガナ）
	private String municipality_kana_nm;

	// 以下住所（フリガナ）
	private String addressKanaDetail_nm;

	// ITO取引先コード
	private String applicant_no;

	// 市区コード
	private String shikucd;

	// 本社コード
	private String sum_cd;

	// 個人法人区分フラグ
	private String individualCorporationflg;

	/** 検索用注文予定番号 */
	private String ankTyumonNo;

	private String ankUserId;
	// 契約書出力可能
	private String ankContractOutput = "";
	// 契約書作成可否
	private String ankContractOutputflg = "";
	// 申込変更可否
	private String ankUpdateflg = "";

	// 電子契約可否フラグ
	private String denshiKeiyaKuFlag = "";
	// 電子契約進捗状態
	private String denshiKeiyaKuShintyoKujyoTai = "";
	// 電子契約進捗状態名称
	private String denshikeiyakushintyokujyotaiNm = "";
	// 納品連絡フラグ
	private String deliveryContactFlag = "0";
	/** 同意書不備フラグ */
	private String agreementFlag = "";
	/** 受付方法 */
	private String ankUkehou = "";

	/** 備考初期値 */
	private String orgKnjBiko = "";

	/* 納品予定日 */
	private String nouDt = "";

	/* コメント */
	private String busCmt = "";
	/** 都道府県コード */
	private String addressPrefectureCd;
	/** 市区町村コード */
	private String addressMunicipalityCd;
	/** 字通称コード */
	private String addressPopularNameCd;
	/** 字丁目コード */
	private String addressChomeCd;
	/** 取引先部署コード */
	private String departmentCode;
	/** 生年月日 */
	private String birthdt;
	/** 個人情報・申込者名 */
	private String individualApplicantKanji;
	/** 個人情報・申込者名カナ */
	private String individualApplicantKana;
	/** 個人情報・性別 */
	private String individualSex;
	/** 個人情報・性別漢字 */
	private String individualSexName;
	/** 個人情報・電話番号 */
	private String individualPhoneNo;
	/** 個人情報・郵便番号 */
	private String individualPostalCd;
	/** 個人情報・住所漢字 */
	private String individualMunicipalityKanjiNm;
	/** 個人情報・住所（フリガナ） */
	private String individualMunicipalityKanaNm;
	/** 個人情報・住所番地以降カナ */
	private String individualStreetAddressNameKana;
	/** 個人情報・住所番地以降漢字 */
	private String individualStreetAddressName;
	/** 個人情報・都道府県コード */
	private String individualAddressPrefectureCd;
	/** 個人情報・市区町村コード */
	private String individualAddressMunicipalityCd;
	/** 個人情報・字通称コード */
	private String individualAddressPopularNameCd;
	/** 個人情報・字丁目コード */
	private String individualAddressChomeCd;
	/** 個人情報・取引先コード */
	private String individualPartnersCd;
	/** 個人情報・取引先_部署コード */
	private String individualDepartmentCode;
	/** 自営店コード */
	private String employmentPartnersCd;
	/** 自営店_部署コード */
	private String employmentDepartmentCode;
	/** 勤務先名称カナ */
	private String employment_name_kana;
	/** 勤務先名称漢字 */
	private String employmentName;
	/** 勤務先電話番号 */
	private String employmentTel;
	/** 設立年月 */
	private String employmentFoundedYm;
	/** 勤務先郵便番号 */
	private String employmentZip;
	/** 勤務先住所都道府県コード */
	private String employmentPrefectureCd;
	/** 勤務先住所市区町村コード */
	private String employmentMunicipalityCd;
	/** 勤務先住所字通称コード */
	private String employmentPopularNameCd;
	/** 勤務先住所字丁目コード */
	private String employmentChomeCd;
	/** 勤務先住所番地カナ */
	private String employmentAddressNameKana;
	/** 勤務先住所番地漢字 */
	private String employmentAddressName;
	/** 勤務先住所番地以降カナ */
	private String employmentStreetAddressNameKana;
	/** 勤務先住所番地以降漢字 */
	private String employmentStreetAddressName;
	/** 事業所住所 */
	private String employmentAddress;

	/** サプライヤグループコード */
	private String anksplgrpCd;

	/** サプライヤ本社コード */
	private String anksplhonhanCd;

	/** サプライヤ営業所コード */
	private String anksplbuegyCd;

	/** サプライヤグループ名 */
	private String anksplgrpNm;

	/** サプライヤコード */
	private String supplierCd;

	/** サプライヤ名 */
	private String supplierName;

	private String clsVal;

	private String clsNm;

	/** 受付方法名 */
	private String ukehouNm;

	/** 月額 */
	private String monthly;

	/** 物件価格合計 */
	private String totalPropertyPrice;

	// 電話番号
	private String phoneNo1;
	private String phoneNo2;
	private String phoneNo3;
	// 電子契約区分
	private String denshikyKubun;
	// 電子契約区分名称
	private String denshikyKbName;
	// 電子注文区分
	private String orderType;
	// 電子注文区分名称
	private String orderTypeName;
	// 電子注文ステータス
	private String orderFileStatus;
	// 電子注文ステータス名称
	private String orderFileStatusName;

	// 電子注文日
	private String orderDate;

	// 電子注文金額
	private String orderAmount;

	// 電子注文金額の消費税
	private String orderAmountTax;
	// csv検索条件表示用
	private String schName;
	private String schName1;
	private String schknjStatus;
	private String schMonth;
	private String schFileStatus;
	private String schAplno;
	private String schPhoneno;
	private String schkyKbn;
	private String schkyStatus;
	private String schorderKbn;
	private String schorderStatus;
	// csv検索条件表示用
	// 電子注文手続きボタン表示フラグ
	private String denshiOrderBtn;
	// 承認者
	private String approvedNm;
	// 承認日
	private String approvedDt;
	// 電子注文連番
	private String seqNo;

	public String getSeqNo() {
		return seqNo;
	}

	public void setSeqNo(String seqNo) {
		this.seqNo = seqNo;
	}

	public String getDenshiOrderBtn() {
		return denshiOrderBtn;
	}

	public void setDenshiOrderBtn(String denshiOrderBtn) {
		this.denshiOrderBtn = denshiOrderBtn;
	}

	public String getApprovedNm() {
		return approvedNm;
	}

	public void setApprovedNm(String approvedNm) {
		this.approvedNm = approvedNm;
	}

	public String getApprovedDt() {
		return approvedDt;
	}

	public void setApprovedDt(String approvedDt) {
		this.approvedDt = approvedDt;
	}

	/**
	 * @return the addressPrefectureCd
	 */
	public String getAddressPrefectureCd() {
		return addressPrefectureCd;
	}

	/**
	 * @param addressPrefectureCd the addressPrefectureCd to set
	 */
	public void setAddressPrefectureCd(String addressPrefectureCd) {
		this.addressPrefectureCd = addressPrefectureCd;
	}

	/**
	 * @return the addressMunicipalityCd
	 */
	public String getAddressMunicipalityCd() {
		return addressMunicipalityCd;
	}

	/**
	 * @param addressMunicipalityCd the addressMunicipalityCd to set
	 */
	public void setAddressMunicipalityCd(String addressMunicipalityCd) {
		this.addressMunicipalityCd = addressMunicipalityCd;
	}

	/**
	 * @return the addressPopularNameCd
	 */
	public String getAddressPopularNameCd() {
		return addressPopularNameCd;
	}

	/**
	 * @param addressPopularNameCd the addressPopularNameCd to set
	 */
	public void setAddressPopularNameCd(String addressPopularNameCd) {
		this.addressPopularNameCd = addressPopularNameCd;
	}

	/**
	 * @return the addressChomeCd
	 */
	public String getAddressChomeCd() {
		return addressChomeCd;
	}

	/**
	 * @param addressChomeCd the addressChomeCd to set
	 */
	public void setAddressChomeCd(String addressChomeCd) {
		this.addressChomeCd = addressChomeCd;
	}

	/**
	 * @return the departmentCode
	 */
	public String getDepartmentCode() {
		return departmentCode;
	}

	/**
	 * @param departmentCode the departmentCode to set
	 */
	public void setDepartmentCode(String departmentCode) {
		this.departmentCode = departmentCode;
	}

	/**
	 * @return the birthdt
	 */
	public String getBirthdt() {
		return birthdt;
	}

	/**
	 * @param birthdt the birthdt to set
	 */
	public void setBirthdt(String birthdt) {
		this.birthdt = birthdt;
	}

	/**
	 * @return the individualApplicantKanji
	 */
	public String getIndividualApplicantKanji() {
		return individualApplicantKanji;
	}

	/**
	 * @param individualApplicantKanji the individualApplicantKanji to set
	 */
	public void setIndividualApplicantKanji(String individualApplicantKanji) {
		this.individualApplicantKanji = individualApplicantKanji;
	}

	/**
	 * @return the individualApplicantKana
	 */
	public String getIndividualApplicantKana() {
		return individualApplicantKana;
	}

	/**
	 * @param individualApplicantKana the individualApplicantKana to set
	 */
	public void setIndividualApplicantKana(String individualApplicantKana) {
		this.individualApplicantKana = individualApplicantKana;
	}

	/**
	 * @return the individualSex
	 */
	public String getIndividualSex() {
		return individualSex;
	}

	/**
	 * @param individualSex the individualSex to set
	 */
	public void setIndividualSex(String individualSex) {
		this.individualSex = individualSex;
	}

	/**
	 * @return the individualSexName
	 */
	public String getIndividualSexName() {
		return individualSexName;
	}

	/**
	 * @param individualSexName the individualSexName to set
	 */
	public void setIndividualSexName(String individualSexName) {
		this.individualSexName = individualSexName;
	}

	/**
	 * @return the individualPhoneNo
	 */
	public String getIndividualPhoneNo() {
		return individualPhoneNo;
	}

	/**
	 * @param individualPhoneNo the individualPhoneNo to set
	 */
	public void setIndividualPhoneNo(String individualPhoneNo) {
		this.individualPhoneNo = individualPhoneNo;
	}

	/**
	 * @return the individualPostalCd
	 */
	public String getIndividualPostalCd() {
		return individualPostalCd;
	}

	/**
	 * @param individualPostalCd the individualPostalCd to set
	 */
	public void setIndividualPostalCd(String individualPostalCd) {
		this.individualPostalCd = individualPostalCd;
	}

	/**
	 * @return the individualMunicipalityKanjiNm
	 */
	public String getIndividualMunicipalityKanjiNm() {
		return individualMunicipalityKanjiNm;
	}

	/**
	 * @param individualMunicipalityKanjiNm the individualMunicipalityKanjiNm to set
	 */
	public void setIndividualMunicipalityKanjiNm(String individualMunicipalityKanjiNm) {
		this.individualMunicipalityKanjiNm = individualMunicipalityKanjiNm;
	}

	/**
	 * @return the individualMunicipalityKanaNm
	 */
	public String getIndividualMunicipalityKanaNm() {
		return individualMunicipalityKanaNm;
	}

	/**
	 * @param individualMunicipalityKanaNm the individualMunicipalityKanaNm to set
	 */
	public void setIndividualMunicipalityKanaNm(String individualMunicipalityKanaNm) {
		this.individualMunicipalityKanaNm = individualMunicipalityKanaNm;
	}

	/**
	 * @return the individualStreetAddressNameKana
	 */
	public String getIndividualStreetAddressNameKana() {
		return individualStreetAddressNameKana;
	}

	/**
	 * @param individualStreetAddressNameKana the individualStreetAddressNameKana to
	 *                                        set
	 */
	public void setIndividualStreetAddressNameKana(String individualStreetAddressNameKana) {
		this.individualStreetAddressNameKana = individualStreetAddressNameKana;
	}

	/**
	 * @return the individualStreetAddressName
	 */
	public String getIndividualStreetAddressName() {
		return individualStreetAddressName;
	}

	/**
	 * @param individualStreetAddressName the individualStreetAddressName to set
	 */
	public void setIndividualStreetAddressName(String individualStreetAddressName) {
		this.individualStreetAddressName = individualStreetAddressName;
	}

	/**
	 * @return the individualAddressPrefectureCd
	 */
	public String getIndividualAddressPrefectureCd() {
		return individualAddressPrefectureCd;
	}

	/**
	 * @param individualAddressPrefectureCd the individualAddressPrefectureCd to set
	 */
	public void setIndividualAddressPrefectureCd(String individualAddressPrefectureCd) {
		this.individualAddressPrefectureCd = individualAddressPrefectureCd;
	}

	/**
	 * @return the individualAddressMunicipalityCd
	 */
	public String getIndividualAddressMunicipalityCd() {
		return individualAddressMunicipalityCd;
	}

	/**
	 * @param individualAddressMunicipalityCd the individualAddressMunicipalityCd to
	 *                                        set
	 */
	public void setIndividualAddressMunicipalityCd(String individualAddressMunicipalityCd) {
		this.individualAddressMunicipalityCd = individualAddressMunicipalityCd;
	}

	/**
	 * @return the individualAddressPopularNameCd
	 */
	public String getIndividualAddressPopularNameCd() {
		return individualAddressPopularNameCd;
	}

	/**
	 * @param individualAddressPopularNameCd the individualAddressPopularNameCd to
	 *                                       set
	 */
	public void setIndividualAddressPopularNameCd(String individualAddressPopularNameCd) {
		this.individualAddressPopularNameCd = individualAddressPopularNameCd;
	}

	/**
	 * @return the individualAddressChomeCd
	 */
	public String getIndividualAddressChomeCd() {
		return individualAddressChomeCd;
	}

	/**
	 * @param individualAddressChomeCd the individualAddressChomeCd to set
	 */
	public void setIndividualAddressChomeCd(String individualAddressChomeCd) {
		this.individualAddressChomeCd = individualAddressChomeCd;
	}

	/**
	 * @return the individualPartnersCd
	 */
	public String getIndividualPartnersCd() {
		return individualPartnersCd;
	}

	/**
	 * @param individualPartnersCd the individualPartnersCd to set
	 */
	public void setIndividualPartnersCd(String individualPartnersCd) {
		this.individualPartnersCd = individualPartnersCd;
	}

	/**
	 * @return the individualDepartmentCode
	 */
	public String getIndividualDepartmentCode() {
		return individualDepartmentCode;
	}

	/**
	 * @param individualDepartmentCode the individualDepartmentCode to set
	 */
	public void setIndividualDepartmentCode(String individualDepartmentCode) {
		this.individualDepartmentCode = individualDepartmentCode;
	}

	/**
	 * @return the employmentPartnersCd
	 */
	public String getEmploymentPartnersCd() {
		return employmentPartnersCd;
	}

	/**
	 * @param employmentPartnersCd the employmentPartnersCd to set
	 */
	public void setEmploymentPartnersCd(String employmentPartnersCd) {
		this.employmentPartnersCd = employmentPartnersCd;
	}

	/**
	 * @return the employmentDepartmentCode
	 */
	public String getEmploymentDepartmentCode() {
		return employmentDepartmentCode;
	}

	/**
	 * @param employmentDepartmentCode the employmentDepartmentCode to set
	 */
	public void setEmploymentDepartmentCode(String employmentDepartmentCode) {
		this.employmentDepartmentCode = employmentDepartmentCode;
	}

	/**
	 * @return the employment_name_kana
	 */
	public String getEmployment_name_kana() {
		return employment_name_kana;
	}

	/**
	 * @param employment_name_kana the employment_name_kana to set
	 */
	public void setEmployment_name_kana(String employment_name_kana) {
		this.employment_name_kana = employment_name_kana;
	}

	/**
	 * @return the employmentName
	 */
	public String getEmploymentName() {
		return employmentName;
	}

	/**
	 * @param employmentName the employmentName to set
	 */
	public void setEmploymentName(String employmentName) {
		this.employmentName = employmentName;
	}

	/**
	 * @return the employmentTel
	 */
	public String getEmploymentTel() {
		return employmentTel;
	}

	/**
	 * @param employmentTel the employmentTel to set
	 */
	public void setEmploymentTel(String employmentTel) {
		this.employmentTel = employmentTel;
	}

	/**
	 * @return the employmentFoundedYm
	 */
	public String getEmploymentFoundedYm() {
		return employmentFoundedYm;
	}

	/**
	 * @param employmentFoundedYm the employmentFoundedYm to set
	 */
	public void setEmploymentFoundedYm(String employmentFoundedYm) {
		this.employmentFoundedYm = employmentFoundedYm;
	}

	/**
	 * @return the employmentZip
	 */
	public String getEmploymentZip() {
		return employmentZip;
	}

	/**
	 * @param employmentZip the employmentZip to set
	 */
	public void setEmploymentZip(String employmentZip) {
		this.employmentZip = employmentZip;
	}

	/**
	 * @return the employmentPrefectureCd
	 */
	public String getEmploymentPrefectureCd() {
		return employmentPrefectureCd;
	}

	/**
	 * @param employmentPrefectureCd the employmentPrefectureCd to set
	 */
	public void setEmploymentPrefectureCd(String employmentPrefectureCd) {
		this.employmentPrefectureCd = employmentPrefectureCd;
	}

	/**
	 * @return the employmentMunicipalityCd
	 */
	public String getEmploymentMunicipalityCd() {
		return employmentMunicipalityCd;
	}

	/**
	 * @param employmentMunicipalityCd the employmentMunicipalityCd to set
	 */
	public void setEmploymentMunicipalityCd(String employmentMunicipalityCd) {
		this.employmentMunicipalityCd = employmentMunicipalityCd;
	}

	/**
	 * @return the employmentPopularNameCd
	 */
	public String getEmploymentPopularNameCd() {
		return employmentPopularNameCd;
	}

	/**
	 * @param employmentPopularNameCd the employmentPopularNameCd to set
	 */
	public void setEmploymentPopularNameCd(String employmentPopularNameCd) {
		this.employmentPopularNameCd = employmentPopularNameCd;
	}

	/**
	 * @return the employmentChomeCd
	 */
	public String getEmploymentChomeCd() {
		return employmentChomeCd;
	}

	/**
	 * @param employmentChomeCd the employmentChomeCd to set
	 */
	public void setEmploymentChomeCd(String employmentChomeCd) {
		this.employmentChomeCd = employmentChomeCd;
	}

	/**
	 * @return the employmentAddressNameKana
	 */
	public String getEmploymentAddressNameKana() {
		return employmentAddressNameKana;
	}

	/**
	 * @param employmentAddressNameKana the employmentAddressNameKana to set
	 */
	public void setEmploymentAddressNameKana(String employmentAddressNameKana) {
		this.employmentAddressNameKana = employmentAddressNameKana;
	}

	/**
	 * @return the employmentAddressName
	 */
	public String getEmploymentAddressName() {
		return employmentAddressName;
	}

	/**
	 * @param employmentAddressName the employmentAddressName to set
	 */
	public void setEmploymentAddressName(String employmentAddressName) {
		this.employmentAddressName = employmentAddressName;
	}

	/**
	 * @return the employmentStreetAddressNameKana
	 */
	public String getEmploymentStreetAddressNameKana() {
		return employmentStreetAddressNameKana;
	}

	/**
	 * @param employmentStreetAddressNameKana the employmentStreetAddressNameKana to
	 *                                        set
	 */
	public void setEmploymentStreetAddressNameKana(String employmentStreetAddressNameKana) {
		this.employmentStreetAddressNameKana = employmentStreetAddressNameKana;
	}

	/**
	 * @return the employmentStreetAddressName
	 */
	public String getEmploymentStreetAddressName() {
		return employmentStreetAddressName;
	}

	/**
	 * @param employmentStreetAddressName the employmentStreetAddressName to set
	 */
	public void setEmploymentStreetAddressName(String employmentStreetAddressName) {
		this.employmentStreetAddressName = employmentStreetAddressName;
	}

	/**
	 * @return the employmentAddress
	 */
	public String getEmploymentAddress() {
		return employmentAddress;
	}

	/**
	 * @param employmentAddress the employmentAddress to set
	 */
	public void setEmploymentAddress(String employmentAddress) {
		this.employmentAddress = employmentAddress;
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

	// FX注文書発行フラグ
	private String fxOrderFileFlag = "";
	// 注文書状況
	private String fxOrderFileStatus = "";

	/**
	 * @return the fxOrderFileStatus
	 */
	public String getFxOrderFileStatus() {
		return fxOrderFileStatus;
	}

	/**
	 * @param fxOrderFileStatus the fxOrderFileStatus to set
	 */
	public void setFxOrderFileStatus(String fxOrderFileStatus) {
		this.fxOrderFileStatus = fxOrderFileStatus;
	}

	/**
	 * @return the fxOrderFileFlag
	 */
	public String getFxOrderFileFlag() {
		return fxOrderFileFlag;
	}

	/**
	 * @param fxOrderFileFlag the fxOrderFileFlag to set
	 */
	public void setFxOrderFileFlag(String fxOrderFileFlag) {
		this.fxOrderFileFlag = fxOrderFileFlag;
	}

	/**
	 * @return the orgKnjBiko
	 */
	public String getOrgKnjBiko() {
		if (orgKnjBiko == null) {
			return "";
		}
		return orgKnjBiko.trim();
	}

	/**
	 * @param orgKnjBiko the orgKnjBiko to set
	 */
	public void setOrgKnjBiko(String orgKnjBiko) {
		this.orgKnjBiko = orgKnjBiko;
	}

	/**
	 * @return the ankUkehou
	 */
	public String getAnkUkehou() {
		return ankUkehou;
	}

	/**
	 * @param ankUkehou the ankUkehou to set
	 */
	public void setAnkUkehou(String ankUkehou) {
		this.ankUkehou = ankUkehou;
	}

	/** 検索用注文予定番号 */
	public String getAnkTyumonNo() {
		return ankTyumonNo;
	}

	/** 検索用注文予定番号 */
	public void setAnkTyumonNo(String ankTyumonNo) {
		this.ankTyumonNo = ankTyumonNo;
	}

	public String getSeiRiNo() {
		return seiRiNo;
	}

	public void setSeiRiNo(String seiRiNo) {
		this.seiRiNo = seiRiNo;
	}

	public String getWebMouNo() {
		return webMouNo;
	}

	public void setWebMouNo(String webMouNo) {
		this.webMouNo = webMouNo;
	}

	public String getMaxRows() {
		return maxRows;
	}

	public void setMaxRows(String maxRows) {
		this.maxRows = maxRows;
	}

	public String getRequestMonth() {
		return requestMonth;
	}

	public void setRequestMonth(String requestMonth) {
		this.requestMonth = requestMonth;
	}

	public String getAnkKey() {
		return ankKey;
	}

	public void setAnkKey(String ankKey) {
		this.ankKey = ankKey;
	}

	public String getAnkRequestNameKana() {
		return ankRequestNameKana;
	}

	public void setAnkRequestNameKana(String ankRequestNameKana) {
		this.ankRequestNameKana = ankRequestNameKana;
	}

	public String getAnkRequestYmd() {
		return ankRequestYmd;
	}

	public void setAnkRequestYmd(String ankRequestYmd) {
		this.ankRequestYmd = ankRequestYmd;
	}

	public String getAnkRequestYmdHms() {
		return ankRequestYmdHms;
	}

	public void setAnkRequestYmdHms(String ankRequestYmdHms) {
		this.ankRequestYmdHms = ankRequestYmdHms;
	}

	public String getAnkSessionId() {
		return ankSessionId;
	}

	public void setAnkSessionId(String ankSessionId) {
		this.ankSessionId = ankSessionId;
	}

	public String getKnjBiko() {

		// 受付方法=6の場合に
		if (SystemConstant.ANKUKEHOU_WEB.equals(this.getAnkUkehou())) {
			// 「（web受付分）」 + 備考欄表示内容
			knjBiko = SystemConstant.WEB_UKEHOU_NAME + this.getOrgKnjBiko();
		} else {
			// 備考欄表示内容
			knjBiko = this.getOrgKnjBiko();
		}
		return knjBiko;
	}

	public void setKnjBiko(String knjBiko) {
		this.knjBiko = knjBiko;
	}

	public String getKnjKinmuName() {
		return knjKinmuName;
	}

	public void setKnjKinmuName(String knjKinmuName) {
		this.knjKinmuName = knjKinmuName;
	}

	public String getKnjRequestName() {
		return knjRequestName;
	}

	public void setKnjRequestName(String knjRequestName) {
		this.knjRequestName = knjRequestName;
	}

	public String getKnjSeido() {
		return knjSeido;
	}

	public void setKnjSeido(String knjSeido) {
		this.knjSeido = knjSeido;
	}

	public String getKnjShoHin() {
		return knjShoHin;
	}

	public void setKnjShoHin(String knjShoHin) {
		this.knjShoHin = knjShoHin;
	}

	public String getKnjStatus() {
		return knjStatus;
	}

	public void setKnjStatus(String knjStatus) {
		this.knjStatus = knjStatus;
	}

	public String getKnjStrTanTo() {
		return knjStrTanTo;
	}

	public void setKnjStrTanTo(String knjStrTanTo) {
		this.knjStrTanTo = knjStrTanTo;
	}

	public String getNumRequestKin() {
		return numRequestKin;
	}

	public void setNumRequestKin(String numRequestKin) {
		this.numRequestKin = numRequestKin;
	}

	public String getCollectTimes() {
		return collectTimes;
	}

	public void setCollectTimes(String collectTimes) {
		this.collectTimes = collectTimes;
	}

	public String getPropertyNum() {
		return propertyNum;
	}

	public void setPropertyNum(String propertyNum) {
		this.propertyNum = propertyNum;
	}

	public String getAnkContractOutput() {
		return ankContractOutput;
	}

	public void setAnkContractOutput(String ankContractOutput) {
		this.ankContractOutput = ankContractOutput;
	}

	public String getAnkUserId() {
		return ankUserId;
	}

	public void setAnkUserId(String ankUserId) {
		this.ankUserId = ankUserId;
	}

	public String getAnkContractOutputflg() {
		return ankContractOutputflg;
	}

	public void setAnkContractOutputflg(String ankContractOutputflg) {
		this.ankContractOutputflg = ankContractOutputflg;
	}

	public String getAnkUpdateflg() {
		return ankUpdateflg;
	}

	public void setAnkUpdateflg(String ankUpdateflg) {
		this.ankUpdateflg = ankUpdateflg;
	}

	/**
	 * 同意書不備フラグを取得する
	 */
	public String getAgreementFlag() {
		return agreementFlag;
	}

	/**
	 * 同意書不備フラグをセットする
	 */
	public void setAgreementFlag(String agreementFlag) {
		this.agreementFlag = agreementFlag;
	}

	// 頭金
	public String getDepositAmt() {
		return depositAmt;
	}

	public void setDepositAmt(String depositAmt) {
		this.depositAmt = depositAmt;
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

	// 賦払金総額
	public String getCntAmt() {
		return cntAmt;
	}

	public void setCntAmt(String cntAmt) {
		this.cntAmt = cntAmt;
	}

	// 契約手続きフラグ
	public String getKeiyakutetsudukiFlg() {
		return keiyakutetsudukiFlg;
	}

	public void setKeiyakutetsudukiFlg(String keiyakutetsudukiFlg) {
		this.keiyakutetsudukiFlg = keiyakutetsudukiFlg;
	}

	public String getMonthAmt() {
		return monthAmt;
	}

	public void setMonthAmt(String monthAmt) {
		this.monthAmt = monthAmt;
	}

	public String getCorporatedesignation() {
		return corporatedesignation;
	}

	public void setCorporatedesignation(String corporatedesignation) {
		this.corporatedesignation = corporatedesignation;
	}

	public String getCorporatedesignation_cls() {
		return corporatedesignation_cls;
	}

	public void setCorporatedesignation_cls(String corporatedesignation_cls) {
		this.corporatedesignation_cls = corporatedesignation_cls;
	}

	public String getCorporatedesignationba() {
		return corporatedesignationba;
	}

	public void setCorporatedesignationba(String corporatedesignationba) {
		this.corporatedesignationba = corporatedesignationba;
	}

	public String getCorporatedesignationba_cls() {
		return corporatedesignationba_cls;
	}

	public void setCorporatedesignationba_cls(String corporatedesignationba_cls) {
		this.corporatedesignationba_cls = corporatedesignationba_cls;
	}

	public String getMunicipality_kana_nm() {
		return municipality_kana_nm;
	}

	public void setMunicipality_kana_nm(String municipality_kana_nm) {
		this.municipality_kana_nm = municipality_kana_nm;
	}

	public String getMunicipality_kanji_nm() {
		return municipality_kanji_nm;
	}

	public void setMunicipality_kanji_nm(String municipality_kanji_nm) {
		this.municipality_kanji_nm = municipality_kanji_nm;
	}

	public String getPartners_cd() {
		return partners_cd;
	}

	public void setPartners_cd(String partners_cd) {
		this.partners_cd = partners_cd;
	}

	public String getPhone_no() {
		return phone_no;
	}

	public void setPhone_no(String phone_no) {
		this.phone_no = phone_no;
	}

	public String getPostal_cd() {
		return postal_cd;
	}

	public void setPostal_cd(String postal_cd) {
		this.postal_cd = postal_cd;
	}

	public String getAddressKanaDetail_nm() {
		return addressKanaDetail_nm;
	}

	public void setAddressKanaDetail_nm(String addressKanaDetail_nm) {
		this.addressKanaDetail_nm = addressKanaDetail_nm;
	}

	public String getAddressKanjiDetail_nm() {
		return addressKanjiDetail_nm;
	}

	public void setAddressKanjiDetail_nm(String addressKanjiDetail_nm) {
		this.addressKanjiDetail_nm = addressKanjiDetail_nm;
	}

	public String getApplicant_no() {
		return applicant_no;
	}

	public void setApplicant_no(String applicant_no) {
		this.applicant_no = applicant_no;
	}

	public String getApplicantKana_nm() {
		return applicantKana_nm;
	}

	public void setApplicantKana_nm(String applicantKana_nm) {
		this.applicantKana_nm = applicantKana_nm;
	}

	public String getApplicantKanji_nm() {
		return applicantKanji_nm;
	}

	public void setApplicantKanji_nm(String applicantKanji_nm) {
		this.applicantKanji_nm = applicantKanji_nm;
	}

	public String getShikucd() {
		return shikucd;
	}

	public void setShikucd(String shikucd) {
		this.shikucd = shikucd;
	}

	public String getMoneyAmt() {
		return moneyAmt;
	}

	public void setMoneyAmt(String moneyAmt) {
		this.moneyAmt = moneyAmt;
	}

	public String getAnkRequestNameKanji() {
		return ankRequestNameKanji;
	}

	public void setAnkRequestNameKanji(String ankRequestNameKanji) {
		this.ankRequestNameKanji = ankRequestNameKanji;
	}

	public String getPropertyNumNew() {
		return propertyNumNew;
	}

	public void setPropertyNumNew(String propertyNumNew) {
		this.propertyNumNew = propertyNumNew;
	}

	public String getAddressKana_nm() {
		return addressKana_nm;
	}

	public void setAddressKana_nm(String addressKana_nm) {
		this.addressKana_nm = addressKana_nm;
	}

	public String getAddressKanji_nm() {
		return addressKanji_nm;
	}

	public void setAddressKanji_nm(String addressKanji_nm) {
		this.addressKanji_nm = addressKanji_nm;
	}

	public String getSum_cd() {
		return sum_cd;
	}

	public void setSum_cd(String sum_cd) {
		this.sum_cd = sum_cd;
	}

	public String getIndividualCorporationflg() {
		return individualCorporationflg;
	}

	public void setIndividualCorporationflg(String individualCorporationflg) {
		this.individualCorporationflg = individualCorporationflg;
	}

	/** 販売店名 */
	private String dealernm;

	/** 供給先名１ */
	private String supplynm1;

	/** 供給先名2 */
	private String supplynm2;

	/** 提携マス番号 */
	private String coopmsNo;

	/** 様式№ */
	private String indyoshikikd;

	/** 保証人List */
	private List<A027Dto04> guarantList = new AutoArrayList<>(A027Dto04.class);

	/** 添付ファイル有無フラグ */
	private String attFilepreFlg;

	/** 様式名 */
	private String indyoshikiName;

	/**
	 * 販売店名を取得する
	 */
	public String getDealernm() {
		return dealernm;
	}

	/**
	 * 販売店名をセットする
	 */
	public void setDealernm(String dealernm) {
		this.dealernm = dealernm;
	}

	/**
	 * 供給先名１を取得する
	 */
	public String getSupplynm1() {
		return supplynm1;
	}

	/**
	 * 供給先名１をセットする
	 */
	public void setSupplynm1(String supplynm1) {
		this.supplynm1 = supplynm1;
	}

	/**
	 * 供給先名2を取得する
	 */
	public String getSupplynm2() {
		return supplynm2;
	}

	/**
	 * 供給先名2をセットする
	 */
	public void setSupplynm2(String supplynm2) {
		this.supplynm2 = supplynm2;
	}

	/**
	 * 提携マス番号を取得する
	 */
	public String getCoopmsNo() {
		return coopmsNo;
	}

	/**
	 * 提携マス番号をセットする
	 */
	public void setCoopmsNo(String coopmsNo) {
		this.coopmsNo = coopmsNo;
	}

	/**
	 * 様式№を取得する
	 */
	public String getIndyoshikikd() {
		return indyoshikikd;
	}

	/**
	 * 様式№をセットする
	 */
	public void setIndyoshikikd(String indyoshikikd) {
		this.indyoshikikd = indyoshikikd;
	}

	/**
	 * 保証人Listを取得する
	 */
	public List<A027Dto04> getGuarantList() {
		return guarantList;
	}

	/**
	 * 保証人Listをセットする
	 */
	public void setGuarantList(List<A027Dto04> guarantList) {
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
	 * 様式名を取得する
	 */
	public String getIndyoshikiName() {
		return indyoshikiName;
	}

	/**
	 * 様式名をセットする
	 */
	public void setIndyoshikiName(String indyoshikiName) {
		this.indyoshikiName = indyoshikiName;
	}

	/**
	 * サプライヤグループコードを取得する
	 */
	public String getAnksplgrpCd() {
		return anksplgrpCd;
	}

	/**
	 * サプライヤグループコードをセットする
	 */
	public void setAnksplgrpCd(String anksplgrpCd) {
		this.anksplgrpCd = anksplgrpCd;
	}

	/**
	 * サプライヤ本社コードを取得する
	 */
	public String getAnksplhonhanCd() {
		return anksplhonhanCd;
	}

	/**
	 * サプライヤ本社コードをセットする
	 */
	public void setAnksplhonhanCd(String anksplhonhanCd) {
		this.anksplhonhanCd = anksplhonhanCd;
	}

	/**
	 * サプライヤ営業所コードを取得する
	 */
	public String getAnksplbuegyCd() {
		return anksplbuegyCd;
	}

	/**
	 * サプライヤ営業所コードをセットする
	 */
	public void setAnksplbuegyCd(String anksplbuegyCd) {
		this.anksplbuegyCd = anksplbuegyCd;
	}

	/**
	 * サプライヤグループ名を取得する
	 */
	public String getAnksplgrpNm() {
		return anksplgrpNm;
	}

	/**
	 * サプライヤグループ名をセットする
	 */
	public void setAnksplgrpNm(String anksplgrpNm) {
		this.anksplgrpNm = anksplgrpNm;
	}

	/**
	 * サプライヤコードを取得する
	 */
	public String getSupplierCd() {
		return supplierCd;
	}

	/**
	 * サプライヤコードをセットする
	 */
	public void setSupplierCd(String supplierCd) {
		this.supplierCd = supplierCd;
	}

	/**
	 * サプライヤ名を取得する
	 */
	public String getSupplierName() {
		return supplierName;
	}

	/**
	 * サプライヤ名をセットする
	 */
	public void setSupplierName(String supplierName) {
		this.supplierName = supplierName;
	}

	/**
	 * @return the clsVal
	 */
	public String getClsVal() {
		return clsVal;
	}

	/**
	 * @param clsVal the clsVal to set
	 */
	public void setClsVal(String clsVal) {
		this.clsVal = clsVal;
	}

	/**
	 * @return the clsNm
	 */
	public String getClsNm() {
		return clsNm;
	}

	/**
	 * @param clsNm the clsNm to set
	 */
	public void setClsNm(String clsNm) {
		this.clsNm = clsNm;
	}

	/**
	 * @return the ukehouNm
	 */
	public String getUkehouNm() {
		return ukehouNm;
	}

	/**
	 * @param ukehouNm the ukehouNm to set
	 */
	public void setUkehouNm(String ukehouNm) {
		this.ukehouNm = ukehouNm;
	}

	/**
	 * @return the monthly
	 */
	public String getMonthly() {
		return monthly;
	}

	/**
	 * @param monthly the monthly to set
	 */
	public void setMonthly(String monthly) {
		this.monthly = monthly;
	}

	/**
	 * @return the totalPropertyPrice
	 */
	public String getTotalPropertyPrice() {
		return totalPropertyPrice;
	}

	/**
	 * @param totalPropertyPrice the totalPropertyPrice to set
	 */
	public void setTotalPropertyPrice(String totalPropertyPrice) {
		this.totalPropertyPrice = totalPropertyPrice;
	}

	public String getDenshiKeiyaKuShintyoKujyoTai() {
		return denshiKeiyaKuShintyoKujyoTai;
	}

	public void setDenshiKeiyaKuShintyoKujyoTai(String denshiKeiyaKuShintyoKujyoTai) {
		this.denshiKeiyaKuShintyoKujyoTai = denshiKeiyaKuShintyoKujyoTai;
	}

	public String getDenshiKeiyaKuFlag() {
		return denshiKeiyaKuFlag;
	}

	public void setDenshiKeiyaKuFlag(String denshiKeiyaKuFlag) {
		this.denshiKeiyaKuFlag = denshiKeiyaKuFlag;
	}

	public String getDenshikeiyakushintyokujyotaiNm() {
		return denshikeiyakushintyokujyotaiNm;
	}

	public void setDenshikeiyakushintyokujyotaiNm(String denshikeiyakushintyokujyotaiNm) {
		this.denshikeiyakushintyokujyotaiNm = denshikeiyakushintyokujyotaiNm;
	}

	/**
	 * @return the deliveryContactFlag
	 */
	public String getDeliveryContactFlag() {
		return deliveryContactFlag;
	}

	/**
	 * @param deliveryContactFlag the deliveryContactFlag to set
	 */
	public void setDeliveryContactFlag(String deliveryContactFlag) {
		this.deliveryContactFlag = deliveryContactFlag;
	}

	public String getPhoneNo1() {
		return phoneNo1;
	}

	public void setPhoneNo1(String phoneNo1) {
		this.phoneNo1 = phoneNo1;
	}

	public String getPhoneNo2() {
		return phoneNo2;
	}

	public void setPhoneNo2(String phoneNo2) {
		this.phoneNo2 = phoneNo2;
	}

	public String getPhoneNo3() {
		return phoneNo3;
	}

	public void setPhoneNo3(String phoneNo3) {
		this.phoneNo3 = phoneNo3;
	}

	public String getDenshikyKubun() {
		return denshikyKubun;
	}

	public void setDenshikyKubun(String denshikyKubun) {
		this.denshikyKubun = denshikyKubun;
	}

	public String getOrderType() {
		return orderType;
	}

	public void setOrderType(String orderType) {
		this.orderType = orderType;
	}

	public String getOrderFileStatus() {
		return orderFileStatus;
	}

	public void setOrderFileStatus(String orderFiledStatus) {
		this.orderFileStatus = orderFiledStatus;
	}

	public String getOrderDate() {
		return orderDate;
	}

	public void setOrderDate(String orderDate) {
		this.orderDate = orderDate;
	}

	public String getOrderAmount() {
		return orderAmount;
	}

	public void setOrderAmount(String orderAmount) {
		this.orderAmount = orderAmount;
	}

	public String getOrderAmountTax() {
		return orderAmountTax;
	}

	public void setOrderAmountTax(String orderAmountTax) {
		this.orderAmountTax = orderAmountTax;
	}

	public String getDenshikyKbName() {
		return denshikyKbName;
	}

	public void setDenshikyKbName(String denshikyKbName) {
		this.denshikyKbName = denshikyKbName;
	}

	public String getOrderTypeName() {
		return orderTypeName;
	}

	public void setOrderTypeName(String orderTypeName) {
		this.orderTypeName = orderTypeName;
	}

	public String getOrderFileStatusName() {
		return orderFileStatusName;
	}

	public void setOrderFileStatusName(String orderFileStatusName) {
		this.orderFileStatusName = orderFileStatusName;
	}

	public String getSchMonth() {
		return schMonth;
	}

	public String getSchName() {
		return schName;
	}

	public void setSchName(String schName) {
		this.schName = schName;
	}

	public String getSchName1() {
		return schName1;
	}

	public void setSchName1(String schName1) {
		this.schName1 = schName1;
	}

	public String getSchknjStatus() {
		return schknjStatus;
	}

	public void setSchknjStatus(String schknjStatus) {
		this.schknjStatus = schknjStatus;
	}

	public void setSchMonth(String schMonth) {
		this.schMonth = schMonth;
	}

	public String getSchkyKbn() {
		return schkyKbn;
	}

	public void setSchkyKbn(String schkyKbn) {
		this.schkyKbn = schkyKbn;
	}

	public String getSchFileStatus() {
		return schFileStatus;
	}

	public void setSchFileStatus(String schFileStatus) {
		this.schFileStatus = schFileStatus;
	}

	public String getSchkyStatus() {
		return schkyStatus;
	}

	public void setSchkyStatus(String schkyStatus) {
		this.schkyStatus = schkyStatus;
	}

	public String getSchAplno() {
		return schAplno;
	}

	public void setSchAplno(String schAplno) {
		this.schAplno = schAplno;
	}

	public String getSchorderKbn() {
		return schorderKbn;
	}

	public void setSchorderKbn(String schorderKbn) {
		this.schorderKbn = schorderKbn;
	}

	public String getSchPhoneno() {
		return schPhoneno;
	}

	public void setSchPhoneno(String schPhoneno) {
		this.schPhoneno = schPhoneno;
	}

	public String getSchorderStatus() {
		return schorderStatus;
	}

	public void setSchorderStatus(String schorderStatus) {
		this.schorderStatus = schorderStatus;
	}

	// 連保人ボタンフラグ
	private String guarantoraddbuttonFlag;

	public String getGuarantoraddbuttonFlag() {
		return guarantoraddbuttonFlag;
	}

	public void setGuarantoraddbuttonFlag(String guarantoraddbuttonFlag) {
		this.guarantoraddbuttonFlag = guarantoraddbuttonFlag;
	}

	/** 申込形態 */
	private String moukei;
	/** 解約申込書有無フラグ */
	private String cancelAplFormFlg;

	/**
	 * @return the moukei
	 */
	public String getMoukei() {
		return moukei;
	}

	/**
	 * @param moukei the moukei to set
	 */
	public void setMoukei(String moukei) {
		this.moukei = moukei;
	}

	/**
	 * @return the cancelAplFormFlg
	 */
	public String getCancelAplFormFlg() {
		return cancelAplFormFlg;
	}

	/**
	 * @param cancelAplFormFlg the cancelAplFormFlg to set
	 */
	public void setCancelAplFormFlg(String cancelAplFormFlg) {
		this.cancelAplFormFlg = cancelAplFormFlg;
	}

	// 「電子書面手続き」ボタン制御フラグ（1：活性、0：非活性、空白：非表示）
	private String supplierdocBtnFlg;

	public String getSupplierdocBtnFlg() {
		return supplierdocBtnFlg;
	}

	public void setSupplierdocBtnFlg(String supplierdocBtnFlg) {
		this.supplierdocBtnFlg = supplierdocBtnFlg;
	}

}
