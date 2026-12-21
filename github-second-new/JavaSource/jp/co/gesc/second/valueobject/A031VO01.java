//Classification: GE Confidential
package jp.co.gesc.second.valueobject;

import java.io.Serializable;
import java.util.ArrayList;

/**
*
* File Name: A027VO02.java (ＷＥＢ申込(申込情報変更-物件)VO)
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
*	2.0		2014/4/10		Sunjiayang		GEA3_SECOND 新規登録時の物件の件数をMAX 5件に修正して、また設置先を追加します
**/
public class A031VO01 implements Serializable {

	private static final long serialVersionUID = 1L;

	/* 商品区分 */
	private String hinKbn;
	
	/* 商品区分名称 */
	private String hinKbnNm;

	/* 商品名コード */
	private String hinCd;

	/* 商品名 */
	private String hinNm;
	
	/* 自由入力 */
	private String freeInput;

	/* 数量 */
	private String hinNum;

	/* 型式[任意] */
	private String kata;

	/* メーカー[任意] */
	private String makerNm;

	/* 物件単価[任意] */
	private String price;

	/* 製造番号[任意] */
	private String manufacturingNo;

	/* 設置先区分 */
	private String sechiKbn;

	/* 設置先区分名称 */
	private String sechiKbnNm;
	
	/* 設置先郵便番号 */
	private String sechizipNo;
	
	/* 設置先郵便番号1(入力欄) */
	private String sechizipNo1;
	
	/* 設置先郵便番号2(入力欄) */
	private String sechizipNo2;

	/* 設置先市区コード */
	private String sechishikucd;

	/* 設置先住所市区以下（漢字） */
	private String sechiJuShoKanji;

	/* 設置先住所市区以下（詳細） */
	private String sechiJuShoDetail;
	
	/* 設置先住所市区以下（詳細）HIDDEN */
	private String sechiJuShoDetailHidden;
	
	/* 申込済の商品区分 */
	private String mousikomiSumiHinKbn;
	
	/* 申込済の商品名コード */
	private String mousikomiSumiHinCd;
	
	/* 申込済の商品名 */
	private String mousikomiSumiHinNm;
	
	/*申込済商品の耐用年数*/
	private String durableyears;
	
	// Add by sunjiayang for GEA3_SECOND 新規登録時の物件の件数をMAX 5件に修正して、また設置先を追加します 2014/04/10 Start
	/**物件削除用フラグ*/
	private String bukkenSakujyoHidden = "";
	
	/**
	 * @return bukkenSakujyoHidden
	 */
	public String getBukkenSakujyoHidden() {
		return bukkenSakujyoHidden;
	}

	/**
	 * @param bukkenSakujyoHidden 設定する bukkenSakujyoHidden
	 */
	public void setBukkenSakujyoHidden(String bukkenSakujyoHidden) {
		this.bukkenSakujyoHidden = bukkenSakujyoHidden;
	}
	// Add by sunjiayang for GEA3_SECOND 新規登録時の物件の件数をMAX 5件に修正して、また設置先を追加します 2014/04/10 End
	
	public String getHinCd() {
		return hinCd;
	}

	public void setHinCd(String hinCd) {
		this.hinCd = hinCd;
	}

	public String getHinKbn() {
		return hinKbn;
	}

	public void setHinKbn(String hinKbn) {
		this.hinKbn = hinKbn;
	}

	public String getHinNm() {
		return hinNm;
	}

	public void setHinNm(String hinNm) {
		this.hinNm = hinNm;
	}

	public String getHinNum() {
		return hinNum;
	}

	public void setHinNum(String hinNum) {
		this.hinNum = hinNum;
	}

	public String getKata() {
		return kata;
	}

	public void setKata(String kata) {
		this.kata = kata;
	}

	public String getMakerNm() {
		return makerNm;
	}

	public void setMakerNm(String makerNm) {
		this.makerNm = makerNm;
	}

	public String getManufacturingNo() {
		return manufacturingNo;
	}

	public void setManufacturingNo(String manufacturingNo) {
		this.manufacturingNo = manufacturingNo;
	}

	public String getPrice() {
		return price;
	}

	public void setPrice(String price) {
		this.price = price;
	}

	public String getSechiJuShoDetail() {
		return sechiJuShoDetail;
	}

	public void setSechiJuShoDetail(String sechiJuShoDetail) {
		this.sechiJuShoDetail = sechiJuShoDetail;
	}

	public String getSechiJuShoKanji() {
		return sechiJuShoKanji;
	}

	public void setSechiJuShoKanji(String sechiJuShoKanji) {
		this.sechiJuShoKanji = sechiJuShoKanji;
	}

	public String getSechiKbn() {
		return sechiKbn;
	}

	public void setSechiKbn(String sechiKbn) {
		this.sechiKbn = sechiKbn;
	}

	public String getSechishikucd() {
		return sechishikucd;
	}

	public void setSechishikucd(String sechishikucd) {
		this.sechishikucd = sechishikucd;
	}

	public String getSechizipNo() {
		return sechizipNo;
	}

	public void setSechizipNo(String sechizipNo) {
		this.sechizipNo = sechizipNo;
	}

	public String getMousikomiSumiHinCd() {
		return mousikomiSumiHinCd;
	}

	public void setMousikomiSumiHinCd(String mousikomiSumiHinCd) {
		this.mousikomiSumiHinCd = mousikomiSumiHinCd;
	}

	public String getMousikomiSumiHinKbn() {
		return mousikomiSumiHinKbn;
	}

	public void setMousikomiSumiHinKbn(String mousikomiSumiHinKbn) {
		this.mousikomiSumiHinKbn = mousikomiSumiHinKbn;
	}

	public String getMousikomiSumiHinNm() {
		return mousikomiSumiHinNm;
	}

	public void setMousikomiSumiHinNm(String mousikomiSumiHinNm) {
		this.mousikomiSumiHinNm = mousikomiSumiHinNm;
	}

	public String getHinKbnNm() {
		return hinKbnNm;
	}

	public void setHinKbnNm(String hinKbnNm) {
		this.hinKbnNm = hinKbnNm;
	}

	public String getSechiKbnNm() {
		return sechiKbnNm;
	}

	public void setSechiKbnNm(String sechiKbnNm) {
		this.sechiKbnNm = sechiKbnNm;
	}

	public String getSechizipNo1() {
		return sechizipNo1;
	}

	public void setSechizipNo1(String sechizipNo1) {
		this.sechizipNo1 = sechizipNo1;
	}

	public String getSechizipNo2() {
		return sechizipNo2;
	}

	public void setSechizipNo2(String sechizipNo2) {
		this.sechizipNo2 = sechizipNo2;
	}

	public String getFreeInput() {
		return freeInput;
	}

	public void setFreeInput(String freeInput) {
		this.freeInput = freeInput;
	}

	public String getSechiJuShoDetailHidden() {
		return sechiJuShoDetailHidden;
	}

	public void setSechiJuShoDetailHidden(String sechiJuShoDetailHidden) {
		this.sechiJuShoDetailHidden = sechiJuShoDetailHidden;
	}

	public String getDurableyears() {
		return durableyears;
	}

	public void setDurableyears(String durableyears) {
		this.durableyears = durableyears;
	}
	
}