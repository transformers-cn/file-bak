package jp.co.gesc.second.valueobject;

import java.io.Serializable;

import jp.co.gesc.base.util.StringUtil;

/**
*
* File Name: A009VO.java (支払予定実績照会(取扱店別)VO)
*　　　　 
* Created: 2008/7/22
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
*	1.0		2008/7/22		HeHaiQuan		新規作成
*	1.1		2008/9/10		Zheng Chengkun	修正
*	1.2		2013/6/25		SunJiaYang		S0130002 本店集計
**/
public class A009VO implements Serializable{
	/** ｽﾄｱ名(漢字) */
	private String knjStrnamN;
	/** ｽﾄｱ名(カナ) */
	private String knjStrnam;
	/** 法人呼称区分 */
	private String ankHokokbn;
	/** 法人呼称前後区分 */
	private String ankHokozgkbn;
	/** 銀行名(漢字) */
	private String knjGinnamN;
	/** 銀行支店名(漢字) */
	private String knjGinshinamN;
	/** 検索ｽﾄｱｺｰﾄﾞ */
	private String ankKStoreCd;
	/** 支払日 */
	private String ankShihaymd;
	/** 売上ｽﾄｱｺｰﾄﾞ */
	private String ankUStoreCd;
	/** サーバ更新日付 */
	private String ankSvKsnymd;
	/** 振込 */
	private String numFurikomi;
	//	 EDIT BY JiangYun 手形、支払券は画面で表示しないことになるので、外す 20100408 START  

	//	 EDIT BY JiangYun 手形、支払券は画面で表示しないことになるので、外す 20100408 END  
	/** 振込手数料 */
	private String numFuteryo;
	/** 合計金額 */
	private String numTtlkin;
	/** 本店等別支払 */
	private String numHShihagak;
	/** 銀行ｺｰﾄﾞ */
	private String ankGincd;
	/** 銀行支店ｺｰﾄﾞ */
	private String ankGinshicd;
	/** 預金種目ｺｰﾄﾞ */
	private String ankYoshu;
	/** 預金種目名 */
	private String ankYoshuname;
	/** 口座番号 */
	private String ankKozano;
	/** 口座名義人 */
	private String knjKozamnam;
	/** 契約件数 */
	private String numKeicnt;
	/** 差引残高 */
	private String numSshkZandaka;
	/** ｽﾄｱ負担 */
	private String numStrFutan;
	// EDIT BY JiangYun リベートで表示しないことになるので、外す 20100408 START  

	// EDIT BY JiangYun リベートで表示しないことになるので、外す 20100408 END
	/** お支払額 */
	private String numShihagak;
	/** 支払先ｺｰﾄﾞ */
	private String ankShihacd;
	/** ｽﾄｱ名(漢字) */
	private String ankgincd;
	
	private String ankShihacd2;
	
	private String knjStrnamN2;

	//PDF出力用
	/**郵便番号*/
	private String ankZipno;
	
	/**住所*/
	private String knjJushoN;
	
	/**営業所コード*/
	private String ankStreigcd;
	
	/**営業所電話番号*/
	private String ankTelno;
	
	/**営業所名称*/
	private String knjEignamn;
	
	//add by sunjiayang for S0130002 本店集計　2013/06/19 start
	/** フラグ(1:本店集計)　*/
	private String hotenFlag;
	/** 事業所名 */
	private String knjjiGyosyonamn;
	/** 契約番号 */
	private String ankKeino;
	/** 支払相殺区分*/   
	private String knjKeSdShu;
	/** 承認金額*/	
	private String numKeiYakukin;
	/** 支払額*/
	private String numShihagakLast;
	/** 物件名称漢字*/
	private String knjSainm;
	/** ユーザ名*/
	private String knjKeinam;
	/** ユーザ名 カナ*/
	private String knjKenkeinam;
	/** 承認番号*/
	private String knjBikou;

	public String getHotenFlag() {
		return hotenFlag;
	}

	public void setHotenFlag(String hotenFlag) {
		this.hotenFlag = hotenFlag;
	}
	
	public String getKnjjiGyosyonamn() {
		return knjjiGyosyonamn;
	}

	public void setKnjjiGyosyonamn(String knjjiGyosyonamn) {
		this.knjjiGyosyonamn = knjjiGyosyonamn;
	}

	public String getAnkKeino() {
		return ankKeino;
	}

	public void setAnkKeino(String ankKeino) {
		this.ankKeino = ankKeino;
	}

	public String getKnjKeSdShu() {
		return knjKeSdShu;
	}

	public void setKnjKeSdShu(String knjKeSdShu) {
		this.knjKeSdShu = knjKeSdShu;
	}

	public String getNumKeiYakukin() {
		return numKeiYakukin;
	}

	public void setNumKeiYakukin(String numKeiYakukin) {
		this.numKeiYakukin = numKeiYakukin;
	}

	public String getNumShihagakLast() {
		return numShihagakLast;
	}

	public void setNumShihagakLast(String numShihagakLast) {
		this.numShihagakLast = numShihagakLast;
	}

	public String getKnjSainm() {
		return knjSainm;
	}

	public void setKnjSainm(String knjSainm) {
		this.knjSainm = knjSainm;
	}

	public String getKnjKeinam() {
		return knjKeinam;
	}

	public void setKnjKeinam(String knjKeinam) {
		this.knjKeinam = knjKeinam;
	}

	public String getKnjKenkeinam() {
		return knjKenkeinam;
	}

	public void setKnjKenkeinam(String knjKenkeinam) {
		this.knjKenkeinam = knjKenkeinam;
	}

	public String getKnjBikou() {
		return knjBikou;
	}

	public void setKnjBikou(String knjBikou) {
		this.knjBikou = knjBikou;
	}
	//add by sunjiayang for S0130002 本店集計　2013/06/19 end
	
	public String getAnkTelno() {
		return StringUtil.nullToBlank(ankTelno);
	}

	public void setAnkTelno(String ankTelno) {
		this.ankTelno = ankTelno;
	}

	public String getKnjEignamn() {
		return StringUtil.nullToBlank(knjEignamn);
	}

	public void setKnjEignamn(String knjEignamn) {
		this.knjEignamn = knjEignamn;
	}

	public String getAnkGincd() {
		return StringUtil.nullToBlank(ankGincd);
	}

	public void setAnkGincd(String ankGincd) {
		this.ankGincd = ankGincd;
	}

	public String getAnkGinshicd() {
		return StringUtil.nullToBlank(ankGinshicd);
	}

	public void setAnkGinshicd(String ankGinshicd) {
		this.ankGinshicd = ankGinshicd;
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

	public String getAnkKozano() {
		return StringUtil.nullToBlank(ankKozano);
	}

	public void setAnkKozano(String ankKozano) {
		this.ankKozano = ankKozano;
	}

	public String getAnkKStoreCd() {
		return StringUtil.nullToBlank(ankKStoreCd);
	}

	public void setAnkKStoreCd(String ankKStoreCd) {
		this.ankKStoreCd = ankKStoreCd;
	}

	public String getAnkShihacd() {
		return StringUtil.nullToBlank(ankShihacd);
	}

	public void setAnkShihacd(String ankShihacd) {
		this.ankShihacd = ankShihacd;
	}

	public String getAnkShihaymd() {
		return StringUtil.nullToBlank(ankShihaymd);
	}

	public void setAnkShihaymd(String ankShihaymd) {
		this.ankShihaymd = ankShihaymd;
	}

	public String getAnkSvKsnymd() {
		return StringUtil.nullToBlank(ankSvKsnymd);
	}

	public void setAnkSvKsnymd(String ankSvKsnymd) {
		this.ankSvKsnymd = ankSvKsnymd;
	}

	public String getAnkUStoreCd() {
		return StringUtil.nullToBlank(ankUStoreCd);
	}

	public void setAnkUStoreCd(String ankUStoreCd) {
		this.ankUStoreCd = ankUStoreCd;
	}

	public String getAnkYoshu() {		
		return StringUtil.nullToBlank(ankYoshu);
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

	public String getKnjStrnam() {
		return StringUtil.nullToBlank(knjStrnam);
	}

	public void setKnjStrnam(String knjStrnam) {
		this.knjStrnam = knjStrnam;
	}

	public String getKnjStrnamN() {
		return StringUtil.nullToBlank(knjStrnamN);
	}

	public void setKnjStrnamN(String knjStrnamN) {
		this.knjStrnamN = knjStrnamN;
	}

	public String getNumFurikomi() {
		return StringUtil.nullToZero(numFurikomi);
	}

	public void setNumFurikomi(String numFurikomi) {
		this.numFurikomi = numFurikomi;
	}

	public String getNumFuteryo() {
		return StringUtil.nullToZero(numFuteryo);
	}

	public void setNumFuteryo(String numFuteryo) {
		this.numFuteryo = numFuteryo;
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
	// EDIT BY JiangYun リベートで表示しないことになるので、外す 20100408 START

	// EDIT BY JiangYun リベートで表示しないことになるので、外す 20100408 END
	public String getNumShihagak() {
		return StringUtil.nullToZero(numShihagak);
	}

	public void setNumShihagak(String numShihagak) {
		this.numShihagak = numShihagak;
	}
	//	 EDIT BY JiangYun 手形、支払券は画面で表示しないことになるので、外す 20100408 START  

	//	 EDIT BY JiangYun 手形、支払券は画面で表示しないことになるので、外す 20100408 END  
	public String getNumSshkZandaka() {
		return StringUtil.nullToZero(numSshkZandaka);
	}

	public void setNumSshkZandaka(String numSshkZandaka) {
		this.numSshkZandaka = numSshkZandaka;
	}

	public String getNumStrFutan() {
		return StringUtil.nullToZero(numStrFutan);
	}

	public void setNumStrFutan(String numStrFutan) {
		this.numStrFutan = numStrFutan;
	}
	//	 EDIT BY JiangYun 手形、支払券は画面で表示しないことになるので、外す 20100408 START 

	//	 EDIT BY JiangYun 手形、支払券は画面で表示しないことになるので、外す 20100408 END 
	public String getNumTtlkin() {
		return StringUtil.nullToZero(numTtlkin);
	}

	public void setNumTtlkin(String numTtlkin) {
		this.numTtlkin = numTtlkin;
	}

	public String getAnkgincd() {
		return StringUtil.nullToBlank(ankgincd);
	}

	public void setAnkgincd(String ankgincd) {
		this.ankgincd = ankgincd;
	}

	/**
	 * @return the ankZipno
	 */
	public String getAnkZipno() {
		return StringUtil.nullToBlank(ankZipno);
	}

	/**
	 * @param ankZipno the ankZipno to set
	 */
	public void setAnkZipno(String ankZipno) {
		this.ankZipno = ankZipno;
	}

	/**
	 * @return the knjJushoN
	 */
	public String getKnjJushoN() {
		return StringUtil.nullToBlank(knjJushoN);
	}

	/**
	 * @param knjJushoN the knjJushoN to set
	 */
	public void setKnjJushoN(String knjJushoN) {
		this.knjJushoN = knjJushoN;
	}

	/**
	 * @return the ankStreigcd
	 */
	public String getAnkStreigcd() {
		return StringUtil.nullToBlank(ankStreigcd);
	}

	/**
	 * @param ankStreigcd the ankStreigcd to set
	 */
	public void setAnkStreigcd(String ankStreigcd) {
		this.ankStreigcd = ankStreigcd;
	}

	/**
	 * @return ankYoshuname
	 */
	public String getAnkYoshuname() {
		return StringUtil.nullToBlank(ankYoshuname);
	}

	/**
	 * @param ankYoshuname
	 */
	public void setAnkYoshuname(String ankYoshuname) {
		this.ankYoshuname = ankYoshuname;
	}

	public String getKnjStrnamN2() {
		return StringUtil.nullToBlank(knjStrnamN2);
	}

	public void setKnjStrnamN2(String knjStrnamN2) {
		this.knjStrnamN2 = knjStrnamN2;
	}

	public String getAnkShihacd2() {
		return StringUtil.nullToBlank(ankShihacd2);
	}

	public void setAnkShihacd2(String ankShihacd2) {
		this.ankShihacd2 = ankShihacd2;
	}

}
