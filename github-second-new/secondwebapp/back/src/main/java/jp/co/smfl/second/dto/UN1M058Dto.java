package jp.co.smfl.second.dto;

import java.io.Serializable;
import java.util.List;

public class UN1M058Dto implements Serializable {

	private static final long serialVersionUID = 1L;
	/** サプライヤ個別区分 */
	private String ankkobetukb;
	/** サプライヤ本社コード */
	private String anksplhonhancd;
	/** サプライヤ営業所コード */
	private String anksplbuegycd;
	/** IPアドレス */
	private String ankipaddress;
	/** IPアドレスリスト */
	private List<String> ankipaddressList;

	/**
	 * サプライヤ個別区分 を取得する
	 */
	public String getAnkkobetukb() {
		return ankkobetukb;
	}

	/**
	 * サプライヤ個別区分 をセットする
	 */
	public void setAnkkobetukb(String ankkobetukb) {
		this.ankkobetukb = ankkobetukb;
	}

	/**
	 * サプライヤ本社コード を取得する
	 */
	public String getAnksplhonhancd() {
		return anksplhonhancd;
	}

	/**
	 * サプライヤ本社コード をセットする
	 */
	public void setAnksplhonhancd(String anksplhonhancd) {
		this.anksplhonhancd = anksplhonhancd;
	}

	/**
	 * サプライヤ営業所コード を取得する
	 */
	public String getAnksplbuegycd() {
		return anksplbuegycd;
	}

	/**
	 * サプライヤ営業所コード をセットする
	 */
	public void setAnksplbuegycd(String anksplbuegycd) {
		this.anksplbuegycd = anksplbuegycd;
	}

	/**
	 * IPアドレス を取得する
	 */
	public String getAnkipaddress() {
		return ankipaddress;
	}

	/**
	 * IPアドレス をセットする
	 */
	public void setAnkipaddress(String ankipaddress) {
		this.ankipaddress = ankipaddress;
	}

	/**
	 * IPアドレスリスト を取得する
	 */
	public List<String> getAnkipaddressList() {
		return ankipaddressList;
	}

	/**
	 * IPアドレスリスト をセットする
	 */
	public void setAnkipaddressList(List<String> ankipaddressList) {
		this.ankipaddressList = ankipaddressList;
	}
}