package jp.co.gesc.second.web.form;

import jp.co.gesc.base.valueobject.BaseCTSVO;
import jp.co.gesc.base.web.form.BaseSearchActionForm;
import jp.co.gesc.second.valueobject.A006VO;
import jp.co.gesc.second.valueobject.A026VO01;
import jp.co.gesc.second.valueobject.A027VO01;

/**
*
* File Name: A006Form.java (契約内容照会フォーム)
*　　　　 
* Created: 2008/7/8
* Original Author: AiHui(DHC)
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
*	1.0		2008/7/8		AiHui		新規作成
*	2.0		2013/11/25		JIANGHAORAN		GU_OPTION
*	3.0		2014/03/26		Jiangmq			GEA3-SECOND No.8:契約照会画面で、検索条件「ステータス」を追加します
**/
public class A006Form extends BaseSearchActionForm{
	
	/*完了予定月*/
	private static BaseCTSVO[] kanryoNengetsuCollectionSelect = null;
	/*都道府県*/
	private static BaseCTSVO[] knjTdkanjiCollectionSelect = null;
	
	//ADD 2014/03/26 Jiangmq For 契約照会画面で、検索条件「ステータス」を追加します Start
	/*ステータス*/
	private static BaseCTSVO[] stateListCollectionSelect = null;
	
	public BaseCTSVO[] getStateListCollectionSelect() {
		return stateListCollectionSelect;
	}

	public void setStateListCollectionSelect(BaseCTSVO[] stateListCollectionSelect) {
		A006Form.stateListCollectionSelect = stateListCollectionSelect;
	}
	//ADD 2014/03/26 Jiangmq For 契約照会画面で、検索条件「ステータス」を追加します End
	
	/*ストア検索*/
	private BaseCTSVO[] storeListCollectionSelect = null;
	
	public BaseCTSVO[] getStoreListCollectionSelect() {
		return storeListCollectionSelect;
	}

	public void setStoreListCollectionSelect(
			BaseCTSVO[] storeListCollectionSelect) {
		this.storeListCollectionSelect = storeListCollectionSelect;
	}

	/** 最大検索件数 */
	private int maxRows;
	/** 引用ボタンflag */
	private String flag = "0";
	// ADD BY JIANGHAORAN FOR GU_OPTION START
	/** 解約フラグ */
	private String kaiFlg;
	// ADD BY JIANGHAORAN FOR GU_OPTION END
	/** csvボタンflag */
	private String csvFlag = "0";
	/** 契約内容照会VO */
	private A006VO a006VO = new A006VO();
	/** テーブル更新日付 */
	private String ankTblksnymd;
	
	// ADD BY HUDONG FOR SBK[0006100057] START
	/** 検索用契約者名 */
	private String kensakuKeiyakusyaName;
	
	/** 検索用法人名 */
	private String knjKenkeinam;
	
	/** 検索用市区郡町村 */
	private String knjSkkanji;	
	
	/** 検索用電話番号 */
	private String ankKentelno;
			
	/** 契約照会の新規審査申込のフラグ */
	private String sinkiFlg = "";
	
	/** 判断用契約者名（フリカナ） */
	private String knjKenkeinamFlg;
	
	/** 実体bean「A027VO01」 */
	private A027VO01 a027vo01 = new A027VO01();
	
	/** 実体bean「A026VO01」 */
	private A026VO01 a026vo01 = new A026VO01();
	
	/**
	 * 検索用電話番号の取得
	 *
	 * @return String 検索用電話番号
	 */
	public String getAnkKentelno() {
		return ankKentelno;
	}

	/**
	 * 検索用電話番号の設定.
	 *
	 * @param 検索用電話番号
	 */
	public void setAnkKentelno(String ankKentelno) {
		this.ankKentelno = ankKentelno;
	}

	/**
	 * 検索用市区郡町村の取得.
	 *
	 * @return String 検索用市区郡町村
	 */
	public String getKnjSkkanji() {
		return knjSkkanji;
	}

	/**
	 * 検索用市区郡町村の設定.
	 *
	 * @param 検索用市区郡町村
	 */
	public void setKnjSkkanji(String knjSkkanji) {
		this.knjSkkanji = knjSkkanji;
	}

	/**
	 * 検索用契約者名の取得.
	 *
	 * @return String 検索用契約者名
	 */
	public String getKensakuKeiyakusyaName() {
		return kensakuKeiyakusyaName;
	}
	
	/**
	 * 検索用契約者名の設定.
	 *
	 * @param 検索用契約者名
	 */
	public void setKensakuKeiyakusyaName(String kensakuKeiyakusyaName) {
		this.kensakuKeiyakusyaName = kensakuKeiyakusyaName;
	}

	/**
	 * 検索用法人名の取得.
	 *
	 * @return String 検索用法人名
	 */
	public String getKnjKenkeinam() {
		return knjKenkeinam;
	}
	
	/**
	 * 検索用法人名の設定.
	 *
	 * @param 検索用法人名
	 */
	public void setKnjKenkeinam(String knjKenkeinam) {
		this.knjKenkeinam = knjKenkeinam;
	}
	// ADD BY HUDONG FOR SBK[0006100057] END

	/**
	 * 最大検索件数の取得.
	 *
	 * @return String 最大検索件数
	 */
	public int getMaxRows() {
		
		return maxRows;
	}
	/**
	 * 最大検索件数の設定.
	 *
	 * @param 最大検索件数
	 */
	public void setMaxRows(int maxRows) {
		this.maxRows = maxRows;
	}

	/**
	 * 引用ボタンflagの取得.
	 *
	 * @return String 引用ボタンflag
	 */
	public String getFlag() {
		return flag;
	}
	/**
	 * 引用ボタンflagの設定.
	 *
	 * @param 引用ボタンflag
	 */
	public void setFlag(String flag) {
		this.flag = flag;
	}
	/**
	 * csvボタンflagの取得.
	 *
	 * @return String csvボタンflag
	 */
	public String getCsvFlag() {
		return csvFlag;
	}
	/**
	 * csvボタンflagの設定.
	 *
	 * @param csvボタンflag
	 */
	public void setCsvFlag(String csvFlag) {
		this.csvFlag = csvFlag;
	}
	/**
	 * 契約内容照会VOの取得.
	 *
	 * @return A006VO 契約内容照会VO
	 */
	public A006VO getA006VO() {
		return a006VO;
	}
	/**
	 * 契約内容照会VOの設定.
	 *
	 * @param 契約内容照会VO
	 */
	public void setA006VO(A006VO a006vo) {
		a006VO = a006vo;
	}
	/**
	 * テーブル更新日付の取得.
	 *
	 * @return String テーブル更新日付
	 */
	public String getAnkTblksnymd() {
		return ankTblksnymd;
	}
	/**
	 * テーブル更新日付の設定.
	 *
	 * @param テーブル更新日付
	 */
	public void setAnkTblksnymd(String ankTblksnymd) {
		this.ankTblksnymd = ankTblksnymd;
	}
	public BaseCTSVO[] getKanryoNengetsuCollectionSelect() {
		return kanryoNengetsuCollectionSelect;
	}
	public void setKanryoNengetsuCollectionSelect(
			BaseCTSVO[] kanryoNengetsuCollectionSelect) {
		A006Form.kanryoNengetsuCollectionSelect = kanryoNengetsuCollectionSelect;
	}
	public BaseCTSVO[] getKnjTdkanjiCollectionSelect() {
		return knjTdkanjiCollectionSelect;
	}
	public void setKnjTdkanjiCollectionSelect(
			BaseCTSVO[] knjTdkanjiCollectionSelect) {
		A006Form.knjTdkanjiCollectionSelect = knjTdkanjiCollectionSelect;
	}

	public String getSinkiFlg() {
		return sinkiFlg;
	}

	public void setSinkiFlg(String sinkiFlg) {
		this.sinkiFlg = sinkiFlg;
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

	// ADD BY JIANGHAORAN FOR GU_OPTION START
	public String getKaiFlg() {
		return kaiFlg;
	}

	public void setKaiFlg(String kaiFlg) {
		this.kaiFlg = kaiFlg;
	}

	public String getKnjKenkeinamFlg() {
		return knjKenkeinamFlg;
	}

	public void setKnjKenkeinamFlg(String knjKenkeinamFlg) {
		this.knjKenkeinamFlg = knjKenkeinamFlg;
	}
	// ADD BY JIANGHAORAN FOR GU_OPTION END
	
}
