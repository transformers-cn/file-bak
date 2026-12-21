package jp.co.gesc.second.valueobject;

import java.io.Serializable;

import jp.co.gesc.base.util.StringUtil;

/**
*
* File Name: A011VO.java (支払予定実績照会(決済口座変更)VO)
*　　　　 
* Created: 2008/7/31
* Original Author: HeHaiQuan(DHC)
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
*	1.0		2008/7/31		HeHaiQuan		新規作成
*	1.1		2011/03/23		HUDONG			支払明細変更
**/
public class A011VO implements Serializable{
	/** 方法 */
	private String ankBuShiHoho;
	/** 金額 */
	private String numShihagak;
	/** 金額2 */
	private String numShihagak2;
	
	// EDIT BY JiangYun 手形名義人は画面で表示しないことになるので、外す 20100408 START  

	// EDIT BY JiangYun 手形名義人は画面で表示しないことになるので、外す 20100408 END
	/** 手形名宛人 */
	private String knjKozaMNam;
	/** 銀行名称*/
	private String knjGinnamN;
	/** 銀行支店名称 */
	private String knjGinshinamN;
	
	// EDIT BY JiangYun 手形名期日は画面で表示しないことになるので、外す 20100408 START  

	// EDIT BY JiangYun 手形名期日は画面で表示しないことになるので、外す 20100408 END
	
	/** 種目 */
	private String ankYoshu;
	/** 口座No. */
	private String ankKozano;
	/** 支払方法(number) */
	private String ankShiHohoho;
	/** 支払方法 */
	private String ankShiHoho;
	/** 口座種別 */
	private String ankKozaSyubetu;	
	/** 契約番号 */
	private String ankKeino;
	/** 契約者名 */
	private String knjKeinam;
	/** 制度 */
	private String seiDo;
	/** 業務区分 */
	private String ankGyomuKbn;
	/**決済データ種別*/
	private String ankKesDshu;
	/**債権外名称*/
	private String ankSainm;
	/** 回数 */
	private String numKeicnt;
	/** 商品名 */
	private String knjHinnam;
	/** クレジット料(円) */
	private String numCreryo;
	/** 契約金額(円) */
	private String numKEIYAKUKIN;
	/** 頭金(円) */
	private String numAtamakin;
	/** 差引金額(円) */
	private String numSshkZandaka;
	/** 他店等への支払 */
	private String numHShihagak;
	/** 備考 */
	private String knjBikou;
	/** 契約日 */
	private String ankKEIYAKYMD;
	/** 営業部 */
	private String ankUriEigyocd;
	/** 月額 */
	private String numGetgak;
	
	// EDIT BY JiangYun リベートは画面で表示しないことになるので、外す 20100408 START
	
	// EDIT BY JiangYun リベートは画面で表示しないことになるので、外す 20100408 END

	// EDIT BY JiangYun 制度変換を外し、直接にDBから取得する 20100408 START
	/** 決済データ種別（制度）*/         
	private String knjKeSdShu;
	// EDIT BY JiangYun 制度変換を外し、直接にDBから取得する 20100408 END
	
	/** ストア負担(-) */
	private String numStrFutan;
	// EDIT BY JiangYun 契約区分を不要となる 20100408 START

	// EDIT BY JiangYun 契約区分を不要となる 20100408 END
	/** 検索ストアコード */
	private String ankKStoreCd;
	/** 支払日 */
	private String ankShihaymd;
	/** 売上ストアコード */
	private String ankUStoreCd;
	
	private String ankKeino2;
	
	/**契約者名表示区分*/
	private String ankkeinamkbn;
	
	/**法人個人区分*/
	private String ankkohokbn;
	
	/**屋号*/
	private String knjyago;

	
	public String getAnkKStoreCd() {
		return ankKStoreCd;
	}

	public void setAnkKStoreCd(String ankKStoreCd) {
		this.ankKStoreCd = ankKStoreCd;
	}

	public String getAnkShihaymd() {
		return ankShihaymd;
	}

	public void setAnkShihaymd(String ankShihaymd) {
		this.ankShihaymd = ankShihaymd;
	}

	public String getAnkUStoreCd() {
		return ankUStoreCd;
	}

	public void setAnkUStoreCd(String ankUStoreCd) {
		this.ankUStoreCd = ankUStoreCd;
	}

	public String getAnkBuShiHoho() {
		if ("1".equals(ankShiHoho)){
			ankBuShiHoho ="現金";
		}else if ("2".equals(ankShiHoho)) {
			ankBuShiHoho ="分割";
		} 		
		return ankBuShiHoho;
	}

	public void setAnkBuShiHoho(String ankBuShiHoho) {
		this.ankBuShiHoho = ankBuShiHoho;
	}

	public String getAnkKozano() {
		return ankKozano;
	}

	public void setAnkKozano(String ankKozano) {
		this.ankKozano = ankKozano;
	}

	// EDIT BY JiangYun 手形名期日は画面で表示しないことになるので、外す 20100408 START

	// EDIT BY JiangYun 手形名期日は画面で表示しないことになるので、外す 20100408 END
	public String getAnkYoshu() {
		if ("1".equals(ankKozaSyubetu)){
			ankYoshu ="普通";
		}else if ("2".equals(ankKozaSyubetu)) {
			ankYoshu ="当座";
		} 		
		return ankYoshu;
	}

	public void setAnkYoshu(String ankYoshu) {
		this.ankYoshu = ankYoshu;
	}

	public String getKnjGinnamN() {
		return knjGinnamN;
	}

	public void setKnjGinnamN(String knjGinnamN) {
		this.knjGinnamN = knjGinnamN;
	}

	public String getKnjGinshinamN() {
		return knjGinshinamN;
	}

	public void setKnjGinshinamN(String knjGinshinamN) {
		this.knjGinshinamN = knjGinshinamN;
	}

	public String getKnjKozaMNam() {
		return knjKozaMNam;
	}

	public void setKnjKozaMNam(String knjKozaMNam) {
		this.knjKozaMNam = knjKozaMNam;
	}

	// EDIT BY JiangYun 手形名義人は画面で表示しないことになるので、外す 20100408 START  

	// EDIT BY JiangYun 手形名義人は画面で表示しないことになるので、外す 20100408 END  
	public String getNumShihagak() {
		return numShihagak;
	}

	public void setNumShihagak(String numShihagak) {
		this.numShihagak = numShihagak;
	}

	public String getAnkGyomuKbn() {
		return ankGyomuKbn;
	}

	public void setAnkGyomuKbn(String ankGyomuKbn) {
		this.ankGyomuKbn = ankGyomuKbn;
	}

	public String getAnkKeino() {
		return ankKeino;
	}

	public void setAnkKeino(String ankKeino) {
		this.ankKeino = ankKeino;
	}

	public String getAnkKEIYAKYMD() {
		return ankKEIYAKYMD;
	}

	public void setAnkKEIYAKYMD(String ankKEIYAKYMD) {
		this.ankKEIYAKYMD = ankKEIYAKYMD;
	}
	//	 EDIT BY JiangYun 契約区分を不要となる 20100408 START

	//	 EDIT BY JiangYun 契約区分を不要となる 20100408 END	
	public String getAnkShiHoho() {
		return ankShiHoho;
	}

	public void setAnkShiHoho(String ankShiHoho) {
		this.ankShiHoho = ankShiHoho;
	}

	public String getAnkShiHohoho() {
		return ankShiHohoho;
	}

	public void setAnkShiHohoho(String ankShiHohoho) {
		this.ankShiHohoho = ankShiHohoho;
	}

	public String getAnkUriEigyocd() {
		return ankUriEigyocd;
	}

	public void setAnkUriEigyocd(String ankUriEigyocd) {
		this.ankUriEigyocd = ankUriEigyocd;
	}

	public String getKnjBikou() {
		return knjBikou;
	}

	public void setKnjBikou(String knjBikou) {
		this.knjBikou = knjBikou;
	}

	public String getKnjHinnam() {
		// 契約者名はNULLの場合、商品名も空白で表示
		if (StringUtil.isBlank(knjKeinam)) {
			return "";
		}
		return StringUtil.nullToBlank(knjHinnam);
	}

	public void setKnjHinnam(String knjHinnam) {
		this.knjHinnam = knjHinnam;
	}

	public String getKnjKeinam() {
		return knjKeinam;
	}

	public void setKnjKeinam(String knjKeinam) {
		this.knjKeinam = knjKeinam;
	}

	public String getNumAtamakin() {
		return numAtamakin;
	}

	public void setNumAtamakin(String numAtamakin) {
		this.numAtamakin = numAtamakin;
	}

	public String getNumCreryo() {
		return numCreryo;
	}

	public void setNumCreryo(String numCreryo) {
		this.numCreryo = numCreryo;
	}

	public String getNumHShihagak() {
		return numHShihagak;
	}

	public void setNumHShihagak(String numHShihagak) {
		this.numHShihagak = numHShihagak;
	}

	public String getNumKeicnt() {
		// 契約者名はNULLの場合、回数も空白で表示
		if (StringUtil.isBlank(knjKeinam)) {
			return "";
		}
		return StringUtil.nullToZero(numKeicnt);
	}

	public void setNumKeicnt(String numKeicnt) {
		this.numKeicnt = numKeicnt;
	}

	public String getNumKEIYAKUKIN() {
		return numKEIYAKUKIN;
	}

	public void setNumKEIYAKUKIN(String numKEIYAKUKIN) {
		this.numKEIYAKUKIN = numKEIYAKUKIN;
	}

	// EDIT BY JiangYun リベートは画面で表示しないことになるので、外す 20100408 START

	// EDIT BY JiangYun リベートは画面で表示しないことになるので、外す 20100408 END
	public String getNumSshkZandaka() {
		return numSshkZandaka;
	}

	public void setNumSshkZandaka(String numSshkZandaka) {
		this.numSshkZandaka = numSshkZandaka;
	}

	public String getNumStrFutan() {
		return numStrFutan;
	}

	public void setNumStrFutan(String numStrFutan) {
		this.numStrFutan = numStrFutan;
	}

	public String getSeiDo() {
		return seiDo;
	}

	public void setSeiDo(String seiDo) {
		this.seiDo = seiDo;
	}

	public String getAnkKesDshu() {
		return ankKesDshu;
	}

	public void setAnkKesDshu(String ankKesDshu) {
		this.ankKesDshu = ankKesDshu;
	}

	public String getNumShihagak2() {
		return numShihagak2;
	}

	public void setNumShihagak2(String numShihagak2) {
		this.numShihagak2 = numShihagak2;
	}

	public String getAnkKeino2() {
		return ankKeino2;
	}

	public void setAnkKeino2(String ankKeino2) {
		this.ankKeino2 = ankKeino2;
	}

	public String getAnkSainm() {
		return ankSainm;
	}

	public void setAnkSainm(String ankSainm) {
		this.ankSainm = ankSainm;
	}

	public String getKnjKeSdShu() {
		return knjKeSdShu;
	}

	public void setKnjKeSdShu(String knjKeSdShu) {
		this.knjKeSdShu = knjKeSdShu;
	}

	public String getAnkKozaSyubetu() {
		return ankKozaSyubetu;
	}

	public void setAnkKozaSyubetu(String ankKozaSyubetu) {
		this.ankKozaSyubetu = ankKozaSyubetu;
	}
	/**
	 * 月額の取得.
	 *
	 * @return String 月額
	 */
	public String getNumGetgak() {
		return numGetgak;
	}
	/**
	 * 月額の設定.
	 *
	 * @param 月額
	 */
	public void setNumGetgak(String numGetgak) {
		this.numGetgak = numGetgak;
	}

	public String getAnkkeinamkbn() {
		return StringUtil.nullToBlank(ankkeinamkbn);
	}

	public void setAnkkeinamkbn(String ankkeinamkbn) {
		this.ankkeinamkbn = ankkeinamkbn;
	}

	public String getAnkkohokbn() {
		return StringUtil.nullToBlank(ankkohokbn);
	}

	public void setAnkkohokbn(String ankkohokbn) {
		this.ankkohokbn = ankkohokbn;
	}

	public String getknjyago() {
		return StringUtil.nullToBlank(knjyago);
	}

	public void setknjyago(String knjyago) {
		this.knjyago = knjyago;
	}
}
