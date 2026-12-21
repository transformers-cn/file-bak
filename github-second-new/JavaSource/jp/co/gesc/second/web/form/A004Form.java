package jp.co.gesc.second.web.form;

import jp.co.gesc.base.web.form.BaseActionForm;
import jp.co.gesc.second.valueobject.A004VO;

/**
*
* File Name: A004Form.java (初期情報入力)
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
public class A004Form extends BaseActionForm {
	
	// mode = UPD / INI / REF / SEL / INS 
	private String mode;
	
	private A004VO sedA004VO = new A004VO();

	public String getMode() {
		return mode;
	}

	public void setMode(String mode) {
		this.mode = mode;
	}

	public A004VO getSedA004VO() {
		return sedA004VO;
	}

	public void setSedA004VO(A004VO sedA004VO) {
		this.sedA004VO = sedA004VO;
	}

}
