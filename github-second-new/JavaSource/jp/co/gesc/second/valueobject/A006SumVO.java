package jp.co.gesc.second.valueobject;

import java.io.Serializable;
import java.util.List;

import jp.co.gesc.base.util.StringUtil;

/**
*
* File Name: A006SumVO.java (契約内容照会物件VO)
*　　　　 
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		  2013/12/13	JiangHaoRan		新規作成
*	2.0		  2014/04/24	SunJiaYang		GEA3-SECOND No.6:契約照会のCSV出力
*	3.0		  2014/12/28	Jiangmq			本店集計UAT後対応 出力項目追加
**/
public class A006SumVO implements Serializable {

	/**
	 * 契約営業部コード
	 */
	private String ankKeieigcd;

	/**
	 * 契約番号
	 */
	private String ankKeino;

	/**
	 * 業務区分
	 */
	private String ankGkbn;

	/**
	 * 検収番号
	 */
	private String ankKenno;

	/**
	 * サーバ更新日付
	 */
	private String ankSvksnymd;

	/**
	 * ストアコード
	 */
	private String ankStrcd;

	/**
	 * マスタ種別
	 */
	private String ankMshu;

	/**
	 * 相手先契約営業部コード
	 */
	private String ankAkeieigcd;

	/**
	 * 相手先契約番号
	 */
	private String ankAkeino;

	/**
	 * 契約者名
	 */
	private String knjKeinam;

	/**
	 * 検索用契約者名
	 */
	private String knjKenkeinam;

	/**
	 * 郵便番号
	 */
	private String ankZipno;

	/**
	 * 住所
	 */
	private String knjJusho;

	/**
	 * 電話番号
	 */
	private String ankTelno;

	/**
	 * 屋号
	 */
	private String knjYago;

	/**
	 * 顧客番号
	 */
	private String ankKokno;

	/**
	 * 契約日
	 */
	private String ankKeiymd;

	/**
	 * 頭金
	 */
	private String numAtamakin;

	/**
	 * 差引残高
	 */
	private String numSashizan;

	/**
	 * クレジット料
	 */
	private String numCreryo;

	/**
	 * 契約金額
	 */
	private String numKeikin;

	/**
	 * 月額
	 */
	private String numGetgak;

	/**
	 * 契約回数
	 */
	private String numKeicnt;

	/**
	 * 支払日
	 */
	private String ankShihabi;

	/**
	 * 商品名
	 */
	private String knjHinnam;

	/**
	 * 制度
	 */
	private String knjSeido;

	/**
	 * 完了年月
	 */
	private String ankKanym;

	/**
	 * 想定残高（前）
	 */
	private String numSotzanzen;

	/**
	 * 想定残高（後）
	 */
	private String numSotzango;

	/**
	 * 検索用電話番号
	 */
	private String ankKentelno;

	/**
	 * 個人法人区分
	 */
	private String ankKohokbn;

	/**
	 * 契約者名表示区分
	 */
	private String ankKeinamkbn;

	/**
	 * 申込年月,注文番号前
	 */
	private String ankMouym;

	/**
	 * 整理番号,注文番号後
	 */
	private String ankSeino;

	/**
	 * 本社コード
	 */
	private String sumCd;

	/**
	 * 解約フラグ
	 */
	private String closeFlg;

	/**
	 * 税率区分
	 */
	private String taxkbn;

	/**
	 * 物件番号
	 */
	private String ankbushucd;

	/**
	 * 商品名
	 */
	private String knjbushukjnm;

	/**
	 * メーカー
	 */
	private String knjmekanm;

	/**
	 * 製造番号
	 */
	private String ankseizaonum;

	/**
	 * 型式
	 */
	private String ankkata;

	/**
	 * 台数
	 */
	private String numtaisuu;

	/**
	 * 物件設置先住所
	 */
	private String knjsechijusho;
	
	/** 
	 * ステータス(契約) 
	 */
	private String anksts_a;
	
	/** 
	 * ステータス(物件) 
	 */
	private String anksts_b;

	/**
	 *  事業所名
	 */
	private String knjjiGyosyonamn;
	
	// Add By Sunjiayang 2014/04/24 for GEA3-SECOND No.6:契約照会のCSV出力 Start
	/**
	 * 満了日
	 */
	private String ankmanriobi;
	/**
	 * 満了日指定
	 */
	private String manriobishitei;
	/**
	 * 更新したダミー日付
	 */
	private String anktblksnymd;
	// Add By Sunjiayang 2014/04/24 for GEA3-SECOND No.6:契約照会のCSV出力 End
	
	// Add By Jiangmq 2014/12/28 for 本店集計UAT後対応 出力項目追加 Start
	/**
	 * ストア名
	 */
	private String knjstrnamn;
	
	public String getKnjstrnamn() {
		return knjstrnamn;
	}

	public void setKnjstrnamn(String knjstrnamn) {
		this.knjstrnamn = knjstrnamn;
	}
	// Add By Jiangmq 2014/12/28 for 本店集計UAT後対応 出力項目追加 End
	/**
	 * @return ankAkeieigcd
	 */
	public String getAnkAkeieigcd() {
		return ankAkeieigcd;
	}

	/**
	 * @param ankAkeieigcd
	 *            設定する ankAkeieigcd
	 */
	public void setAnkAkeieigcd(String ankAkeieigcd) {
		this.ankAkeieigcd = ankAkeieigcd;
	}

	/**
	 * @return ankAkeino
	 */
	public String getAnkAkeino() {
		return ankAkeino;
	}

	/**
	 * @param ankAkeino
	 *            設定する ankAkeino
	 */
	public void setAnkAkeino(String ankAkeino) {
		this.ankAkeino = ankAkeino;
	}

	/**
	 * @return ankbushucd
	 */
	public String getAnkbushucd() {
		return ankbushucd;
	}

	/**
	 * @param ankbushucd
	 *            設定する ankbushucd
	 */
	public void setAnkbushucd(String ankbushucd) {
		this.ankbushucd = ankbushucd;
	}

	/**
	 * @return ankGkbn
	 */
	public String getAnkGkbn() {
		return ankGkbn;
	}

	/**
	 * @param ankGkbn
	 *            設定する ankGkbn
	 */
	public void setAnkGkbn(String ankGkbn) {
		this.ankGkbn = ankGkbn;
	}

	/**
	 * @return ankKanym
	 */
	public String getAnkKanym() {
		return ankKanym;
	}

	/**
	 * @param ankKanym
	 *            設定する ankKanym
	 */
	public void setAnkKanym(String ankKanym) {
		this.ankKanym = ankKanym;
	}

	/**
	 * @return ankkata
	 */
	public String getAnkkata() {
		return ankkata;
	}

	/**
	 * @param ankkata
	 *            設定する ankkata
	 */
	public void setAnkkata(String ankkata) {
		this.ankkata = ankkata;
	}

	/**
	 * @return ankKeieigcd
	 */
	public String getAnkKeieigcd() {
		return ankKeieigcd;
	}

	/**
	 * @param ankKeieigcd
	 *            設定する ankKeieigcd
	 */
	public void setAnkKeieigcd(String ankKeieigcd) {
		this.ankKeieigcd = ankKeieigcd;
	}

	/**
	 * @return ankKeinamkbn
	 */
	public String getAnkKeinamkbn() {
		return ankKeinamkbn;
	}

	/**
	 * @param ankKeinamkbn
	 *            設定する ankKeinamkbn
	 */
	public void setAnkKeinamkbn(String ankKeinamkbn) {
		this.ankKeinamkbn = ankKeinamkbn;
	}

	/**
	 * @return ankKeino
	 */
	public String getAnkKeino() {
		return ankKeino;
	}

	/**
	 * @param ankKeino
	 *            設定する ankKeino
	 */
	public void setAnkKeino(String ankKeino) {
		this.ankKeino = ankKeino;
	}

	/**
	 * @return ankKeiymd
	 */
	public String getAnkKeiymd() {
		return ankKeiymd;
	}

	/**
	 * @param ankKeiymd
	 *            設定する ankKeiymd
	 */
	public void setAnkKeiymd(String ankKeiymd) {
		this.ankKeiymd = ankKeiymd;
	}

	/**
	 * @return ankKenno
	 */
	public String getAnkKenno() {
		return ankKenno;
	}

	/**
	 * @param ankKenno
	 *            設定する ankKenno
	 */
	public void setAnkKenno(String ankKenno) {
		this.ankKenno = ankKenno;
	}

	/**
	 * @return ankKentelno
	 */
	public String getAnkKentelno() {
		return ankKentelno;
	}

	/**
	 * @param ankKentelno
	 *            設定する ankKentelno
	 */
	public void setAnkKentelno(String ankKentelno) {
		this.ankKentelno = ankKentelno;
	}

	/**
	 * @return ankKohokbn
	 */
	public String getAnkKohokbn() {
		return ankKohokbn;
	}

	/**
	 * @param ankKohokbn
	 *            設定する ankKohokbn
	 */
	public void setAnkKohokbn(String ankKohokbn) {
		this.ankKohokbn = ankKohokbn;
	}

	/**
	 * @return ankKokno
	 */
	public String getAnkKokno() {
		return ankKokno;
	}

	/**
	 * @param ankKokno
	 *            設定する ankKokno
	 */
	public void setAnkKokno(String ankKokno) {
		this.ankKokno = ankKokno;
	}

	/**
	 * @return ankMouym
	 */
	public String getAnkMouym() {
		return ankMouym;
	}

	/**
	 * @param ankMouym
	 *            設定する ankMouym
	 */
	public void setAnkMouym(String ankMouym) {
		this.ankMouym = ankMouym;
	}

	/**
	 * @return ankMshu
	 */
	public String getAnkMshu() {
		return ankMshu;
	}

	/**
	 * @param ankMshu
	 *            設定する ankMshu
	 */
	public void setAnkMshu(String ankMshu) {
		this.ankMshu = ankMshu;
	}

	/**
	 * @return ankSeino
	 */
	public String getAnkSeino() {
		return ankSeino;
	}

	/**
	 * @param ankSeino
	 *            設定する ankSeino
	 */
	public void setAnkSeino(String ankSeino) {
		this.ankSeino = ankSeino;
	}

	/**
	 * @return ankseizaonum
	 */
	public String getAnkseizaonum() {
		return ankseizaonum;
	}

	/**
	 * @param ankseizaonum
	 *            設定する ankseizaonum
	 */
	public void setAnkseizaonum(String ankseizaonum) {
		this.ankseizaonum = ankseizaonum;
	}

	/**
	 * @return ankShihabi
	 */
	public String getAnkShihabi() {
		return ankShihabi;
	}

	/**
	 * @param ankShihabi
	 *            設定する ankShihabi
	 */
	public void setAnkShihabi(String ankShihabi) {
		this.ankShihabi = ankShihabi;
	}

	/**
	 * @return ankStrcd
	 */
	public String getAnkStrcd() {
		return ankStrcd;
	}

	/**
	 * @param ankStrcd
	 *            設定する ankStrcd
	 */
	public void setAnkStrcd(String ankStrcd) {
		this.ankStrcd = ankStrcd;
	}

	/**
	 * @return ankSvksnymd
	 */
	public String getAnkSvksnymd() {
		return ankSvksnymd;
	}

	/**
	 * @param ankSvksnymd
	 *            設定する ankSvksnymd
	 */
	public void setAnkSvksnymd(String ankSvksnymd) {
		this.ankSvksnymd = ankSvksnymd;
	}

	/**
	 * @return ankTelno
	 */
	public String getAnkTelno() {
		return ankTelno;
	}

	/**
	 * @param ankTelno
	 *            設定する ankTelno
	 */
	public void setAnkTelno(String ankTelno) {
		this.ankTelno = ankTelno;
	}

	/**
	 * @return ankZipno
	 */
	public String getAnkZipno() {
		return ankZipno;
	}

	/**
	 * @param ankZipno
	 *            設定する ankZipno
	 */
	public void setAnkZipno(String ankZipno) {
		this.ankZipno = ankZipno;
	}

	/**
	 * @return closeFlg
	 */
	public String getCloseFlg() {
		return closeFlg;
	}

	/**
	 * @param closeFlg
	 *            設定する closeFlg
	 */
	public void setCloseFlg(String closeFlg) {
		this.closeFlg = closeFlg;
	}

	/**
	 * @return knjbushukjnm
	 */
	public String getKnjbushukjnm() {
		return knjbushukjnm;
	}

	/**
	 * @param knjbushukjnm
	 *            設定する knjbushukjnm
	 */
	public void setKnjbushukjnm(String knjbushukjnm) {
		this.knjbushukjnm = knjbushukjnm;
	}

	/**
	 * @return knjHinnam
	 */
	public String getKnjHinnam() {
		return knjHinnam;
	}

	/**
	 * @param knjHinnam
	 *            設定する knjHinnam
	 */
	public void setKnjHinnam(String knjHinnam) {
		this.knjHinnam = knjHinnam;
	}

	/**
	 * @return knjJusho
	 */
	public String getKnjJusho() {
		return knjJusho;
	}

	/**
	 * @param knjJusho
	 *            設定する knjJusho
	 */
	public void setKnjJusho(String knjJusho) {
		this.knjJusho = knjJusho;
	}

	/**
	 * @return knjKeinam
	 */
	public String getKnjKeinam() {
		return knjKeinam;
	}

	/**
	 * @param knjKeinam
	 *            設定する knjKeinam
	 */
	public void setKnjKeinam(String knjKeinam) {
		this.knjKeinam = knjKeinam;
	}

	/**
	 * @return knjKenkeinam
	 */
	public String getKnjKenkeinam() {
		return knjKenkeinam;
	}

	/**
	 * @param knjKenkeinam
	 *            設定する knjKenkeinam
	 */
	public void setKnjKenkeinam(String knjKenkeinam) {
		this.knjKenkeinam = knjKenkeinam;
	}

	/**
	 * @return knjmekanm
	 */
	public String getKnjmekanm() {
		return knjmekanm;
	}

	/**
	 * @param knjmekanm
	 *            設定する knjmekanm
	 */
	public void setKnjmekanm(String knjmekanm) {
		this.knjmekanm = knjmekanm;
	}

	/**
	 * @return knjSeido
	 */
	public String getKnjSeido() {
		return knjSeido;
	}

	/**
	 * @param knjSeido
	 *            設定する knjSeido
	 */
	public void setKnjSeido(String knjSeido) {
		this.knjSeido = knjSeido;
	}

	/**
	 * @return knjYago
	 */
	public String getKnjYago() {
		return knjYago;
	}

	/**
	 * @param knjYago
	 *            設定する knjYago
	 */
	public void setKnjYago(String knjYago) {
		this.knjYago = knjYago;
	}

	/**
	 * @return numAtamakin
	 */
	public String getNumAtamakin() {
		return numAtamakin;
	}

	/**
	 * @param numAtamakin
	 *            設定する numAtamakin
	 */
	public void setNumAtamakin(String numAtamakin) {
		this.numAtamakin = numAtamakin;
	}

	/**
	 * @return numCreryo
	 */
	public String getNumCreryo() {
		return numCreryo;
	}

	/**
	 * @param numCreryo
	 *            設定する numCreryo
	 */
	public void setNumCreryo(String numCreryo) {
		this.numCreryo = numCreryo;
	}

	/**
	 * @return numGetgak
	 */
	public String getNumGetgak() {
		return numGetgak;
	}

	/**
	 * @param numGetgak
	 *            設定する numGetgak
	 */
	public void setNumGetgak(String numGetgak) {
		this.numGetgak = numGetgak;
	}

	/**
	 * @return numKeicnt
	 */
	public String getNumKeicnt() {
		return numKeicnt;
	}

	/**
	 * @param numKeicnt
	 *            設定する numKeicnt
	 */
	public void setNumKeicnt(String numKeicnt) {
		this.numKeicnt = numKeicnt;
	}

	/**
	 * @return numKeikin
	 */
	public String getNumKeikin() {
		return numKeikin;
	}

	/**
	 * @param numKeikin
	 *            設定する numKeikin
	 */
	public void setNumKeikin(String numKeikin) {
		this.numKeikin = numKeikin;
	}

	/**
	 * @return numSashizan
	 */
	public String getNumSashizan() {
		return numSashizan;
	}

	/**
	 * @param numSashizan
	 *            設定する numSashizan
	 */
	public void setNumSashizan(String numSashizan) {
		this.numSashizan = numSashizan;
	}

	/**
	 * @return numSotzango
	 */
	public String getNumSotzango() {
		return numSotzango;
	}

	/**
	 * @param numSotzango
	 *            設定する numSotzango
	 */
	public void setNumSotzango(String numSotzango) {
		this.numSotzango = numSotzango;
	}

	/**
	 * @return numSotzanzen
	 */
	public String getNumSotzanzen() {
		return numSotzanzen;
	}

	/**
	 * @param numSotzanzen
	 *            設定する numSotzanzen
	 */
	public void setNumSotzanzen(String numSotzanzen) {
		this.numSotzanzen = numSotzanzen;
	}

	/**
	 * @return numtaisuu
	 */
	public String getNumtaisuu() {
		return numtaisuu;
	}

	/**
	 * @param numtaisuu
	 *            設定する numtaisuu
	 */
	public void setNumtaisuu(String numtaisuu) {
		this.numtaisuu = numtaisuu;
	}

	/**
	 * @return sumCd
	 */
	public String getSumCd() {
		return sumCd;
	}

	/**
	 * @param sumCd
	 *            設定する sumCd
	 */
	public void setSumCd(String sumCd) {
		this.sumCd = sumCd;
	}

	/**
	 * @return taxkbn
	 */
	public String getTaxkbn() {
		return taxkbn;
	}

	/**
	 * @param taxkbn
	 *            設定する taxkbn
	 */
	public void setTaxkbn(String taxkbn) {
		this.taxkbn = taxkbn;
	}

	/**
	 * @return knjsechijusho
	 */
	public String getKnjsechijusho() {
		return knjsechijusho;
	}

	/**
	 * @param knjsechijusho
	 *            設定する knjsechijusho
	 */
	public void setKnjsechijusho(String knjsechijusho) {
		this.knjsechijusho = knjsechijusho;
	}

	public String getAnksts_a() {
		return anksts_a;
	}

	public void setAnksts_a(String anksts_a) {
		this.anksts_a = anksts_a;
	}

	public String getAnksts_b() {
		return anksts_b;
	}

	public void setAnksts_b(String anksts_b) {
		this.anksts_b = anksts_b;
	}

	/**
	 * @return knjjiGyosyonamn
	 */
	public String getKnjjiGyosyonamn() {
		return knjjiGyosyonamn;
	}

	/**
	 * @param knjjiGyosyonamn 設定する knjjiGyosyonamn
	 */
	public void setKnjjiGyosyonamn(String knjjiGyosyonamn) {
		this.knjjiGyosyonamn = knjjiGyosyonamn;
	}

	// Add By Sunjiayang 2014/04/24 for GEA3-SECOND No.6:契約照会のCSV出力 Start
	/**
	 * @return ankmanriobi
	 */
	public String getAnkmanriobi() {
		return ankmanriobi;
	}

	/**
	 * @param ankmanriobi 設定する ankmanriobi
	 */
	public void setAnkmanriobi(String ankmanriobi) {
		this.ankmanriobi = ankmanriobi;
	}

	/**
	 * @return anktblksnymd
	 */
	public String getAnktblksnymd() {
		return anktblksnymd;
	}

	/**
	 * @param anktblksnymd 設定する anktblksnymd
	 */
	public void setAnktblksnymd(String anktblksnymd) {
		this.anktblksnymd = anktblksnymd;
	}

	/**
	 * @return manriobishitei
	 */
	public String getManriobishitei() {
		return manriobishitei;
	}

	/**
	 * @param manriobishitei 設定する manriobishitei
	 */
	public void setManriobishitei(String manriobishitei) {
		this.manriobishitei = manriobishitei;
	}
	// Add By Sunjiayang 2014/04/24 for GEA3-SECOND No.6:契約照会のCSV出力 End
}
