//Classification: GE Confidential
package jp.co.gesc.second.web.form;

import jp.co.gesc.base.valueobject.BaseCTSVO;
import jp.co.gesc.base.web.form.BaseSearchActionForm;
import jp.co.gesc.second.valueobject.A006VO;
import jp.co.gesc.second.valueobject.A028VO01;
import jp.co.gesc.second.valueobject.A031VO;

/**
*
* File Name: A026_02Form.java (ＷＥＢ申込(申込情報変更)フォーム)
*　　　　 
* Created: 2012/9/15
* Original Author: CuiShunlin(DHC)
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date: 2012/09/15 07:45:19 $
* Last Modify $Modtime: $
* $Workfile: $
* $Revision: 1.1 $
* $Author: dhconadmin $
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2012/9/15		CuiShunlin		新規作成
*	2.0		2013/11/25		JiangHaoRan		GU_OPTION
*	3.0		2014/04/02		Jiangmq			GEA3-SECOND No.30:最終引落日の選択が既契約の最終支払日を超えても選択できてしまう。最終支払日を超えた引落日の選択はできないようにした方が良いと思われます
**/
public class A031Form extends BaseSearchActionForm {
	
	private static final long serialVersionUID = 1L;

	/* 商品区分リスト(申込済が含む) */
	private A028VO01[] hinKbnCollectionSelect = null;
	
	/* 商品区分リスト(申込済が含まない) */
	private A028VO01[] newHinKbnCollectionSelect = null;

	/* 商品名リスト */
	private A028VO01[] hinNameCollectionSelect;
	
	/* 申込情報 */
	private A031VO mousikomi = new A031VO();
	
	/* 再判定メッセージ(表示のみ) */
	private String checkMessage;
	
	/* 機能区分 */
	private String functionType;
	
	/* (詳細照会画面用)変更可否区分 1 可、0 不可, 空き 非表示*/
	private String enableUpdate;
	
	/* (詳細照会画面用)契約書可否区分 1可、0不可, 空き 非表示 */
	private String enableOutput;
	
	/* 物件Div */
	private String bukenDiv;
	
	/* 住所検索 郵便番号1 */
	private String postCd1;
	
	/* 住所検索 郵便番号2*/
	private String postCd2;
	
	// ADD BY JIANGHAORAN 20131125 FOR GU_OPTION START
	private A006VO a006VO;

	// 最終引落月
	private String hikiOtoshimonth;
	
	private String hikiOtoshimonth01;
	
	private String hikiOtoshimonth02;
	
	/* 月リース料フラグ */
	private String monthAmtFlg;
	
	/* 解約書出力チェックボックスあるフラグ */
	private String kaiyakuChkFlg;
	
	/* 解約損害金（税抜） */
	private String gu_kaiyakukin;
	
	/* 清算金額合計 */
	private String gu_allfees;
	
	/* 消費税 */
	private String gu_kintax;
	
	/* 表示用解約損害金（税抜）*/
	private String gu_kaiyakukin1;
	
	/* 支払回数１ */
	private String month1;
	
	/* 支払回数２ */
	private String month2;
	
	// ADD BY JIANGHAORAN 20131125 FOR GU_OPTION END
	// ADD 2014/04/02 Jiangmq For GEA3-SECOND No.30 Start
	/* option削除値 */
	private String optionDelValue;
	
	// 20160523 add by shanyi for セコムグループ EM特約デジ契対応 start
	/** EM特約有無の表示 */
	private String showSecomEmFlg;
	// 20160523 add by shanyi for セコムグループ EM特約デジ契対応 end
	
	public String getOptionDelValue() {
		return optionDelValue;
	}

	public void setOptionDelValue(String optionDelValue) {
		this.optionDelValue = optionDelValue;
	}
	// ADD 2014/04/02 Jiangmq For GEA3-SECOND No.30 End
	public A031VO getMousikomi() {
		return mousikomi;
	}

	public void setMousikomi(A031VO mousikomi) {
		this.mousikomi = mousikomi;
	}

	public A028VO01[] getHinKbnCollectionSelect() {
		return hinKbnCollectionSelect;
	}

	public void setHinKbnCollectionSelect(A028VO01[] hinKbnCollectionSelect) {
		this.hinKbnCollectionSelect = hinKbnCollectionSelect;
	}

	public A028VO01[] getNewHinKbnCollectionSelect() {
		return newHinKbnCollectionSelect;
	}

	public void setNewHinKbnCollectionSelect(A028VO01[] newHinKbnCollectionSelect) {
		this.newHinKbnCollectionSelect = newHinKbnCollectionSelect;
	}

	public A028VO01[] getHinNameCollectionSelect() {
		return hinNameCollectionSelect;
	}

	public void setHinNameCollectionSelect(A028VO01[] hinNameCollectionSelect) {
		this.hinNameCollectionSelect = hinNameCollectionSelect;
	}

	public String getCheckMessage() {
		return checkMessage;
	}

	public void setCheckMessage(String checkMessage) {
		this.checkMessage = checkMessage;
	}

	public String getFunctionType() {
		return functionType;
	}

	public void setFunctionType(String functionType) {
		this.functionType = functionType;
	}

	public String getEnableOutput() {
		return enableOutput;
	}

	public void setEnableOutput(String enableOutput) {
		this.enableOutput = enableOutput;
	}

	public String getEnableUpdate() {
		return enableUpdate;
	}

	public void setEnableUpdate(String enableUpdate) {
		this.enableUpdate = enableUpdate;
	}

	public String getBukenDiv() {
		return bukenDiv;
	}

	public void setBukenDiv(String bukenDiv) {
		this.bukenDiv = bukenDiv;
	}

	public String getPostCd1() {
		return postCd1;
	}

	public void setPostCd1(String postCd1) {
		this.postCd1 = postCd1;
	}

	public String getPostCd2() {
		return postCd2;
	}

	public void setPostCd2(String postCd2) {
		this.postCd2 = postCd2;
	}

	// ADD BY JIANGHAORAN 20131125 FOR GU_OPTION START
	public A006VO getA006VO() {
		return a006VO;
	}

	public void setA006VO(A006VO a006vo) {
		a006VO = a006vo;
	}

	public String getHikiOtoshimonth() {
		return hikiOtoshimonth;
	}

	public void setHikiOtoshimonth(String hikiOtoshimonth) {
		this.hikiOtoshimonth = hikiOtoshimonth;
	}

	public String getHikiOtoshimonth01() {
		return hikiOtoshimonth01;
	}

	public void setHikiOtoshimonth01(String hikiOtoshimonth01) {
		this.hikiOtoshimonth01 = hikiOtoshimonth01;
	}

	public String getHikiOtoshimonth02() {
		return hikiOtoshimonth02;
	}

	public void setHikiOtoshimonth02(String hikiOtoshimonth02) {
		this.hikiOtoshimonth02 = hikiOtoshimonth02;
	}

	public String getMonthAmtFlg() {
		return monthAmtFlg;
	}

	public void setMonthAmtFlg(String monthAmtFlg) {
		this.monthAmtFlg = monthAmtFlg;
	}

	public String getKaiyakuChkFlg() {
		return kaiyakuChkFlg;
	}

	public void setKaiyakuChkFlg(String kaiyakuChkFlg) {
		this.kaiyakuChkFlg = kaiyakuChkFlg;
	}

	public String getGu_kaiyakukin() {
		return gu_kaiyakukin;
	}

	public void setGu_kaiyakukin(String gu_kaiyakukin) {
		this.gu_kaiyakukin = gu_kaiyakukin;
	}

	public String getGu_allfees() {
		return gu_allfees;
	}

	public void setGu_allfees(String gu_allfees) {
		this.gu_allfees = gu_allfees;
	}

	public String getGu_kintax() {
		return gu_kintax;
	}

	public void setGu_kintax(String gu_kintax) {
		this.gu_kintax = gu_kintax;
	}

	public String getGu_kaiyakukin1() {
		return gu_kaiyakukin1;
	}

	public void setGu_kaiyakukin1(String gu_kaiyakukin1) {
		this.gu_kaiyakukin1 = gu_kaiyakukin1;
	}

	/**
	 * @return month1
	 */
	public String getMonth1() {
		return month1;
	}

	/**
	 * @param month1 設定する month1
	 */
	public void setMonth1(String month1) {
		this.month1 = month1;
	}

	/**
	 * @return month2
	 */
	public String getMonth2() {
		return month2;
	}

	/**
	 * @param month2 設定する month2
	 */
	public void setMonth2(String month2) {
		this.month2 = month2;
	}
	
	
	// ADD BY JIANGHAORAN 20131125 FOR GU_OPTION END
	
	//　20160523 add by shanyi for セコムグループ EM特約デジ契対応 start
	public String getShowSecomEmFlg() {
		return showSecomEmFlg;
	}
	
	public void setShowSecomEmFlg(String showSecomEmFlg) {
		this.showSecomEmFlg = showSecomEmFlg;
	}
	//　20160523 add by shanyi for セコムグループ EM特約デジ契対応 end
}
