package jp.co.gesc.second.api.model;

/**
*
* File Name: OnedayPassword.java (Un1m057モーデル)
*
* Created: 2018/11/01
* Original Author: WangYaoguo
*
*-----------------------------------------------------------
*　Version    When            Who            Why
*-----------------------------------------------------------
*    1.0     2018/11/01     WangYaoguo      新規作成
**/
public class Un1m057 {
	
	// ストアコード
	private String ankStrCd;
	// IPチェック（0:IPチェック無、01:FX）
	private String ankFxStoreFlag;
	// 注文書出力利用（0：Off、1：On）
	private String ankOrderFlag;
	// Smart Second利用区分
	private String ankSmartSecondKbn;
	// IPアプリ区分　1：両方（SECOND、スマセコ）、2：SECONDのみ、3：スマセコのみ
	private Integer ankIpAppKbn;
	// Second Plus利用区分
	private String ankSecondPlusKbn;
	// 二回認証フラグ（0：無、1：有 2:mail）
	private String ankSecondNinsyouFlg;
	// 送信フラグ
	private String ankSendToSelFlag;
	
	public String getAnkSendToSelFlag() {
		return ankSendToSelFlag;
	}
	public void setAnkSendToSelFlag(String ankSendToSelFlag) {
		this.ankSendToSelFlag = ankSendToSelFlag;
	}
	public String getAnkStrCd() {
		return ankStrCd;
	}
	public void setAnkStrCd(String ankStrCd) {
		this.ankStrCd = ankStrCd;
	}
	public String getAnkFxStoreFlag() {
		return ankFxStoreFlag;
	}
	public void setAnkFxStoreFlag(String ankFxStoreFlag) {
		this.ankFxStoreFlag = ankFxStoreFlag;
	}
	public String getAnkOrderFlag() {
		return ankOrderFlag;
	}
	public void setAnkOrderFlag(String ankOrderFlag) {
		this.ankOrderFlag = ankOrderFlag;
	}
	public String getAnkSmartSecondKbn() {
		return ankSmartSecondKbn;
	}
	public void setAnkSmartSecondKbn(String ankSmartSecondKbn) {
		this.ankSmartSecondKbn = ankSmartSecondKbn;
	}
	public Integer getAnkIpAppKbn() {
		return ankIpAppKbn;
	}
	public void setAnkIpAppKbn(Integer ankIpAppKbn) {
		this.ankIpAppKbn = ankIpAppKbn;
	}
	public String getAnkSecondPlusKbn() {
		return ankSecondPlusKbn;
	}
	public void setAnkSecondPlusKbn(String ankSecondPlusKbn) {
		this.ankSecondPlusKbn = ankSecondPlusKbn;
	}
	public String getAnkSecondNinsyouFlg() {
		return ankSecondNinsyouFlg;
	}
	public void setAnkSecondNinsyouFlg(String ankSecondNinsyouFlg) {
		this.ankSecondNinsyouFlg = ankSecondNinsyouFlg;
	}
}
