package jp.co.gesc.second.web.form;

import java.util.List;

import jp.co.gesc.base.web.form.BaseSearchActionForm;
import jp.co.gesc.second.valueobject.A008VO;

/**
*
* File Name: GetDataFromOtsukaForm.java (大塚側からデータを取得)
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2013/03/12		Pang DeYong		新規作成
**/
public class GetDataFromOtsukaForm extends BaseSearchActionForm {

	/** 店課コード */
	private String VEND_DEP_CD;

	/** 店課名 */
	private String VEND_DEP_NM;

	/** 担当者名（漢字 */
	private String VEND_TANTO_NM;

	/** 担当者名（カナ */
	private String VEND_TANTO_NM_KN;

	/** 担当者TEL */
	private String VEND_TEL_NO;

	/** 担当者FAX */
	private String VEND_FAX_NO;

	/** 調査依頼管理№ */
	private String VEND_IRAI_NO;

	/** 契約区分 */
	private String KEIYAKU_KBN;

	/** 購入額（物件価格） */
	private String VEND_AMT;

	/** リース料 */
	private String MON_LAMT;

	/** 計算指定区分 */
	private String CALC_KBN;

	/** リース期間 */
	private String CONT_MONS;

	/** 物件種類 */
	private String BUKKEN_TYPE;

	/** 物件名 */
	private String BUKKEN_NM;

	/** 解約レベルアップサイン */
	private String CANCEL_CONT_SN;
	
	/** 解約区分 */
	private String CANCEL_CONT_KBN;
	
	/** 解約予定日 */
	private String CANCEL_CONT_DT;
	
	/** 解約情報１ */
	private String CANCEL_INFO_1;
	
	/** 解約情報２ */
	private String CANCEL_INFO_2;
	
	/** 解約情報３ */
	private String CANCEL_INFO_3;
	
	/** 解約情報４ */
	private String CANCEL_INFO_4;
	
	/** 解約情報５ */
	private String CANCEL_INFO_5;
	
	/** 解約情報６ */
	private String CANCEL_INFO_6;
	
	/** 解約情報７ */
	private String CANCEL_INFO_7;

	/** 連絡事項(貴社よりの連絡欄） */
	private String INFO_VENDOR;

	/** 法人個人区分 */
	private String HOJIN_ID;

	/** 法人格前後区分 */
	private String MAE_ATO_KBN;

	/** 契約先法人格 */
	private String HOJINKAKU;

	/** 契約先名（法人格除く） */
	private String CHOSA_NM;

	/** 契約先名（法人格除くカナ） */
	private String CHOSA_NM_KN;

	/** TDB企業番号 */
	private String KIGYO_NO;

	/** 郵便番号 */
	private String ZIP_CD;

	/** 市区町村以下名 */
	private String ADDR_IKA_NM;

	/** 電話番号 */
	private String TEL_NO;

	/** 業種名 */
	private String GYOSHU_NM;

	/** 業歴 */
	private String GYOREKI_YEARS;

	/** 設立年月 */
	private String SETSURITSU_DT;

	/** 従業員数 */
	private String EMPLOYEE;

	/** OK時実行JavaScript */
	private String OK_JAVA_SCRIPT;

	/** NG時実行JavaScript */
	private String NG_JAVA_SCRIPT;

	/** 変更区分 */
	private String HENKOU_SN;

	/** 初回依頼管理№ */
	private String LAST_IRAI_NO;

	public String getADDR_IKA_NM() {
		return ADDR_IKA_NM;
	}

	public void setADDR_IKA_NM(String addr_ika_nm) {
		ADDR_IKA_NM = addr_ika_nm;
	}

	public String getBUKKEN_NM() {
		return BUKKEN_NM;
	}

	public void setBUKKEN_NM(String bukken_nm) {
		BUKKEN_NM = bukken_nm;
	}

	public String getBUKKEN_TYPE() {
		return BUKKEN_TYPE;
	}

	public void setBUKKEN_TYPE(String bukken_type) {
		BUKKEN_TYPE = bukken_type;
	}

	public String getCALC_KBN() {
		return CALC_KBN;
	}

	public void setCALC_KBN(String calc_kbn) {
		CALC_KBN = calc_kbn;
	}

	public String getCANCEL_CONT_DT() {
		return CANCEL_CONT_DT;
	}

	public void setCANCEL_CONT_DT(String cancel_cont_dt) {
		CANCEL_CONT_DT = cancel_cont_dt;
	}

	public String getCANCEL_CONT_KBN() {
		return CANCEL_CONT_KBN;
	}

	public void setCANCEL_CONT_KBN(String cancel_cont_kbn) {
		CANCEL_CONT_KBN = cancel_cont_kbn;
	}

	public String getCANCEL_CONT_SN() {
		return CANCEL_CONT_SN;
	}

	public void setCANCEL_CONT_SN(String cancel_cont_sn) {
		CANCEL_CONT_SN = cancel_cont_sn;
	}

	public String getCANCEL_INFO_1() {
		return CANCEL_INFO_1;
	}

	public void setCANCEL_INFO_1(String cancel_info_1) {
		CANCEL_INFO_1 = cancel_info_1;
	}

	public String getCANCEL_INFO_2() {
		return CANCEL_INFO_2;
	}

	public void setCANCEL_INFO_2(String cancel_info_2) {
		CANCEL_INFO_2 = cancel_info_2;
	}

	public String getCANCEL_INFO_3() {
		return CANCEL_INFO_3;
	}

	public void setCANCEL_INFO_3(String cancel_info_3) {
		CANCEL_INFO_3 = cancel_info_3;
	}

	public String getCANCEL_INFO_4() {
		return CANCEL_INFO_4;
	}

	public void setCANCEL_INFO_4(String cancel_info_4) {
		CANCEL_INFO_4 = cancel_info_4;
	}

	public String getCANCEL_INFO_5() {
		return CANCEL_INFO_5;
	}

	public void setCANCEL_INFO_5(String cancel_info_5) {
		CANCEL_INFO_5 = cancel_info_5;
	}

	public String getCANCEL_INFO_6() {
		return CANCEL_INFO_6;
	}

	public void setCANCEL_INFO_6(String cancel_info_6) {
		CANCEL_INFO_6 = cancel_info_6;
	}

	public String getCANCEL_INFO_7() {
		return CANCEL_INFO_7;
	}

	public void setCANCEL_INFO_7(String cancel_info_7) {
		CANCEL_INFO_7 = cancel_info_7;
	}

	public String getCHOSA_NM() {
		return CHOSA_NM;
	}

	public void setCHOSA_NM(String chosa_nm) {
		CHOSA_NM = chosa_nm;
	}

	public String getCHOSA_NM_KN() {
		return CHOSA_NM_KN;
	}

	public void setCHOSA_NM_KN(String chosa_nm_kn) {
		CHOSA_NM_KN = chosa_nm_kn;
	}

	public String getCONT_MONS() {
		return CONT_MONS;
	}

	public void setCONT_MONS(String cont_mons) {
		CONT_MONS = cont_mons;
	}

	public String getEMPLOYEE() {
		return EMPLOYEE;
	}

	public void setEMPLOYEE(String employee) {
		EMPLOYEE = employee;
	}

	public String getGYOREKI_YEARS() {
		return GYOREKI_YEARS;
	}

	public void setGYOREKI_YEARS(String gyoreki_years) {
		GYOREKI_YEARS = gyoreki_years;
	}

	public String getGYOSHU_NM() {
		return GYOSHU_NM;
	}

	public void setGYOSHU_NM(String gyoshu_nm) {
		GYOSHU_NM = gyoshu_nm;
	}

	public String getHENKOU_SN() {
		return HENKOU_SN;
	}

	public void setHENKOU_SN(String henkou_sn) {
		HENKOU_SN = henkou_sn;
	}

	public String getHOJIN_ID() {
		return HOJIN_ID;
	}

	public void setHOJIN_ID(String hojin_id) {
		HOJIN_ID = hojin_id;
	}

	public String getHOJINKAKU() {
		return HOJINKAKU;
	}

	public void setHOJINKAKU(String hojinkaku) {
		HOJINKAKU = hojinkaku;
	}

	public String getINFO_VENDOR() {
		return INFO_VENDOR;
	}

	public void setINFO_VENDOR(String info_vendor) {
		INFO_VENDOR = info_vendor;
	}

	public String getKEIYAKU_KBN() {
		return KEIYAKU_KBN;
	}

	public void setKEIYAKU_KBN(String keiyaku_kbn) {
		KEIYAKU_KBN = keiyaku_kbn;
	}

	public String getKIGYO_NO() {
		return KIGYO_NO;
	}

	public void setKIGYO_NO(String kigyo_no) {
		KIGYO_NO = kigyo_no;
	}

	public String getLAST_IRAI_NO() {
		return LAST_IRAI_NO;
	}

	public void setLAST_IRAI_NO(String last_irai_no) {
		LAST_IRAI_NO = last_irai_no;
	}

	public String getMAE_ATO_KBN() {
		return MAE_ATO_KBN;
	}

	public void setMAE_ATO_KBN(String mae_ato_kbn) {
		MAE_ATO_KBN = mae_ato_kbn;
	}

	public String getMON_LAMT() {
		return MON_LAMT;
	}

	public void setMON_LAMT(String mon_lamt) {
		MON_LAMT = mon_lamt;
	}

	public String getNG_JAVA_SCRIPT() {
		return NG_JAVA_SCRIPT;
	}

	public void setNG_JAVA_SCRIPT(String ng_java_script) {
		NG_JAVA_SCRIPT = ng_java_script;
	}

	public String getOK_JAVA_SCRIPT() {
		return OK_JAVA_SCRIPT;
	}

	public void setOK_JAVA_SCRIPT(String ok_java_script) {
		OK_JAVA_SCRIPT = ok_java_script;
	}

	public String getSETSURITSU_DT() {
		return SETSURITSU_DT;
	}

	public void setSETSURITSU_DT(String setsuritsu_dt) {
		SETSURITSU_DT = setsuritsu_dt;
	}

	public String getTEL_NO() {
		return TEL_NO;
	}

	public void setTEL_NO(String tel_no) {
		TEL_NO = tel_no;
	}

	public String getVEND_AMT() {
		return VEND_AMT;
	}

	public void setVEND_AMT(String vend_amt) {
		VEND_AMT = vend_amt;
	}


	public String getVEND_FAX_NO() {
		return VEND_FAX_NO;
	}

	public void setVEND_FAX_NO(String vend_fax_no) {
		VEND_FAX_NO = vend_fax_no;
	}

	public String getVEND_IRAI_NO() {
		return VEND_IRAI_NO;
	}

	public void setVEND_IRAI_NO(String vend_irai_no) {
		VEND_IRAI_NO = vend_irai_no;
	}

	public String getVEND_TANTO_NM() {
		return VEND_TANTO_NM;
	}

	public void setVEND_TANTO_NM(String vend_tanto_nm) {
		VEND_TANTO_NM = vend_tanto_nm;
	}

	public String getVEND_TANTO_NM_KN() {
		return VEND_TANTO_NM_KN;
	}

	public void setVEND_TANTO_NM_KN(String vend_tanto_nm_kn) {
		VEND_TANTO_NM_KN = vend_tanto_nm_kn;
	}

	public String getVEND_TEL_NO() {
		return VEND_TEL_NO;
	}

	public void setVEND_TEL_NO(String vend_tel_no) {
		VEND_TEL_NO = vend_tel_no;
	}

	public String getZIP_CD() {
		return ZIP_CD;
	}

	public void setZIP_CD(String zip_cd) {
		ZIP_CD = zip_cd;
	}

	public String getVEND_DEP_CD() {
		return VEND_DEP_CD;
	}

	public void setVEND_DEP_CD(String vend_dep_cd) {
		VEND_DEP_CD = vend_dep_cd;
	}

	public String getVEND_DEP_NM() {
		return VEND_DEP_NM;
	}

	public void setVEND_DEP_NM(String vend_dep_nm) {
		VEND_DEP_NM = vend_dep_nm;
	}
}
