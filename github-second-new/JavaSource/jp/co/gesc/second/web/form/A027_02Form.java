//Classification: GE Confidential
package jp.co.gesc.second.web.form;

import java.util.List;

import jp.co.gesc.base.valueobject.BaseCTSVO;
import jp.co.gesc.base.web.form.BaseActionForm;
import jp.co.gesc.base.web.form.BaseSearchActionForm;
import jp.co.gesc.second.valueobject.A027VO01;

/**
*
* File Name: A027_02Form.java (ＷＥＢ申込(企業情報入力)フォーム)
*　　　　 
* Created: 2008/7/14
* Original Author: TengXiaoJun(DHC)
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
*	1.0		2008/7/14		TengXiaoJun		新規作成
*	2.0		2010/04/13		HUDONG			ITO対応（WEB申込－企業情報入力）
**/
public class A027_02Form extends BaseSearchActionForm {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/* 実体bean「a027vo01」 */
	private A027VO01 a027vo01 = new A027VO01();

	private int maxRows;
	
	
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

	public int getMaxRows() {
		return maxRows;
	}

	public void setMaxRows(int maxRows) {
		this.maxRows = maxRows;
	}
	
	
}
