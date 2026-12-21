package jp.co.gesc.second.valueobject;

import java.io.Serializable;
import java.util.List;

import jp.co.gesc.base.util.StringUtil;
import jp.co.gesc.base.valueobject.BaseCTSVO;

/**
*
* File Name: ApproveGridList.java (可決申込一覧)
*
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2013/11/20		   CuiHao		  新規作成
**/
public class ApproveGridListVO extends BaseCTSVO implements Serializable {

	/**
	 * ストアコード
	 */
	private String storeid;
	
	/**
	 * 申込状態
	 */
	private String knjhantei;

	/**
	 * （仮）承認番号
	 */
	private String kariapproveno;

	/**
	 * 申込者名
	 */
	private String ankmosnm;

	/**
	 * 案件担当者名(検索結果)
	 */
	private String knjeigyousername;

	/**
	 * ステータス
	 */
	private String anksts;

	/**
	 * 代表物件
	 */
	private String daibukken;

	
	/**
	 * 申込受付日
	 */
	private String ankmosymd;
	
	
	/**
	 * 整理番号(Hidden)
	 * */
	private String ankseirino;
		
	/**
	 * フラグ
	 */
	private String anknewmodifyflg;
	

	/***
	 * （仮）承認番号
	 */
	private String KARIAPPROVENO_DB;
	
	/***
	 * 取引種類
	 */
	private String ANKWEBTORSYU_DB;
	
	/***
	 * 申込者名
	 */
	private String ANKMOSNM_DB;
	
	/***
	 * 案件担当者名
	 */
	private String KNJEIGYOUSERNAME_DB;
	
	/***
	 * ステータス
	 */
	private String ANKSTS_DB;
	
	/***
	 * 代表物件
	 */
	private String DAIBUKKEN_DB;
	
	/***
	 * リース料
	 */
	private String MONLAMT_DB;
	
	/***
	 * 物件金額
	 */
	private String VENDAMT_DB;
	
	/***
	 * 回数
	 */
	private String NUMKEICNT_DB;
	
	/***
	 * 取組条件
	 */
	private String TORIKUMICONDITION_DB;
	
	/***
	 * 申込受付日
	 */
	private String ANKMOSYMD_DB;
	
	/***
	 * （仮）契約出力ボタンFlag
	 */
	private String KEIYAKU_FILE_FLAG_DB;
	
	/**
	 * サブグリッド可決一覧
	 */
	private List <ApprovedSubGridListVO> subGridApprovedList;
	
	/**
	 * 個人法人区分
	 */
	private String applicant_cls;
	
	/**
	 * 個人法人区分
	 */
	private String APPLICANT_CLS_DB;

	/**
	 * @return storeid
	 */
	public String getStoreid() {
		return storeid;
	}

	/**
	 * @param storeid 設定する storeid
	 */
	public void setStoreid(String storeid) {
		this.storeid = storeid;
	}

	/**
	 * @return ankmosnm
	 */
	public String getAnkmosnm() {
		return ankmosnm;
	}

	/**
	 * @param ankmosnm 設定する ankmosnm
	 */
	public void setAnkmosnm(String ankmosnm) {
		this.ankmosnm = ankmosnm;
	}

	/**
	 * @return ankmosymd
	 */
	public String getAnkmosymd() {
		return ankmosymd;
	}

	/**
	 * @param ankmosymd 設定する ankmosymd
	 */
	public void setAnkmosymd(String ankmosymd) {
		this.ankmosymd = ankmosymd;
	}

	/**
	 * @return anknewmodifyflg
	 */
	public String getAnknewmodifyflg() {
		return anknewmodifyflg;
	}

	/**
	 * @param anknewmodifyflg 設定する anknewmodifyflg
	 */
	public void setAnknewmodifyflg(String anknewmodifyflg) {
		this.anknewmodifyflg = anknewmodifyflg;
	}


	/**
	 * @return anksts
	 */
	public String getAnksts() {
		return anksts;
	}

	/**
	 * @param anksts 設定する anksts
	 */
	public void setAnksts(String anksts) {
		this.anksts = anksts;
	}


	/**
	 * @return daibukken
	 */
	public String getDaibukken() {
		return daibukken;
	}

	/**
	 * @param daibukken 設定する daibukken
	 */
	public void setDaibukken(String daibukken) {
		this.daibukken = daibukken;
	}

	/**
	 * @return kariapproveno
	 */
	public String getKariapproveno() {
		return kariapproveno;
	}

	/**
	 * @param kariapproveno 設定する kariapproveno
	 */
	public void setKariapproveno(String kariapproveno) {
		this.kariapproveno = kariapproveno;
	}

	/**
	 * @return knjeigyousername
	 */
	public String getKnjeigyousername() {
		return knjeigyousername;
	}

	/**
	 * @param knjeigyousername 設定する knjeigyousername
	 */
	public void setKnjeigyousername(String knjeigyousername) {
		this.knjeigyousername = knjeigyousername;
	}

	/**
	 * @return knjhantei
	 */
	public String getKnjhantei() {
		return knjhantei;
	}

	/**
	 * @param knjhantei 設定する knjhantei
	 */
	public void setKnjhantei(String knjhantei) {
		this.knjhantei = knjhantei;
	}

	/**
	 * @return aNKMOSNM_DB
	 */
	public String getANKMOSNM_DB() {
		return ANKMOSNM_DB;
	}

	/**
	 * @param ankmosnm_db 設定する aNKMOSNM_DB
	 */
	public void setANKMOSNM_DB(String ankmosnm_db) {
		ANKMOSNM_DB = ankmosnm_db;
	}

	/**
	 * @return aNKMOSYMD_DB
	 */
	public String getANKMOSYMD_DB() {
		return ANKMOSYMD_DB;
	}

	/**
	 * @param ankmosymd_db 設定する aNKMOSYMD_DB
	 */
	public void setANKMOSYMD_DB(String ankmosymd_db) {
		ANKMOSYMD_DB = ankmosymd_db;
	}

	/**
	 * @return aNKSTS_DB
	 */
	public String getANKSTS_DB() {
		return ANKSTS_DB;
	}

	/**
	 * @param anksts_db 設定する aNKSTS_DB
	 */
	public void setANKSTS_DB(String anksts_db) {
		ANKSTS_DB = anksts_db;
	}

	/**
	 * @return aNKWEBTORSYU_DB
	 */
	public String getANKWEBTORSYU_DB() {
		return ANKWEBTORSYU_DB;
	}

	/**
	 * @param ankwebtorsyu_db 設定する aNKWEBTORSYU_DB
	 */
	public void setANKWEBTORSYU_DB(String ankwebtorsyu_db) {
		ANKWEBTORSYU_DB = ankwebtorsyu_db;
	}

	/**
	 * @return dAIBUKKEN_DB
	 */
	public String getDAIBUKKEN_DB() {
		return DAIBUKKEN_DB;
	}

	/**
	 * @param daibukken_db 設定する dAIBUKKEN_DB
	 */
	public void setDAIBUKKEN_DB(String daibukken_db) {
		DAIBUKKEN_DB = daibukken_db;
	}

	/**
	 * @return kARIAPPROVENO_DB
	 */
	public String getKARIAPPROVENO_DB() {
		return KARIAPPROVENO_DB;
	}

	/**
	 * @param kariapproveno_db 設定する kARIAPPROVENO_DB
	 */
	public void setKARIAPPROVENO_DB(String kariapproveno_db) {
		KARIAPPROVENO_DB = kariapproveno_db;
	}

	/**
	 * @return kEIYAKU_FILE_FLAG_DB
	 */
	public String getKEIYAKU_FILE_FLAG_DB() {
		return KEIYAKU_FILE_FLAG_DB;
	}

	/**
	 * @param keiyaku_file_flag_db 設定する kEIYAKU_FILE_FLAG_DB
	 */
	public void setKEIYAKU_FILE_FLAG_DB(String keiyaku_file_flag_db) {
		KEIYAKU_FILE_FLAG_DB = keiyaku_file_flag_db;
	}

	/**
	 * @return kNJEIGYOUSERNAME_DB
	 */
	public String getKNJEIGYOUSERNAME_DB() {
		return KNJEIGYOUSERNAME_DB;
	}

	/**
	 * @param knjeigyousername_db 設定する kNJEIGYOUSERNAME_DB
	 */
	public void setKNJEIGYOUSERNAME_DB(String knjeigyousername_db) {
		KNJEIGYOUSERNAME_DB = knjeigyousername_db;
	}

	/**
	 * @return mONLAMT_DB
	 */
	public String getMONLAMT_DB() {
		return MONLAMT_DB;
	}

	/**
	 * @param monlamt_db 設定する mONLAMT_DB
	 */
	public void setMONLAMT_DB(String monlamt_db) {
		MONLAMT_DB = monlamt_db;
	}

	/**
	 * @return nUMKEICNT_DB
	 */
	public String getNUMKEICNT_DB() {
		return NUMKEICNT_DB;
	}

	/**
	 * @param numkeicnt_db 設定する nUMKEICNT_DB
	 */
	public void setNUMKEICNT_DB(String numkeicnt_db) {
		NUMKEICNT_DB = numkeicnt_db;
	}

	/**
	 * @return tORIKUMICONDITION_DB
	 */
	public String getTORIKUMICONDITION_DB() {
		return TORIKUMICONDITION_DB;
	}

	/**
	 * @param torikumicondition_db 設定する tORIKUMICONDITION_DB
	 */
	public void setTORIKUMICONDITION_DB(String torikumicondition_db) {
		TORIKUMICONDITION_DB = torikumicondition_db;
	}

	/**
	 * @return vENDAMT_DB
	 */
	public String getVENDAMT_DB() {
		return VENDAMT_DB;
	}

	/**
	 * @param vendamt_db 設定する vENDAMT_DB
	 */
	public void setVENDAMT_DB(String vendamt_db) {
		VENDAMT_DB = vendamt_db;
	}

	/**
	 * @return ankseirino
	 */
	public String getAnkseirino() {
		return ankseirino;
	}

	/**
	 * @param ankseirino 設定する ankseirino
	 */
	public void setAnkseirino(String ankseirino) {
		this.ankseirino = ankseirino;
	}
	
	
	public List<ApprovedSubGridListVO> getSubGridApprovedList() {
		return subGridApprovedList;
	}

	public void setSubGridApprovedList(
			List<ApprovedSubGridListVO> subGridApprovedList) {
		this.subGridApprovedList = subGridApprovedList;
	}

	public String getApplicant_cls() {
		return applicant_cls;
	}

	public void setApplicant_cls(String applicant_cls) {
		this.applicant_cls = applicant_cls;
	}

	public String getAPPLICANT_CLS_DB() {
		return APPLICANT_CLS_DB;
	}

	public void setAPPLICANT_CLS_DB(String applicant_cls_db) {
		APPLICANT_CLS_DB = applicant_cls_db;
	}


}
