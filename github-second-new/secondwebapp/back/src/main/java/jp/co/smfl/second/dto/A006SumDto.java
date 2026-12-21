package jp.co.smfl.second.dto;

import java.io.Serializable;

/**
 * 概要： A006SumDto.java (契約内容照会物件DTO)
 * 作成者： wd807033
 * 作成日: 2026/10/15
 * 変更履歴： 
 *   2026/10/15 wd807033 新規作成
 * 
 */
public class A006SumDto implements Serializable {

	private static final long serialVersionUID = 1L;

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
	 * 事業所名
	 */
	private String knjjiGyosyonamn;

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

	/**
	 * @return ankAkeieigcd
	 */
	public String getAnkAkeieigcd() {
		return ankAkeieigcd;
	}

	/**
	 * @param ankAkeieigcd 設定する ankAkeieigcd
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
	 * @param ankAkeino 設定する ankAkeino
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
	 * @param ankbushucd 設定する ankbushucd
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
	 * @param ankGkbn 設定する ankGkbn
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
	 * @param ankKanym 設定する ankKanym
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
	 * @param ankkata 設定する ankkata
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
	 * @param ankKeieigcd 設定する ankKeieigcd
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
	 * @param ankKeinamkbn 設定する ankKeinamkbn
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
	 * @param ankKeino 設定する ankKeino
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
	 * @param ankKeiymd 設定する ankKeiymd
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
	 * @param ankKenno 設定する ankKenno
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
	 * @param ankKentelno 設定する ankKentelno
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
	 * @param ankKohokbn 設定する ankKohokbn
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
	 * @param ankKokno 設定する ankKokno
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
	 * @param ankMouym 設定する ankMouym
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
	 * @param ankMshu 設定する ankMshu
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
	 * @param ankSeino 設定する ankSeino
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
	 * @param ankseizaonum 設定する ankseizaonum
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
	 * @param ankShihabi 設定する ankShihabi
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
	 * @param ankStrcd 設定する ankStrcd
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
	 * @param ankSvksnymd 設定する ankSvksnymd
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
	 * @param ankTelno 設定する ankTelno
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
	 * @param ankZipno 設定する ankZipno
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
	 * @param closeFlg 設定する closeFlg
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
	 * @param knjbushukjnm 設定する knjbushukjnm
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
	 * @param knjHinnam 設定する knjHinnam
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
	 * @param knjJusho 設定する knjJusho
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
	 * @param knjKeinam 設定する knjKeinam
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
	 * @param knjKenkeinam 設定する knjKenkeinam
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
	 * @param knjmekanm 設定する knjmekanm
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
	 * @param knjSeido 設定する knjSeido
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
	 * @param knjYago 設定する knjYago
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
	 * @param numAtamakin 設定する numAtamakin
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
	 * @param numCreryo 設定する numCreryo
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
	 * @param numGetgak 設定する numGetgak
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
	 * @param numKeicnt 設定する numKeicnt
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
	 * @param numKeikin 設定する numKeikin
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
	 * @param numSashizan 設定する numSashizan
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
	 * @param numSotzango 設定する numSotzango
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
	 * @param numSotzanzen 設定する numSotzanzen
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
	 * @param numtaisuu 設定する numtaisuu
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
	 * @param sumCd 設定する sumCd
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
	 * @param taxkbn 設定する taxkbn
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
	 * @param knjsechijusho 設定する knjsechijusho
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

	/** 契約番号（統合前） */
	private String ankKeiOld;

	/** 顧客取引先番号 */
	private String cuspayNo;

	/** 顧客取引先部署番号 */
	private String cuspayDepNo;

	/** 保守契約区分（メンテ有無） */
	private String mfstcntckbnMntpre;

	/** 代理受領 */
	private String agencyrecv;

	/** 再リース回数 */
	private String numleasecnt;

	/** 販売店名 */
	private String dealernm;

	/** 供給先名１ */
	private String supplynm1;

	/** 供給先名2 */
	private String supplynm2;

	/**
	 * 契約番号（統合前）を取得する
	 */
	public String getAnkKeiOld() {
		return ankKeiOld;
	}

	/**
	 * 契約番号（統合前）をセットする
	 */
	public void setAnkKeiOld(String ankKeiOld) {
		this.ankKeiOld = ankKeiOld;
	}

	/**
	 * 顧客取引先番号を取得する
	 */
	public String getCuspayNo() {
		return cuspayNo;
	}

	/**
	 * 顧客取引先番号をセットする
	 */
	public void setCuspayNo(String cuspayNo) {
		this.cuspayNo = cuspayNo;
	}

	/**
	 * 顧客取引先部署番号を取得する
	 */
	public String getCuspayDepNo() {
		return cuspayDepNo;
	}

	/**
	 * 顧客取引先部署番号をセットする
	 */
	public void setCuspayDepNo(String cuspayDepNo) {
		this.cuspayDepNo = cuspayDepNo;
	}

	/**
	 * 保守契約区分（メンテ有無）を取得する
	 */
	public String getMfstcntckbnMntpre() {
		return mfstcntckbnMntpre;
	}

	/**
	 * 保守契約区分（メンテ有無）をセットする
	 */
	public void setMfstcntckbnMntpre(String mfstcntckbnMntpre) {
		this.mfstcntckbnMntpre = mfstcntckbnMntpre;
	}

	/**
	 * 代理受領を取得する
	 */
	public String getAgencyrecv() {
		return agencyrecv;
	}

	/**
	 * 代理受領をセットする
	 */
	public void setAgencyrecv(String agencyrecv) {
		this.agencyrecv = agencyrecv;
	}

	/**
	 * 再リース回数を取得する
	 */
	public String getNumleasecnt() {
		return numleasecnt;
	}

	/**
	 * 再リース回数をセットする
	 */
	public void setNumleasecnt(String numleasecnt) {
		this.numleasecnt = numleasecnt;
	}

	/**
	 * 販売店名を取得する
	 */
	public String getDealernm() {
		return dealernm;
	}

	/**
	 * 販売店名をセットする
	 */
	public void setDealernm(String dealernm) {
		this.dealernm = dealernm;
	}

	/**
	 * 供給先名１を取得する
	 */
	public String getSupplynm1() {
		return supplynm1;
	}

	/**
	 * 供給先名１をセットする
	 */
	public void setSupplynm1(String supplynm1) {
		this.supplynm1 = supplynm1;
	}

	/**
	 * 供給先名2を取得する
	 */
	public String getSupplynm2() {
		return supplynm2;
	}

	/**
	 * 供給先名2をセットする
	 */
	public void setSupplynm2(String supplynm2) {
		this.supplynm2 = supplynm2;
	}

	/**
	 * 残価
	 */
	private String ankzanka;

	/**
	 * 残価を取得する
	 */
	public String getAnkzanka() {
		return ankzanka;
	}

	/**
	 * 残価をセットする
	 */
	public void setAnkzanka(String ankzanka) {
		this.ankzanka = ankzanka;
	}

	/**
	 * daikin
	 */
	private String daikinFlag;

	/**
	 * daikin
	 */
	public String getDaikinFlag() {
		return daikinFlag;
	}

	/**
	 * daikin
	 */
	public void setDaikinFlag(String daikinFlag) {
		this.daikinFlag = daikinFlag;
	}

	/**
	 * サプライヤ本社コード
	 */
	private String ankSplhonhanCd;
	/**
	 * サプライヤ営業所コード
	 */
	private String ankSplbuegyCd;

	/**
	 * サプライヤ本社コード
	 */
	public String getAnkSplhonhanCd() {
		return ankSplhonhanCd;
	}

	/**
	 * サプライヤ本社コード
	 */
	public void setAnkSplhonhanCd(String ankSplhonhanCd) {
		this.ankSplhonhanCd = ankSplhonhanCd;
	}

	/**
	 * サプライヤ営業所コード
	 */
	public String getAnkSplbuegyCd() {
		return ankSplbuegyCd;
	}

	/**
	 * サプライヤ営業所コード
	 */
	public void setAnkSplbuegyCd(String ankSplbuegyCd) {
		this.ankSplbuegyCd = ankSplbuegyCd;
	}

	/** 様式番号 */
	private String yoshikiNo;

	/** 提携マス番号 */
	private String coopmsNo;

	/** 様式種類 */
	private String torihikisyuruikbn;

	/** 様式名称 */
	private String indYoshikiName;

	/**
	 * 様式番号を取得する
	 */
	public String getYoshikiNo() {
		return yoshikiNo;
	}

	/**
	 * 様式番号をセットする
	 */
	public void setYoshikiNo(String yoshikiNo) {
		this.yoshikiNo = yoshikiNo;
	}

	/**
	 * 提携マス番号を取得する
	 */
	public String getCoopmsNo() {
		return coopmsNo;
	}

	/**
	 * 提携マス番号をセットする
	 */
	public void setCoopmsNo(String coopmsNo) {
		this.coopmsNo = coopmsNo;
	}

	/**
	 * 様式種類を取得する
	 */
	public String getTorihikisyuruikbn() {
		return torihikisyuruikbn;
	}

	/**
	 * 様式種類をセットする
	 */
	public void setTorihikisyuruikbn(String torihikisyuruikbn) {
		this.torihikisyuruikbn = torihikisyuruikbn;
	}

	/**
	 * 様式名称を取得する
	 */
	public String getIndYoshikiName() {
		return indYoshikiName;
	}

	/**
	 * 様式名称をセットする
	 */
	public void setIndYoshikiName(String indYoshikiName) {
		this.indYoshikiName = indYoshikiName;
	}

	/** 保守契約区分（メンテ有無）表示 */
	private String mfstcntckbnMntpreNm;

	/** 代理受領表示 */
	private String agencyrecvNm;

	/**
	 * 保守契約区分（メンテ有無）表示を取得する
	 */
	public String getMfstcntckbnMntpreNm() {
		return mfstcntckbnMntpreNm;
	}

	/**
	 * 保守契約区分（メンテ有無）表示をセットする
	 */
	public void setMfstcntckbnMntpreNm(String mfstcntckbnMntpreNm) {
		this.mfstcntckbnMntpreNm = mfstcntckbnMntpreNm;
	}

	/**
	 * 代理受領表示を取得する
	 */
	public String getAgencyrecvNm() {
		return agencyrecvNm;
	}

	/**
	 * 代理受領表示をセットする
	 */
	public void setAgencyrecvNm(String agencyrecvNm) {
		this.agencyrecvNm = agencyrecvNm;
	}

	/** 検収日 */
	private String ankKenmd;

	public String getAnkKenmd() {
		return ankKenmd;
	}

	public void setAnkKenmd(String ankKenmd) {
		this.ankKenmd = ankKenmd;
	}

	/** 旧契約番号 */
	private String ankKeinoOld;

	public String getAnkKeinoOld() {
		return ankKeinoOld;
	}

	public void setAnkKeinoOld(String ankKeinoOld) {
		this.ankKeinoOld = ankKeinoOld;
	}

	/** SECOND取引種類区分 */
	private String sec_torihikisyuruikbn;

	public String getSec_torihikisyuruikbn() {
		return sec_torihikisyuruikbn;
	}

	public void setSec_torihikisyuruikbn(String sec_torihikisyuruikbn) {
		this.sec_torihikisyuruikbn = sec_torihikisyuruikbn;
	}

	/** サプライヤコード */
	private String supplierCd;

	/** サプライヤ名 */
	private String supplierName;

	/**
	 * @return the supplierCd
	 */
	public String getSupplierCd() {
		return supplierCd;
	}

	/**
	 * @param supplierCd the supplierCd to set
	 */
	public void setSupplierCd(String supplierCd) {
		this.supplierCd = supplierCd;
	}

	/**
	 * @return the supplierName
	 */
	public String getSupplierName() {
		return supplierName;
	}

	/**
	 * @param supplierName the supplierName to set
	 */
	public void setSupplierName(String supplierName) {
		this.supplierName = supplierName;
	}

	/** SECOND利用区分 */
	private String ankSecondRkbn;

	public String getAnkSecondRkbn() {
		return ankSecondRkbn;
	}

	public void setAnkSecondRkbn(String ankSecondRkbn) {
		this.ankSecondRkbn = ankSecondRkbn;
	}

	/* 電子契約区分表示名 */
	private String digitalcontractNm;
	/* 電子注文区分表示名 */
	private String digitalorderfileNm;
	/* 電子注文項目表示区分 */
	private String digitalorderfileShowFlag;
	/* 添付ファイル区分 */
	private String aplfileFlag;
	/* 電子注文書ID */
	private String digitalorderfileId;
	/* 電子注文日 */
	private String orderfileIssueDate;
	/* 電子注文金額 */
	private String orderfileAmount;
	/* 消費税 */
	private String sumItemPriceTax;
	/* 電子注文書ダウンロード区分 */
	private String orderfileDownloadFlag;

	/**
	 * @return the digitalcontractNm
	 */
	public String getDigitalcontractNm() {
		return digitalcontractNm;
	}

	/**
	 * @param digitalcontractNm the digitalcontractNm to set
	 */
	public void setDigitalcontractNm(String digitalcontractNm) {
		this.digitalcontractNm = digitalcontractNm;
	}

	/**
	 * @return the digitalorderfileNm
	 */
	public String getDigitalorderfileNm() {
		return digitalorderfileNm;
	}

	/**
	 * @param digitalorderfileNm the digitalorderfileNm to set
	 */
	public void setDigitalorderfileNm(String digitalorderfileNm) {
		this.digitalorderfileNm = digitalorderfileNm;
	}

	/**
	 * @return the digitalorderfileShowFlag
	 */
	public String getDigitalorderfileShowFlag() {
		return digitalorderfileShowFlag;
	}

	/**
	 * @param digitalorderfileShowFlag the digitalorderfileShowFlag to set
	 */
	public void setDigitalorderfileShowFlag(String digitalorderfileShowFlag) {
		this.digitalorderfileShowFlag = digitalorderfileShowFlag;
	}

	/**
	 * @return the aplfileFlag
	 */
	public String getAplfileFlag() {
		return aplfileFlag;
	}

	/**
	 * @param aplfileFlag the aplfileFlag to set
	 */
	public void setAplfileFlag(String aplfileFlag) {
		this.aplfileFlag = aplfileFlag;
	}

	/**
	 * @return the digitalorderfileId
	 */
	public String getDigitalorderfileId() {
		return digitalorderfileId;
	}

	/**
	 * @param digitalorderfileId the digitalorderfileId to set
	 */
	public void setDigitalorderfileId(String digitalorderfileId) {
		this.digitalorderfileId = digitalorderfileId;
	}

	/**
	 * @return the orderfileIssueDate
	 */
	public String getOrderfileIssueDate() {
		return orderfileIssueDate;
	}

	/**
	 * @param orderfileIssueDate the orderfileIssueDate to set
	 */
	public void setOrderfileIssueDate(String orderfileIssueDate) {
		this.orderfileIssueDate = orderfileIssueDate;
	}

	/**
	 * @return the orderfileAmount
	 */
	public String getOrderfileAmount() {
		return orderfileAmount;
	}

	/**
	 * @param orderfileAmount the orderfileAmount to set
	 */
	public void setOrderfileAmount(String orderfileAmount) {
		this.orderfileAmount = orderfileAmount;
	}

	public String getSumItemPriceTax() {
		return sumItemPriceTax;
	}

	public void setSumItemPriceTax(String sumItemPriceTax) {
		this.sumItemPriceTax = sumItemPriceTax;
	}

	/**
	 * @return the orderfileDownloadFlag
	 */
	public String getOrderfileDownloadFlag() {
		return orderfileDownloadFlag;
	}

	/**
	 * @param orderfileDownloadFlag the orderfileDownloadFlag to set
	 */
	public void setOrderfileDownloadFlag(String orderfileDownloadFlag) {
		this.orderfileDownloadFlag = orderfileDownloadFlag;
	}

	/** 「メンテナンス業務手数料」の表示有無(1：表示、0：非表示) */
	private String mf_showFlg;

	/** メンテナンス業務手数料（税抜） */
	private String mf_subtotal;

	/** 「手数料等」の表示有無(1：表示、0：非表示) */
	private String hdl_showFlg;

	/** 手数料（税抜） */
	private String hdl_subtotal;

	/** 「他請求」の表示有無(1：表示、0：非表示) */
	private String cxl_showFlg;

	/** 他請求・旧契約解約金（税抜） */
	private String cxl_subtotal;

	/** 申込区分 */
	private String moukei;

	public String getMf_showFlg() {
		return mf_showFlg;
	}

	public void setMf_showFlg(String mf_showFlg) {
		this.mf_showFlg = mf_showFlg;
	}

	public String getMf_subtotal() {
		return mf_subtotal;
	}

	public void setMf_subtotal(String mf_subtotal) {
		this.mf_subtotal = mf_subtotal;
	}

	public String getHdl_showFlg() {
		return hdl_showFlg;
	}

	public void setHdl_showFlg(String hdl_showFlg) {
		this.hdl_showFlg = hdl_showFlg;
	}

	public String getHdl_subtotal() {
		return hdl_subtotal;
	}

	public void setHdl_subtotal(String hdl_subtotal) {
		this.hdl_subtotal = hdl_subtotal;
	}

	public String getCxl_showFlg() {
		return cxl_showFlg;
	}

	public void setCxl_showFlg(String cxl_showFlg) {
		this.cxl_showFlg = cxl_showFlg;
	}

	public String getCxl_subtotal() {
		return cxl_subtotal;
	}

	public void setCxl_subtotal(String cxl_subtotal) {
		this.cxl_subtotal = cxl_subtotal;
	}

	public String getMoukei() {
		return moukei;
	}

	public void setMoukei(String moukei) {
		this.moukei = moukei;
	}

}
