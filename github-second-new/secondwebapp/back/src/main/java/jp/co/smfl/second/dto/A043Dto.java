package jp.co.smfl.second.dto;

import java.io.Serializable;

/**
 * 概要： A043Dto.java (電子書面手続きログイン画面DTO)
 * 作成者： wd802648
 * 作成日: 2026/12/23
 */
public class A043Dto implements Serializable {

	private static final long serialVersionUID = 1L;
	
	/** 整理番号 */
	private String aplNo;

	/** 連番 */
	private String seqNo;

	/** ダウンロード用UUID */
	private String downUuid;

	/** パスコード */
	private String passCode;

	/** 取り消しフラグ(1:取り消し、以外:正常) */
	private String cancelFlag;

	/** サプライヤ本社コード */
	private String ankSplHonhanCd;

	/** サプライヤ営業所コード */
	private String ankSplBuegyCd;

	/** エラー回数 */
	private String errorCnt;

	/** 最終エラー日時 */
	private String lastErrorTime;

	/** 与信状態 */
	private String creditState;

	/** 連携ステータス(1:メール送信済 / 2:SECOND承認済 / 3:取戻し中 / 9:取戻し済) */
	private String sendStatus;

	public String getAplNo() {
		return aplNo;
	}

	public void setAplNo(String aplNo) {
		this.aplNo = aplNo;
	}

	public String getSeqNo() {
		return seqNo;
	}

	public void setSeqNo(String seqNo) {
		this.seqNo = seqNo;
	}

	public String getDownUuid() {
		return downUuid;
	}

	public void setDownUuid(String downUuid) {
		this.downUuid = downUuid;
	}

	public String getPassCode() {
		return passCode;
	}

	public void setPassCode(String passCode) {
		this.passCode = passCode;
	}

	public String getCancelFlag() {
		return cancelFlag;
	}

	public void setCancelFlag(String cancelFlag) {
		this.cancelFlag = cancelFlag;
	}

	public String getAnkSplHonhanCd() {
		return ankSplHonhanCd;
	}

	public void setAnkSplHonhanCd(String ankSplHonhanCd) {
		this.ankSplHonhanCd = ankSplHonhanCd;
	}

	public String getAnkSplBuegyCd() {
		return ankSplBuegyCd;
	}

	public void setAnkSplBuegyCd(String ankSplBuegyCd) {
		this.ankSplBuegyCd = ankSplBuegyCd;
	}

	public String getErrorCnt() {
		return errorCnt;
	}

	public void setErrorCnt(String errorCnt) {
		this.errorCnt = errorCnt;
	}

	public String getLastErrorTime() {
		return lastErrorTime;
	}

	public void setLastErrorTime(String lastErrorTime) {
		this.lastErrorTime = lastErrorTime;
	}

	public String getCreditState() {
		return creditState;
	}

	public void setCreditState(String creditState) {
		this.creditState = creditState;
	}

	public String getSendStatus() {
		return sendStatus;
	}

	public void setSendStatus(String sendStatus) {
		this.sendStatus = sendStatus;
	}

}
