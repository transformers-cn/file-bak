package jp.co.gesc.second.web.form;

import jp.co.gesc.base.web.form.BaseSearchActionForm;
import jp.co.gesc.second.valueobject.A006VO;
import jp.co.gesc.second.valueobject.A026VO01;
import jp.co.gesc.second.valueobject.A027VO01;
import jp.co.gesc.second.valueobject.A028VO01;
import jp.co.gesc.second.valueobject.A031VO;

/**
 * 
 * File Name: SampleRequestForm.java (簡単申込画面)
*-----------------------------------------------------------
* When        CHG.NUM  		Who            Why
*-----------------------------------------------------------
*　1.0		2013/11/15		Sunjiayang   　新規作成
*　2.0		2014/02/14		Jiangmq		   S0130038 受付日、承認番号、ステータス、取組条件追加表示
*　3.0		2014/04/02		Jiangmq		   GEA3-SECOND No.30:最終引落日の選択が既契約の最終支払日を超えても選択できてしまう。最終支払日を超えた引落日の選択はできないようにした方が良いと思われます
**/
public class SampleRequestForm extends BaseSearchActionForm{
	
	/* 担当者情報 */
	private A026VO01 tantouInfo = new A026VO01();
	
	/* 企業情報*/
	private A027VO01 kigyouInfo = new A027VO01();

	/* 物件情報 */
	private A031VO mousikomi = new A031VO();
	
	/* 商品区分リスト(申込済が含む) */
	private A028VO01[] hinKbnCollectionSelect = null;
	
	/* 商品区分リスト(申込済が含まない) */
	private A028VO01[] newHinKbnCollectionSelect = null;

	/* 商品名リスト */
	private A028VO01[] hinNameCollectionSelect;
	
	/* 整理番号 */
	private String ankseirino;
	
	/* tokenId */
	private String tokenid;
	
	/* 再判定メッセージ(表示のみ) */
	private String checkMessage;

	/* 機能区分 */
	private String functionType;
	
	/* (詳細照会画面用)変更可否区分 1 可、0 不可, 空き 非表示*/
	private String enableUpdate;
	
	/* (詳細照会画面用)契約書可否区分 1可、0不可, 空き 非表示 */
	private String enableOutput;
	
	/* AutoFax有無フラグ */
	private String ankFaxRenkbnFlg = "";
	
	/* AutoFax有無フラグ */
	private String ankFaxRenkbnflgHidden = "";
	
	/*受付方法*/
	private String ankUkehou = "";
	
	/* 物件Div */	
	private String bukenDiv;
	
	/* 住所検索 郵便番号1 */
	private String postCd1;
	
	/* 住所検索 郵便番号2*/
	private String postCd2;
	
	/* リース期間項目有無フラグ*/
	private String risukikanFlg;
	
	/* 支払回数１ */
	private String month1;
	
	/* 支払回数２ */
	private String month2;
	// ADD 2014/04/02 Jiangmq For GEA3-SECOND No.30 Start
	/* option削除値 */
	private String optionDelValue;
	
	public String getOptionDelValue() {
		return optionDelValue;
	}

	public void setOptionDelValue(String optionDelValue) {
		this.optionDelValue = optionDelValue;
	}
	// ADD 2014/04/02 Jiangmq For GEA3-SECOND No.30 End
	// ADD BY JIANGHAORAN 20131125 FOR GU_OPTION START
	private A006VO a006VO;

	// 最終引落月
	private String hikiOtoshimonth;
	
	private String hikiOtoshimonth01;
	
	private String hikiOtoshimonth02;
	
	/* 取引先番号 */
	private String partnersCd;
	
	/* 月リース料フラグ */
	private String monthAmtFlg;
	
	/* 解約書出力チェックボックスあるフラグ */
	private String kaiyakuChkFlg;
	
	/* 解約損害金（税抜） */
	private String gu_kaiyakukin;
	
	/* 表示用解約損害金（税抜）*/
	private String gu_kaiyakukin1;
	
	/* 清算金額合計 */
	private String gu_allfees;
	
	/* 消費税 */
	private String gu_kintax;
	// ADD BY JIANGHAORAN 20131125 FOR GU_OPTION END
	
	//ADD 2014/02/14 Jiangmq For S0130038 受付日、承認番号、ステータス、取組条件追加表示 Start
	/* ステータス */
	private String anksts;
	
	/* 申込受付日 */
	private String ankmosymd;
	
	// 20160523 add by shanyi for セコムグループ EM特約デジ契対応 start
	/** EM特約有無の表示 */
	private String showSecomEmFlg;
	// 20160523 add by shanyi for セコムグループ EM特約デジ契対応 end
		
	
	public String getAnkmosymd() {
		return ankmosymd;
	}

	public void setAnkmosymd(String ankmosymd) {
		this.ankmosymd = ankmosymd;
	}

	public String getAnksts() {
		return anksts;
	}

	public void setAnksts(String anksts) {
		this.anksts = anksts;
	}
	//ADD 2014/02/14 Jiangmq For S0130038 受付日、承認番号、ステータス、取組条件追加表示 End

	/**
	 * @return a006VO
	 */
	public A006VO getA006VO() {
		return a006VO;
	}

	/**
	 * @param a006vo 設定する a006VO
	 */
	public void setA006VO(A006VO a006vo) {
		a006VO = a006vo;
	}
	
	/**
	 * @return ankFaxRenkbnFlg
	 */
	public String getAnkFaxRenkbnFlg() {
		return ankFaxRenkbnFlg;
	}

	/**
	 * @param ankFaxRenkbnFlg 設定する ankFaxRenkbnFlg
	 */
	public void setAnkFaxRenkbnFlg(String ankFaxRenkbnFlg) {
		this.ankFaxRenkbnFlg = ankFaxRenkbnFlg;
	}
	
	/**
	 * @return ankFaxRenkbnflgHidden
	 */
	public String getAnkFaxRenkbnflgHidden() {
		return ankFaxRenkbnflgHidden;
	}

	/**
	 * @param ankFaxRenkbnflgHidden 設定する ankFaxRenkbnflgHidden
	 */
	public void setAnkFaxRenkbnflgHidden(String ankFaxRenkbnflgHidden) {
		this.ankFaxRenkbnflgHidden = ankFaxRenkbnflgHidden;
	}

	/**
	 * @return ankUkehou
	 */
	public String getAnkUkehou() {
		return ankUkehou;
	}

	/**
	 * @param ankUkehou 設定する ankUkehou
	 */
	public void setAnkUkehou(String ankUkehou) {
		this.ankUkehou = ankUkehou;
	}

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
	 * @return enableOutput
	 */
	public String getEnableOutput() {
		return enableOutput;
	}

	/**
	 * @param enableOutput 設定する enableOutput
	 */
	public void setEnableOutput(String enableOutput) {
		this.enableOutput = enableOutput;
	}

	/**
	 * @return enableUpdate
	 */
	public String getEnableUpdate() {
		return enableUpdate;
	}

	/**
	 * @param enableUpdate 設定する enableUpdate
	 */
	public void setEnableUpdate(String enableUpdate) {
		this.enableUpdate = enableUpdate;
	}

	/**
	 * @return functionType
	 */
	public String getFunctionType() {
		return functionType;
	}

	/**
	 * @param functionType 設定する functionType
	 */
	public void setFunctionType(String functionType) {
		this.functionType = functionType;
	}

	/**
	 * @return gu_allfees
	 */
	public String getGu_allfees() {
		return gu_allfees;
	}

	/**
	 * @param gu_allfees 設定する gu_allfees
	 */
	public void setGu_allfees(String gu_allfees) {
		this.gu_allfees = gu_allfees;
	}

	/**
	 * @return gu_kaiyakukin
	 */
	public String getGu_kaiyakukin() {
		return gu_kaiyakukin;
	}

	/**
	 * @param gu_kaiyakukin 設定する gu_kaiyakukin
	 */
	public void setGu_kaiyakukin(String gu_kaiyakukin) {
		this.gu_kaiyakukin = gu_kaiyakukin;
	}

	/**
	 * @return gu_kintax
	 */
	public String getGu_kintax() {
		return gu_kintax;
	}

	/**
	 * @param gu_kintax 設定する gu_kintax
	 */
	public void setGu_kintax(String gu_kintax) {
		this.gu_kintax = gu_kintax;
	}

	/**
	 * @return hikiOtoshimonth
	 */
	public String getHikiOtoshimonth() {
		return hikiOtoshimonth;
	}

	/**
	 * @param hikiOtoshimonth 設定する hikiOtoshimonth
	 */
	public void setHikiOtoshimonth(String hikiOtoshimonth) {
		this.hikiOtoshimonth = hikiOtoshimonth;
	}

	/**
	 * @return hikiOtoshimonth01
	 */
	public String getHikiOtoshimonth01() {
		return hikiOtoshimonth01;
	}

	/**
	 * @param hikiOtoshimonth01 設定する hikiOtoshimonth01
	 */
	public void setHikiOtoshimonth01(String hikiOtoshimonth01) {
		this.hikiOtoshimonth01 = hikiOtoshimonth01;
	}

	/**
	 * @return hikiOtoshimonth02
	 */
	public String getHikiOtoshimonth02() {
		return hikiOtoshimonth02;
	}

	/**
	 * @param hikiOtoshimonth02 設定する hikiOtoshimonth02
	 */
	public void setHikiOtoshimonth02(String hikiOtoshimonth02) {
		this.hikiOtoshimonth02 = hikiOtoshimonth02;
	}

	/**
	 * @return hinKbnCollectionSelect
	 */
	public A028VO01[] getHinKbnCollectionSelect() {
		return hinKbnCollectionSelect;
	}

	/**
	 * @param hinKbnCollectionSelect 設定する hinKbnCollectionSelect
	 */
	public void setHinKbnCollectionSelect(A028VO01[] hinKbnCollectionSelect) {
		this.hinKbnCollectionSelect = hinKbnCollectionSelect;
	}

	/**
	 * @return hinNameCollectionSelect
	 */
	public A028VO01[] getHinNameCollectionSelect() {
		return hinNameCollectionSelect;
	}

	/**
	 * @param hinNameCollectionSelect 設定する hinNameCollectionSelect
	 */
	public void setHinNameCollectionSelect(A028VO01[] hinNameCollectionSelect) {
		this.hinNameCollectionSelect = hinNameCollectionSelect;
	}

	/**
	 * @return kaiyakuChkFlg
	 */
	public String getKaiyakuChkFlg() {
		return kaiyakuChkFlg;
	}

	/**
	 * @param kaiyakuChkFlg 設定する kaiyakuChkFlg
	 */
	public void setKaiyakuChkFlg(String kaiyakuChkFlg) {
		this.kaiyakuChkFlg = kaiyakuChkFlg;
	}

	/**
	 * @return kigyouInfo
	 */
	public A027VO01 getKigyouInfo() {
		return kigyouInfo;
	}

	/**
	 * @param kigyouInfo 設定する kigyouInfo
	 */
	public void setKigyouInfo(A027VO01 kigyouInfo) {
		this.kigyouInfo = kigyouInfo;
	}

	/**
	 * @return monthAmtFlg
	 */
	public String getMonthAmtFlg() {
		return monthAmtFlg;
	}

	/**
	 * @param monthAmtFlg 設定する monthAmtFlg
	 */
	public void setMonthAmtFlg(String monthAmtFlg) {
		this.monthAmtFlg = monthAmtFlg;
	}

	/**
	 * @return mousikomi
	 */
	public A031VO getMousikomi() {
		return mousikomi;
	}

	/**
	 * @param mousikomi 設定する mousikomi
	 */
	public void setMousikomi(A031VO mousikomi) {
		this.mousikomi = mousikomi;
	}

	/**
	 * @return newHinKbnCollectionSelect
	 */
	public A028VO01[] getNewHinKbnCollectionSelect() {
		return newHinKbnCollectionSelect;
	}

	/**
	 * @param newHinKbnCollectionSelect 設定する newHinKbnCollectionSelect
	 */
	public void setNewHinKbnCollectionSelect(A028VO01[] newHinKbnCollectionSelect) {
		this.newHinKbnCollectionSelect = newHinKbnCollectionSelect;
	}

	/**
	 * @return partnersCd
	 */
	public String getPartnersCd() {
		return partnersCd;
	}

	/**
	 * @param partnersCd 設定する partnersCd
	 */
	public void setPartnersCd(String partnersCd) {
		this.partnersCd = partnersCd;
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

	/**
	 * @return risukikanFlg
	 */
	public String getRisukikanFlg() {
		return risukikanFlg;
	}

	/**
	 * @param risukikanFlg 設定する risukikanFlg
	 */
	public void setRisukikanFlg(String risukikanFlg) {
		this.risukikanFlg = risukikanFlg;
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

	/**
	 * @return tantouInfo
	 */
	public A026VO01 getTantouInfo() {
		return tantouInfo;
	}

	/**
	 * @param tantouInfo 設定する tantouInfo
	 */
	public void setTantouInfo(A026VO01 tantouInfo) {
		this.tantouInfo = tantouInfo;
	}

	/**
	 * @return checkMessage
	 */
	public String getCheckMessage() {
		return checkMessage;
	}

	/**
	 * @param checkMessage 設定する checkMessage
	 */
	public void setCheckMessage(String checkMessage) {
		this.checkMessage = checkMessage;
	}

	/**
	 * @return ankseirino
	 */
	public String getAnkseirino() {
		return ankseirino;
	}

	/**
	 * @param ankseirino 設定する ankseirino
	 */
	public void setAnkseirino(String ankseirino) {
		this.ankseirino = ankseirino;
	}

	/**
	 * @return tokenid
	 */
	public String getTokenid() {
		return tokenid;
	}

	/**
	 * @param tokenid 設定する tokenid
	 */
	public void setTokenid(String tokenid) {
		this.tokenid = tokenid;
	}

	/**
	 * @return gu_kaiyakukin1
	 */
	public String getGu_kaiyakukin1() {
		return gu_kaiyakukin1;
	}

	/**
	 * @param gu_kaiyakukin1 設定する gu_kaiyakukin1
	 */
	public void setGu_kaiyakukin1(String gu_kaiyakukin1) {
		this.gu_kaiyakukin1 = gu_kaiyakukin1;
	}

	// 20160523 add by shanyi for セコムグループ EM特約デジ契対応 start
	public String getShowSecomEmFlg() {
		return showSecomEmFlg;
	}

	public void setShowSecomEmFlg(String showSecomEmFlg) {
		this.showSecomEmFlg = showSecomEmFlg;
	}
	// 20160523 add by shanyi for セコムグループ EM特約デジ契対応 start
}
