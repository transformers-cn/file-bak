package jp.co.gesc.second.web.form;

import java.util.ArrayList;
import java.util.List;

import jp.co.gesc.base.valueobject.BaseCTSVO;
import jp.co.gesc.base.web.form.BaseSearchActionForm;
import jp.co.gesc.second.valueobject.A007VO;

/**
*
* File Name: A007Form.java (申込内容一覧照会)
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

public class A007Form extends BaseSearchActionForm {
	
	/** 最大検索件数 */
	private String maxRows;
	
	private String csvFlag;
	
	private String knjStatus;
	
	private String requestMonth;
	
	A007VO sedA007VO = new A007VO();
	
	private static List mosikomiList = new ArrayList();
	
	// 状態
	private static BaseCTSVO[] knjStatusCollectionSelect = null;
	
	// 受付月
	private static BaseCTSVO[] requestMonthCollectionSelect = null;
	
	// 表示件数
	private static BaseCTSVO[] maxRowsCollectionSelect = null;
	
	private String userAgent;
	
	// 20160908 Add by YinDedong for FX注文書対応 Start
	// 注文書状況
	private static BaseCTSVO[] ankStatusCollectionSelect = null;
	
	private String fxOrderFileStatus = "";

	
	/**
	 * @return the fxOrderFileStatus
	 */
	public String getFxOrderFileStatus() {
		return fxOrderFileStatus;
	}

	/**
	 * @param fxOrderFileStatus the fxOrderFileStatus to set
	 */
	public void setFxOrderFileStatus(String fxOrderFileStatus) {
		this.fxOrderFileStatus = fxOrderFileStatus;
	}

	public BaseCTSVO[] getAnkStatusCollectionSelect() {
		return ankStatusCollectionSelect;
	}

	public void setAnkStatusCollectionSelect(
			BaseCTSVO[] ankStatusCollectionSelect) {
		this.ankStatusCollectionSelect = ankStatusCollectionSelect;
	}
	// 20160908 Add by YinDedong for FX注文書対応 End

	public A007VO getSedA007VO() {
		return sedA007VO;
	}

	public BaseCTSVO[] getKnjStatusCollectionSelect() {
		return knjStatusCollectionSelect;
	}

	public void setKnjStatusCollectionSelect(BaseCTSVO[] knjStatusCollectionSelect) {
		this.knjStatusCollectionSelect = knjStatusCollectionSelect;
	}

	public BaseCTSVO[] getMaxRowsCollectionSelect() {
		return maxRowsCollectionSelect;
	}

	public void setMaxRowsCollectionSelect(BaseCTSVO[] maxRowsCollectionSelect) {
		this.maxRowsCollectionSelect = maxRowsCollectionSelect;
	}

	public BaseCTSVO[] getRequestMonthCollectionSelect() {
		return requestMonthCollectionSelect;
	}

	public void setRequestMonthCollectionSelect(
			BaseCTSVO[] requestMonthCollectionSelect) {
		this.requestMonthCollectionSelect = requestMonthCollectionSelect;
	}

	public void setSedA007VO(A007VO sedA007VO) {
		this.sedA007VO = sedA007VO;
	}

	public String getMaxRows() {
		return maxRows;
	}

	public void setMaxRows(String maxRows) {
		this.maxRows = maxRows;
	}

	public List getMosikomiList() {
		return mosikomiList;
	}

	public void setMosikomiList(List mosikomiList) {
		this.mosikomiList = mosikomiList;
	}

	public String getCsvFlag() {
		return csvFlag;
	}

	public void setCsvFlag(String csvFlag) {
		this.csvFlag = csvFlag;
	}

	public String getKnjStatus() {
		return knjStatus;
	}

	public void setKnjStatus(String knjStatus) {
		this.knjStatus = knjStatus;
	}

	public String getRequestMonth() {
		return requestMonth;
	}

	public void setRequestMonth(String requestMonth) {
		this.requestMonth = requestMonth;
	}

	public String getUserAgent() {
		return userAgent;
	}

	public void setUserAgent(String userAgent) {
		this.userAgent = userAgent;
	}

	



}
