package jp.co.gesc.second.valueobject;
/**
*
* File Name: C001VO.java (SSO検索)
*　　　　 
* Created: 2010/06/01
* Original Author: JiangYun(DHC)
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date: 2010/06/01 07:45:37 $
* Last Modify $Modtime: $
* $Workfile: $
* $Revision: 1.1 $
* $Author: dhconadmin $
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2010/06/01		JiangYun		新規作成
*	2.0		2011/02/12		HUDONG			特権ユーザDB化対応
*	3.0		2014/11/21		SunJiaYang		アカウント管理の簡素化
**/
public class C001VO {
	/** 担当者コード */
	private String contact_CD;
	/** SSO ID */
	private String ssO;
	
	/** 担当者名*/
	private String contact;
	
	/** CSV抽出特権*/
	private String ankkk01;
	
	/** SECOND+*/
	private String ankkk06;
	
	public String getAnkkk06() {
		return ankkk06;
	}
	public void setAnkkk06(String ankkk06) {
		this.ankkk06 = ankkk06;
	}
	/**
	 * @return ankkk01
	 */
	public String getAnkkk01() {
		return ankkk01;
	}
	/**
	 * @param ankkk01 設定する ankkk01
	 */
	public void setAnkkk01(String ankkk01) {
		this.ankkk01 = ankkk01;
	}
	
	public String getContact_CD() {
		return contact_CD;
	}
	public void setContact_CD(String contact_CD) {
		this.contact_CD = contact_CD;
	}
	public String getSsO() {
		return ssO;
	}
	public void setSsO(String ssO) {
		this.ssO = ssO;
	}
	public String getContact() {
		return contact;
	}
	public void setContact(String contact) {
		this.contact = contact;
	}
}
