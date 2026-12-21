package jp.co.gesc.second.web.form;

import jp.co.gesc.base.web.form.BaseActionForm;
import jp.co.gesc.second.valueobject.MSReferenceVO;

/**
*
* File Name: MSRefListSelectForm.java (照会日選択フォーム)
*　　　　 
* Created: 2008/8/1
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
*	1.0		2008/8/1		Zhang Nianwen	新規作成
**/

public class MSRefListSelectForm extends BaseActionForm{
	
	/** 携帯照会マスタVO */
	private MSReferenceVO referenceVO;
	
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
	
}
