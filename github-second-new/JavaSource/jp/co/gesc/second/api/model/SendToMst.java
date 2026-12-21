package jp.co.gesc.second.api.model;

/**
*
* File Name: OnedayPassword.java (送信マスターモーデル)
*
* Created: 2018/11/01
* Original Author: WangYaoguo
*
*-----------------------------------------------------------
*　Version    When            Who            Why
*-----------------------------------------------------------
*    1.0     2018/11/01     WangYaoguo      新規作成
**/
public class SendToMst {
	
	private String ankStrCd;
	private String sendToNm;
	private String sendToMailAdd;
	
	public String getAnkStrCd() {
		return ankStrCd;
	}
	public void setAnkStrCd(String ankStrCd) {
		this.ankStrCd = ankStrCd;
	}
	public String getSendToNm() {
		return sendToNm;
	}
	public void setSendToNm(String sendToNm) {
		this.sendToNm = sendToNm;
	}
	public String getSendToMailAdd() {
		return sendToMailAdd;
	}
	public void setSendToMailAdd(String sendToMailAdd) {
		this.sendToMailAdd = sendToMailAdd;
	}
}
