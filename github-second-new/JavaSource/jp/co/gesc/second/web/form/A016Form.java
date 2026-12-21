package jp.co.gesc.second.web.form;
import jp.co.gesc.base.web.form.BaseSearchActionForm;
import jp.co.gesc.second.valueobject.A016VO;

/**
* Classification: GE Confidential
* File Name: A016Form.java (担当者変更詳細フォーム)
*　　　　 
* Created: 2008/7/8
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
*	1.0		2008/7/8		Sun Yao		新規作成
**/
public class A016Form extends BaseSearchActionForm {
	
	/**
	 * フラグ
	 * 担当者追加:	stateFlag = 11
	 * 担当者削除:	stateFlag = 12
	 * 担当者変更:	stateFlag = 13
	 * 担当者照会:	stateFlag = 14
	 * パスワード初期化:	stateFlag = 15
	 */
	private String stateFlag;
	private String flagCheckStr;
	private String userID;
	
	private String userStoreID;
	//契約照会の権限変数
	private String kiyaku;
	private String kiyakuHidden;
	
	//申込照会の権限変数
	private String mosikomi;
	private String mosikomiHidden;
	
	//支払照会の権限変数
	private String siharai;
	private String siharaiHidden;
	
	//Web申込の権限変数
	private String webMosi;
	private String webMosiHidden;
	
	//子取扱店照会の権限変数
	private String toriadukai;
	private String toriadukaiHidden;
	
	private String userIdText;
	
	private A016VO a016vO = new A016VO();
	
	public String getStateFlag() {
		return stateFlag;
	}
	public void setStateFlag(String stateFlag) {
		this.stateFlag = stateFlag;
	}
	public String getUserID() {
		return userID;
	}
	public void setUserID(String userID) {
		this.userID = userID;
	}
	public String getFlagCheckStr() {
		return flagCheckStr;
	}
	public void setFlagCheckStr(String flagCheckStr) {
		this.flagCheckStr = flagCheckStr;
	}
	public String getKiyaku() {
		return kiyaku;
	}
	public void setKiyaku(String kiyaku) {
		this.kiyaku = kiyaku;
	}
	public String getMosikomi() {
		return mosikomi;
	}
	public void setMosikomi(String mosikomi) {
		this.mosikomi = mosikomi;
	}
	public String getSiharai() {
		return siharai;
	}
	public void setSiharai(String siharai) {
		this.siharai = siharai;
	}
	public String getToriadukai() {
		return toriadukai;
	}
	public void setToriadukai(String toriadukai) {
		this.toriadukai = toriadukai;
	}
	public String getWebMosi() {
		return webMosi;
	}
	public void setWebMosi(String webMosi) {
		this.webMosi = webMosi;
	}
	public A016VO getA016vO() {
		return a016vO;
	}
	public void setA016vO(A016VO a016vo) {
		a016vO = a016vo;
	}
	public String getKiyakuHidden() {
		return kiyakuHidden;
	}
	public void setKiyakuHidden(String kiyakuHidden) {
		this.kiyakuHidden = kiyakuHidden;
	}
	public String getMosikomiHidden() {
		return mosikomiHidden;
	}
	public void setMosikomiHidden(String mosikomiHidden) {
		this.mosikomiHidden = mosikomiHidden;
	}
	public String getSiharaiHidden() {
		return siharaiHidden;
	}
	public void setSiharaiHidden(String siharaiHidden) {
		this.siharaiHidden = siharaiHidden;
	}
	public String getToriadukaiHidden() {
		return toriadukaiHidden;
	}
	public void setToriadukaiHidden(String toriadukaiHidden) {
		this.toriadukaiHidden = toriadukaiHidden;
	}
	public String getWebMosiHidden() {
		return webMosiHidden;
	}
	public void setWebMosiHidden(String webMosiHidden) {
		this.webMosiHidden = webMosiHidden;
	}
	public String getUserIdText() {
		return userIdText;
	}
	public void setUserIdText(String userIdText) {
		this.userIdText = userIdText;
	}
	public String getUserStoreID() {
		return userStoreID;
	}
	public void setUserStoreID(String userStoreID) {
		this.userStoreID = userStoreID;
	}
}
