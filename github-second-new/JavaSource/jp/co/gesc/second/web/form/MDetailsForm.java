package jp.co.gesc.second.web.form;

import jp.co.gesc.base.web.form.BaseActionForm;

/**
*
* File Name: MSDetailsForm.java (メール送信URLより詳細画面フォーム)
*　　　　 
* Created: 2008/8/14
* Original Author: Zhang Nianwen(DHC)
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date: 2009/02/24 07:45:19 $
* Last Modify $Modtime: $
* $Workfile: $
* $Revision: 1.1 $
* $Author: dhconadmin $
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2008/8/14		Zhang Nianwen	新規作成
**/

public class MDetailsForm extends BaseActionForm {
	
	/** 氏名コード */
	private String shimeicd;
	
	/** 整理番号 */
	private String seirino;
	
	/** 申込日付 */
	private String mosymd;

	public String getMosymd() {
		return mosymd;
	}

	public void setMosymd(String mosymd) {
		this.mosymd = mosymd;
	}

	/**
	 * 整理番号の取得
	 * @return seirino
	 */
	public String getSeirino() {
		return seirino;
	}
	
	/**
	 * 整理番号の設定
	 * @param seirino
	 */
	public void setSeirino(String seirino) {
		this.seirino = seirino;
	}

	/**
	 * 氏名コードの取得
	 * @return shimeicd
	 */
	public String getShimeicd() {
		return shimeicd;
	}
	
	/**
	 * 氏名コードの設定
	 * @param shimeicd
	 */
	public void setShimeicd(String shimeicd) {
		this.shimeicd = shimeicd;
	}
	
}
