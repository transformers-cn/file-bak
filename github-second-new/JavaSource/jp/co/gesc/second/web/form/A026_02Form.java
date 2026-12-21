//Classification: GE Confidential
package jp.co.gesc.second.web.form;

import java.util.List;

import jp.co.gesc.base.valueobject.BaseCTSVO;
import jp.co.gesc.base.web.form.BaseActionForm;
import jp.co.gesc.base.web.form.BaseSearchActionForm;
import jp.co.gesc.second.valueobject.A026VO01;

/**
*
* File Name: A026_02Form.java (ÇvÇdÇaê\çû(ìoò^çœíSìñé“åüçı)ÉtÉHÅ[ÉÄ)
*Å@Å@Å@Å@ 
* Created: 2012/9/7
* Original Author: CuiShunlin(DHC)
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
*Å@Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2012/9/7		CuiShunlin		êVãKçÏê¨
**/
public class A026_02Form extends BaseSearchActionForm {
	
	private static final long serialVersionUID = 1L;

	/** àƒåèíSìñé“ñº */
	private String storeUserName = "";
	

	private int maxRows;

	public int getMaxRows() {
		return maxRows;
	}

	public void setMaxRows(int maxRows) {
		this.maxRows = maxRows;
	}

	public String getStoreUserName() {
		return storeUserName;
	}

	public void setStoreUserName(String storeUserName) {
		this.storeUserName = storeUserName;
	}
}
