package jp.co.gesc.second.web.form;
import jp.co.gesc.base.web.form.BaseSearchActionForm;
import jp.co.gesc.second.valueobject.A017VO;

/**
* Classification: GE Confidential
* File Name: A017Form.java (担当者追加フォーム)
*　　　　 
* Created: 2008/7/16
* Original Author: Sun Yao(DHC)
* 
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date: 2009/02/24 07:45:19 $
* Last Modify $Modtime: $
* $Workfile: $
* $Author: dhconadmin $
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2008/7/16		Sun Yao		新規作成
**/
public class A017Form extends BaseSearchActionForm {

	/**
	 * フラグ
	 * 担当者追加:	11
	 * 担当者削除:	12
	 * 担当者変更:	13
	 * 担当者照会:	14
	 * パスワード初期化:	15
	 */
	private String flagCheckStr;
	

	private String userID;
	
	private A017VO a017vo = new A017VO();
	
	public String getUserID() {
		return userID;
	}
	public void setUserID(String userID) {
		this.userID = userID;
	}
	public A017VO getA017vo() {
		return a017vo;
	}
	public void setA017vo(A017VO a017vo) {
		this.a017vo = a017vo;
	}
	public String getFlagCheckStr() {
		return flagCheckStr;
	}
	public void setFlagCheckStr(String flagCheckStr) {
		this.flagCheckStr = flagCheckStr;
	}
}
