//Classification: GE Confidential
package jp.co.gesc.second.valueobject;

import java.io.Serializable;

/**
*
* File Name: A028VO02.java (ＷＥＢ申込(物件情報・条件入力)VO)
*　　　　 
* Created: 2008/7/18
* Original Author: TengXiaoJun(DHC)
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date: 2009/02/24 07:45:37 $
* Last Modify $Modtime: $
* $Workfile: $
* $Revision: 1.1 $
* $Author: dhconadmin $
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2008/7/18		TengXiaoJun		新規作成
*	2.0		2012/08/31		LIYUN			GEA_SECOND改善
**/
public class A028VO02 implements Serializable {
	//物件１ 
	/**商品区分*/
	private String hinKbn1 = "";
	/**商品名1（選択）*/
	private String hinNam1Cmb = "";
	/**商品名1*/
	private String hinNam1Inp = "";
	/**型式1*/
	private String kata1 = "";
	/**数量1*/
	private String su1 = "";
	
	//物件2 
	/**商品区分*/
	private String hinKbn2 = "";
	/**商品名2（選択）*/
	private String hinNam2Cmb = "";
	/**商品名2*/
	private String hinNam2Inp = "";
	/**型式2*/
	private String kata2 = "";
	/**数量2*/
	private String su2 = "";
	
	//物件3
	/**商品区分3*/
	private String hinKbn3 = "";
	/**商品名3（選択）*/
	private String hinNam3Cmb = "";
	/**商品名3*/
	private String hinNam3Inp = "";
	/**型式3*/
	private String kata3 = "";

	/**数量3*/
	private String su3 = "";
	
	/**設置先区分 (設置場所)*/
	private String sechiKbn = "";

	// ADD BY HUDONG 20100427 FOR ITO START
	/**設置先郵便番号*/
	private String sechizipNo = "";
	private String sechizipNo1 = "";
	private String sechizipNo2 = "";
	
	/**設置先市区コード*/
	private String sechishikucd = "";
	
	/**設置先住所*/
	private String sechiJuSho_N = "";
	private String sechiJuSho_N1 = "";
	private String sechiJuSho_N2 = "";
	private String sechiJuSho_N3 = "";
	
	/**設置先住所(フリカナ)*/
	private String sechiJuSho = "";
	private String sechiJuSho1 = "";
	private String sechiJuSho2 = "";
	private String sechiJuSho3 = "";	
	// ADD BY HUDONG 20100427 FOR ITO END	
	
	//「リース」を選択した場合
	/**リース期間 か 支払回数*/
	private String kiKan = "";

	/**月額リース料（税抜）*/
	private String ketTak = "";
	
	/**物件価格合計（税抜）*/
	private String knTak = "";
	
	//ADD BY LIYUN  2012/08/31 FOR GEA_SECOND改善--START
	/**物件価格合計金額選択*/
	private String priceRadio = "";
	
	/**物件価格合計金額選択radio値*/
	private String priceRadioValue = "";
	//ADD BY LIYUN  2012/08/31 FOR GEA_SECOND改善--END
	

	public String getHinKbn1() {
		return hinKbn1;
	}

	public void setHinKbn1(String hinKbn1) {
		this.hinKbn1 = hinKbn1;
	}

	public String getHinKbn2() {
		return hinKbn2;
	}

	public void setHinKbn2(String hinKbn2) {
		this.hinKbn2 = hinKbn2;
	}

	public String getHinKbn3() {
		return hinKbn3;
	}

	public void setHinKbn3(String hinKbn3) {
		this.hinKbn3 = hinKbn3;
	}

	public String getHinNam1Cmb() {
		return hinNam1Cmb;
	}

	public void setHinNam1Cmb(String hinNam1Cmb) {
		this.hinNam1Cmb = hinNam1Cmb;
	}

	public String getHinNam1Inp() {
		return hinNam1Inp;
	}

	public void setHinNam1Inp(String hinNam1Inp) {
		this.hinNam1Inp = hinNam1Inp;
	}

	public String getHinNam2Cmb() {
		return hinNam2Cmb;
	}

	public void setHinNam2Cmb(String hinNam2Cmb) {
		this.hinNam2Cmb = hinNam2Cmb;
	}

	public String getHinNam2Inp() {
		return hinNam2Inp;
	}

	public void setHinNam2Inp(String hinNam2Inp) {
		this.hinNam2Inp = hinNam2Inp;
	}

	public String getHinNam3Cmb() {
		return hinNam3Cmb;
	}

	public void setHinNam3Cmb(String hinNam3Cmb) {
		this.hinNam3Cmb = hinNam3Cmb;
	}

	public String getHinNam3Inp() {
		return hinNam3Inp;
	}

	public void setHinNam3Inp(String hinNam3Inp) {
		this.hinNam3Inp = hinNam3Inp;
	}

	public String getKata1() {
		return kata1;
	}

	public void setKata1(String kata1) {
		this.kata1 = kata1;
	}

	public String getKata2() {
		return kata2;
	}

	public void setKata2(String kata2) {
		this.kata2 = kata2;
	}

	public String getKata3() {
		return kata3;
	}

	public void setKata3(String kata3) {
		this.kata3 = kata3;
	}

	public String getKetTak() {
		return ketTak;
	}

	public void setKetTak(String ketTak) {
		this.ketTak = ketTak;
	}

	public String getKiKan() {
		return kiKan;
	}

	public void setKiKan(String kiKan) {
		this.kiKan = kiKan;
	}

	public String getKnTak() {
		return knTak;
	}

	public void setKnTak(String knTak) {
		this.knTak = knTak;
	}

	//ADD BY LIYUN  2012/08/31 FOR GEA_SECOND改善--START
	public String getPriceRadio() {
		return priceRadio;
	}

	public void setPriceRadio(String priceRadio) {
		this.priceRadio = priceRadio;
	}
	
	public String getPriceRadioValue() {
		return priceRadioValue;
	}

	public void setPriceRadioValue(String priceRadioValue) {
		this.priceRadioValue = priceRadioValue;
	}
	//ADD BY LIYUN  2012/08/31 FOR GEA_SECOND改善--END
	
	public String getSechiKbn() {
		return sechiKbn;
	}

	public void setSechiKbn(String sechiKbn) {
		this.sechiKbn = sechiKbn;
	}

	public String getSu1() {
		return su1;
	}

	public void setSu1(String su1) {
		this.su1 = su1;
	}

	public String getSu2() {
		return su2;
	}

	public void setSu2(String su2) {
		this.su2 = su2;
	}

	public String getSu3() {
		return su3;
	}

	public void setSu3(String su3) {
		this.su3 = su3;
	}

	// ADD BY HUDONG 20100427 FOR ITO START
	/**
	 * @return sechiJuSho
	 */
	public String getSechiJuSho() {
		return sechiJuSho;
	}

	/**
	 * @param sechiJuSho 設定する sechiJuSho
	 */
	public void setSechiJuSho(String sechiJuSho) {
		this.sechiJuSho = sechiJuSho;
	}

	/**
	 * @return sechiJuSho_N
	 */
	public String getSechiJuSho_N() {
		return sechiJuSho_N;
	}

	/**
	 * @param sechiJuSho_N 設定する sechiJuSho_N
	 */
	public void setSechiJuSho_N(String sechiJuSho_N) {
		this.sechiJuSho_N = sechiJuSho_N;
	}

	/**
	 * @return sechiJuSho_N1
	 */
	public String getSechiJuSho_N1() {
		return sechiJuSho_N1;
	}

	/**
	 * @param sechiJuSho_N1 設定する sechiJuSho_N1
	 */
	public void setSechiJuSho_N1(String sechiJuSho_N1) {
		this.sechiJuSho_N1 = sechiJuSho_N1;
	}

	/**
	 * @return sechiJuSho_N2
	 */
	public String getSechiJuSho_N2() {
		return sechiJuSho_N2;
	}

	/**
	 * @param sechiJuSho_N2 設定する sechiJuSho_N2
	 */
	public void setSechiJuSho_N2(String sechiJuSho_N2) {
		this.sechiJuSho_N2 = sechiJuSho_N2;
	}

	/**
	 * @return sechiJuSho_N3
	 */
	public String getSechiJuSho_N3() {
		return sechiJuSho_N3;
	}

	/**
	 * @param sechiJuSho_N3 設定する sechiJuSho_N3
	 */
	public void setSechiJuSho_N3(String sechiJuSho_N3) {
		this.sechiJuSho_N3 = sechiJuSho_N3;
	}

	/**
	 * @return sechiJuSho1
	 */
	public String getSechiJuSho1() {
		return sechiJuSho1;
	}

	/**
	 * @param sechiJuSho1 設定する sechiJuSho1
	 */
	public void setSechiJuSho1(String sechiJuSho1) {
		this.sechiJuSho1 = sechiJuSho1;
	}

	/**
	 * @return sechiJuSho2
	 */
	public String getSechiJuSho2() {
		return sechiJuSho2;
	}

	/**
	 * @param sechiJuSho2 設定する sechiJuSho2
	 */
	public void setSechiJuSho2(String sechiJuSho2) {
		this.sechiJuSho2 = sechiJuSho2;
	}

	/**
	 * @return sechiJuSho3
	 */
	public String getSechiJuSho3() {
		return sechiJuSho3;
	}

	/**
	 * @param sechiJuSho3 設定する sechiJuSho3
	 */
	public void setSechiJuSho3(String sechiJuSho3) {
		this.sechiJuSho3 = sechiJuSho3;
	}

	/**
	 * @return sechishikucd
	 */
	public String getSechishikucd() {
		return sechishikucd;
	}

	/**
	 * @param sechishikucd 設定する sechishikucd
	 */
	public void setSechishikucd(String sechishikucd) {
		this.sechishikucd = sechishikucd;
	}

	/**
	 * @return sechizipNo
	 */
	public String getSechizipNo() {
		return sechizipNo;
	}

	/**
	 * @param sechizipNo 設定する sechizipNo
	 */
	public void setSechizipNo(String sechizipNo) {
		this.sechizipNo = sechizipNo;
	}

	/**
	 * @return sechizipNo1
	 */
	public String getSechizipNo1() {
		return sechizipNo1;
	}

	/**
	 * @param sechizipNo1 設定する sechizipNo1
	 */
	public void setSechizipNo1(String sechizipNo1) {
		this.sechizipNo1 = sechizipNo1;
	}

	/**
	 * @return sechizipNo2
	 */
	public String getSechizipNo2() {
		return sechizipNo2;
	}

	/**
	 * @param sechizipNo2 設定する sechizipNo2
	 */
	public void setSechizipNo2(String sechizipNo2) {
		this.sechizipNo2 = sechizipNo2;
	}	
	
	// ADD BY HUDONG 20100427 FOR ITO END				
}