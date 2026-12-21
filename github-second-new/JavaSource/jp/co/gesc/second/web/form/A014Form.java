package jp.co.gesc.second.web.form;
import jp.co.gesc.base.web.form.BaseSearchActionForm;
import jp.co.gesc.second.valueobject.A014VO;

/**
* Classification: GE Confidential
* File Name: A014Form.java (担当者照会フォーム)
*　　　　 
* Created: 2008/7/8
* Original Author: Sun Yao(DHC)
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
*	1.0		2008/7/8		Sun Yao		新規作成
**/
public class A014Form extends BaseSearchActionForm {
	/**
	 * フラグ
	 * 担当者追加:	stateFlag = 11
	 * 担当者削除:	stateFlag = 12
	 * 担当者変更:	stateFlag = 13
	 * 担当者照会:	stateFlag = 14
	 * パスワード初期化:	stateFlag = 15
	 */
	private String stateFlag;
	private String flagCheckStr;
	
	/**フラグの変数
	 * リンクで照会します	clickCount = 1
	 */
	private String clickCount;
	
	//
	private String clickcountIns;
	
	//担当者追加画面から担当者照会画面へ遷移のフラグ
	private String linkFlag;
	
	//現在利用しているユーザＩＤ
	private String userID;
	
	//ユーザＩＤ(3桁)
	private String userIdText;
	
	private A014VO a014vo = new A014VO();
	
	public String getUserID() {
		return userID;
	}
	public void setUserID(String userID) {
		this.userID = userID;
	}
	public String getStateFlag() {
		return stateFlag;
	}
	public void setStateFlag(String stateFlag) {
		this.stateFlag = stateFlag;
	}
	public A014VO getA014vo() {
		return a014vo;
	}
	public void setA014vo(A014VO a014vo) {
		this.a014vo = a014vo;
	}
	public String getFlagCheckStr() {
		return flagCheckStr;
	}
	public void setFlagCheckStr(String flagCheckStr) {
		this.flagCheckStr = flagCheckStr;
	}
	public String getLinkFlag() {
		return linkFlag;
	}
	public void setLinkFlag(String linkFlag) {
		this.linkFlag = linkFlag;
	}
	public String getClickCount() {
		return clickCount;
	}
	public void setClickCount(String clickCount) {
		this.clickCount = clickCount;
	}
	public String getClickcountIns() {
		return clickcountIns;
	}
	public void setClickcountIns(String clickcountIns) {
		this.clickcountIns = clickcountIns;
	}
	public String getUserIdText() {
		return userIdText;
	}
	public void setUserIdText(String userIdText) {
		this.userIdText = userIdText;
	}
	
}
