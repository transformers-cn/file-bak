package jp.co.gesc.second.web.form;

import java.util.List;

import jp.co.gesc.base.web.form.BaseSearchActionForm;
import jp.co.gesc.second.valueobject.A011VO;
/**
*
* File Name: A011Form.java (支払予定実績照会(決済口座変更)フォーム)
*　　　　 
* Created: 2008/7/31
* Original Author: HeHaiQuan(DHC)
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
*	1.0		2008/7/31		HeHaiQuan		新規作成
**/
public class A011Form extends BaseSearchActionForm{
	/** 支払予定実績照会(決済口座変更)VO */
	private A011VO a011vo = new A011VO();

	/** データ表示(下段) */
	private List listItems;
	
	/** データ表示(上段) */
	private List listItems2;

	/** 支払方法*/
	private String ankShiHohoCode;
	
	private String ankKeino;
	
	/** データ（下段）表示のflag */
	private String flag;
	
	public String getFlag() {
		return flag;
	}

	public void setFlag(String flag) {
		this.flag = flag;
	}

	public String getAnkShiHohoCode() {
		return ankShiHohoCode;
	}

	public void setAnkShiHohoCode(String ankShiHohoCode) {
		this.ankShiHohoCode = ankShiHohoCode;
	}

	public List getListItems2() {
		return listItems2;
	}

	public void setListItems2(List listItems2) {
		this.listItems2 = listItems2;
	}

	public A011VO getA011vo() {
		return a011vo;
	}

	public void setA011vo(A011VO a011vo) {
		this.a011vo = a011vo;
	}

	public List getListItems() {
		return listItems;
	}

	public void setListItems(List listItems) {
		this.listItems = listItems;
	}

	public String getAnkKeino() {
		return ankKeino;
	}

	public void setAnkKeino(String ankKeino) {
		this.ankKeino = ankKeino;
	}
}
