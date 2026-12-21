package jp.co.gesc.base.valueobject;

import java.io.Serializable;

/**
*
* File Name: LogCommandVO.java (Log)
*　　　　 
* Created: 2008/7/15
* Original Author: WangJiaQiang(DHC)
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date: 2009/02/24 07:50:25 $
* Last Modify $Modtime: $
* $Workfile: $
* $Revision: 1.1 $
* $Author: dhconadmin $
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2008/7/15		WangJiaQiang		新規作成
**/

public class LogCommandVO implements Serializable {
	
	// ご販売店
	private String ankStoreCode;
	
	// ご担当者
	private String ankUserId;
	
	// 社内区分
	private String ankOutSideFlag;
	
	// ご利用日
	private String ankLogDate;
	
	// ご利用開始時刻
	private String ankStartTime;
	
	// ご利用終了時刻
	private String ankEndTime;
	
	// ご利用時間
	private String ankTimeSum;
	
	// ご販売店様名
	private String knjStoreName;
	
	// ご担当者名
	private String knjUserName;
	
	// ご利用業務ＩＤ
	private String ankAppId;
	
	// ご利用業務名称
	private String knjAppName;
	
	// ご実行機能
	private String ankProccessType;
	
	// 使用中フラグ
	private String ankUsing;
	
	// ごボタン名
	private String ankReserved1;

	public String getAnkAppId() {
		return ankAppId;
	}

	public void setAnkAppId(String ankAppId) {
		this.ankAppId = ankAppId;
	}

	public String getAnkEndTime() {
		return ankEndTime;
	}

	public void setAnkEndTime(String ankEndTime) {
		this.ankEndTime = ankEndTime;
	}

	public String getAnkLogDate() {
		return ankLogDate;
	}

	public void setAnkLogDate(String ankLogDate) {
		this.ankLogDate = ankLogDate;
	}

	public String getAnkOutSideFlag() {
		return ankOutSideFlag;
	}

	public void setAnkOutSideFlag(String ankOutSideFlag) {
		this.ankOutSideFlag = ankOutSideFlag;
	}

	public String getAnkProccessType() {
		return ankProccessType;
	}

	public void setAnkProccessType(String ankProccessType) {
		this.ankProccessType = ankProccessType;
	}

	public String getAnkReserved1() {
		return ankReserved1;
	}

	public void setAnkReserved1(String ankReserved1) {
		this.ankReserved1 = ankReserved1;
	}

	public String getAnkStartTime() {
		return ankStartTime;
	}

	public void setAnkStartTime(String ankStartTime) {
		this.ankStartTime = ankStartTime;
	}

	public String getAnkStoreCode() {
		return ankStoreCode;
	}

	public void setAnkStoreCode(String ankStoreCode) {
		this.ankStoreCode = ankStoreCode;
	}

	public String getAnkTimeSum() {
		return ankTimeSum;
	}

	public void setAnkTimeSum(String ankTimeSum) {
		this.ankTimeSum = ankTimeSum;
	}

	public String getAnkUserId() {
		return ankUserId;
	}

	public void setAnkUserId(String ankUserId) {
		this.ankUserId = ankUserId;
	}

	public String getAnkUsing() {
		return ankUsing;
	}

	public void setAnkUsing(String ankUsing) {
		this.ankUsing = ankUsing;
	}

	public String getKnjAppName() {
		return knjAppName;
	}

	public void setKnjAppName(String knjAppName) {
		this.knjAppName = knjAppName;
	}

	public String getKnjStoreName() {
		return knjStoreName;
	}

	public void setKnjStoreName(String knjStoreName) {
		this.knjStoreName = knjStoreName;
	}

	public String getKnjUserName() {
		return knjUserName;
	}

	public void setKnjUserName(String knjUserName) {
		this.knjUserName = knjUserName;
	}

}
