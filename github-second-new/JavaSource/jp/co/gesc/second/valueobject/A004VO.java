package jp.co.gesc.second.valueobject;

import java.io.Serializable;

/**
*
* File Name: A004VO.java (初期情報入力)
*　　　　 
* Created: 2008/7/15
* Original Author: WangJiaQiang(DHC)
*
* Classification: GE Confidential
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
*	1.0		2008/7/15		WangJiaQiang		新規作成
*	2.0		2011/08/02		HUDONG		SBK[0008200016]SECOND 　パスワードセキュリティー指摘事項対応
*	3.0		2014/11/12		SunJiaYang	アカウント管理の簡素化
**/
public class A004VO implements Serializable {

	private String ankUserId;
	
	private String ankUserPwd;
	
	private String ankUserPwd2;
	
	private String ankUserPwd3;
	
	private String knjUserName;
	
	private String ankStoreFlag;
	
	private String ankEmail;
	
	private String ankEmail2;
	
	private String ankEmailExtrA;
	
	// ADD BY WangAi FOR GEA_SECOND改善 START
	// メールアドレス2（再入力）
	private String ankEmailExtrA2;
	// ADD BY WangAi FOR GEA_SECOND改善 END
	
	private String ankEmailExtrB;
	
	private String ankStatus;
	
	private String ankStatusSecondStarted;
	
	private String ankStatusTradestopped;
	
	private String ankCanUseInchargeModify;
	
	private String ankCanUsePaymentPlan;
	
	private String ankLastUpdated;
	
	private String ankCanUseShiharaisyo;
	
	private String ankCanUseMousikomisy;

	private String ankCanUseWebmousikom;
	
	private String ankDouiDate;
	
	private String ankPwdSetDate;
	
	private String ankCanUseToriadukai;
	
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
	
	// ADD BY HUDONG FOR SBK[0008200016] END
	// Add By SunJiaYang for アカウント管理の簡素化 2014/11/12 Start
	private String ankAcars = "" ;
	private String ankUserPwdInitFlg = "";
	// Add By SunJiaYang for アカウント管理の簡素化 2014/11/12 End
	
	// 20170411 Add by ShanYi for 従来SECOND初期パスワード送信対応 Start
	/** 初期化パスワードキー */
	private String ankInitPwdKey;
	// 20170411 Add by ShanYi for 従来SECOND初期パスワード送信対応 End
	
	// Add By Zhang jingnan for パスワードをユーザー情報DBに保存する 2016/07/29 Start
	private String ankUserAESPwd;
	// Add By Zhang jingnan for パスワードをユーザー情報DBに保存する 2016/07/29 End
	public String getAnkUserAESPwd() {
		return ankUserAESPwd;
	}

	public void setAnkUserAESPwd(String ankUserAESPwd) {
		this.ankUserAESPwd = ankUserAESPwd;
	}

	// useInitPwd
	private String useInitPwd = "2";	
	
	public String getUseInitPwd() {
		return useInitPwd;
	}

	public void setUseInitPwd(String useInitPwd) {
		this.useInitPwd = useInitPwd;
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

	public String getAnkStatusTradestopped() {
		return ankStatusTradestopped;
	}

	public void setAnkStatusTradestopped(String ankStatusTradestopped) {
		this.ankStatusTradestopped = ankStatusTradestopped;
	}

	public String getAnkStoreFlag() {
		return ankStoreFlag;
	}

	public void setAnkStoreFlag(String ankStoreFlag) {
		this.ankStoreFlag = ankStoreFlag;
	}

	public String getAnkUserId() {
		return ankUserId;
	}

	public void setAnkUserId(String ankUserId) {
		this.ankUserId = ankUserId;
	}

	public String getAnkUserPwd() {
		return ankUserPwd;
	}

	public void setAnkUserPwd(String ankUserPwd) {
		this.ankUserPwd = ankUserPwd;
	}

	public String getKnjUserName() {
		return knjUserName;
	}

	public void setKnjUserName(String knjUserName) {
		this.knjUserName = knjUserName;
	}

	public String getAnkEmail2() {
		return ankEmail2;
	}

	public void setAnkEmail2(String ankEmail2) {
		this.ankEmail2 = ankEmail2;
	}

	public String getAnkEmailExtrA2() {
		return ankEmailExtrA2;
	}

	public void setAnkEmailExtrA2(String ankEmailExtrA2) {
		this.ankEmailExtrA2 = ankEmailExtrA2;
	}
	
	public String getAnkUserPwd2() {
		return ankUserPwd2;
	}

	public void setAnkUserPwd2(String ankUserPwd2) {
		this.ankUserPwd2 = ankUserPwd2;
	}

	public String getAnkUserPwd3() {
		return ankUserPwd3;
	}

	public void setAnkUserPwd3(String ankUserPwd3) {
		this.ankUserPwd3 = ankUserPwd3;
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
	// ADD BY HUDONG FOR SBK[0008200016] END	
	// Add By SunJiaYang アカウント管理の簡素化 for 2014/11/12 Start
	public String getAnkAcars() {
		return ankAcars;
	}

	public void setAnkAcars(String ankAcars) {
		this.ankAcars = ankAcars;
	}

	public String getAnkUserPwdInitFlg() {
		return ankUserPwdInitFlg;
	}

	public void setAnkUserPwdInitFlg(String ankUserPwdInitFlg) {
		this.ankUserPwdInitFlg = ankUserPwdInitFlg;
	}
	// Add By SunJiaYang アカウント管理の簡素化 for 2014/11/12 End

	// 20170411 Add by ShanYi for 従来SECOND初期パスワード送信対応 Start
	public String getAnkInitPwdKey() {
		return ankInitPwdKey;
	}

	public void setAnkInitPwdKey(String ankInitPwdKey) {
		this.ankInitPwdKey = ankInitPwdKey;
	}
	// 20170411 Add by ShanYi for 従来SECOND初期パスワード送信対応 End
}
