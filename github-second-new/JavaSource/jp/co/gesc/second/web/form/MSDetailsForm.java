package jp.co.gesc.second.web.form;

import jp.co.gesc.base.web.form.BaseActionForm;
import jp.co.gesc.second.valueobject.MSReferenceVO;

/**
*
* File Name: MSDetailsForm.java (詳細画面フォーム)
*　　　　 
* Created: 2008/8/7
* Original Author: Zhang Nianwen(DHC)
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
*	1.0		2008/8/7		Zhang Nianwen	新規作成
**/

public class MSDetailsForm extends BaseActionForm {
	
	/** 携帯照会マスタVO */
	private MSReferenceVO referenceVO;
	
	/** 整理番号 */
	private String seirino;
	
	/** 申込日付 */
	private String mosymd;
	
	/**
	 * 申込日付の取得
	 * @return mosymd
	 */
	public String getMosymd() {
		return mosymd;
	}

	/**
	 * 申込日付の設定
	 * @param mosymd
	 */
	public void setMosymd(String mosymd) {
		this.mosymd = mosymd;
	}

	/**
	 * 整理番号の取得
	 * @return seirino
	 */
	public String getSeirino() {
		return seirino;
	}
	
	/**
	 * 整理番号の設定
	 * @param seirino
	 */
	public void setSeirino(String seirino) {
		this.seirino = seirino;
	}

	/**
	 * 携帯照会マスタVOの取得
	 * @return referenceVO
	 */
	public MSReferenceVO getReferenceVO() {
		return referenceVO;
	}
	
	/**
	 * 携帯照会マスタVOの設定
	 * @param referenceVO
	 */
	public void setReferenceVO(MSReferenceVO referenceVO) {
		this.referenceVO = referenceVO;
	}
}
