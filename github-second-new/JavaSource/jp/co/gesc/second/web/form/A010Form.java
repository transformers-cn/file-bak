package jp.co.gesc.second.web.form;

import java.util.List;

import jp.co.gesc.base.web.form.BaseSearchActionForm;
import jp.co.gesc.second.valueobject.A010VO;
/**
*
* File Name: A010Form.java (支払予定実績照会(明細)フォーム)
*　　　　 
* Created: 2008/7/28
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
*	1.0		2008/7/28		HeHaiQuan		新規作成
**/
public class A010Form extends BaseSearchActionForm {
	/** 支払予定実績照会(明細)VO */
	private A010VO a010vo = new A010VO();

	/** 売上ストアコード */
	private String storeCd;

	/** データ表示(下段) */
	private List listItems;
	
	/** データ表示(中段) */
	private List listItems2;
	
	/** コメントのflag */
	private String flag;

	public String getFlag() {
		return flag;
	}

	public void setFlag(String flag) {
		this.flag = flag;
	}

	public List getListItems2() {
		return listItems2;
	}

	public void setListItems2(List listItems2) {
		this.listItems2 = listItems2;
	}

	public A010VO getA010vo() {
		return a010vo;
	}

	public void setA010vo(A010VO a010vo) {
		this.a010vo = a010vo;
	}

	public List getListItems() {
		return listItems;
	}

	public void setListItems(List listItems) {
		this.listItems = listItems;
	}

	public String getStoreCd() {
		return storeCd;
	}

	public void setStoreCd(String storeCd) {
		this.storeCd = storeCd;
	}
}
