package jp.co.gesc.second.web.form;

import jp.co.gesc.base.web.form.BaseSearchActionForm;
import jp.co.gesc.second.valueobject.A002VO;

/**
*
* File Name: C003Form.java (ストア選択)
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

public class C003Form extends BaseSearchActionForm {
	
	// mode = UPD / INI / REF / SEL / INS 
	
	private A002VO sedA002VO = new A002VO();
	
	private String ankStrCd;

	private String stoFlg;
	
	private String maxRows;

	public String getAnkStrCd() {
		return ankStrCd;
	}

	public void setAnkStrCd(String ankStrCd) {
		this.ankStrCd = ankStrCd;
	}

	public A002VO getSedA002VO() {
		return sedA002VO;
	}

	public void setSedA002VO(A002VO sedA002VO) {
		this.sedA002VO = sedA002VO;
	}

	public String getMode() {
		return mode;
	}

	public void setMode(String mode) {
		this.mode = mode;
	}

	public String getStoFlg() {
		return stoFlg;
	}

	public void setStoFlg(String stoFlg) {
		this.stoFlg = stoFlg;
	}

	public String getMaxRows() {
		return maxRows;
	}

	public void setMaxRows(String maxRows) {
		this.maxRows = maxRows;
	}

}
