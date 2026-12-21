//Classification: GE Confidential
package jp.co.gesc.second.web.form;

import jp.co.gesc.base.valueobject.BaseCTSVO;
import jp.co.gesc.base.web.form.BaseActionForm;
import jp.co.gesc.second.valueobject.A026VO01;
import jp.co.gesc.second.valueobject.A027VO01;

/**
*
* File Name: A026Form.java (ＷＥＢ申込(ご担当者情報確認)フォーム)
*　　　　 
* Created: 2008/7/9
* Original Author: TengXiaoJun(DHC)
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date: 2009/11/03 22:36:07 $
* Last Modify $Modtime: $
* $Workfile: $
* $Revision: 1.2 $
* $Author: dhconadmin $
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2008/7/9		TengXiaoJun		新規作成
*	2.0		2009/9/18		WANGZHEN		電話申込（担当者情報確認）
*	3.0		2010/04/07		HUDONG			ITO対応（WEB申込－企業情報入力）
*	4.0		2010/05/25		HUDONG			ITO対応（WEB申込－20100525変更）
*	5.0		2014/03/18		SunJiaYang   　 GEA3_SECOND 新規登録時の物件の件数をMAX 5件に修正して、また設置先を追加します
*   6.0     2016/08/05      LiuChong        AutoComplete
**/
public class A026Form extends BaseActionForm {

	
	/*法人呼称*/
	private static BaseCTSVO[] hiKoKbnCollectionSelect = null;
	
	/*設立年月*/
	private static BaseCTSVO[] setSuYmdCollectionSelect = null;
	
	/*商品区分*/
	private static BaseCTSVO[] hinKbnCollectionSelect = null;	

	/* 実体bean「A027VO01」 */
	private A027VO01 a027vo01 = new A027VO01();
	
	/* 実体bean「A026VO01」 */
	private A026VO01 a026vo01 = new A026VO01();
	
	// ADD BY WANGZHEN FOR 電話申込（担当者情報確認） START
	/*受付方法*/
	private String ankUkehou = "";
	
	/*WEB申込メール送信エラーフラグ*/
	private String webMOSIKOMIMailErr = "";
	
	//契約照会の新規審査申込のフラグ
	private String sinkiFlg = "";
	//AutoFax有無フラグ
	private String ankFaxRenkbnFlg = "";
	//AutoFax有無フラグ
	private String ankFaxRenkbnflgHidden = "";
	// ADD BY SUNJIAYANG 2014/03/26 FOR GEA3_SECOND 新規登録時の物件の件数をMAX 5件に修正して、また設置先を追加します START
	/* 物件Div */	
	private String bukenDiv;
	
	/* 住所検索 郵便番号1 */
	private String postCd1;
	
	/* 住所検索 郵便番号2*/
	private String postCd2;
	
	/* オートコンプリートの名前 */
	private String autoComName;
	
	/* オートコンプリートの名前とメールアドレス */
	private String autoComNameMail;

	/* SECOND＋のフラグ */
	private String ankacars = "";

	/**
	 * @return bukenDiv
	 */
	public String getBukenDiv() {
		return bukenDiv;
	}

	/**
	 * @param bukenDiv 設定する bukenDiv
	 */
	public void setBukenDiv(String bukenDiv) {
		this.bukenDiv = bukenDiv;
	}

	/**
	 * @return postCd1
	 */
	public String getPostCd1() {
		return postCd1;
	}

	/**
	 * @param postCd1 設定する postCd1
	 */
	public void setPostCd1(String postCd1) {
		this.postCd1 = postCd1;
	}

	/**
	 * @return postCd2
	 */
	public String getPostCd2() {
		return postCd2;
	}

	/**
	 * @param postCd2 設定する postCd2
	 */
	public void setPostCd2(String postCd2) {
		this.postCd2 = postCd2;
	}
	// ADD BY SUNJIAYANG 2014/03/26 FOR GEA3_SECOND 新規登録時の物件の件数をMAX 5件に修正して、また設置先を追加します END
	public String getAnkFaxRenkbnFlg() {
		return ankFaxRenkbnFlg;
	}

	public void setAnkFaxRenkbnFlg(String ankFaxRenkbnFlg) {
		this.ankFaxRenkbnFlg = ankFaxRenkbnFlg;
	}

	public String getWebMOSIKOMIMailErr() {
		return webMOSIKOMIMailErr;
	}

	public void setWebMOSIKOMIMailErr(String webMOSIKOMIMailErr) {
		this.webMOSIKOMIMailErr = webMOSIKOMIMailErr;
	}

	/**
	 * @return the ankUkehou
	 */
	public String getAnkUkehou() {
		return ankUkehou;
	}

	/**
	 * @param ankUkehou the ankUkehou to set
	 */
	public void setAnkUkehou(String ankUkehou) {
		this.ankUkehou = ankUkehou;
	}
	// ADD BY WANGZHEN FOR 電話申込（担当者情報確認） END
	
	public  BaseCTSVO[] getHiKoKbnCollectionSelect() {
		return hiKoKbnCollectionSelect;
	}

	public  void setHiKoKbnCollectionSelect(
			BaseCTSVO[] hiKoKbnCollectionSelect) {
		A026Form.hiKoKbnCollectionSelect = hiKoKbnCollectionSelect;
	}

	public  BaseCTSVO[] getHinKbnCollectionSelect() {
		return hinKbnCollectionSelect;
	}

	public  void setHinKbnCollectionSelect(BaseCTSVO[] hinKbnCollectionSelect) {
		A026Form.hinKbnCollectionSelect = hinKbnCollectionSelect;
	}

	public  BaseCTSVO[] getSetSuYmdCollectionSelect() {
		return setSuYmdCollectionSelect;
	}

	public  void setSetSuYmdCollectionSelect(
			BaseCTSVO[] setSuYmdCollectionSelect) {
		A026Form.setSuYmdCollectionSelect = setSuYmdCollectionSelect;
	}

	public A026VO01 getA026vo01() {
		return a026vo01;
	}

	public void setA026vo01(A026VO01 a026vo01) {
		this.a026vo01 = a026vo01;
	}

	public A027VO01 getA027vo01() {
		return a027vo01;
	}

	public void setA027vo01(A027VO01 a027vo01) {
		this.a027vo01 = a027vo01;
	}

	public String getSinkiFlg() {
		return sinkiFlg;
	}

	public void setSinkiFlg(String sinkiFlg) {
		this.sinkiFlg = sinkiFlg;
	}

	public String getAnkFaxRenkbnflgHidden() {
		return ankFaxRenkbnflgHidden;
	}

	public void setAnkFaxRenkbnflgHidden(String ankFaxRenkbnflgHidden) {
		this.ankFaxRenkbnflgHidden = ankFaxRenkbnflgHidden;
	}
	
	public String getAutoComName() {
		return autoComName;
	}

	public void setAutoComName(String autoComName) {
		this.autoComName = autoComName;
	}
	
	public String getAutoComNameMail() {
		return autoComNameMail;
	}

	public void setAutoComNameMail(String autoComNameMail) {
		this.autoComNameMail = autoComNameMail;
	}
	
	public String getAnkacars() {
		return ankacars;
	}

	public void setAnkacars(String ankacars) {
		this.ankacars = ankacars;
	}
}
