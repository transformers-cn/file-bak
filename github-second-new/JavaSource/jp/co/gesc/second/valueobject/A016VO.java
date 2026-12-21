package jp.co.gesc.second.valueobject;
import java.io.Serializable;

/**
* Classification: GE Confidential
* File Name: A016VO.java (担当者変更詳細VO)
*　　　　 
* Created: 2008/7/14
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
*	1.0		2008/7/14		Sun Yao		新規作成
*	2.0		2011/08/02		HUDONG		SBK[0008200016]SECOND 　パスワードセキュリティー指摘事項対応
*	3.0		2014/11/12		SunJiaYang	アカウント管理の簡素化
*	4.0	    2015/05/07		Ritouha			    Second+
*	5.0		2015/05/21		Jiangmq		Second+ パスワード初期化設定
**/
public class A016VO implements Serializable {	
	// 2018/05 案内メール統合 add start
	// スマセコ利用区分
	private String ankSmartSecondKbn;
	
	// メール種類
	private String ankEmailType;
	// 2018/05 案内メール統合 add end
	
	//ストアユーザマスタのユーザＩＤ
	private String ankuserId;
	
	//ストアユーザマスタのパスワード
	private String ankuserPwd;
	
	// Add By Zhang jingnan for パスワードをユーザー情報DBに保存する 2016/07/29 Start
	private String ankUserAESPwd;
	// Add By Zhang jingnan for パスワードをユーザー情報DBに保存する 2016/07/29 End
	
	//ストアユーザマスタのユーザ名
	private String knjuserName;
	
	//ストアユーザマスタのストアレコード区分
	private String ankstoreFlag;
	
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
	private String ankLastUpdated;
	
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

	// ADD BY HUDONG FOR SBK[0008200016] START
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
	//審査結果メール通知可能
	private String ankJudgeresultNotice = "";
	private String ankpwdhissetdate;
	// Add By SunJiaYang for アカウント管理の簡素化 2014/11/12
	private String ankAcars = "" ;
	
	private String ankUserPwdInitFlg;
	private String ankAdminFlg;
	
	//ユーザ部門名
	private String ankUserDeptName;
	
	//電話
	private String ankUserTel;
	
	// 20181019 add by Wangwm for SMART SECOND大和冷機 Start
	//Second Plus利用区分
	private String ankSecondPlusKbn;
	
	//携帯電番号
	private String ankUserKTTel;
	
	public String getAnkUserKTTel() {
		return ankUserKTTel;
	}

	public void setAnkUserKTTel(String ankUserKTTel) {
		this.ankUserKTTel = ankUserKTTel;
	}
	
	public String getAnkSecondPlusKbn() {
		return ankSecondPlusKbn;
	}

	public void setAnkSecondPlusKbn(String ankSecondPlusKbn) {
		this.ankSecondPlusKbn = ankSecondPlusKbn;
	}
	// 20181019 add by Wangwm for SMART SECOND大和冷機 End
	
	// add by wangwm 2018.12.24 Web Smart Second対応 Start
	//Web Smart Second利用区分
	private String ankWebSmartSecondKbn;
	//WEBスマセコメール送信フラグ
	private String ankWebMailSendFlg;
	
	public String getAnkWebMailSendFlg() {
		return ankWebMailSendFlg;
	}

	public void setAnkWebMailSendFlg(String ankWebMailSendFlg) {
		this.ankWebMailSendFlg = ankWebMailSendFlg;
	}

	public String getAnkWebSmartSecondKbn() {
		return ankWebSmartSecondKbn;
	}

	public void setAnkWebSmartSecondKbn(String ankWebSmartSecondKbn) {
		this.ankWebSmartSecondKbn = ankWebSmartSecondKbn;
	}
	// add by wangwm 2018.12.24 Web Smart Second対応 End
	
	public String getAnkUserTel() {
		return ankUserTel;
	}

	public void setAnkUserTel(String ankUserTel) {
		this.ankUserTel = ankUserTel;
	}
	
	public String getAnkUserDeptName() {
		return ankUserDeptName;
	}

	public void setAnkUserDeptName(String ankUserDeptName) {
		this.ankUserDeptName = ankUserDeptName;
	}

	public String getAnkAdminFlg() {
		return ankAdminFlg;
	}

	public void setAnkAdminFlg(String ankAdminFlg) {
		this.ankAdminFlg = ankAdminFlg;
	}
	public String getAnkUserPwdInitFlg() {
		return ankUserPwdInitFlg;
	}

	public void setAnkUserPwdInitFlg(String ankUserPwdInitFlg) {
		this.ankUserPwdInitFlg = ankUserPwdInitFlg;
	}

	// Add By Jiangmq for Second+ パスワード初期化設定 Start
	private String ankInitPwdKey;

	public String getAnkInitPwdKey() {
		return ankInitPwdKey;
	}

	public void setAnkInitPwdKey(String ankInitPwdKey) {
		this.ankInitPwdKey = ankInitPwdKey;
	}
	// Add By Jiangmq for Second+ パスワード初期化設定 End

	// メール送信フラグ
	//Second+
	private String anUsrMailSendFlg;

	public A016VO() {}
	
	
	public String getAnUsrMailSendFlg() {
		return anUsrMailSendFlg;
	}

	public void setAnUsrMailSendFlg(String anUsrMailSendFlg) {
		this.anUsrMailSendFlg = anUsrMailSendFlg;
	}

	
	public A016VO(A016VO obj) {
		this.ankpwdhis = obj.getAnkpwdhis();
		this.ankpwdhissetdate = obj.getAnkpwdhissetdate();
	}
	
	public A016VO(String ankpwdhis,String ankpwdhissetdate)
	{
		this.ankpwdhis = ankpwdhis;
		this.ankpwdhissetdate = ankpwdhissetdate;
	}
	// ADD BY HUDONG FOR SBK[0008200016] END
	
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
	public String getAnkLastUpdated() {
		return ankLastUpdated;
	}
	public void setAnkLastUpdated(String ankLastUpdated) {
		this.ankLastUpdated = ankLastUpdated;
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
	public String getAnkstoreFlag() {
		return ankstoreFlag;
	}
	public void setAnkstoreFlag(String ankstoreFlag) {
		this.ankstoreFlag = ankstoreFlag;
	}
	public String getAnkuserId() {
		return ankuserId;
	}
	public void setAnkuserId(String ankuserId) {
		this.ankuserId = ankuserId;
	}
	public String getAnkuserPwd() {
		return ankuserPwd;
	}
	public void setAnkuserPwd(String ankuserPwd) {
		this.ankuserPwd = ankuserPwd;
	}
	public String getKnjuserName() {
		return knjuserName;
	}
	public void setKnjuserName(String knjuserName) {
		this.knjuserName = knjuserName;
	}
	public String getAnkCanUsePaymentPlan() {
		return ankCanUsePaymentPlan;
	}
	public void setAnkCanUsePaymentPlan(String ankCanUsePaymentPlan) {
		this.ankCanUsePaymentPlan = ankCanUsePaymentPlan;
	}
	
	// ADD BY HUDONG FOR SBK[0008200016] START
	/**
	 * @return ankpwdhistory1
	 */
	public String getAnkpwdhistory1() {
		return ankpwdhistory1;
	}
	/**
	 * @param ankpwdhistory1 設定する ankpwdhistory1
	 */
	public void setAnkpwdhistory1(String ankpwdhistory1) {
		this.ankpwdhistory1 = ankpwdhistory1;
	}
	/**
	 * @return ankpwdhistory10
	 */
	public String getAnkpwdhistory10() {
		return ankpwdhistory10;
	}
	/**
	 * @param ankpwdhistory10 設定する ankpwdhistory10
	 */
	public void setAnkpwdhistory10(String ankpwdhistory10) {
		this.ankpwdhistory10 = ankpwdhistory10;
	}
	/**
	 * @return ankpwdhistory2
	 */
	public String getAnkpwdhistory2() {
		return ankpwdhistory2;
	}
	/**
	 * @param ankpwdhistory2 設定する ankpwdhistory2
	 */
	public void setAnkpwdhistory2(String ankpwdhistory2) {
		this.ankpwdhistory2 = ankpwdhistory2;
	}
	/**
	 * @return ankpwdhistory3
	 */
	public String getAnkpwdhistory3() {
		return ankpwdhistory3;
	}
	/**
	 * @param ankpwdhistory3 設定する ankpwdhistory3
	 */
	public void setAnkpwdhistory3(String ankpwdhistory3) {
		this.ankpwdhistory3 = ankpwdhistory3;
	}
	/**
	 * @return ankpwdhistory4
	 */
	public String getAnkpwdhistory4() {
		return ankpwdhistory4;
	}
	/**
	 * @param ankpwdhistory4 設定する ankpwdhistory4
	 */
	public void setAnkpwdhistory4(String ankpwdhistory4) {
		this.ankpwdhistory4 = ankpwdhistory4;
	}
	/**
	 * @return ankpwdhistory5
	 */
	public String getAnkpwdhistory5() {
		return ankpwdhistory5;
	}
	/**
	 * @param ankpwdhistory5 設定する ankpwdhistory5
	 */
	public void setAnkpwdhistory5(String ankpwdhistory5) {
		this.ankpwdhistory5 = ankpwdhistory5;
	}
	/**
	 * @return ankpwdhistory6
	 */
	public String getAnkpwdhistory6() {
		return ankpwdhistory6;
	}
	/**
	 * @param ankpwdhistory6 設定する ankpwdhistory6
	 */
	public void setAnkpwdhistory6(String ankpwdhistory6) {
		this.ankpwdhistory6 = ankpwdhistory6;
	}
	/**
	 * @return ankpwdhistory7
	 */
	public String getAnkpwdhistory7() {
		return ankpwdhistory7;
	}
	/**
	 * @param ankpwdhistory7 設定する ankpwdhistory7
	 */
	public void setAnkpwdhistory7(String ankpwdhistory7) {
		this.ankpwdhistory7 = ankpwdhistory7;
	}
	/**
	 * @return ankpwdhistory8
	 */
	public String getAnkpwdhistory8() {
		return ankpwdhistory8;
	}
	/**
	 * @param ankpwdhistory8 設定する ankpwdhistory8
	 */
	public void setAnkpwdhistory8(String ankpwdhistory8) {
		this.ankpwdhistory8 = ankpwdhistory8;
	}
	/**
	 * @return ankpwdhistory9
	 */
	public String getAnkpwdhistory9() {
		return ankpwdhistory9;
	}
	/**
	 * @param ankpwdhistory9 設定する ankpwdhistory9
	 */
	public void setAnkpwdhistory9(String ankpwdhistory9) {
		this.ankpwdhistory9 = ankpwdhistory9;
	}
	/**
	 * @return ankpwdhissetdate1
	 */
	public String getAnkpwdhissetdate1() {
		return ankpwdhissetdate1;
	}
	/**
	 * @param ankpwdhissetdate1 設定する ankpwdhissetdate1
	 */
	public void setAnkpwdhissetdate1(String ankpwdhissetdate1) {
		this.ankpwdhissetdate1 = ankpwdhissetdate1;
	}
	/**
	 * @return ankpwdhissetdate10
	 */
	public String getAnkpwdhissetdate10() {
		return ankpwdhissetdate10;
	}
	/**
	 * @param ankpwdhissetdate10 設定する ankpwdhissetdate10
	 */
	public void setAnkpwdhissetdate10(String ankpwdhissetdate10) {
		this.ankpwdhissetdate10 = ankpwdhissetdate10;
	}
	/**
	 * @return ankpwdhissetdate2
	 */
	public String getAnkpwdhissetdate2() {
		return ankpwdhissetdate2;
	}
	/**
	 * @param ankpwdhissetdate2 設定する ankpwdhissetdate2
	 */
	public void setAnkpwdhissetdate2(String ankpwdhissetdate2) {
		this.ankpwdhissetdate2 = ankpwdhissetdate2;
	}
	/**
	 * @return ankpwdhissetdate3
	 */
	public String getAnkpwdhissetdate3() {
		return ankpwdhissetdate3;
	}
	/**
	 * @param ankpwdhissetdate3 設定する ankpwdhissetdate3
	 */
	public void setAnkpwdhissetdate3(String ankpwdhissetdate3) {
		this.ankpwdhissetdate3 = ankpwdhissetdate3;
	}
	/**
	 * @return ankpwdhissetdate4
	 */
	public String getAnkpwdhissetdate4() {
		return ankpwdhissetdate4;
	}
	/**
	 * @param ankpwdhissetdate4 設定する ankpwdhissetdate4
	 */
	public void setAnkpwdhissetdate4(String ankpwdhissetdate4) {
		this.ankpwdhissetdate4 = ankpwdhissetdate4;
	}
	/**
	 * @return ankpwdhissetdate5
	 */
	public String getAnkpwdhissetdate5() {
		return ankpwdhissetdate5;
	}
	/**
	 * @param ankpwdhissetdate5 設定する ankpwdhissetdate5
	 */
	public void setAnkpwdhissetdate5(String ankpwdhissetdate5) {
		this.ankpwdhissetdate5 = ankpwdhissetdate5;
	}
	/**
	 * @return ankpwdhissetdate6
	 */
	public String getAnkpwdhissetdate6() {
		return ankpwdhissetdate6;
	}
	/**
	 * @param ankpwdhissetdate6 設定する ankpwdhissetdate6
	 */
	public void setAnkpwdhissetdate6(String ankpwdhissetdate6) {
		this.ankpwdhissetdate6 = ankpwdhissetdate6;
	}
	/**
	 * @return ankpwdhissetdate7
	 */
	public String getAnkpwdhissetdate7() {
		return ankpwdhissetdate7;
	}
	/**
	 * @param ankpwdhissetdate7 設定する ankpwdhissetdate7
	 */
	public void setAnkpwdhissetdate7(String ankpwdhissetdate7) {
		this.ankpwdhissetdate7 = ankpwdhissetdate7;
	}
	/**
	 * @return ankpwdhissetdate8
	 */
	public String getAnkpwdhissetdate8() {
		return ankpwdhissetdate8;
	}
	/**
	 * @param ankpwdhissetdate8 設定する ankpwdhissetdate8
	 */
	public void setAnkpwdhissetdate8(String ankpwdhissetdate8) {
		this.ankpwdhissetdate8 = ankpwdhissetdate8;
	}
	/**
	 * @return ankpwdhissetdate9
	 */
	public String getAnkpwdhissetdate9() {
		return ankpwdhissetdate9;
	}
	/**
	 * @param ankpwdhissetdate9 設定する ankpwdhissetdate9
	 */
	public void setAnkpwdhissetdate9(String ankpwdhissetdate9) {
		this.ankpwdhissetdate9 = ankpwdhissetdate9;
	}

	/**
	 * @return ankpwdhis
	 */
	public String getAnkpwdhis() {
		return ankpwdhis;
	}

	/**
	 * @param ankpwdhis 設定する ankpwdhis
	 */
	public void setAnkpwdhis(String ankpwdhis) {
		this.ankpwdhis = ankpwdhis;
	}

	/**
	 * @return ankpwdhissetdate
	 */
	public String getAnkpwdhissetdate() {
		return ankpwdhissetdate;
	}

	/**
	 * @param ankpwdhissetdate 設定する ankpwdhissetdate
	 */
	public void setAnkpwdhissetdate(String ankpwdhissetdate) {
		this.ankpwdhissetdate = ankpwdhissetdate;
	}

	public String getAnkJudgeresultNotice() {
		return ankJudgeresultNotice;
	}

	public void setAnkJudgeresultNotice(String ankJudgeresultNotice) {
		this.ankJudgeresultNotice = ankJudgeresultNotice;
	}
	// ADD BY HUDONG FOR SBK[0008200016] END
	// Add By SunJiaYang アカウント管理の簡素化 for 2014/11/12 Start
	public String getAnkAcars() {
		return ankAcars;
	}

	public void setAnkAcars(String ankAcars) {
		this.ankAcars = ankAcars;
	}
	// Add By SunJiaYang アカウント管理の簡素化 for 2014/11/12 End
	public String getAnkUserAESPwd() {
		return ankUserAESPwd;
	}

	public void setAnkUserAESPwd(String ankUserAESPwd) {
		this.ankUserAESPwd = ankUserAESPwd;
	}

	public String getAnkSmartSecondKbn() {
		return ankSmartSecondKbn;
	}

	public void setAnkSmartSecondKbn(String ankSmartSecondKbn) {
		this.ankSmartSecondKbn = ankSmartSecondKbn;
	}

	public String getAnkEmailType() {
		return ankEmailType;
	}

	public void setAnkEmailType(String ankEmailType) {
		this.ankEmailType = ankEmailType;
	}
	
}