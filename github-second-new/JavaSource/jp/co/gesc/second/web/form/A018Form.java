package jp.co.gesc.second.web.form;
import jp.co.gesc.base.web.form.BaseSearchActionForm;
import jp.co.gesc.second.valueobject.A018VO;

/**
* Classification: GE Confidential
* File Name: A018Form.java (SECOND PLUSユーザ アカウント削除フォーム)
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2017/02/13		  ShanYi		新規作成
**/
public class A018Form extends BaseSearchActionForm {

	private A018VO a018vo = new A018VO();
	private String userId;
	private String userEmail;
	
	public A018VO getA018vo() {
		return a018vo;
	}
	public void setA018vo(A018VO a018vo) {
		this.a018vo = a018vo;
	}
	public String getUserId() {
		return userId;
	}
	public void setUserId(String userId) {
		this.userId = userId;
	}
	public String getUserEmail() {
		return userEmail;
	}
	public void setUserEmail(String userEmail) {
		this.userEmail = userEmail;
	}
	
}
