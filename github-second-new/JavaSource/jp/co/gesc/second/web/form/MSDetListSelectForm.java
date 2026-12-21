package jp.co.gesc.second.web.form;

import jp.co.gesc.base.web.form.BaseActionForm;
import jp.co.gesc.second.valueobject.MSReferenceVO;

/**
*
* File Name: MSDetListSelectForm.java (明細選択フォーム)
*　　　　 
* Created: 2008/8/5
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
*	1.0		2008/8/5		Zhang Nianwen	新規作成
**/

public class MSDetListSelectForm extends BaseActionForm{
	
	/** 携帯照会マスタVO */
	private MSReferenceVO referenceVO;
	
	/** 送信日付 */
	private String sosinymd;
	
	/** 氏名コード */
	private String shimeicd;

	/**
	 * 氏名コードの取得
	 * @return shimeicd
	 */
	public String getShimeicd() {
		return shimeicd;
	}
	
	/**
	 * 氏名コードの設定
	 * @param shimeicd
	 */
	public void setShimeicd(String shimeicd) {
		this.shimeicd = shimeicd;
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
	
	/**
	 * 送信日付の取得
	 * @return sosinymd
	 */
	public String getSosinymd() {
		return sosinymd;
	}
	
	/**
	 * 送信日付の設定
	 * @param sosinymd
	 */
	public void setSosinymd(String sosinymd) {
		this.sosinymd = sosinymd;
	}
}
