package jp.co.gesc.second.web.form;

import java.util.ArrayList;
import java.util.List;

import jp.co.gesc.base.web.form.BaseSearchActionForm;
import jp.co.gesc.second.valueobject.ITOTestVO;

/**
*
* File Name: ITOTestForm.java 
*　　　　 
* Created: 2013/4/11
* Original Author: SunJiaYang(DHC)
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
*	1.0		2013/4/11		SunJiaYang		新規作成
**/
public class ITOTestForm extends BaseSearchActionForm {
	
	private String iraino;
	
	/* 実体bean「ITOTestVO」 */
	private List itotestvoList = new ArrayList();
	
	public String getIraino() {
		return iraino;
	}

	public void setIraino(String iraino) {
		this.iraino = iraino;
	}

	public List getItotestvoList() {
		return itotestvoList;
	}

	public void setItotestvoList(List itotestvoList) {
		this.itotestvoList = itotestvoList;
	}
	
	
}
