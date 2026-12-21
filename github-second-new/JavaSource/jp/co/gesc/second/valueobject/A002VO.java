package jp.co.gesc.second.valueobject;

import java.io.Serializable;

import jp.co.gesc.base.util.StringUtil;

/**
*
* File Name: A002VO.java (ログイン)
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
*	2.0		2010/3/4		JiangYun			ITO対応(ユーザーIDの桁数判定)
*	3.0		2010/09/20		HUDONG				ITO対応(SECONDの利用停止理由区分)
*	3.0		2011/08/01		HUDONG				SBK[0008200016]SECOND 　パスワードセキュリティー指摘事項対応
*	4.0		2014/01/15		Jiangmq				GEA2_SECOND-ログイン制御
*	5.0		2014/11/10		SunJiaYang			アカウント管理の簡素化
*	6.0		2016/08/31		YinDedong			FX注文書対応追加
**/
public class A002VO implements Serializable {
	
	private String ankUserId;
	
	private String ankUserPwd;
	
	private String knjUserName;
	
	private String ankStoreFlag;
	
	private String ankEmail;
	
	private String ankEmailExtrA;
	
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
	
	private String ankLastPwd;
	
	private String ankCanUseToriadukai;
	
	private String ankStrCd;

	private String knjStrNam;
	
	private String knjStrNamN;
	
	private String ankHikiuke;
	
	private String ankSecondRkbn;
	
	private String ankTksymd;
	
	private String ankHokokbn;
	
	private String ankHokoZgkbn;
	//本店コード
	private String ankHontenCd;
	
	private String tsort;
	
	// 20170117 add by ShanYi for SECOND PLUSユーザ異動対応 start
	/** パスワードAESCODE */
	private String ankUserAESPwd;
	// 20170117 add by ShanYi for SECOND PLUSユーザ異動対応 end
	
	// 20170411 Add by ShanYi for 従来SECOND初期パスワード送信対応 Start
	/** 初期化パスワードキー */
	private String ankInitPwdKey;
	// 20170411 Add by ShanYi for 従来SECOND初期パスワード送信対応 End
	
	// 20171012 Add by ShanYi for IPチェック対応 Start
	/**	IPアプリ区分　1：両方（SECOND、スマセコ）、2：SECONDのみ、3：スマセコのみ */
	private String ankIpAppKbn;
	// 20171012 Add by ShanYi for IPチェック対応 End
	
	// 20160829 Add by YinDedong for FX注文書対応 Start
	// IPチェック（０：FX以外、1：FX）
	private String ankFxStoreFlag;
	// 注文書出力利用（0：Off、1：On）
	private String ankOrderFlag;
	
	/**
	 * @return the ankOrderFlag
	 */
	public String getAnkOrderFlag() {
		return ankOrderFlag;
	}

	/**
	 * @param ankOrderFlag the ankOrderFlag to set
	 */
	public void setAnkOrderFlag(String ankOrderFlag) {
		this.ankOrderFlag = ankOrderFlag;
	}

	/**
	 * @return the ankFxStoreFlag
	 */
	public String getAnkFxStoreFlag() {
		return ankFxStoreFlag;
	}

	/**
	 * @param ankFxStoreFlag the ankFxStoreFlag to set
	 */
	public void setAnkFxStoreFlag(String ankFxStoreFlag) {
		this.ankFxStoreFlag = ankFxStoreFlag;
	}
	// 20160829 Add by YinDedong for FX注文書対応 End

	// MOD BY JIANGYUN FOR 旧ストアコード 20100302 START
	private String ankKyuStrCd;
	//	 MOD BY JIANGYUN FOR 旧ストアコード 20100302 END
	
	// ADD BY HUDONG FOR ITO対応(SECONDの利用停止理由区分) 20100920 START
	private String ankCode1;
	private String ankCode2;
	private String ankFlg0;
	// 取消理由ｺｰﾄﾞ
	private String ankTksrycd;

	// ADD BY HUDONG FOR SBK[0008200016] START
	//　パスワード入力失敗回数
	private String ankpwdfailedcnt;
	// ADD BY HUDONG FOR SBK[0008200016] END
	
	//ADD 2014/01/15 Jiangmq For GEA2_SECOND-ログイン制御 Start
	//営業支援のDashBoard表示
	private String dashboardOutputFlag;
	
	//SECOND+　flag
	private String ankAcars;

	//パースワード初期化フラグ
	private String ankUserPwdInitFlg;
	
	//GUP満了画面表示フラグ
	private String ankUserGupFlg;
	
	//Store満了画面表示フラグ
	private String GupStoreFlg;
	
	public String getGupStoreFlg() {
		return GupStoreFlg;
	}

	public void setGupStoreFlg(String gupStoreFlg) {
		GupStoreFlg = gupStoreFlg;
	}

	//管理者権限
	private String ankAdminFlg;
	
	public String getAnkAdminFlg() {
		return ankAdminFlg;
	}

	public void setAnkAdminFlg(String ankAdminFlg) {
		this.ankAdminFlg = ankAdminFlg;
	}

	public String getAnkUserGupFlg() {
		return ankUserGupFlg;
	}

	public void setAnkUserGupFlg(String ankUserGupFlg) {
		this.ankUserGupFlg = ankUserGupFlg;
	}

	public String getAnkUserPwdInitFlg() {
		return ankUserPwdInitFlg;
	}

	public void setAnkUserPwdInitFlg(String ankUserPwdInitFlg) {
		this.ankUserPwdInitFlg = ankUserPwdInitFlg;
	}
	public String getAnkAcars() {
		return ankAcars;
	}

	public void setAnkAcars(String ankAcars) {
		this.ankAcars = ankAcars;
	}

	public String getDashboardOutputFlag() {
		return dashboardOutputFlag;
	}

	public void setDashboardOutputFlag(String dashboardOutputFlag) {
		this.dashboardOutputFlag = dashboardOutputFlag;
	}
	//ADD 2014/01/15 Jiangmq For GEA2_SECOND-ログイン制御 End
	/**
	 * @return ankTksrycd
	 */
	public String getAnkTksrycd() {
		return ankTksrycd;
	}

	/**
	 * @param ankTksrycd 設定する ankTksrycd
	 */
	public void setAnkTksrycd(String ankTksrycd) {
		this.ankTksrycd = ankTksrycd;
	}

	/**
	 * @return ankFlg0
	 */
	public String getAnkFlg0() {
		return ankFlg0;
	}

	/**
	 * @param ankFlg0 設定する ankFlg0
	 */
	public void setAnkFlg0(String ankFlg0) {
		this.ankFlg0 = ankFlg0;
	}

	/**
	 * @return ankCode1
	 */
	public String getAnkCode1() {
		return ankCode1;
	}

	/**
	 * @param ankCode1 設定する ankCode1
	 */
	public void setAnkCode1(String ankCode1) {
		this.ankCode1 = ankCode1;
	}

	/**
	 * @return ankCode2
	 */
	public String getAnkCode2() {
		return ankCode2;
	}

	/**
	 * @param ankCode2 設定する ankCode2
	 */
	public void setAnkCode2(String ankCode2) {
		this.ankCode2 = ankCode2;
	}

	// ADD BY HUDONG FOR ITO対応(SECONDの利用停止理由区分) 20100920 END	
	public String getTsort() {
		return tsort;
	}

	public void setTsort(String tsort) {
		this.tsort = tsort;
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

	public String getAnkHikiuke() {
		return ankHikiuke;
	}

	public void setAnkHikiuke(String ankHikiuke) {
		this.ankHikiuke = ankHikiuke;
	}

	public String getAnkHokokbn() {
		return ankHokokbn;
	}

	public void setAnkHokokbn(String ankHokokbn) {
		this.ankHokokbn = ankHokokbn;
	}

	public String getAnkHokoZgkbn() {
		return ankHokoZgkbn;
	}

	public void setAnkHokoZgkbn(String ankHokoZgkbn) {
		this.ankHokoZgkbn = ankHokoZgkbn;
	}

	public String getAnkHontenCd() {
		return ankHontenCd;
	}

	public void setAnkHontenCd(String ankHontenCd) {
		this.ankHontenCd = ankHontenCd;
	}

	public String getAnkLastPwd() {
		return ankLastPwd;
	}

	public void setAnkLastPwd(String ankLastPwd) {
		this.ankLastPwd = ankLastPwd;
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

	public String getAnkSecondRkbn() {
		return ankSecondRkbn;
	}

	public void setAnkSecondRkbn(String ankSecondRkbn) {
		this.ankSecondRkbn = ankSecondRkbn;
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

	public String getAnkStrCd() {
		return ankStrCd;
	}

	public void setAnkStrCd(String ankStrCd) {
		this.ankStrCd = ankStrCd;
	}

	public String getAnkTksymd() {
		return ankTksymd;
	}

	public void setAnkTksymd(String ankTksymd) {
		this.ankTksymd = ankTksymd;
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

	public String getKnjStrNam() {
		return knjStrNam;
	}

	public void setKnjStrNam(String knjStrNam) {
		this.knjStrNam = knjStrNam;
	}

	public String getKnjStrNamN() {
		return knjStrNamN;
	}

	public void setKnjStrNamN(String knjStrNamN) {
		this.knjStrNamN = knjStrNamN;
	}

	public String getKnjUserName() {
		return knjUserName;
	}

	public void setKnjUserName(String knjUserName) {
		this.knjUserName = knjUserName;
	}

	public String getAnkKyuStrCd() {
		return ankKyuStrCd;
	}

	public void setAnkKyuStrCd(String ankKyuStrCd) {
		this.ankKyuStrCd = ankKyuStrCd;
	}

	// ADD BY HUDONG FOR SBK[0008200016] START
	public String getAnkpwdfailedcnt() {
		ankpwdfailedcnt = StringUtil.isBlank(ankpwdfailedcnt)?"0":ankpwdfailedcnt;
		return ankpwdfailedcnt;
	}

	public void setAnkpwdfailedcnt(String ankpwdfailedcnt) {
		this.ankpwdfailedcnt = ankpwdfailedcnt;
	}
	// ADD BY HUDONG FOR SBK[0008200016] END	

	// 20170117 add by ShanYi for SECOND PLUSユーザ異動対応 start
	public String getAnkUserAESPwd() {
		return ankUserAESPwd;
	}

	public void setAnkUserAESPwd(String ankUserAESPwd) {
		this.ankUserAESPwd = ankUserAESPwd;
	}
	// 20170117 add by ShanYi for SECOND PLUSユーザ異動対応 end

	// 20170411 Add by ShanYi for 従来SECOND初期パスワード送信対応 Start
	public String getAnkInitPwdKey() {
		return ankInitPwdKey;
	}

	public void setAnkInitPwdKey(String ankInitPwdKey) {
		this.ankInitPwdKey = ankInitPwdKey;
	}
	// 20170411 Add by ShanYi for 従来SECOND初期パスワード送信対応 End

	// 20171012 Add by ShanYi for IPチェック対応 Start
	public String getAnkIpAppKbn() {
		return ankIpAppKbn;
	}

	public void setAnkIpAppKbn(String ankIpAppKbn) {
		this.ankIpAppKbn = ankIpAppKbn;
	}
	// 20171012 Add by ShanYi for IPチェック対応 End

}
