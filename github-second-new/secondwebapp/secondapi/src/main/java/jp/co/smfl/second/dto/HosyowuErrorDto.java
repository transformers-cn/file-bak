package jp.co.smfl.second.dto;

import java.io.Serializable;

/**
 * 概要： HosyowuErrorDto.java (保証人メッセージ用DTO)
 * 作成者： wd807033
 * 作成日: 2026/09/21
 * 変更履歴： 
 *   2026/09/21 wd807033 新規作成
 * 
 */
public class HosyowuErrorDto implements Serializable {

	private static final long serialVersionUID = 1L;

	/** 保証人ID */
	private String bukenDiv;

	/** メッセージ情報 */
	private String message = "";

	/** 保証人個人.保証人名メッセージ */
	private String guarantNmMsg = "";

	/** 保証人個人.番地以降メッセージ */
	private String addaFjushoMsg = "";

	/** 保証人法人.契約法人名メッセージ */
	private String sechiKbnMsg = "";

	/** 保証人法人.法人名カナメッセージ */
	private String hosyoHojinNmMsg = "";

	/** 保証人法人.住所.番地以降メッセージ */
	private String gojinBachiyikoMsg = "";

	/**
	 * 保証人個人.保証人名メッセージ を取得する
	 */
	public String getGuarantNmMsg() {
		return guarantNmMsg;
	}

	/**
	 * 保証人個人.保証人名メッセージ をセットする
	 */
	public void setGuarantNmMsg(String guarantNmMsg) {
		this.guarantNmMsg = guarantNmMsg;
	}

	/**
	 * 保証人個人.番地以降メッセージ を取得する
	 */
	public String getAddaFjushoMsg() {
		return addaFjushoMsg;
	}

	/**
	 * 保証人個人.番地以降メッセージ をセットする
	 */
	public void setAddaFjushoMsg(String addaFjushoMsg) {
		this.addaFjushoMsg = addaFjushoMsg;
	}

	/**
	 * 保証人法人.契約法人名メッセージ を取得する
	 */
	public String getSechiKbnMsg() {
		return sechiKbnMsg;
	}

	/**
	 * 保証人法人.契約法人名メッセージ をセットする
	 */
	public void setSechiKbnMsg(String sechiKbnMsg) {
		this.sechiKbnMsg = sechiKbnMsg;
	}

	/**
	 * 保証人法人.法人名カナメッセージ を取得する
	 */
	public String getHosyoHojinNmMsg() {
		return hosyoHojinNmMsg;
	}

	/**
	 * 保証人法人.法人名カナメッセージ をセットする
	 */
	public void setHosyoHojinNmMsg(String hosyoHojinNmMsg) {
		this.hosyoHojinNmMsg = hosyoHojinNmMsg;
	}

	/**
	 * 保証人法人.住所.番地以降メッセージ を取得する
	 */
	public String getGojinBachiyikoMsg() {
		return gojinBachiyikoMsg;
	}

	/**
	 * 保証人法人.住所.番地以降メッセージ をセットする
	 */
	public void setGojinBachiyikoMsg(String gojinBachiyikoMsg) {
		this.gojinBachiyikoMsg = gojinBachiyikoMsg;
	}

	/**
	 * 保証人ID を取得する
	 */
	public String getBukenDiv() {
		return bukenDiv;
	}

	/**
	 * 保証人ID をセットする
	 */
	public void setBukenDiv(String bukenDiv) {
		this.bukenDiv = bukenDiv;
	}

	/**
	 * メッセージ情報 を取得する
	 */
	public String getMessage() {
		return message;
	}

	/**
	 * メッセージ情報 をセットする
	 */
	public void setMessage(String message) {
		this.message = message;
	}
}
