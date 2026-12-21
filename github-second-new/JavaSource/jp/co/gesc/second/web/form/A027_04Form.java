//Classification: GE Confidential
package jp.co.gesc.second.web.form;

import java.util.List;

import jp.co.gesc.base.valueobject.BaseCTSVO;
import jp.co.gesc.base.web.form.BaseActionForm;
import jp.co.gesc.base.web.form.BaseSearchActionForm;
import jp.co.gesc.second.valueobject.A027VO01;

/**
*
* File Name: A027_04Form.java (法人情報検索機能追加)
*　　　　 
* Created: 2016/12/23
* Original Author: TengXiaoJun(DHC)
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date: 2016/12/23 11:45:19 $
* Last Modify $Modtime: $
* $Workfile: $
* $Revision: 1.1 $
* $Author: dhconadmin $
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2016/12/23		 　　　董		新規作成
*	
**/
public class A027_04Form extends BaseSearchActionForm {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/* 実体bean「a027vo01」 */
	private A027VO01 a027vo01 = new A027VO01();

	/**
	 * @return a027vo01
	 */
	public A027VO01 getA027vo01() {
		return a027vo01;
	}

	/**
	 * @param a027vo01 設定する a027vo01
	 */
	public void setA027vo01(A027VO01 a027vo01) {
		this.a027vo01 = a027vo01;
	}
}
