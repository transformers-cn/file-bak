package jp.co.gesc.second.web.form;
import jp.co.gesc.base.valueobject.BaseCTSVO;
import jp.co.gesc.base.web.form.BaseSearchActionForm;
import jp.co.gesc.second.valueobject.A022VO;

/**
* File Name: A022Form.java (部署変更フォーム)
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2017/01/17		 ShanYi 		新規作成
**/
public class A022Form extends BaseSearchActionForm {

	private A022VO a022vo = new A022VO();

	/** 部署リスト */
	private BaseCTSVO[] busyoNmCollectionSelect = null;
	
	public BaseCTSVO[] getBusyoNmCollectionSelect() {
		return busyoNmCollectionSelect;
	}

	public void setBusyoNmCollectionSelect(BaseCTSVO[] busyoNmCollectionSelect) {
		this.busyoNmCollectionSelect = busyoNmCollectionSelect;
	}
	
	public A022VO getA022vo() {
		return a022vo;
	}

	public void setA022vo(A022VO a022vo) {
		this.a022vo = a022vo;
	}
}
