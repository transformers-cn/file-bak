package jp.co.gesc.second.web.form;
import jp.co.gesc.base.web.form.BaseSearchActionForm;
import jp.co.gesc.second.valueobject.A023VO;

/**
* Classification: GE Confidential
* File Name: A023Form.java (パスワード変更フォーム)
*　　　　 
* Created: 2008/7/18
* Original Author: Sun Yao(DHC)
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
*	1.0		2008/7/18		Sun Yao		新規作成
**/
public class A023Form extends BaseSearchActionForm {

	private A023VO a023vo = new A023VO();

	public A023VO getA023vo() {
		return a023vo;
	}

	public void setA023vo(A023VO a023vo) {
		this.a023vo = a023vo;
	}
}
