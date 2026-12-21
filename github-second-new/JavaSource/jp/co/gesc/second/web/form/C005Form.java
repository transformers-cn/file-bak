package jp.co.gesc.second.web.form;

import jp.co.gesc.base.web.form.BaseSearchActionForm;
import jp.co.gesc.second.valueobject.C005VO;

/**
*
* File Name: C005Action.java (アカウント情報確認画面用フォーム)
* 
* -----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2018/05/25		  ShanYi		新規作成（社内SECONDへSAMの項目表示の件）
*
************************************************************/
public class C005Form extends BaseSearchActionForm {
	
	private C005VO c005vo = new C005VO();
	
	public C005VO getC005vo() {
		return c005vo;
	}

	public void setC005vo(C005VO c005vo) {
		this.c005vo = c005vo;
	}

}

