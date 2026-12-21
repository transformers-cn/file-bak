package jp.co.gesc.second.valueobject;

import java.io.Serializable;

import jp.co.gesc.base.util.StringUtil;
/**
*
* File Name: A010VO.java (支払予定実績照会(明細)VO)
*　　　　 
* Created: 2008/7/28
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
*	1.0		2008/7/28		HeHaiQuan		新規作成
*	1.1		2008/9/17		Zheng Chengkun	追加
**/
public class A010VO implements Serializable{
	/** 支払方法 */
	private String ankShiHoho;

	/** 契約番号 */
	private String ankKeino;

	/** 契約者名 */
	private String knjKeinam;

	/** 業務区分 */
	private String ankGyomuKbn;
	
	/** 制度 */
	private String seiDo;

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
	//	 EDIT BY JiangYun 満期日で表示しないことになるので、外す 20100408 START

	//	 EDIT BY JiangYun 満期日で表示しないことになるので、外す 20100408 END
	/** お支払額(円) */
	private String numShihagak;

	/** 他店等への支払 */
	private String numHShihagak;

	/** 備考 */
	private String knjBikou;

	/** 契約日 */
	private String ankKEIYAKYMD;

	/** 営業部 */
	private String ankUriEigyocd;

	/** 検索ストアコード */
	private String ankKStoreCd;

	/** 支払日 */
	private String ankShihaymd;

	/** 売上ストアコード */
	private String ankUStoreCd;

	/** ストア名（漢字） */
	private String knjStrnamN;
	
	// 2017/09/19 add by ShanYi for 大塚商会へ送る支払い明細の件 Start
	/** 本店ストアコード */
	private String ankHontenCd;
	// 2017/09/19 add by ShanYi for 大塚商会へ送る支払い明細の件 End

	/** 振込手数料 */
	private String numFuteryo;

	/** 銀行名（漢字） */
	private String knjGinnamN;

	/** 銀行支店名（漢字） */
	private String knjGinshinamN;

	/** 種目 */
	private String ankYoshu;

	/** 振込口座 */
	private String ankKozano;

	/** 口座名義人 */
	private String knjKozamnam;
	//	 EDIT BY JiangYun リベートで表示しないことになるので、外す 20100408 START

	//	 EDIT BY JiangYun リベートで表示しないことになるので、外す 20100408 END
	/** ストア負担(-) */
	private String numStrFutan;

	//	 EDIT BY JiangYun 制度変換を外し、直接にDBから取得する 20100408 START
	/** 決済データ種別（制度）*/         
	private String knjKeSdShu;
	//	 EDIT BY JiangYun 制度変換を外し、直接にDBから取得する 20100408 END
	/** 契約区分 */
	
	
	/** 支払方法(number) */
	private String ankShiHohoho;
	
	/**サーバ更新日付*/
	private String ankSvKsnymd;

	/**課税額 */
	
	
	/**課税非課税区分 */
	
	
	/**決済データ種別*/
	private String ankKesDshu;
	
	/**債権外名称*/
	private String ankSainm;
	
	/** 法人呼称区分 */
	private String ankHokokbn;
	
	/** 法人呼称前後区分 */
	private String ankHokozgkbn;

	/** 発行記事 */
	

	/** 汎用番号 */
	
	
	/** 振込 */
	private String numFurikomi;
	
	/** 合計金額 */
	private String numTtlkin;
	
	private String ankKeino2;
	
	/**屋号*/
	private String knjyago;
	
	/**契約者名表示区分*/
	private String ankkeinamkbn;
	
	/**法人個人区分*/
	private String ankkohokbn;
	
	/** 月額 */
	private String numGetgak;
	// EDIT BY JiangYun 手形、支払券は画面で表示しないことになるので、外す 20100408 START
	
	//	 EDIT BY JiangYun リベートで表示しないことになるので、外す 20100408 END
	public String getNumStrFutan() {
		return StringUtil.nullToZero(numStrFutan);
	}

	public void setNumStrFutan(String numStrFutan) {
		this.numStrFutan = numStrFutan;
	}

	public String getAnkGyomuKbn() {
		return StringUtil.nullToBlank(ankGyomuKbn);
	}

	public void setAnkGyomuKbn(String ankGyomuKbn) {
		this.ankGyomuKbn = ankGyomuKbn;
	}

	public String getAnkKeino() {
		return StringUtil.nullToBlank(ankKeino);
	}

	public void setAnkKeino(String ankKeino) {
		this.ankKeino = ankKeino;
	}

	public String getAnkKEIYAKYMD() {
		return StringUtil.nullToBlank(ankKEIYAKYMD);
	}

	public void setAnkKEIYAKYMD(String ankKEIYAKYMD) {
		this.ankKEIYAKYMD = ankKEIYAKYMD;
	}

	public String getKnjBikou() {
		return StringUtil.nullToBlank(knjBikou);
	}

	public void setKnjBikou(String knjBikou) {
		this.knjBikou = knjBikou;
	}

	public String getAnkShiHoho() {
		return StringUtil.nullToBlank(ankShiHoho);
	}

	public void setAnkShiHoho(String ankShiHoho) {
		this.ankShiHoho = ankShiHoho;
	}
	//	 EDIT BY JiangYun 満期日で表示しないことになるので、外す 20100408 START

	//	 EDIT BY JiangYun 満期日で表示しないことになるので、外す 20100408 END
	public String getAnkUriEigyocd() {
		return StringUtil.nullToBlank(ankUriEigyocd);
	}

	public void setAnkUriEigyocd(String ankUriEigyocd) {
		this.ankUriEigyocd = ankUriEigyocd;
	}

	public String getKnjHinnam() {
		return StringUtil.nullToBlank(knjHinnam);
	}

	public void setKnjHinnam(String knjHinnam) {
		this.knjHinnam = knjHinnam;
	}

	public String getKnjKeinam() {
		return StringUtil.nullToBlank(knjKeinam);
	}

	public void setKnjKeinam(String knjKeinam) {
		this.knjKeinam = knjKeinam;
	}

	public String getNumAtamakin() {
		return StringUtil.nullToZero(numAtamakin);
	}

	public void setNumAtamakin(String numAtamakin) {
		this.numAtamakin = numAtamakin;
	}

	public String getNumCreryo() {
		return StringUtil.nullToZero(numCreryo);
	}

	public void setNumCreryo(String numCreryo) {
		this.numCreryo = numCreryo;
	}

	public String getNumHShihagak() {
		return StringUtil.nullToZero(numHShihagak);
	}

	public void setNumHShihagak(String numHShihagak) {
		this.numHShihagak = numHShihagak;
	}

	public String getNumKeicnt() {
		return StringUtil.nullToZero(numKeicnt);
	}

	public void setNumKeicnt(String numKeicnt) {
		this.numKeicnt = numKeicnt;
	}

	public String getNumKEIYAKUKIN() {
		return StringUtil.nullToZero(numKEIYAKUKIN);
	}

	public void setNumKEIYAKUKIN(String numKEIYAKUKIN) {
		this.numKEIYAKUKIN = numKEIYAKUKIN;
	}

	public String getNumShihagak() {
		return StringUtil.nullToZero(numShihagak);
	}

	public void setNumShihagak(String numShihagak) {
		this.numShihagak = numShihagak;
	}

	public String getNumSshkZandaka() {
		return StringUtil.nullToZero(numSshkZandaka);
	}

	public void setNumSshkZandaka(String numSshkZandaka) {
		this.numSshkZandaka = numSshkZandaka;
	}

	public String getAnkKStoreCd() {
		return StringUtil.nullToBlank(ankKStoreCd);
	}

	public void setAnkKStoreCd(String ankKStoreCd) {
		this.ankKStoreCd = ankKStoreCd;
	}

	public String getAnkShihaymd() {
		return StringUtil.nullToBlank(ankShihaymd);
	}

	public void setAnkShihaymd(String ankShihaymd) {
		this.ankShihaymd = ankShihaymd;
	}

	public String getAnkUStoreCd() {
		return StringUtil.nullToBlank(ankUStoreCd);
	}

	public void setAnkUStoreCd(String ankUStoreCd) {
		this.ankUStoreCd = ankUStoreCd;
	}

	public String getAnkKozano() {
		return StringUtil.nullToBlank(ankKozano);
	}

	public void setAnkKozano(String ankKozano) {
		this.ankKozano = ankKozano;
	}

	public String getAnkYoshu() {
		if ("1".equals(ankYoshu)){
			ankYoshu ="普通";
		}else if ("2".equals(ankYoshu)) {
			ankYoshu ="当座";
		} else{
			ankYoshu ="その他";
		}
		
		return ankYoshu;
	}

	public void setAnkYoshu(String ankYoshu) {
		this.ankYoshu = ankYoshu;
	}

	public String getKnjGinnamN() {
		return StringUtil.nullToBlank(knjGinnamN);
	}

	public void setKnjGinnamN(String knjGinnamN) {
		this.knjGinnamN = knjGinnamN;
	}

	public String getKnjGinshinamN() {
		return StringUtil.nullToBlank(knjGinshinamN);
	}

	public void setKnjGinshinamN(String knjGinshinamN) {
		this.knjGinshinamN = knjGinshinamN;
	}

	public String getKnjKozamnam() {
		return StringUtil.nullToBlank(knjKozamnam);
	}

	public void setKnjKozamnam(String knjKozamnam) {
		this.knjKozamnam = knjKozamnam;
	}

	public String getKnjStrnamN() {
		return StringUtil.nullToBlank(knjStrnamN);
	}

	public void setKnjStrnamN(String knjStrnamN) {
		this.knjStrnamN = knjStrnamN;
	}

	public String getNumFuteryo() {
		return StringUtil.nullToZero(numFuteryo);
	}

	public void setNumFuteryo(String numFuteryo) {
		this.numFuteryo = numFuteryo;
	}


	public String getAnkShiHohoho() {
		if ("1".equals(ankYoshu)){
			ankShiHohoho ="現金";
		}else if ("2".equals(ankYoshu)) {
			ankShiHohoho ="分割";
		} 		
		return ankShiHohoho;
	}

	public void setAnkShiHohoho(String ankShiHohoho) {
		this.ankShiHohoho = ankShiHohoho;
	}

	/**
	 * @return the ankSvKsnymd
	 */
	public String getAnkSvKsnymd() {
		return StringUtil.nullToBlank(ankSvKsnymd);
	}

	/**
	 * @param ankSvKsnymd the ankSvKsnymd to set
	 */
	public void setAnkSvKsnymd(String ankSvKsnymd) {
		this.ankSvKsnymd = ankSvKsnymd;
	}


	/**
	 * @return the ankKesDshu
	 */
	public String getAnkKesDshu() {
		return StringUtil.nullToBlank(ankKesDshu);
	}

	/**
	 * @param ankKesDshu the ankKesDshu to set
	 */
	public void setAnkKesDshu(String ankKesDshu) {
		this.ankKesDshu = ankKesDshu;
	}


	public String getSeiDo() {
		return StringUtil.nullToBlank(seiDo);
	}

	public void setSeiDo(String seiDo) {
		this.seiDo = seiDo;
	}


	public String getAnkHokokbn() {
		return StringUtil.nullToBlank(ankHokokbn);
	}

	public void setAnkHokokbn(String ankHokokbn) {
		this.ankHokokbn = ankHokokbn;
	}

	public String getAnkHokozgkbn() {
		return StringUtil.nullToBlank(ankHokozgkbn);
	}

	public void setAnkHokozgkbn(String ankHokozgkbn) {
		this.ankHokozgkbn = ankHokozgkbn;
	}



	public String getNumFurikomi() {
		return StringUtil.nullToZero(numFurikomi);
	}

	public void setNumFurikomi(String numFurikomi) {
		this.numFurikomi = numFurikomi;
	}

	public String getNumTtlkin() {
		return StringUtil.nullToZero(numTtlkin);
	}

	public void setNumTtlkin(String numTtlkin) {
		this.numTtlkin = numTtlkin;
	}

	public String getAnkKeino2() {
		return StringUtil.nullToBlank(ankKeino2);
	}

	public void setAnkKeino2(String ankKeino2) {
		this.ankKeino2 = ankKeino2;
	}

	public String getAnkSainm() {
		return StringUtil.nullToBlank(ankSainm);
	}

	public void setAnkSainm(String ankSainm) {
		this.ankSainm = ankSainm;
	}

	public String getKnjKeSdShu() {
		return StringUtil.nullToBlank(knjKeSdShu);
	}

	public void setKnjKeSdShu(String knjKeSdShu) {
		this.knjKeSdShu = knjKeSdShu;
	}
	
	public String getknjyago() {
		return StringUtil.nullToBlank(knjyago);
	}

	public void setknjyago(String knjyago) {
		this.knjyago = knjyago;
	}
	public String getankkeinamkbn() {
		return StringUtil.nullToBlank(ankkeinamkbn);
	}

	public void setankkeinamkbn(String ankkeinamkbn) {
		this.ankkeinamkbn = ankkeinamkbn;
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

	public String getAnkkohokbn() {
		return StringUtil.nullToBlank(ankkohokbn);
	}

	public void setAnkkohokbn(String ankkohokbn) {
		this.ankkohokbn = ankkohokbn;
	}

	// 2017/09/19 add by ShanYi for 大塚商会へ送る支払い明細の件 Start
	public String getAnkHontenCd() {
		return ankHontenCd;
	}

	public void setAnkHontenCd(String ankHontenCd) {
		this.ankHontenCd = ankHontenCd;
	}
	// 2017/09/19 add by ShanYi for 大塚商会へ送る支払い明細の件 End
}
