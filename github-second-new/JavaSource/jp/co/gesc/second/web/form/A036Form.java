package jp.co.gesc.second.web.form;

import jp.co.gesc.base.valueobject.BaseCTSVO;
import jp.co.gesc.base.web.form.BaseSearchActionForm;
import jp.co.gesc.second.valueobject.A036VO;

/**
*
* File Name: A036Form.java (FX注文書対応)
*　　　　 
* Created: 2016/09/14
* Original Author: YinDedong
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2016/09/14		YinDedong		FX注文書対応新規作成
**/

public class A036Form extends BaseSearchActionForm {
	
	/** 最大検索件数 */
	private String maxRows;
	
	
	A036VO sedA036VO = new A036VO();
	
	// 表示件数
	private static BaseCTSVO[] maxRowsCollectionSelect = null;
	
	private String userAgent;
	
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

	public BaseCTSVO[] getMaxRowsCollectionSelect() {
		return maxRowsCollectionSelect;
	}

	public void setMaxRowsCollectionSelect(BaseCTSVO[] maxRowsCollectionSelect) {
		this.maxRowsCollectionSelect = maxRowsCollectionSelect;
	}

	/**
	 * @return the sedA036VO
	 */
	public A036VO getSedA036VO() {
		return sedA036VO;
	}

	/**
	 * @param sedA036VO the sedA036VO to set
	 */
	public void setSedA036VO(A036VO sedA036VO) {
		this.sedA036VO = sedA036VO;
	}

	public String getMaxRows() {
		return maxRows;
	}

	public void setMaxRows(String maxRows) {
		this.maxRows = maxRows;
	}


	public String getUserAgent() {
		return userAgent;
	}

	public void setUserAgent(String userAgent) {
		this.userAgent = userAgent;
	}

	



}
