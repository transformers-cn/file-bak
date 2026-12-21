package jp.co.gesc.second.web.form;
import jp.co.gesc.base.web.form.BaseSearchActionForm;
import jp.co.gesc.second.valueobject.A024VO;

/**
* Classification: GE Confidential
* File Name: A024Form.java (メールアドレス変更フォーム)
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
public class A024Form extends BaseSearchActionForm {

	private A024VO a024vo = new A024VO();

	public A024VO getA024vo() {
		return a024vo;
	}

	public void setA024vo(A024VO a024vo) {
		this.a024vo = a024vo;
	}
}
