//Classification: GE Confidential
package jp.co.gesc.second.valueobject;

import java.io.Serializable;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

/**
*
* File Name: GetDataFromOtsukaVo.java (大塚側からデータを取得)
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2013/03/12		Pang DeYong		新規作成
*	2.0		2013/06/07		Jiangmq			SBK:0009900023 既存申込チェック
**/
public class GetDataFromOtsukaVo implements Serializable {
	
	/** フラグ*/
	private boolean checkFlg = true;
	
	/** シーケンス */
	private int numseq;

	/** 調査依頼管理№ */
	private String iraino;

	/** 初回依頼管理№ */
	private String lastiraino;

	/** 変更区分(1新規２変更) */
	private String henkousn;

	/** 店課コード */
	private String venddeptcd;

	/** 店課名 */
	private String venddeptnm;

	/** SECONDストアコード */
	private String ankstrcd;

	/** SECONDストア名 */
	private String knjstrnamn;

	/** 担当者名（漢字 */
	private String vendtantonm;

	/** 担当者名（カナ */
	private String vendtantonmkn;

	/** 担当者TEL */
	private String vendtelno;

	/** 担当者FAX */
	private String vendfaxno;

	/** 契約区分(1リース ２割賦) */
	private String keiyakukbn;

	/** 購入額（物件価格） */
	private String vendamt;

	/** リース料（月額） */
	private String monlamt;

	/** 計算指定区分（1:リース料を提示/2:購入代金を提示） */
	private String calckbn;

	/** リース期間 */
	private String contmons;

	/** 物件種類 */
	private String bukkentype;

	/** 物件名 */
	private String bukkennm;

	/** SECOND品番1（ITO機種コード） */
	private String ankhinban1;

	/** SECOND品番2（ITO機種コード） */
	private String ankhinban2;

	/** SECOND商品名1 */
	private String knjhinnam1;

	/** SECOND商品名2 */
	private String knjhinnam2;

	/** 物件設置場所-郵便番号 */
	private String setchizipcd;

	/** 物件設置場所-市区町村以下名 */
	private String setchiaddrikanm;

	/** 物件設置場所-市区町村以下名（カナ） */
	private String setchiaddrikanmkn;

	/** 物件設置場所-市区コード */
	private String anksechishikucd;

	/** 連絡事項(貴社よりの連絡欄） */
	private String infovendor;

	/** 法人個人区分（１法人 ２個人） */
	private String hojinid;

	/** 法人格前後区分（１前 ２後） */
	private String maeatokbn;

	/** 契約先法人格 */
	private String houjinkaku;

	/** SECOND法人格 */
	private String secondhoujin;

	/** 契約先名（法人格除く） */
	private String chosanm;

	/** 契約先名（法人格除く・カナ） */
	private String chosanmkn;

	/** TDB企業番号 */
	private String kigyono;

	/** 郵便番号 */
	private String zipcd;

	/** 市区コード */
	private String shikucd;

	/** 市区町村以下名(都道府県と市区郡町村を含んでいます) DBに保存用*/
	private String addrikanm;
	
	/** 市区町村以下名(都道府県と市区郡町村を含んでいません) ESBへ送信用 */
	private String addrikanmForESB;

	/** 市区町村以下名（カナ）(都道府県と市区郡町村を含んでいます) DBに保存用 */
	private String addrikanmkn;
	
	/** 市区町村以下名（カナ）(都道府県と市区郡町村を含んでいません) ESBへ送信用 */
	private String addrikanmknForESB;

	/** 電話番号 */
	private String telno;

	/** 業種名 */
	private String gyoshunm;

	/** 業歴 */
	private String gyorekiyears;

	/** 設立年月 */
	private String setsuritsudt;

	/** 従業員数 */
	private String employee;

	/** OK時実行JavaScript */
	private String okjavascript;

	/** NG時実行JavaScript */
	private String ngjavascript;

	/** 調査依頼日付（Insertのシステム時間） */
	private String iraiymd;

	/** 調査依頼時刻（Insertのシステム時間） */
	private String iraihms;

	/** ＷＥＢ申込番号 */
	private String webmouno;

	/** ＷＥＢ申込日付 */
	private String webmouymd;

	/** ＷＥＢ申込時刻 */
	private String webmouhms;

	/** 整理番号 */
	private String seirino;

	/**エラーフラグ（1：マスタ等の問題・不備がある，2：ＥＳＢへ送信失敗）*/
	private String errorflg;
	
	/** 新しい変更区分1: 新規2: 変更 */
	private String iraiShinki;

	/**解約レベルアップサイン*/
	private String cancelcontsn;

	/**解約区分*/
	private String cancelcontkbn;

	/**解約予定日*/
	private String cancelcontdt;

	/**解約情報１*/
	private String cancelinfo1;

	/**解約情報２*/
	private String cancelinfo2;

	/**解約情報３*/
	private String cancelinfo3;

	/**解約情報４*/
	private String cancelinfo4;

	/**解約情報５*/
	private String cancelinfo5;

	/**解約情報６*/
	private String cancelinfo6;

	/**解約情報７*/
	private String cancelinfo7;
	
	/**ESB送信フラグ（0：未送信、1送信済）*/
	private String sendesbflg;
	
	//ADD 2013/06/07 Jiangmq SBK:0009900023 既存申込チェック Start
	/**電話番号（ハイフン抜き） ITO既存申込チェック用*/
	private String selectkey2;
	
	/**SECOND品番上3桁 ITO既存申込チェック用*/
	private String[] itomodel_cd;
	//ADD 2013/06/07 Jiangmq SBK:0009900023 既存申込チェック End

	public boolean isCheckFlg() {
		return checkFlg;
	}

	public int getNumseq() {
		return numseq;
	}

	public void setNumseq(int numseq) {
		this.numseq = numseq;
	}

	public String getIraino() {
		return iraino;
	}

	public void setIraino(String iraino) {
		this.iraino = iraino;
	
	}

	public String getLastiraino() {
		return lastiraino;
	}

	public void setLastiraino(String lastiraino) {
		this.lastiraino = lastiraino;
	}

	public String getHenkousn() {
		return henkousn;
	}

	public void setHenkousn(String henkousn) {
		this.henkousn = henkousn;
	}

	public String getVenddeptcd() {
		return venddeptcd;
	}

	public void setVenddeptcd(String venddeptcd) {
		this.venddeptcd = venddeptcd;
	}

	public String getVenddeptnm() {
		return venddeptnm;
	}

	public void setVenddeptnm(String venddeptnm) {
		this.venddeptnm = venddeptnm;
	}

	public String getAnkstrcd() {
		return ankstrcd;
	}

	public void setAnkstrcd(String ankstrcd) {
		this.ankstrcd = ankstrcd;
	}

	public String getKnjstrnamn() {
		return knjstrnamn;
	}

	public void setKnjstrnamn(String knjstrnamn) {
		this.knjstrnamn = knjstrnamn;
	}

	public String getVendtantonm() {
		return vendtantonm;
	}

	public void setVendtantonm(String vendtantonm) {
		this.vendtantonm = vendtantonm;
	}

	public String getVendtantonmkn() {
		return vendtantonmkn;
	}

	public void setVendtantonmkn(String vendtantonmkn) {
		this.vendtantonmkn = vendtantonmkn;
	}

	public String getVendtelno() {
		return vendtelno;
	}

	public void setVendtelno(String vendtelno) {
		this.vendtelno = vendtelno;
	}

	public String getKeiyakukbn() {
		return keiyakukbn;
	}

	public void setKeiyakukbn(String keiyakukbn) {
		this.keiyakukbn = keiyakukbn;
	}

	public String getVendfaxno() {
		return vendfaxno;
	}

	public void setVendfaxno(String vendfaxno) {
		this.vendfaxno = vendfaxno;
	}

	public String getVendamt() {
		return vendamt;
	}

	public void setVendamt(String vendamt) {
		this.vendamt = vendamt;
	}

	public String getMonlamt() {
		return monlamt;
	}

	public void setMonlamt(String monlamt) {
		this.monlamt = monlamt;
	}

	public String getCalckbn() {
		return calckbn;
	}

	public void setCalckbn(String calckbn) {
		this.calckbn = calckbn;
	}

	public String getContmons() {
		return contmons;
	}

	public void setContmons(String contmons) {
		this.contmons = contmons;
	}

	public String getBukkentype() {
		return bukkentype;
	}

	public void setBukkentype(String bukkentype) {
		this.bukkentype = bukkentype;
	}

	public String getBukkennm() {
		return bukkennm;
	}

	public void setBukkennm(String bukkennm) {
		this.bukkennm = bukkennm;
	}

	public String getAnkhinban1() {
		return ankhinban1;
	}

	public void setAnkhinban1(String ankhinban1) {
		this.ankhinban1 = ankhinban1;
	}

	public String getAnkhinban2() {
		return ankhinban2;
	}

	public void setAnkhinban2(String ankhinban2) {
		this.ankhinban2 = ankhinban2;
	}

	public String getKnjhinnam1() {
		return knjhinnam1;
	}

	public void setKnjhinnam1(String knjhinnam1) {
		this.knjhinnam1 = knjhinnam1;
	}

	public String getKnjhinnam2() {
		return knjhinnam2;
	}

	public void setKnjhinnam2(String knjhinnam2) {
		this.knjhinnam2 = knjhinnam2;
	}

	@Deprecated
	public String getAnksechishikucd() {
		anksechishikucd = "";
		return anksechishikucd;
	}

	@Deprecated
	public void setAnksechishikucd(String anksechishikucd) {
		this.anksechishikucd = anksechishikucd;
	}

	/**
	 * 都道府県漢字地名
	 * @param setchiaddrikanm
	 */
	public String getSetchiaddrikanm() {
		return setchiaddrikanm;
	}

	/**
	 * 都道府県漢字地名
	 * @param setchiaddrikanm
	 */
	public void setSetchiaddrikanm(String setchiaddrikanm) {
		this.setchiaddrikanm = setchiaddrikanm;
	}

	@Deprecated
	public String getSetchiaddrikanmkn() {
		setchiaddrikanmkn = "";
		return setchiaddrikanmkn;
	}

	@Deprecated
	public void setSetchiaddrikanmkn(String setchiaddrikanmkn) {
		this.setchiaddrikanmkn = setchiaddrikanmkn;
	}

	@Deprecated
	public String getSetchizipcd() {
		this.setchizipcd = "";
		return this.setchizipcd;
	}

	@Deprecated
	public void setSetchizipcd(String setchizipcd) {
		this.setchizipcd = setchizipcd;
	}

	public String getInfovendor() {
		return infovendor;
	}

	public void setInfovendor(String infovendor) {
		this.infovendor = infovendor;
	}

	public String getHojinid() {
		return hojinid;
	}

	public void setHojinid(String hojinid) {
		this.hojinid = hojinid;
	}

	public String getMaeatokbn() {
		return maeatokbn;
	}

	public void setMaeatokbn(String maeatokbn) {
		this.maeatokbn = maeatokbn;
	}

	public String getHoujinkaku() {
		return houjinkaku;
	}

	public void setHoujinkaku(String houjinkaku) {
		this.houjinkaku = houjinkaku;
	}

	public String getChosanm() {
		return chosanm;
	}

	public void setChosanm(String chosanm) {
		this.chosanm = chosanm;
	}

	public String getSecondhoujin() {
		return secondhoujin;
	}

	public void setSecondhoujin(String secondhoujin) {
		this.secondhoujin = secondhoujin;
	}

	public String getChosanmkn() {
		return chosanmkn;
	}

	public void setChosanmkn(String chosanmkn) {
		this.chosanmkn = chosanmkn;
	}

	public String getKigyono() {
		return kigyono;
	}

	public void setKigyono(String kigyono) {
		this.kigyono = kigyono;
	}

	public String getZipcd() {
		return zipcd;
	}

	public void setZipcd(String zipcd) {
		this.zipcd = zipcd;
	}

	public String getAddrikanm() {
		return addrikanm;
	}

	public void setAddrikanm(String addrikanm) {
		this.addrikanm = addrikanm;
	}

	public String getShikucd() {
		return shikucd;
	}

	public void setShikucd(String shikucd) {
		this.shikucd = shikucd;
	}

	public String getAddrikanmkn() {
		return addrikanmkn;
	}

	public void setAddrikanmkn(String addrikanmkn) {
		this.addrikanmkn = addrikanmkn;
	}

	public String getTelno() {
		return telno;
	}

	public void setTelno(String telno) {
		this.telno = telno;
	}

	public String getGyoshunm() {
		return gyoshunm;
	}

	public void setGyoshunm(String gyoshunm) {
		this.gyoshunm = gyoshunm;
	}

	public String getGyorekiyears() {
		return gyorekiyears;
	}

	public void setGyorekiyears(String gyorekiyears) {
		this.gyorekiyears = gyorekiyears;
	}

	public String getSetsuritsudt() {
		return setsuritsudt;
	}

	public void setSetsuritsudt(String setsuritsudt) {
		this.setsuritsudt = setsuritsudt;
	}

	public String getEmployee() {
		return employee;
	}

	public void setEmployee(String employee) {
		this.employee = employee;
	}

	public String getNgjavascript() {
		return ngjavascript;
	}

	public void setNgjavascript(String ngjavascript) {
		this.ngjavascript = ngjavascript;
	}

	public String getOkjavascript() {
		return okjavascript;
	}

	public void setOkjavascript(String okjavascript) {
		this.okjavascript = okjavascript;
	}

	public String getErrorflg() {
		return errorflg;
	}

	public void setErrorflg(String errorflg) {
		this.errorflg = errorflg;
	}

	public String getIraihms() {
		return iraihms;
	}

	public void setIraihms(String iraihms) {
		this.iraihms = iraihms;
	}

	public String getIraiymd() {
		return iraiymd;
	}

	public void setIraiymd(String iraiymd) {
		this.iraiymd = iraiymd;
	}

	public String getSeirino() {
		return seirino;
	}

	public void setSeirino(String seirino) {
		this.seirino = seirino;
	}

	public String getWebmouhms() {
		return webmouhms;
	}

	public void setWebmouhms(String webmouhms) {
		this.webmouhms = webmouhms;
	}

	public String getWebmouno() {
		return webmouno;
	}

	public void setWebmouno(String webmouno) {
		this.webmouno = webmouno;
	}

	public String getWebmouymd() {
		return webmouymd;
	}

	public void setWebmouymd(String webmouymd) {
		this.webmouymd = webmouymd;
	}

	public String getIraiShinki() {
		return iraiShinki;
	}

	public void setIraiShinki(String iraiShinki) {
		this.iraiShinki = iraiShinki;
	}
	//ADD BY WANGSHUAI 20130326 FOR 与信依頼データＥＳＢ送信処理 START
	public String getCancelcontdt() {
		return cancelcontdt;
	}

	public void setCancelcontdt(String cancelcontdt) {
		this.cancelcontdt = cancelcontdt;
	}

	public String getCancelcontkbn() {
		return cancelcontkbn;
	}

	public void setCancelcontkbn(String cancelcontkbn) {
		this.cancelcontkbn = cancelcontkbn;
	}

	public String getCancelcontsn() {
		return cancelcontsn;
	}

	public void setCancelcontsn(String cancelcontsn) {
		this.cancelcontsn = cancelcontsn;
	}

	public String getCancelinfo1() {
		return cancelinfo1;
	}

	public void setCancelinfo1(String cancelinfo1) {
		this.cancelinfo1 = cancelinfo1;
	}

	public String getCancelinfo2() {
		return cancelinfo2;
	}

	public void setCancelinfo2(String cancelinfo2) {
		this.cancelinfo2 = cancelinfo2;
	}

	public String getCancelinfo3() {
		return cancelinfo3;
	}

	public void setCancelinfo3(String cancelinfo3) {
		this.cancelinfo3 = cancelinfo3;
	}

	public String getCancelinfo4() {
		return cancelinfo4;
	}

	public void setCancelinfo4(String cancelinfo4) {
		this.cancelinfo4 = cancelinfo4;
	}

	public String getCancelinfo5() {
		return cancelinfo5;
	}

	public void setCancelinfo5(String cancelinfo5) {
		this.cancelinfo5 = cancelinfo5;
	}

	public String getCancelinfo6() {
		return cancelinfo6;
	}

	public void setCancelinfo6(String cancelinfo6) {
		this.cancelinfo6 = cancelinfo6;
	}

	public String getCancelinfo7() {
		return cancelinfo7;
	}

	public void setCancelinfo7(String cancelinfo7) {
		this.cancelinfo7 = cancelinfo7;
	}

	public String getSendesbflg() {
		return sendesbflg;
	}

	public void setSendesbflg(String sendesbflg) {
		this.sendesbflg = sendesbflg;
	}
	//ADD BY WANGSHUAI 20130326 FOR 与信依頼データＥＳＢ送信処理 END

	public String getAddrikanmForESB() {
		return addrikanmForESB;
	}

	public void setAddrikanmForESB(String addrikanmForESB) {
		this.addrikanmForESB = addrikanmForESB;
	}

	public String getAddrikanmknForESB() {
		return addrikanmknForESB;
	}

	public void setAddrikanmknForESB(String addrikanmknForESB) {
		this.addrikanmknForESB = addrikanmknForESB;
	}
	//ADD 2013/06/07 Jiangmq SBK:0009900023 既存申込チェック Start
	public String getSelectkey2() {
		return selectkey2;
	}

	public void setSelectkey2(String selectkey2) {
		this.selectkey2 = selectkey2;
	}

	public String[] getItomodel_cd() {
		return itomodel_cd;
	}

	public void setItomodel_cd(String[] itomodel_cd) {
		this.itomodel_cd = itomodel_cd;
	}
	//ADD 2013/06/07 Jiangmq SBK:0009900023 既存申込チェック End
}