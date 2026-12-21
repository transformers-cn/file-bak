package jp.co.smfl.second.dto;

import java.io.Serializable;

/**
 * 概要： ApproveDataDTO.java (申込件数・承認率)
 * 作成者： wd807033
 * 作成日: 2026/09/16
 * 変更履歴： 
 *   2026/09/16 wd807033 新規作成
 * 
 */
public class ApproveDataDto implements Serializable {

	private static final long serialVersionUID = 1L;

	/** ストアコード */
	private String ankstrcd;

	/** 年月 */
	private String ankmonth;

	/** 申込件数 */
	private String ankmousikomicnt;

	/** 承認率 */
	private String anksionincnt;

	/** 作成日 */
	private String createdate;

	/** 作成時刻 */
	private String createtime;

	public String getAnkmonth() {
		return ankmonth;
	}

	public void setAnkmonth(String ankmonth) {
		this.ankmonth = ankmonth;
	}

	public String getAnkmousikomicnt() {
		return ankmousikomicnt;
	}

	public void setAnkmousikomicnt(String ankmousikomicnt) {
		this.ankmousikomicnt = ankmousikomicnt;
	}

	public String getAnksionincnt() {
		return anksionincnt;
	}

	public void setAnksionincnt(String anksionincnt) {
		this.anksionincnt = anksionincnt;
	}

	public String getAnkstrcd() {
		return ankstrcd;
	}

	public void setAnkstrcd(String ankstrcd) {
		this.ankstrcd = ankstrcd;
	}

	public String getCreatedate() {
		return createdate;
	}

	public void setCreatedate(String createdate) {
		this.createdate = createdate;
	}

	public String getCreatetime() {
		return createtime;
	}

	public void setCreatetime(String createtime) {
		this.createtime = createtime;
	}

	/** サプライヤ本社コード */
	private String anksplhonhancd;

	/** サプライヤ営業所コード */
	private String anksplbuegycd;

	/**
	 * サプライヤ本社コードを取得する
	 */
	public String getAnksplhonhancd() {
		return anksplhonhancd;
	}

	/**
	 * サプライヤ本社コードをセットする
	 */
	public void setAnksplhonhancd(String anksplhonhancd) {
		this.anksplhonhancd = anksplhonhancd;
	}

	/**
	 * サプライヤ営業所コードを取得する
	 */
	public String getAnksplbuegycd() {
		return anksplbuegycd;
	}

	/**
	 * サプライヤ営業所コードをセットする
	 */
	public void setAnksplbuegycd(String anksplbuegycd) {
		this.anksplbuegycd = anksplbuegycd;
	}

}
