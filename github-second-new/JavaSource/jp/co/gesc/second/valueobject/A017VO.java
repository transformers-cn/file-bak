package jp.co.gesc.second.valueobject;
import java.io.Serializable;

/**
* Classification: GE Confidential
* File Name: A017VO.java (担当者追加VO)
*　　　　 
* Created: 2008/7/16
* Original Author: Sun Yao(DHC)
*
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date: 2009/02/24 07:45:37 $
* Last Modify $Modtime: $
* $Workfile: $
* $Revision: 1.1 $
* $Author: dhconadmin $
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2008/7/16		Sun Yao		新規作成
**/
public class A017VO implements Serializable {
	
	//ストアユーザマスタのユーザＩＤ
	private String ankuserId;
	
	//ストアユーザマスタのメールアドレス
	private String ankEmail;
	
	//ストアユーザマスタのメールアドレス:予備1
	private String ankEmailExtrA;
	
	//ストアユーザマスタのメールアドレス:予備2
	private String ankEmailExtrB;
	
	//ストアユーザマスタのログインＯＫ
	private String ankStatus;
	
	//ストアユーザマスタのSECONDサービス開始フラグ
	private String ankStatusSecondStarted;
	
	//ストアユーザマスタの取引停止フラグ
	private String ankStatusTradeStopped;
	
	//ストアユーザマスタの担当者一括メンテナンス
	private String ankCanUseInchargeModify;
	
	//ストアユーザマスタの支払予定実績照会
	private String ankCanUsePaymentPlan;
	
	//ストアユーザマスタの更新日付
	private String ankIastUpdated;
	
	//ストアユーザマスタの契約内容一覧照会
	private String ankCanUseShiharaisyo;
	
	//ストアユーザマスタの申込内容一覧照会
	private String ankCanUseMousikomisy;
	
	//ストアユーザマスタの子取扱店照会
	private String ankCanUseToriadukai;
	
	//ストアユーザマスタのＷＥＢ申込利用
	private String ankCanUseWebmousikom;
	
	//ストアユーザマスタの同意年月日
	private String ankDouiDate;
	
	//ストアユーザマスタのパスワード設定日付
	private String ankPwdSetDate;
	
	//ユーザＩＤ(8桁)
	private String  userIdPing;
	
	//ユーザＩＤ(3桁)
	private String userIdText;
	
	public String getUserIdPing() {
		return userIdPing;
	}
	public void setUserIdPing(String userIdPing) {
		this.userIdPing = userIdPing;
	}
	public String getAnkCanUseInchargeModify() {
		return ankCanUseInchargeModify;
	}
	public void setAnkCanUseInchargeModify(String ankCanUseInchargeModify) {
		this.ankCanUseInchargeModify = ankCanUseInchargeModify;
	}
	public String getAnkCanUseMousikomisy() {
		return ankCanUseMousikomisy;
	}
	public void setAnkCanUseMousikomisy(String ankCanUseMousikomisy) {
		this.ankCanUseMousikomisy = ankCanUseMousikomisy;
	}
	public String getAnkCanUsePaymentPlan() {
		return ankCanUsePaymentPlan;
	}
	public void setAnkCanUsePaymentPlan(String ankCanUsePaymentPlan) {
		this.ankCanUsePaymentPlan = ankCanUsePaymentPlan;
	}
	public String getAnkCanUseShiharaisyo() {
		return ankCanUseShiharaisyo;
	}
	public void setAnkCanUseShiharaisyo(String ankCanUseShiharaisyo) {
		this.ankCanUseShiharaisyo = ankCanUseShiharaisyo;
	}
	public String getAnkCanUseToriadukai() {
		return ankCanUseToriadukai;
	}
	public void setAnkCanUseToriadukai(String ankCanUseToriadukai) {
		this.ankCanUseToriadukai = ankCanUseToriadukai;
	}
	public String getAnkCanUseWebmousikom() {
		return ankCanUseWebmousikom;
	}
	public void setAnkCanUseWebmousikom(String ankCanUseWebmousikom) {
		this.ankCanUseWebmousikom = ankCanUseWebmousikom;
	}
	public String getAnkDouiDate() {
		return ankDouiDate;
	}
	public void setAnkDouiDate(String ankDouiDate) {
		this.ankDouiDate = ankDouiDate;
	}
	public String getAnkEmail() {
		return ankEmail;
	}
	public void setAnkEmail(String ankEmail) {
		this.ankEmail = ankEmail;
	}
	public String getAnkEmailExtrA() {
		return ankEmailExtrA;
	}
	public void setAnkEmailExtrA(String ankEmailExtrA) {
		this.ankEmailExtrA = ankEmailExtrA;
	}
	public String getAnkEmailExtrB() {
		return ankEmailExtrB;
	}
	public void setAnkEmailExtrB(String ankEmailExtrB) {
		this.ankEmailExtrB = ankEmailExtrB;
	}
	public String getAnkIastUpdated() {
		return ankIastUpdated;
	}
	public void setAnkIastUpdated(String ankIastUpdated) {
		this.ankIastUpdated = ankIastUpdated;
	}
	public String getAnkPwdSetDate() {
		return ankPwdSetDate;
	}
	public void setAnkPwdSetDate(String ankPwdSetDate) {
		this.ankPwdSetDate = ankPwdSetDate;
	}
	public String getAnkStatus() {
		return ankStatus;
	}
	public void setAnkStatus(String ankStatus) {
		this.ankStatus = ankStatus;
	}
	public String getAnkStatusSecondStarted() {
		return ankStatusSecondStarted;
	}
	public void setAnkStatusSecondStarted(String ankStatusSecondStarted) {
		this.ankStatusSecondStarted = ankStatusSecondStarted;
	}
	public String getAnkStatusTradeStopped() {
		return ankStatusTradeStopped;
	}
	public void setAnkStatusTradeStopped(String ankStatusTradeStopped) {
		this.ankStatusTradeStopped = ankStatusTradeStopped;
	}
	public String getAnkuserId() {
		return ankuserId;
	}
	public void setAnkuserId(String ankuserId) {
		this.ankuserId = ankuserId;
	}
	public String getUserIdText() {
		return userIdText;
	}
	public void setUserIdText(String userIdText) {
		this.userIdText = userIdText;
	}
}