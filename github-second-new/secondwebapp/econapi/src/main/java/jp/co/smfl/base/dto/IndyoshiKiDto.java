package jp.co.smfl.base.dto;

import java.io.Serializable;

/**
 * 概要： IndyoshiKiDTO.java (様式マッピングリストDTO)
 * 作成者： wd807033
 * 作成日: 2026/09/17
 * 変更履歴： 
 *   2026/09/17 wd807033 新規作成
 * 
 */
public class IndyoshiKiDto implements Serializable {

	private static final long serialVersionUID = 1L;

	/** 取引種類区分 */
	private String dealkdkbn = "";

	/** ITO様式コード */
	private String itoYoshikiCd = "";

	/** SCRUM様式コード */
	private String scrumYoshikiCd = "";

	/** SECOND表示様式名称 */
	private String indYoshikiName;

	/** SECOND表示様式種類 */
	private String indYoshikiKd;

	/** 提携マス番号 */
	private String coopmsNo = "";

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
	 * ITO様式コードを取得する
	 */
	public String getItoYoshikiCd() {
		return itoYoshikiCd;
	}

	/**
	 * ITO様式コードをセットする
	 */
	public void setItoYoshikiCd(String itoYoshikiCd) {
		this.itoYoshikiCd = itoYoshikiCd;
	}

	/**
	 * SCRUM様式コードを取得する
	 */
	public String getScrumYoshikiCd() {
		return scrumYoshikiCd;
	}

	/**
	 * SCRUM様式コードをセットする
	 */
	public void setScrumYoshikiCd(String scrumYoshikiCd) {
		this.scrumYoshikiCd = scrumYoshikiCd;
	}

	/**
	 * SECOND表示様式名称を取得する
	 */
	public String getIndYoshikiName() {
		return indYoshikiName;
	}

	/**
	 * SECOND表示様式名称をセットする
	 */
	public void setIndYoshikiName(String indYoshikiName) {
		this.indYoshikiName = indYoshikiName;
	}

	/**
	 * SECOND表示様式種類を取得する
	 */
	public String getIndYoshikiKd() {
		return indYoshikiKd;
	}

	/**
	 * SECOND表示様式種類をセットする
	 */
	public void setIndYoshikiKd(String indYoshikiKd) {
		this.indYoshikiKd = indYoshikiKd;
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

}
