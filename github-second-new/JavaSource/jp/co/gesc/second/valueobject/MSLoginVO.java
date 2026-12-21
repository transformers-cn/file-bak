package jp.co.gesc.second.valueobject;

import java.io.Serializable;

/**
* File Name: MSLoginVO.java (社員携帯識別番号VO)
*　　　　 
* Created: 2008/07/29
* Original Author: ZhangNianwen(DHC)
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
*	1.0		2008/07/29		ZhangNianwen	新規作成
*	2.0		2010/06/07		JIANGYUN		DB LINK(ITO)
**/

public class MSLoginVO implements Serializable {

	/**	ユーザID */
	private String ankUserId;

	/** 固体識別番号 */
	private String ankKotaishikibetuNo;

	/** 更新日付 */
	private String ankLastupdated;
	
	
	/** 種別 */
	private String ankSyubetu;
	

		
	/** パスワード */
	private String secondPWD;
	
	/**
	 * MSLoginVOクラスの構造メソッド
	 */
	public MSLoginVO() {

	}

	/**
	 * 更新日付の取得
	 */
	public String getAnkLastupdated() {
		return ankLastupdated;
	}

	/**
	 * 更新日付の設定
	 * @param ankLastupdated
	 */
	public void setAnkLastupdated(String ankLastupdated) {
		this.ankLastupdated = ankLastupdated;
	}

	/**
	 * 固体識別番号の取得
	 */
	public String getAnkKotaishikibetuNo() {
		return ankKotaishikibetuNo;
	}

	/**
	 * 固体識別番号の設定
	 * @param ankKotaishikibetuNo
	 */
	public void setAnkKotaishikibetuNo(String ankKotaishikibetuNo) {
		this.ankKotaishikibetuNo = ankKotaishikibetuNo;
	}

	/**
	 * ユーザIDの取得
	 */
	public String getAnkUserId() {
		return ankUserId;
	}

	/**
	 * ユーザIDの設定
	 * @param ankUserId
	 */
	public void setAnkUserId(String ankUserId) {
		this.ankUserId = ankUserId;
	}

	
	/**
	 * 種別の取得
	 */
	public String getAnkSyubetu() {
		return ankSyubetu;
	}

	/**
	 * 種別の設定
	 * @param ankSyubetu
	 */
	public void setAnkSyubetu(String ankSyubetu) {
		this.ankSyubetu = ankSyubetu;
	}
	

	/**
	 * パスワードの取得
	 * @param ankSyubetu
	 */
	public String getSecondPWD() {
		return secondPWD;
	}

	/**
	 * パスワードの設定
	 * @param ankSyubetu
	 */
	public void setSecondPWD(String secondPWD) {
		this.secondPWD = secondPWD;
	}


}
