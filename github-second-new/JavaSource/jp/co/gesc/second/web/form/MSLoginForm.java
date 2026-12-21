package jp.co.gesc.second.web.form;

import jp.co.gesc.base.web.form.BaseActionForm;
import jp.co.gesc.second.valueobject.MSLoginVO;

/**
*
* File Name: MSLoginForm.java (ログインフォーム)
*　　　　 
* Created: 2008/7/30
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
*	1.0		2008/7/30		Zhang Nianwen	新規作成
**/

public class MSLoginForm extends BaseActionForm{
	
	/** 社員携帯識別番号VO */
	private MSLoginVO loginVO;

	/** ユーザーＩＤ */
	private String userId;

	/** パスワード */
	private String userPwd;
	
	/** 氏名コード */
	private String shimeicd;
	
	/** 整理番号 */
	private String seirino;
	
	/** 申込日付 */
	private String mosymd;
	
	/**
	 * ユーザーＩＤの取得
	 * @return userId
	 */
	public String getUserId() {
		return userId;
	}

	/**
	 * ユーザーＩＤの設定
	 * @param userId
	 */
	public void setUserId(String userId) {
		this.userId = userId;
	}

	/**
	 * パスワードの取得
	 * @return userPwd
	 */
	public String getUserPwd() {
		return userPwd;
	}

	/**
	 * パスワードの設定
	 * @param userPwd
	 */
	public void setUserPwd(String userPwd) {
		this.userPwd = userPwd;
	}
	
	/**
	 * 社員携帯識別番号VOの取得
	 * @return loginVO
	 */
	public MSLoginVO getLoginVO() {
		return loginVO;
	}
	
	/**
	 * 社員携帯識別番号VOの設定
	 * @param loginVO
	 */
	public void setLoginVO(MSLoginVO loginVO) {
		this.loginVO = loginVO;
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

	public String getMosymd() {
		return mosymd;
	}

	public void setMosymd(String mosymd) {
		this.mosymd = mosymd;
	}
	
}
