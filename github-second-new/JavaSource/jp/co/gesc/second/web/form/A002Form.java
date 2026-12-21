package jp.co.gesc.second.web.form;

import javax.servlet.http.HttpServletRequest;

import org.apache.struts.action.ActionMapping;

import jp.co.gesc.base.web.form.BaseSearchActionForm;
import jp.co.gesc.second.valueobject.A002VO;

/**
*
* File Name: A002Form.java (ログイン)
*　　　　 
* Created: 2008/7/15
* Original Author: WangJiaQiang(DHC)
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
*	1.0		2008/7/15		WangJiaQiang		新規作成
**/
public class A002Form extends BaseSearchActionForm {
	
	// 画面からユッザID
	private String userId;
	
	// 画面からユッザパスワード
	private String userPwd;
	
	private String userid;
	
	private String storecd;
	
	private String seirino;
	
	private String mosymd;
	
	private String moshms;
	
	private String mode2;
	
	private String tempID;
	
	private A002VO sedA002VO = new A002VO();
	
	private boolean saveUserID;		
	
	private String saveUserIDFlg;	
	
	public String getSaveUserIDFlg() {
		return saveUserIDFlg;
	}

	public void setSaveUserIDFlg(String saveUserIDFlg) {
		this.saveUserIDFlg = saveUserIDFlg;
	}

	public void reset(ActionMapping mapping,HttpServletRequest request) {
		saveUserID = false;
		super.reset(mapping, request);
	}	

	public boolean getSaveUserID() {
		return saveUserID;
	}

	public void setSaveUserID(boolean saveUserID) {
		this.saveUserID = saveUserID;
	}

	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}

	public String getUserPwd() {
		return userPwd;
	}

	public void setUserPwd(String userPwd) {
		this.userPwd = userPwd;
	}

	public A002VO getSedA002VO() {
		return sedA002VO;
	}

	public void setSedA002VO(A002VO sedA002VO) {
		this.sedA002VO = sedA002VO;
	}

	public String getStorecd() {
		return storecd;
	}

	public void setStorecd(String storecd) {
		this.storecd = storecd;
	}

	public String getUserid() {
		return userid;
	}

	public void setUserid(String userid) {
		this.userid = userid;
	}

	public String getMode2() {
		return mode2;
	}

	public void setMode2(String mode2) {
		this.mode2 = mode2;
	}

	public String getSeirino() {
		return seirino;
	}

	public void setSeirino(String seirino) {
		this.seirino = seirino;
	}

	public String getMoshms() {
		return moshms;
	}

	public void setMoshms(String moshms) {
		this.moshms = moshms;
	}

	public String getMosymd() {
		return mosymd;
	}

	public void setMosymd(String mosymd) {
		this.mosymd = mosymd;
	}

	public String getTempID() {
		return tempID;
	}

	public void setTempID(String tempID) {
		this.tempID = tempID;
	}

}
