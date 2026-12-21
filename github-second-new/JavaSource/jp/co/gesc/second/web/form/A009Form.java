package jp.co.gesc.second.web.form;

import jp.co.gesc.base.web.form.BaseSearchActionForm;
import jp.co.gesc.second.valueobject.A009VO;
import java.util.List;
/**
*
* File Name: A009Form.java (支払予定実績照会(取扱店別)フォーム)
*　　　　 
* Created: 2008/7/22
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
*	1.0		2008/7/22		HeHaiQuan		新規作成
*	2.0		2013/07/08		Jiangmq			S0130002 本店集計
**/
public class A009Form extends BaseSearchActionForm {
	/** 支払予定実績照会(取扱店別)VO */
	private A009VO a009vo = new A009VO();
	/** 支払日 */
	private String dateTime;
	/** データ表示(下段) */
	private List listItems;
	/** データ表示(中段) */
	private List listItems2;
	/** コメントのflag */
	private String flag;

	/** 選択したの明細リスト */
	private String inputPrintCheck[];
	
	/** PDF出力失敗のflag */
	// PDF出力失敗の場合,pdfOutputFailureFlag="1"
	private String pdfOutputFailureFlag;

	//ADD 2013/07/08 Jiangmq S0130002 本店集計 Start
	/** ストア負担 */
	private String strNumStrFutan;
	
	public String getStrNumStrFutan() {
		return strNumStrFutan;
	}

	public void setStrNumStrFutan(String strNumStrFutan) {
		this.strNumStrFutan = strNumStrFutan;
	}
	
	/** データ表示(上段) 本店集計用 */
	private List hontenDatalistItems;
	
	public List getHontenDatalistItems() {
		return hontenDatalistItems;
	}

	public void setHontenDatalistItems(List hontenDatalistItems) {
		this.hontenDatalistItems = hontenDatalistItems;
	}
	//ADD 2013/07/08 Jiangmq S0130002 本店集計 End

	public String getFlag() {
		return flag;
	}

	public void setFlag(String flag) {
		this.flag = flag;
	}

	public A009VO getA009vo() {
		return a009vo;
	}

	public void setA009vo(A009VO a009vo) {
		this.a009vo = a009vo;
	}

	public String getDateTime() {
		return dateTime;
	}

	public void setDateTime(String dateTime) {
		this.dateTime = dateTime;
	}

	public List getListItems() {
		return listItems;
	}

	public void setListItems(List listItems) {
		this.listItems = listItems;
	}

	public List getListItems2() {
		return listItems2;
	}

	public void setListItems2(List listItems2) {
		this.listItems2 = listItems2;
	}

	/**
	 * @return the inputPrintCheck
	 */
	public String[] getInputPrintCheck() {
		return inputPrintCheck;
	}

	/**
	 * @param inputPrintCheck the inputPrintCheck to set
	 */
	public void setInputPrintCheck(String[] inputPrintCheck) {
		this.inputPrintCheck = inputPrintCheck;
	}

	/**
	 * @return the pdfOutputFailureFlag
	 */
	public String getPdfOutputFailureFlag() {
		return pdfOutputFailureFlag;
	}

	/**
	 * @param pdfOutputFailureFlag the pdfOutputFailureFlag to set
	 */
	public void setPdfOutputFailureFlag(String pdfOutputFailureFlag) {
		this.pdfOutputFailureFlag = pdfOutputFailureFlag;
	}

}
