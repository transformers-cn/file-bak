package jp.co.gesc.second.valueobject;

import java.io.Serializable;
/**
* File Name: B006VO.java (ストア利用登録 変更、追加、パスワード初期化用)
*　　　　 
* Created: 2008/07/17
* Original Author: Will(DHC)
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date:
* Last Modify $Modtime:
* $Workfile: 
* $Revision: 
* $Author:
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2008/07/17		Will		新規作成
**/
public class B006VO implements Serializable {
	
	/** table:UN1M001:ストアユーザマスタ **/
	
	/*ストアユーザマスタ.ユーザID */
	private String ankUserId;
	
	/*ストアユーザマスタ.パスワード */
	private String userPW;
	
	/*ストアユーザマスタ.ユーザ名 */
	private String knjUserName;
	
	/*ストアユーザマスタ.ストアレコード区分 */
	private String ankStoreFlag;
	
	/*ストアユーザマスタ.メールアドレス */
	private String mailAddress;
	
	/*メールアドレス(確認)*/
	private String mailAddress_confirm;

	
	/*ストアユーザマスタ.SECONDサービス開始フラグ */
	private String secondService;
	
	/*ストアユーザマスタ.パスワード設定日付*/
	private String ankPwdSetDate;
	
	/*ストアユーザマスタ.前回パスワード*/
	private String ankLastPwd;
	
	/*ストアユーザマスタの支払予定実績照会*/
	private String ankCanUsePaymentPlan;
	
	/*ストアユーザマスタの契約内容一覧照会*/
	private String ankCanUseShiharaisyo;
	
	/*ストアユーザマスタの申込内容一覧照会*/
	private String ankCanUseMousikomisy;
	
	/*ストアユーザマスタのＷＥＢ申込利用*/
	private String ankCanUseWebMousikom;
	
	/*ストアユーザマスタの取扱い店照会フラグ*/
	private String ankCanUseToriadukai;
	
	/* ストアユーザマスタの取引停止フラグ*/
	private String ankStatusTradeStopped;
	
	/** table:UN2M003:ストアマスタ **/
	
	/*ストアマスタ.ストアコード */
	private String storeCD;
	
	/*ストア名(漢字) */
	private String storeName;
	/*ストア名法人区分 */
	private String ankHokokbn;
	/*ストア名前後区分 */
	private String ankHokoZgkbn;
	
	/*ストアマスタ.SECOND利用区分 */
	private String hostWeb;
	
	/*ストアマスタ.取消日 */
	private String anktkSymd;
	
	/*ストアマスタ.引受書有無 */
	private String hostStop;

	/**
	 * @return ankLastPwd
	 */
	public String getAnkLastPwd() {
		return ankLastPwd;
	}

	/**
	 * @param ankLastPwd 設定する ankLastPwd
	 */
	public void setAnkLastPwd(String ankLastPwd) {
		this.ankLastPwd = ankLastPwd;
	}

	/**
	 * @return ankPwdSetDate
	 */
	public String getAnkPwdSetDate() {
		return ankPwdSetDate;
	}

	/**
	 * @param ankPwdSetDate 設定する ankPwdSetDate
	 */
	public void setAnkPwdSetDate(String ankPwdSetDate) {
		this.ankPwdSetDate = ankPwdSetDate;
	}

	/**
	 * @return ankStoreFlag
	 */
	public String getAnkStoreFlag() {
		return ankStoreFlag;
	}

	/**
	 * @param ankStoreFlag 設定する ankStoreFlag
	 */
	public void setAnkStoreFlag(String ankStoreFlag) {
		this.ankStoreFlag = ankStoreFlag;
	}

	/**
	 * @return ankUserId
	 */
	public String getAnkUserId() {
		return ankUserId;
	}

	/**
	 * @param ankUserId 設定する ankUserId
	 */
	public void setAnkUserId(String ankUserId) {
		this.ankUserId = ankUserId;
	}

	/**
	 * @return hostWeb
	 */
	public String getHostWeb() {
		return hostWeb;
	}

	/**
	 * @param hostWeb 設定する hostWeb
	 */
	public void setHostWeb(String hostWeb) {
		this.hostWeb = hostWeb;
	}

	/**
	 * @return knjUserName
	 */
	public String getKnjUserName() {
		return knjUserName;
	}

	/**
	 * @param knjUserName 設定する knjUserName
	 */
	public void setKnjUserName(String knjUserName) {
		this.knjUserName = knjUserName;
	}

	/**
	 * @return mailAddress
	 */
	public String getMailAddress() {
		return mailAddress;
	}

	/**
	 * @param mailAddress 設定する mailAddress
	 */
	public void setMailAddress(String mailAddress) {
		this.mailAddress = mailAddress;
	}

	/**
	 * @return secondService
	 */
	public String getSecondService() {
		return secondService;
	}

	/**
	 * @param secondService 設定する secondService
	 */
	public void setSecondService(String secondService) {
		this.secondService = secondService;
	}

	/**
	 * @return storeCD
	 */
	public String getStoreCD() {
		return storeCD;
	}

	/**
	 * @param storeCD 設定する storeCD
	 */
	public void setStoreCD(String storeCD) {
		this.storeCD = storeCD;
	}

	/**
	 * @return storeName
	 */
	public String getStoreName() {
		return storeName;
	}

	/**
	 * @param storeName 設定する storeName
	 */
	public void setStoreName(String storeName) {
		this.storeName = storeName;
	}
	/**
	 * @param ankHokokbn
	 */
	public String getAnkHokokbn() {
		return ankHokokbn;
	}
	/**
	 * @param ankHokokbn 設定する storeName
	 */
	public void setAnkHokokbn(String ankHokokbn) {
		this.ankHokokbn = ankHokokbn;
	}
	/**
	 * @param ankHokoZgkbn
	 */
	public String getAnkHokoZgkbn() {
		return ankHokoZgkbn;
	}
	/**
	 * @param ankHokoZgkbn 設定する storeName
	 */
	public void setAnkHokoZgkbn(String ankHokoZgkbn) {
		this.ankHokoZgkbn = ankHokoZgkbn;
	}

	/**
	 * @return userPW
	 */
	public String getUserPW() {
		return userPW;
	}

	/**
	 * @param userPW 設定する userPW
	 */
	public void setUserPW(String userPW) {
		this.userPW = userPW;
	}

	/**
	 * @return mailAddress_confirm
	 */
	public String getMailAddress_confirm() {
		return mailAddress;
	}

	/**
	 * @param mailAddress_confirm 設定する mailAddress_confirm
	 */
	public void setMailAddress_confirm(String mailAddress_confirm) {
		this.mailAddress_confirm = mailAddress_confirm;
	}

	/**
	 * @return ankCanUseMousikomisy
	 */
	public String getAnkCanUseMousikomisy() {
		return ankCanUseMousikomisy;
	}

	/**
	 * @param ankCanUseMousikomisy 設定する ankCanUseMousikomisy
	 */
	public void setAnkCanUseMousikomisy(String ankCanUseMousikomisy) {
		this.ankCanUseMousikomisy = ankCanUseMousikomisy;
	}

	/**
	 * @return ankCanUsePaymentPlan
	 */
	public String getAnkCanUsePaymentPlan() {
		return ankCanUsePaymentPlan;
	}

	/**
	 * @param ankCanUsePaymentPlan 設定する ankCanUsePaymentPlan
	 */
	public void setAnkCanUsePaymentPlan(String ankCanUsePaymentPlan) {
		this.ankCanUsePaymentPlan = ankCanUsePaymentPlan;
	}

	/**
	 * @return ankCanUseShiharaisyo
	 */
	public String getAnkCanUseShiharaisyo() {
		return ankCanUseShiharaisyo;
	}

	/**
	 * @param ankCanUseShiharaisyo 設定する ankCanUseShiharaisyo
	 */
	public void setAnkCanUseShiharaisyo(String ankCanUseShiharaisyo) {
		this.ankCanUseShiharaisyo = ankCanUseShiharaisyo;
	}

	/**
	 * @return ankCanUseWebMousikom
	 */
	public String getAnkCanUseWebMousikom() {
		return ankCanUseWebMousikom;
	}

	/**
	 * @param ankCanUseWebMousikom 設定する ankCanUseWebMousikom
	 */
	public void setAnkCanUseWebMousikom(String ankCanUseWebMousikom) {
		this.ankCanUseWebMousikom = ankCanUseWebMousikom;
	}

	/**
	 * @return ankCanUseToriadukai
	 */
	public String getAnkCanUseToriadukai() {
		return ankCanUseToriadukai;
	}

	/**
	 * @param ankCanUseToriadukai 設定する ankCanUseToriadukai
	 */
	public void setAnkCanUseToriadukai(String ankCanUseToriadukai) {
		this.ankCanUseToriadukai = ankCanUseToriadukai;
	}

	/**
	 * @return the anktkSymd
	 */
	public String getAnktkSymd() {
		return anktkSymd;
	}

	/**
	 * @param anktkSymd the anktkSymd to set
	 */
	public void setAnktkSymd(String anktkSymd) {
		this.anktkSymd = anktkSymd;
	}

	/**
	 * @return the hostStop
	 */
	public String getHostStop() {
		return hostStop;
	}

	/**
	 * @param hostStop the hostStop to set
	 */
	public void setHostStop(String hostStop) {
		this.hostStop = hostStop;
	}

	/**
	 * @return the ankStatusTradeStopped
	 */
	public String getAnkStatusTradeStopped() {
		return ankStatusTradeStopped;
	}

	/**
	 * @param ankStatusTradeStopped the ankStatusTradeStopped to set
	 */
	public void setAnkStatusTradeStopped(String ankStatusTradeStopped) {
		this.ankStatusTradeStopped = ankStatusTradeStopped;
	}

}