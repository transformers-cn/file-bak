package jp.co.smfl.second.dto;

import java.io.Serializable;

/**
 * 概要： GuideInfoDTO.java (GuideInfoDTO)
 * 作成者： wd807033
 * 作成日: 2026/09/16
 * 変更履歴： 
 *   2026/09/16 wd807033 新規作成
 * 
 */
public class GuideInfoDto implements Serializable {

	private static final long serialVersionUID = 1L;

	/**
	 * 写真イメージ名
	 */
	private String photoFilePath;

	/**
	 * 担当者名
	 */
	private String contactName;

	/**
	 * メールアドレス
	 */
	private String mailAddr;

	/**
	 * フォマットメッセージ
	 */
	private String hyujiFlg;

	/**
	 * 社員情報表示用フラグ
	 */
	private String formatMessage;

	/**
	 * @return contactName
	 */
	public String getContactName() {
		return contactName;
	}

	/**
	 * @param contactName 設定する contactName
	 */
	public void setContactName(String contactName) {
		this.contactName = contactName;
	}

	/**
	 * @return formatMessage
	 */
	public String getFormatMessage() {
		return formatMessage;
	}

	/**
	 * @param formatMessage 設定する formatMessage
	 */
	public void setFormatMessage(String formatMessage) {
		this.formatMessage = formatMessage;
	}

	/**
	 * @return mailAddr
	 */
	public String getMailAddr() {
		return mailAddr;
	}

	/**
	 * @param mailAddr 設定する mailAddr
	 */
	public void setMailAddr(String mailAddr) {
		this.mailAddr = mailAddr;
	}

	/**
	 * @return photoFilePath
	 */
	public String getPhotoFilePath() {
		return photoFilePath;
	}

	/**
	 * @param photoFilePath 設定する photoFilePath
	 */
	public void setPhotoFilePath(String photoFilePath) {
		this.photoFilePath = photoFilePath;
	}

	/**
	 * @return hyujiFlg
	 */
	public String getHyujiFlg() {
		return hyujiFlg;
	}

	/**
	 * @param hyujiFlg 設定する hyujiFlg
	 */
	public void setHyujiFlg(String hyujiFlg) {
		this.hyujiFlg = hyujiFlg;
	}

}
