package jp.co.gesc.second.web.form;

import java.util.List;

import jp.co.gesc.base.web.form.BaseSearchActionForm;
import jp.co.gesc.second.valueobject.A008VO;
/**
*
* File Name: A008Form.java (支払予定実績照会(支払日別)フォーム)
*　　　　 
* Created: 2008/7/15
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
*	1.0		2008/7/15		HeHaiQuan		新規作成
**/
public class A008Form extends BaseSearchActionForm {
	/** 支払予定実績照会VO */
	private A008VO a008VO = new A008VO();

	/** テーブル更新日付 */
	private String ankTblksnymd;
	
	/** 引用flag */
	private String flag = "0";
	
	/** メセージflag */
	private String messageFlag;
	
	/** データ表示 */
	private List listItems;
	
	/** 入金日 */
	private String dateTime;
	
	/** 表示期間 */
	private A008VO[] ankShihaymdCollectionSelect;

	public List getListItems() {
		return listItems;
	}

	public void setListItems(List listItems) {
		this.listItems = listItems;
	}

	public String getFlag() {
		return flag;
	}

	public void setFlag(String flag) {
		this.flag = flag;
	}

	public A008VO getA008VO() {
		return a008VO;
	}

	public void setA008VO(A008VO a008vo) {
		a008VO = a008vo;
	}

	public String getAnkTblksnymd() {
		return ankTblksnymd;
	}

	public void setAnkTblksnymd(String ankTblksnymd) {
		this.ankTblksnymd = ankTblksnymd;
	}

	public String getMessageFlag() {
		return messageFlag;
	}

	public void setMessageFlag(String messageFlag) {
		this.messageFlag = messageFlag;
	}

	public A008VO[] getAnkShihaymdCollectionSelect() {
		return ankShihaymdCollectionSelect;
	}

	public void setAnkShihaymdCollectionSelect(A008VO[] ankShihaymdCollectionSelect) {
		this.ankShihaymdCollectionSelect = ankShihaymdCollectionSelect;
	}

	public String getDateTime() {
		return dateTime;
	}

	public void setDateTime(String dateTime) {
		this.dateTime = dateTime;
	}


}
