package jp.co.smfl.second.dto;

import java.io.Serializable;

/**
 * 概要： WinDataDTO.java (成約件数、金額)
 * 作成者： wd807033
 * 作成日: 2026/09/16
 * 変更履歴： 
 *   2026/09/16 wd807033 新規作成
 * 
 */
public class WinDataDto implements Serializable {

	private static final long serialVersionUID = 1L;

	/** ストアコード */
	private String ankstrcd;

	/** 年月 */
	private String ankmonth;

	/** 成約件数 */
	private String ankseiyakucnt;

	/** 成約金額 */
	private String ankseiyakukin;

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

	public String getAnkseiyakucnt() {
		return ankseiyakucnt;
	}

	public void setAnkseiyakucnt(String ankseiyakucnt) {
		this.ankseiyakucnt = ankseiyakucnt;
	}

	public String getAnkseiyakukin() {
		return ankseiyakukin;
	}

	public void setAnkseiyakukin(String ankseiyakukin) {
		this.ankseiyakukin = ankseiyakukin;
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
