package jp.co.gesc.second.valueobject;

import java.io.Serializable;

/**
*
* File Name: PasswordResetVO.java (パスワード再設定)
*　　　　 
* Created: 2013/4/23
* Original Author: SunJiaYang(DHC)
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date: 2013/4/23 22:50:26 $
* Last Modify $Modtime: $
* $Workfile: $
* $Revision: 1.2 $
* $Author: dhconadmin $
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2013/4/23			SunJiaYang		新規作成
*	2.0		2013/12/06			SunJiaYang		アカウント管理の簡素化
**/
public class PasswordResetVO implements Serializable {
	
	// ユーザID
	private String ankUserid;
	
	// パスワード再設定依頼メール送信日時
	private String sendEmailtime;
	
	// ユーザ名
	private String username;
	
	// パスワード
	private String ankUserpwd;
	
	// Add By Zhang jingnan for パスワードをユーザー情報DBに保存する 2016/07/29 Start
	private String ankUserAESPwd;
	// Add By Zhang jingnan for パスワードをユーザー情報DBに保存する 2016/07/29 End
	
	// ストア名
	private String knjStrNamn;
	
	// 子取扱店参照フラグ
	private String ankCanUseToriadukai;
	
	// パスワード設定日付
	private String ankPwdSetDate;
	
	// パスワード履歴1
	private String ankpwdhistory1;

	// パスワード履歴2
	private String ankpwdhistory2;
	
	// パスワード履歴3
	private String ankpwdhistory3;

	// パスワード履歴4
	private String ankpwdhistory4;
	
	// パスワード履歴5
	private String ankpwdhistory5;
	
	// パスワード履歴6
	private String ankpwdhistory6;
	
	// パスワード履歴7
	private String ankpwdhistory7;
	
	// パスワード履歴8
	private String ankpwdhistory8;
	
	// パスワード履歴9
	private String ankpwdhistory9;
	
	// パスワード履歴10
	private String ankpwdhistory10;	
	
	// パスワード履歴1設定日付
	private String ankpwdhissetdate1;
	
	// パスワード履歴2設定日付
	private String ankpwdhissetdate2;
	
	// パスワード履歴3設定日付	
	private String ankpwdhissetdate3;
	
	// パスワード履歴4設定日付
	private String ankpwdhissetdate4;
	
	// パスワード履歴5設定日付
	private String ankpwdhissetdate5;
	
	// パスワード履歴6設定日付
	private String ankpwdhissetdate6;
	
	// パスワード履歴7設定日付
	private String ankpwdhissetdate7;
	
	// パスワード履歴8設定日付
	private String ankpwdhissetdate8;
	
	// パスワード履歴9設定日付
	private String ankpwdhissetdate9;
	
	// パスワード履歴10設定日付
	private String ankpwdhissetdate10;
	
	// パスワード履歴(仮)
	private String ankpwdhis;
	
	// パスワード履歴設定日付（仮）
	private String ankpwdhissetdate;
	
	// ストアコード
	private String ankStrCd;
	
	// 支払予定実績照会
	private String ankCanUsePaymentplan;
	
	// 担当者一括メンテナンス
	private String ankCanUseInchargeModify;
	
	// 契約内容一覧照会
	private String ankCanUseShiharaisyo;
	
	// 申込内容一覧照会
	private String ankCanUseMousikomisy;
	
	// ＷＥＢ申込利用
	private String ankCanUseWebmousikom;
	
	// ストアレコード区分
	private String ankStoreFlag;
	
	// ＳＥＣＯＮＤ利用区分
	private String ankSecondRkbn;
	
	// SECOND+フラグ
	private String ankAcars;
	
	//管理者権限
	private String ankAdminFlg;
	
	// 本店コード
	private String ankHontenCd;
	
	public String getAnkHontenCd() {
		return ankHontenCd;
	}

	public void setAnkHontenCd(String ankHontenCd) {
		this.ankHontenCd = ankHontenCd;
	}

	public String getAnkAdminFlg() {
		return ankAdminFlg;
	}

	public void setAnkAdminFlg(String ankAdminFlg) {
		this.ankAdminFlg = ankAdminFlg;
	}
	public String getAnkCanUseInchargeModify() {
		return ankCanUseInchargeModify;
	}

	public void setAnkCanUseInchargeModify(String ankCanUseInchargeModify) {
		this.ankCanUseInchargeModify = ankCanUseInchargeModify;
	}

	public String getAnkCanUsePaymentplan() {
		return ankCanUsePaymentplan;
	}

	public void setAnkCanUsePaymentplan(String ankCanUsePaymentplan) {
		this.ankCanUsePaymentplan = ankCanUsePaymentplan;
	}

	public String getAnkStrCd() {
		return ankStrCd;
	}

	public void setAnkStrCd(String ankStrCd) {
		this.ankStrCd = ankStrCd;
	}

	public PasswordResetVO() {}
	
	public PasswordResetVO(PasswordResetVO obj) {
		this.ankpwdhis = obj.getAnkpwdhis();
		this.ankpwdhissetdate = obj.getAnkpwdhissetdate();
	}
	
	public PasswordResetVO(String ankpwdhis,String ankpwdhissetdate) {
		this.ankpwdhis = ankpwdhis;
		this.ankpwdhissetdate = ankpwdhissetdate;
	}
	
	public String getKnjStrNamn() {
		return knjStrNamn;
	}

	public void setKnjStrNamn(String knjStrNamn) {
		this.knjStrNamn = knjStrNamn;
	}

	public String getAnkUserpwd() {
		return ankUserpwd;
	}

	public void setAnkUserpwd(String ankUserpwd) {
		this.ankUserpwd = ankUserpwd;
	}

	public String getAnkUserid() {
		return ankUserid;
	}

	public void setAnkUserid(String ankUserid) {
		this.ankUserid = ankUserid;
	}

	public String getSendEmailtime() {
		return sendEmailtime;
	}

	public void setSendEmailtime(String sendEmailtime) {
		this.sendEmailtime = sendEmailtime;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getAnkpwdhis() {
		return ankpwdhis;
	}

	public void setAnkpwdhis(String ankpwdhis) {
		this.ankpwdhis = ankpwdhis;
	}

	public String getAnkpwdhissetdate() {
		return ankpwdhissetdate;
	}

	public void setAnkpwdhissetdate(String ankpwdhissetdate) {
		this.ankpwdhissetdate = ankpwdhissetdate;
	}

	public String getAnkpwdhissetdate1() {
		return ankpwdhissetdate1;
	}

	public void setAnkpwdhissetdate1(String ankpwdhissetdate1) {
		this.ankpwdhissetdate1 = ankpwdhissetdate1;
	}

	public String getAnkpwdhissetdate10() {
		return ankpwdhissetdate10;
	}

	public void setAnkpwdhissetdate10(String ankpwdhissetdate10) {
		this.ankpwdhissetdate10 = ankpwdhissetdate10;
	}

	public String getAnkpwdhissetdate2() {
		return ankpwdhissetdate2;
	}

	public void setAnkpwdhissetdate2(String ankpwdhissetdate2) {
		this.ankpwdhissetdate2 = ankpwdhissetdate2;
	}

	public String getAnkpwdhissetdate3() {
		return ankpwdhissetdate3;
	}

	public void setAnkpwdhissetdate3(String ankpwdhissetdate3) {
		this.ankpwdhissetdate3 = ankpwdhissetdate3;
	}

	public String getAnkpwdhissetdate4() {
		return ankpwdhissetdate4;
	}

	public void setAnkpwdhissetdate4(String ankpwdhissetdate4) {
		this.ankpwdhissetdate4 = ankpwdhissetdate4;
	}

	public String getAnkpwdhissetdate5() {
		return ankpwdhissetdate5;
	}

	public void setAnkpwdhissetdate5(String ankpwdhissetdate5) {
		this.ankpwdhissetdate5 = ankpwdhissetdate5;
	}

	public String getAnkpwdhissetdate6() {
		return ankpwdhissetdate6;
	}

	public void setAnkpwdhissetdate6(String ankpwdhissetdate6) {
		this.ankpwdhissetdate6 = ankpwdhissetdate6;
	}

	public String getAnkpwdhissetdate7() {
		return ankpwdhissetdate7;
	}

	public void setAnkpwdhissetdate7(String ankpwdhissetdate7) {
		this.ankpwdhissetdate7 = ankpwdhissetdate7;
	}

	public String getAnkpwdhissetdate8() {
		return ankpwdhissetdate8;
	}

	public void setAnkpwdhissetdate8(String ankpwdhissetdate8) {
		this.ankpwdhissetdate8 = ankpwdhissetdate8;
	}

	public String getAnkpwdhissetdate9() {
		return ankpwdhissetdate9;
	}

	public void setAnkpwdhissetdate9(String ankpwdhissetdate9) {
		this.ankpwdhissetdate9 = ankpwdhissetdate9;
	}

	public String getAnkpwdhistory1() {
		return ankpwdhistory1;
	}

	public void setAnkpwdhistory1(String ankpwdhistory1) {
		this.ankpwdhistory1 = ankpwdhistory1;
	}

	public String getAnkpwdhistory10() {
		return ankpwdhistory10;
	}

	public void setAnkpwdhistory10(String ankpwdhistory10) {
		this.ankpwdhistory10 = ankpwdhistory10;
	}

	public String getAnkpwdhistory2() {
		return ankpwdhistory2;
	}

	public void setAnkpwdhistory2(String ankpwdhistory2) {
		this.ankpwdhistory2 = ankpwdhistory2;
	}

	public String getAnkpwdhistory3() {
		return ankpwdhistory3;
	}

	public void setAnkpwdhistory3(String ankpwdhistory3) {
		this.ankpwdhistory3 = ankpwdhistory3;
	}

	public String getAnkpwdhistory4() {
		return ankpwdhistory4;
	}

	public void setAnkpwdhistory4(String ankpwdhistory4) {
		this.ankpwdhistory4 = ankpwdhistory4;
	}

	public String getAnkpwdhistory5() {
		return ankpwdhistory5;
	}

	public void setAnkpwdhistory5(String ankpwdhistory5) {
		this.ankpwdhistory5 = ankpwdhistory5;
	}

	public String getAnkpwdhistory6() {
		return ankpwdhistory6;
	}

	public void setAnkpwdhistory6(String ankpwdhistory6) {
		this.ankpwdhistory6 = ankpwdhistory6;
	}

	public String getAnkpwdhistory7() {
		return ankpwdhistory7;
	}

	public void setAnkpwdhistory7(String ankpwdhistory7) {
		this.ankpwdhistory7 = ankpwdhistory7;
	}

	public String getAnkpwdhistory8() {
		return ankpwdhistory8;
	}

	public void setAnkpwdhistory8(String ankpwdhistory8) {
		this.ankpwdhistory8 = ankpwdhistory8;
	}

	public String getAnkpwdhistory9() {
		return ankpwdhistory9;
	}

	public void setAnkpwdhistory9(String ankpwdhistory9) {
		this.ankpwdhistory9 = ankpwdhistory9;
	}

	public String getAnkPwdSetDate() {
		return ankPwdSetDate;
	}

	public void setAnkPwdSetDate(String ankPwdSetDate) {
		this.ankPwdSetDate = ankPwdSetDate;
	}

	public String getAnkCanUseToriadukai() {
		return ankCanUseToriadukai;
	}

	public void setAnkCanUseToriadukai(String ankCanUseToriadukai) {
		this.ankCanUseToriadukai = ankCanUseToriadukai;
	}

	public String getAnkCanUseShiharaisyo() {
		return ankCanUseShiharaisyo;
	}

	public void setAnkCanUseShiharaisyo(String ankCanUseShiharaisyo) {
		this.ankCanUseShiharaisyo = ankCanUseShiharaisyo;
	}

	public String getAnkCanUseMousikomisy() {
		return ankCanUseMousikomisy;
	}

	public void setAnkCanUseMousikomisy(String ankCanUseMousikomisy) {
		this.ankCanUseMousikomisy = ankCanUseMousikomisy;
	}

	public String getAnkCanUseWebmousikom() {
		return ankCanUseWebmousikom;
	}

	public void setAnkCanUseWebmousikom(String ankCanUseWebmousikom) {
		this.ankCanUseWebmousikom = ankCanUseWebmousikom;
	}

	public String getAnkStoreFlag() {
		return ankStoreFlag;
	}

	public void setAnkStoreFlag(String ankStoreFlag) {
		this.ankStoreFlag = ankStoreFlag;
	}

	public String getAnkSecondRkbn() {
		return ankSecondRkbn;
	}

	public void setAnkSecondRkbn(String ankSecondRkbn) {
		this.ankSecondRkbn = ankSecondRkbn;
	}
	//Add by SunJiaYang for アカウント管理の簡素化 2014/12/06 Start
	public String getAnkAcars() {
		return ankAcars;
	}

	public void setAnkAcars(String ankAcars) {
		this.ankAcars = ankAcars;
	}
	//Add by SunJiaYang for アカウント管理の簡素化 2014/12/06 End
	
	public String getAnkUserAESPwd() {
		return ankUserAESPwd;
	}

	public void setAnkUserAESPwd(String ankUserAESPwd) {
		this.ankUserAESPwd = ankUserAESPwd;
	}
}
