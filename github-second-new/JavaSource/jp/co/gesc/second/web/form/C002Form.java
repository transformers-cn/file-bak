package jp.co.gesc.second.web.form;

import jp.co.gesc.base.web.form.BaseActionForm;
import jp.co.gesc.base.web.form.BaseSearchActionForm;
import jp.co.gesc.second.valueobject.C002VO;
/**
*
* File Name: C002Form.java (ストアコード入力)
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
*
************************************************************/
public class C002Form extends BaseActionForm {

	C002VO  c002vo = new C002VO();

	/**
	 * @return c002vo
	 */
	public C002VO getC002vo() {
		return c002vo;
	}

	/**
	 * @param c002vo 設定する c002vo
	 */
	public void setC002vo(C002VO c002vo) {
		this.c002vo = c002vo;
	}
	
	
}
