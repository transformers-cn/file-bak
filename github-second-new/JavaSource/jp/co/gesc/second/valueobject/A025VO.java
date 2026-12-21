package jp.co.gesc.second.valueobject;

import java.io.Serializable;

/**
*
* File Name: A025VO.java (お問い合わせ窓口)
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
**/
public class A025VO implements Serializable {
	
	// 登録日付
	private String ankTrkYmd;
	
	// 登録時間
	private String ankTrkTm;
	
	// ユーザID
	private String ankUserId;
	
	// ストアコード
	private String ankStrCd;
	
	// ユーザ名
	private String knjUserNam;
	
	// ストア名称
	private String knjStrNamn;
	
	// ユーザメールアドレス
	private String ankEmail;
	
	// 問合せ区分
	private String ankToikBn;
	
	// 問合せ区分名
	private String ankToiName;
	
	// 問合せ表題
	private String knjHyoDai;
	
	// 問合せ内容
	private String knjNaiYo;

	public String getAnkEmail() {
		return ankEmail;
	}

	public void setAnkEmail(String ankEmail) {
		this.ankEmail = ankEmail;
	}

	public String getAnkStrCd() {
		return ankStrCd;
	}

	public void setAnkStrCd(String ankStrCd) {
		this.ankStrCd = ankStrCd;
	}

	public String getAnkToikBn() {
		return ankToikBn;
	}

	public void setAnkToikBn(String ankToikBn) {
		this.ankToikBn = ankToikBn;
	}

	public String getAnkToiName() {
		return ankToiName;
	}

	public void setAnkToiName(String ankToiName) {
		this.ankToiName = ankToiName;
	}

	public String getAnkTrkTm() {
		return ankTrkTm;
	}

	public void setAnkTrkTm(String ankTrkTm) {
		this.ankTrkTm = ankTrkTm;
	}

	public String getAnkTrkYmd() {
		return ankTrkYmd;
	}

	public void setAnkTrkYmd(String ankTrkYmd) {
		this.ankTrkYmd = ankTrkYmd;
	}

	public String getAnkUserId() {
		return ankUserId;
	}

	public void setAnkUserId(String ankUserId) {
		this.ankUserId = ankUserId;
	}

	public String getKnjHyoDai() {
		return knjHyoDai;
	}

	public void setKnjHyoDai(String knjHyoDai) {
		this.knjHyoDai = knjHyoDai;
	}

	public String getKnjNaiYo() {
		return knjNaiYo;
	}

	public void setKnjNaiYo(String knjNaiYo) {
		this.knjNaiYo = knjNaiYo;
	}

	public String getKnjStrNamn() {
		return knjStrNamn;
	}

	public void setKnjStrNamn(String knjStrNamn) {
		this.knjStrNamn = knjStrNamn;
	}

	public String getKnjUserNam() {
		return knjUserNam;
	}

	public void setKnjUserNam(String knjUserNam) {
		this.knjUserNam = knjUserNam;
	}
	

}
