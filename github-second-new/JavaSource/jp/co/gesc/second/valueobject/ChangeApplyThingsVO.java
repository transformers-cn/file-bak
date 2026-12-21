package jp.co.gesc.second.valueobject;

import java.io.Serializable;

/**
 * 
 * File Name: ChangeApplyThingsVO.java (審査結果一覧（既存申込改修)
*-----------------------------------------------------------
* When        CHG.NUM  		Who            Why
*-----------------------------------------------------------
*　1.0		2013/11/18		liq   　     新規作成
*　2.0		2014/05/29		SunJiaYang	 GEA3_SECOND No.27:申込コメント・納品予定日を追加します
**/
public class ChangeApplyThingsVO implements Serializable {

	private static final long serialVersionUID = 1L;
	
	/** ユニークコード.<br>SEQ番号 */
	private int numSeq  = 0; 
	
	/** 申込シーケンス */
	private int ankMousiKomiSeq;
	
	/** 新規変更区分 */
	private String ankNewModifyFlg;
	
	/** 番号 */
	private int ankNum = 0;
	
	/** メ－カ－名 */
	private String knjMekaNm;

	/** 製造番号 */
	private String ankSeiZaoNum;
	
	/** 品番. */
	private String ankHinban;
	
	/** 商品名. */
	private String knjHinNam;
	
	/** 型式. */
	private String ankKata;
	
	/** 数量. */
	private int numSu = 0;
	
	/** 期間 */
	private int numKiKan = 0;
	
	/** 月額 */
	private int numGetGak = 0;
	
	/** 物件価額 */
	private int numBknGak = 0;
	
	/** 総額 */
	private int numSoGak = 0;
	
	/** 設置先区分 */
	private String ankSechikBn;
	
	/** 設置先郵便番号 */
	private String ankSechiZiPno;
	
	/** 設置先市区コード */
	private String ankSechiShiKuCd;
	
	/** 設置先住所市区以下 */
	private String knjSechijuSho;
	
	/** 設置先住所市区以下（カナ）*/
	private String knjSechiJuShoKana;
	
	/** 作成者ID */
	private String ankCreatorCd;
	
	/** 作成日 */
	private String createDate;
	
	/** 作成時刻 */
	private String createTime;

	//ADD BY SUNJIAYANG 2014/05/29 FOR GEA3_SECOND No.27:申込コメント・納品予定日を追加します START
	/** 納品予定日 */
	private String numNouDt = "";
	
	/** コメント */
	private String numBusCmt = "";
	
	/**
	 * @return numBusCmt
	 */
	public String getNumBusCmt() {
		return numBusCmt;
	}

	/**
	 * @param numBusCmt 設定する numBusCmt
	 */
	public void setNumBusCmt(String numBusCmt) {
		this.numBusCmt = numBusCmt;
	}

	/**
	 * @return numNouDt
	 */
	public String getNumNouDt() {
		return numNouDt;
	}

	/**
	 * @param numNouDt 設定する numNouDt
	 */
	public void setNumNouDt(String numNouDt) {
		this.numNouDt = numNouDt;
	}
	
	//ADD BY SUNJIAYANG 2014/05/29 FOR GEA3_SECOND No.27:申込コメント・納品予定日を追加します END
	
	public String getAnkCreatorCd() {
		return ankCreatorCd;
	}

	public void setAnkCreatorCd(String ankCreatorCd) {
		this.ankCreatorCd = ankCreatorCd;
	}

	public String getAnkHinban() {
		return ankHinban;
	}

	public void setAnkHinban(String ankHinban) {
		this.ankHinban = ankHinban;
	}

	public String getAnkKata() {
		return ankKata;
	}

	public void setAnkKata(String ankKata) {
		this.ankKata = ankKata;
	}

	public int getAnkMousiKomiSeq() {
		return ankMousiKomiSeq;
	}

	public void setAnkMousiKomiSeq(int ankMousiKomiSeq) {
		this.ankMousiKomiSeq = ankMousiKomiSeq;
	}

	public String getAnkNewModifyFlg() {
		return ankNewModifyFlg;
	}

	public void setAnkNewModifyFlg(String ankNewModifyFlg) {
		this.ankNewModifyFlg = ankNewModifyFlg;
	}

	public int getAnkNum() {
		return ankNum;
	}

	public void setAnkNum(int ankNum) {
		this.ankNum = ankNum;
	}

	public String getAnkSechikBn() {
		return ankSechikBn;
	}

	public void setAnkSechikBn(String ankSechikBn) {
		this.ankSechikBn = ankSechikBn;
	}

	public String getAnkSechiShiKuCd() {
		return ankSechiShiKuCd;
	}

	public void setAnkSechiShiKuCd(String ankSechiShiKuCd) {
		this.ankSechiShiKuCd = ankSechiShiKuCd;
	}

	public String getAnkSechiZiPno() {
		return ankSechiZiPno;
	}

	public void setAnkSechiZiPno(String ankSechiZiPno) {
		this.ankSechiZiPno = ankSechiZiPno;
	}

	public String getAnkSeiZaoNum() {
		return ankSeiZaoNum;
	}

	public void setAnkSeiZaoNum(String ankSeiZaoNum) {
		this.ankSeiZaoNum = ankSeiZaoNum;
	}

	public String getCreateDate() {
		return createDate;
	}

	public void setCreateDate(String createDate) {
		this.createDate = createDate;
	}

	public String getCreateTime() {
		return createTime;
	}

	public void setCreateTime(String createTime) {
		this.createTime = createTime;
	}

	public String getKnjHinNam() {
		return knjHinNam;
	}

	public void setKnjHinNam(String knjHinNam) {
		this.knjHinNam = knjHinNam;
	}

	public String getKnjMekaNm() {
		return knjMekaNm;
	}

	public void setKnjMekaNm(String knjMekaNm) {
		this.knjMekaNm = knjMekaNm;
	}

	public String getKnjSechijuSho() {
		return knjSechijuSho;
	}

	public void setKnjSechijuSho(String knjSechijuSho) {
		this.knjSechijuSho = knjSechijuSho;
	}

	public String getKnjSechiJuShoKana() {
		return knjSechiJuShoKana;
	}

	public void setKnjSechiJuShoKana(String knjSechiJuShoKana) {
		this.knjSechiJuShoKana = knjSechiJuShoKana;
	}

	public int getNumBknGak() {
		return numBknGak;
	}

	public void setNumBknGak(int numBknGak) {
		this.numBknGak = numBknGak;
	}

	public int getNumGetGak() {
		return numGetGak;
	}

	public void setNumGetGak(int numGetGak) {
		this.numGetGak = numGetGak;
	}

	public int getNumKiKan() {
		return numKiKan;
	}

	public void setNumKiKan(int numKiKan) {
		this.numKiKan = numKiKan;
	}

	public int getNumSoGak() {
		return numSoGak;
	}

	public void setNumSoGak(int numSoGak) {
		this.numSoGak = numSoGak;
	}

	public int getNumSu() {
		return numSu;
	}

	public void setNumSu(int numSu) {
		this.numSu = numSu;
	}

	public int getNumSeq() {
		return numSeq;
	}

	public void setNumSeq(int numSeq) {
		this.numSeq = numSeq;
	}
}
