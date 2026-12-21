package jp.co.gesc.second.web.form;

import jp.co.gesc.base.web.form.BaseActionForm;
/**
*
* File Name: C001Form.java (スタッフ用ログインフォーム)
*　　　　 
* Created: 2007/07/16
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
*
* 1.0        2007/07/16  	   Will    　	新規作成
* 2.0        2010/06/09  	   JIANGYUN     SSO対応(ITO)　
*
************************************************************/
public class C001Form extends BaseActionForm {

	/* ユーザーＩＤ */
	private String ssoId;
	
	
	/**
	 * @return userPwd
	 */
	//public String getUserPwd() {
	//	return userPwd;
	//}

	/**
	 * @param userPwd 設定する userPwd
	 */
	//public void setUserPwd(String userPwd) {
	//	this.userPwd = userPwd;
	//}

	public String getSsoId() {
		return ssoId;
	}

	public void setSsoId(String ssoId) {
		this.ssoId = ssoId;
	}

}
