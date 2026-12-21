package jp.co.gesc.second.web.form;

import jp.co.gesc.base.web.form.BaseActionForm;
import jp.co.gesc.second.valueobject.A025VO;

/**
*
* File Name: A025Form.java (お問い合わせ窓口)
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
public class A025Form extends BaseActionForm {
	
	private A025VO sedA025VO = new A025VO();

	public A025VO getSedA025VO() {
		return sedA025VO;
	}

	public void setSedA025VO(A025VO sedA025VO) {
		this.sedA025VO = sedA025VO;
	}
	
}
