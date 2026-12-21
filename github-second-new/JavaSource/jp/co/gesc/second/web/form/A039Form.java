package jp.co.gesc.second.web.form;

import jp.co.gesc.base.web.form.BaseSearchActionForm;
import jp.co.gesc.second.valueobject.A039VO;

/**
*
* File Name: A039Form (セコム注文書承認・ダウンロードフォーム)
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		 2018/07/06		  ShanYi		新規作成
**/
public class A039Form extends BaseSearchActionForm {
	
	/** ダウンロードのUUID */
	private String downUuid;
	
	/** パスコード */
	private String passCode;
	
	/** 申込情報 */
	private A039VO a039vo = new A039VO();
	
	public String getDownUuid() {
		return downUuid;
	}

	public void setDownUuid(String downUuid) {
		this.downUuid = downUuid;
	}

	public String getPassCode() {
		return passCode;
	}

	public void setPassCode(String passCode) {
		this.passCode = passCode;
	}

	public A039VO getA039vo() {
		return a039vo;
	}

	public void setA039vo(A039VO a039vo) {
		this.a039vo = a039vo;
	}
}
