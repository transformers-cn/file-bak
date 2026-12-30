package jp.co.smfl.second.dto;

import java.io.Serializable;

/**
 * 概要： A043ResponseDto.java (電子書面手続きログイン画面リクエストDTO)
 * 作成者： wd802648
 * 作成日: 2026/12/23
 */
public class A043RequestDto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String downUuid;
	
	private String passCode;
	
	/** 整理番号 */
	private String aplNo;

	/** 連番 */
	private String seqNo;
	
	private String cToken;
	
	private String sanyoAgent;
	
	private String fromFlg;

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

	public String getcToken() {
		return cToken;
	}

	public void setcToken(String cToken) {
		this.cToken = cToken;
	}

	public String getSanyoAgent() {
		return sanyoAgent;
	}

	public void setSanyoAgent(String sanyoAgent) {
		this.sanyoAgent = sanyoAgent;
	}

	public String getFromFlg() {
		return fromFlg;
	}

	public void setFromFlg(String fromFlg) {
		this.fromFlg = fromFlg;
	}

}
