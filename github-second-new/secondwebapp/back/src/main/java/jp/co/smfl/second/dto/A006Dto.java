package jp.co.smfl.second.dto;

import java.io.Serializable;
import java.util.List;

import jp.co.smfl.base.util.StringUtil;

/**
 * 概要： A006Dto.java (契約内容照会DTO)
 * 作成者： wd807033
 * 作成日: 2026/09/21
 * 変更履歴： 
 *   2026/09/21 wd807033 新規作成
 * 
 */
public class A006Dto implements Serializable {

	private static final long serialVersionUID = 1L;

	private String kiKan = "";
	/** 区分 */
	private String flag;
	/** 契約営業部コード */
	private String ankKeieigcd;
	/** 契約番号 */
	private String ankKeino;
	/** 契約番号 */
	private String ankKeino1;
	/** 業務区分 */
	private String ankGkbn;
	/** 検収番号 */
	private String ankKenno;
	/** サーバ更新日付 */
	private String ankSvksnymd;
	/** ストアコード */
	private String ankStrcd;
	/** マスタ種別 */
	private String ankMshu;
	/** 相手先契約営業部コード */
	private String ankAkeieigcd;
	/** 相手先契約番号 */
	private String ankAkeino;
	/** 契約者名 */
	private String knjKeinam;
	/** 検索用契約者名 */
	private String knjKenkeinam;
	/** 検索用契約者名カナ、個人変換後で検索 */
	private String knjKenkeinam_Kojin;
	/** 郵便番号 */
	private String ankZipno;
	/** 住所 */
	private String knjJusho;
	/** 電話番号 */
	private String ankTelno;
	/** 電話番号1 */
	private String ankTelno1;
	/** 電話番号2 */
	private String ankTelno2;
	/** 電話番号3 */
	private String ankTelno3;
	/** 屋号 */
	private String knjYago;
	/** 顧客番号 */
	private String ankKokno;
	/** 契約日 */
	private String ankKeiymd;
	/** 頭金 */
	private String numAtamakin;
	/** 差引残高 */
	private String numSashizan;
	/** クレジット料 */
	private String numCreryo;
	/** 契約金額 */
	private String numKeikin;
	/** 月額 */
	private String numGetgak;
	/** 契約回数 */
	private String numKeicnt;
	/** 支払日 */
	private String ankShihabi;
	/** 商品名 */
	private String knjHinnam;
	/** 制度 */
	private String knjSeido;
	/** 完了年月 */
	private String ankKanym;
	/** 想定残高（前） */
	private String numSotzanzen;
	/** 想定残高（後） */
	private String numSotzango;
	/** 想定残高（後）(DBへ取得後に編集しない) */
	private String numSotzangoDb;
	/** 検索用電話番号 */
	private String ankKentelno;
	/** 個人法人区分 */
	private String ankKohokbn;
	/** 契約者名表示区分 */
	private String ankKeinamkbn;
	/** 申込年月,注文番号前 */
	private String ankMouym;
	/** 整理番号,注文番号後 */
	private String ankSeino;

	/** 検索用現在年月 */
	private String nengetsu;
	/** 検索用前年月 */
	private String zennengetsu;
	/** 検索用ストアコード */
	private String storeCode;
	/** 検索用完了予定月 */
	private String kanryoNengetsu;
	/** 検索用契約者名 */
	private String kensakuKeiyakusyaName;
	/** 検索用都道府県 */
	private String knjTdkanji;
	/** 検索用市区郡町村 */
	private String knjSkkanji;
	/** 検索用注文番号 */
	private String ankTyumonNo;
	/** 検索用法人区分 */
	private String houjinKubun;
	/** テーブル更新日付 */
	private String ankTblksnymd;
	/** 備考 */
	private String biko;
	/** 検索用申込日西暦 */
	private String ankMouymSei;
	/** 検索用申込日和暦 */
	private String ankMouymWa;

	/** 本社コード */
	private String sumCd;
	// 月額/支払総額
	private String moneyAmt;

	/** ITO取引先コード */
	private String applicantNo;

	/** 外部申込担当者コード */
	private String gaibutantouCd;

	/** 検索用支店/営業所 */
	private String searchShiten;

	/** 事業所名 */
	private String knjjiGyosyonamn;

	/** 住所 */
	private String storeAddress;

	/** フラグ(1:本店集計) */
	private String hotenFlag;

	/** ステータス(契約) */
	private String anksts_a;
	private String constKnjbushukjnm;
	private String constAnkkata;

	public String getConstKnjbushukjnm() {
		return "．";
	}

	public String getConstAnkkata() {
		return "－";
	}

	/** 本店ストアコード */
	private String ankHontencd;
	/** ステータス(契約照会画面で検索条件) */
	private String contractState;

	public String getContractState() {
		return contractState;
	}

	public void setContractState(String contractState) {
		this.contractState = contractState;
	}

	/** ストア検索(契約照会画面で検索条件) */
	private String searchStoreCD;

	public String getSearchStoreCD() {
		return searchStoreCD;
	}

	public void setSearchStoreCD(String searchStoreCD) {
		this.searchStoreCD = searchStoreCD;
	}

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

	/** 完了年月(DBから値) */
	private String ankkanym_DB;

	public String getAnkkanym_DB() {
		return ankkanym_DB;
	}

	public void setAnkkanym_DB(String ankkanym_DB) {
		this.ankkanym_DB = ankkanym_DB;
	}

	// 賃借人（甲） 勤務先部署名カナ
	private String syakukinmuKana;
	// 見做し法人フラグ
	private String cropFlg;

	/**
	 * @return cropFlg
	 */
	public String getCropFlg() {
		return cropFlg;
	}

	/**
	 * @param cropFlg 設定する cropFlg
	 */
	public void setCropFlg(String cropFlg) {
		this.cropFlg = cropFlg;
	}

	private String CSVFlg;

	public String getCSVFlg() {
		return CSVFlg;
	}

	public void setCSVFlg(String flg) {
		CSVFlg = flg;
	}

	/**
	 * フラグの取得.
	 *
	 * @return String 事業所名
	 */
	public String getHotenFlag() {
		return hotenFlag;
	}

	/**
	 * フラグの取得.
	 *
	 * @return 事業所名
	 */
	public void setHotenFlag(String hotenFlag) {
		this.hotenFlag = hotenFlag;
	}

	/**
	 * 事業所名の取得.
	 *
	 * @return String 事業所名
	 */
	public String getKnjjiGyosyonamn() {
		return knjjiGyosyonamn;
	}

	/**
	 * 事業所名の取得.
	 *
	 * @return 事業所名
	 */
	public void setKnjjiGyosyonamn(String knjjiGyosyonamn) {
		this.knjjiGyosyonamn = knjjiGyosyonamn;
	}

	/**
	 * 住所の取得.
	 *
	 * @return String 住所
	 */
	public String getStoreAddress() {
		return storeAddress;
	}

	/**
	 * 住所の取得.
	 *
	 * @return 住所
	 */
	public void setStoreAddress(String storeAddress) {
		this.storeAddress = storeAddress;
	}

	/**
	 * 支店/営業所の検索
	 *
	 * @return String 検索用支店/営業所
	 */
	public String getSearchShiten() {
		return searchShiten;
	}

	/**
	 * 支店/営業所の検索
	 *
	 * @return 検索用支店/営業所
	 */
	public void setSearchShiten(String searchShiten) {
		this.searchShiten = searchShiten;
	}

	/** 物件一覧 */
	private List<A006SubDto> itemSub;

	/** 選択ボタンフラグ */
	private String selBtnFlg;

	/** 解約フラグ */
	private String closeFlg;

	/** 契約番号（引数） */
	private String ankKeino_p;

	/** 税率区分 */
	private String taxkbn;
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

	public String getKiKan() {
		return kiKan;
	}

	public void setKiKan(String kiKan) {
		this.kiKan = kiKan;
	}

	/**
	 * 相手先契約営業部コードの取得.
	 *
	 * @return String 相手先契約営業部コード
	 */
	public String getAnkAkeieigcd() {
		return ankAkeieigcd;
	}

	/**
	 * 相手先契約営業部コードの設定.
	 *
	 * @param 相手先契約営業部コード
	 */
	public void setAnkAkeieigcd(String ankAkeieigcd) {
		this.ankAkeieigcd = ankAkeieigcd;
	}

	/**
	 * 契約番号の取得.
	 *
	 * @return String 契約番号
	 */
	public String getAnkAkeino() {
		return ankAkeino;
	}

	/**
	 * 契約番号の設定.
	 *
	 * @param 契約番号
	 */
	public void setAnkAkeino(String ankAkeino) {
		this.ankAkeino = ankAkeino;
	}

	/**
	 * 業務区分の取得.
	 *
	 * @return String 業務区分
	 */
	public String getAnkGkbn() {
		return ankGkbn;
	}

	/**
	 * 業務区分の設定.
	 *
	 * @param 業務区分
	 */
	public void setAnkGkbn(String ankGkbn) {
		this.ankGkbn = ankGkbn;
	}

	/**
	 * 完了年月の取得.
	 *
	 * @return String 完了年月
	 */
	public String getAnkKanym() {
		return ankKanym;
	}

	/**
	 * 完了年月の設定.
	 *
	 * @param 完了年月
	 */
	public void setAnkKanym(String ankKanym) {
		this.ankKanym = ankKanym;
	}

	/**
	 * 契約営業部コードの取得.
	 *
	 * @return String 契約営業部コード
	 */
	public String getAnkKeieigcd() {
		return ankKeieigcd;
	}

	/**
	 * 契約営業部コードの設定.
	 *
	 * @param 契約営業部コード
	 */
	public void setAnkKeieigcd(String ankKeieigcd) {
		this.ankKeieigcd = ankKeieigcd;
	}

	/**
	 * 契約者名表示区分の取得.
	 *
	 * @return String 契約者名表示区分
	 */
	public String getAnkKeinamkbn() {
		return ankKeinamkbn;
	}

	/**
	 * 契約者名表示区分の設定.
	 *
	 * @param 契約者名表示区分
	 */
	public void setAnkKeinamkbn(String ankKeinamkbn) {
		this.ankKeinamkbn = ankKeinamkbn;
	}

	/**
	 * 申込年月,注文番号前の取得.
	 *
	 * @return String 注文番号前
	 */
	public String getAnkMouym() {
		return ankMouym;
	}

	/**
	 * 申込年月,注文番号前の設定.
	 *
	 * @param 注文番号前
	 */
	public void setAnkMouym(String ankMouym) {
		this.ankMouym = ankMouym;
	}

	/**
	 * 申込年月,注文番号後の取得.
	 *
	 * @return String 注文番号後
	 */
	public String getAnkSeino() {
		return ankSeino;
	}

	/**
	 * 申込年月,注文番号後の設定.
	 *
	 * @param 注文番号後
	 */
	public void setAnkSeino(String ankSeino) {
		this.ankSeino = ankSeino;
	}

	/**
	 * 契約番号の取得.
	 *
	 * @return String 契約番号
	 */
	public String getAnkKeino() {
		return ankKeino;
	}

	/**
	 * 契約番号の設定.
	 *
	 * @param 契約番号
	 */
	public void setAnkKeino(String ankKeino) {
		this.ankKeino = ankKeino;
	}

	/**
	 * 契約日の取得.
	 *
	 * @return String 契約日
	 */
	public String getAnkKeiymd() {
		return ankKeiymd;
	}

	/**
	 * 契約日の設定.
	 *
	 * @param 契約日
	 */
	public void setAnkKeiymd(String ankKeiymd) {
		this.ankKeiymd = ankKeiymd;
	}

	/**
	 * 検索用電話番号の取得.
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
	 * 個人法人区分の取得.
	 *
	 * @return String 個人法人区分
	 */
	public String getAnkKohokbn() {
		return ankKohokbn;
	}

	/**
	 * 個人法人区分の設定.
	 *
	 * @param 個人法人区分
	 */
	public void setAnkKohokbn(String ankKohokbn) {
		this.ankKohokbn = ankKohokbn;
	}

	/**
	 * 顧客番号の取得.
	 *
	 * @return String 顧客番号
	 */
	public String getAnkKokno() {
		if (StringUtil.isEmpty(ankKokno)) {
			return "";
		}
		return ankKokno;
	}

	/**
	 * 顧客番号の設定.
	 *
	 * @param 顧客番号
	 */
	public void setAnkKokno(String ankKokno) {
		this.ankKokno = ankKokno;
	}

	/**
	 * マスタ種別の取得.
	 *
	 * @return String マスタ種別
	 */
	public String getAnkMshu() {
		return ankMshu;
	}

	/**
	 * マスタ種別の設定.
	 *
	 * @param マスタ種別
	 */
	public void setAnkMshu(String ankMshu) {
		this.ankMshu = ankMshu;
	}

	/**
	 * 支払日の取得.
	 *
	 * @return String 支払日
	 */
	public String getAnkShihabi() {
		return ankShihabi;
	}

	/**
	 * 支払日の設定.
	 *
	 * @param 支払日
	 */
	public void setAnkShihabi(String ankShihabi) {
		this.ankShihabi = ankShihabi;
	}

	/**
	 * ストアコードの取得.
	 *
	 * @return String ストアコード
	 */
	public String getAnkStrcd() {
		return ankStrcd;
	}

	/**
	 * ストアコードの設定.
	 *
	 * @param ストアコード
	 */
	public void setAnkStrcd(String ankStrcd) {
		this.ankStrcd = ankStrcd;
	}

	/**
	 * サーバ更新日付の取得.
	 *
	 * @return String サーバ更新日付
	 */
	public String getAnkSvksnymd() {
		return ankSvksnymd;
	}

	/**
	 * サーバ更新日付の設定.
	 *
	 * @param サーバ更新日付
	 */
	public void setAnkSvksnymd(String ankSvksnymd) {
		this.ankSvksnymd = ankSvksnymd;
	}

	/**
	 * 電話番号の取得.
	 *
	 * @return String 電話番号
	 */
	public String getAnkTelno() {
		return ankTelno;
	}

	/**
	 * 電話番号の設定.
	 *
	 * @param 電話番号
	 */
	public void setAnkTelno(String ankTelno) {
		this.ankTelno = ankTelno;
	}

	/**
	 * 電話番号1の取得.
	 *
	 * @return String 電話番号1
	 */
	public String getAnkTelno1() {
		return ankTelno1;
	}

	/**
	 * 電話番号1の設定.
	 *
	 * @param 電話番号1
	 */
	public void setAnkTelno1(String ankTelno1) {
		this.ankTelno1 = ankTelno1;
	}

	/**
	 * 電話番号の取得.
	 *
	 * @return String 電話番号
	 */
	public String getAnkTelno2() {
		return ankTelno2;
	}

	/**
	 * 電話番号の設定.
	 *
	 * @param 電話番号
	 */
	public void setAnkTelno2(String ankTelno2) {
		this.ankTelno2 = ankTelno2;
	}

	/**
	 * 電話番号の取得.
	 *
	 * @return String 電話番号
	 */
	public String getAnkTelno3() {
		return ankTelno3;
	}

	/**
	 * 電話番号の設定.
	 *
	 * @param 電話番号
	 */
	public void setAnkTelno3(String ankTelno3) {
		this.ankTelno3 = ankTelno3;
	}

	/**
	 * 郵便番号の取得.
	 *
	 * @return String 郵便番号
	 */
	public String getAnkZipno() {
		return ankZipno;
	}

	/**
	 * 郵便番号の設定.
	 *
	 * @param 郵便番号
	 */
	public void setAnkZipno(String ankZipno) {
		this.ankZipno = ankZipno;
	}

	/**
	 * 商品名の取得.
	 *
	 * @return String 商品名
	 */
	public String getKnjHinnam() {
		return knjHinnam;
	}

	/**
	 * 商品名の設定.
	 *
	 * @param 商品名
	 */
	public void setKnjHinnam(String knjHinnam) {
		this.knjHinnam = knjHinnam;
	}

	/**
	 * 住所の取得.
	 *
	 * @return String 住所
	 */
	public String getKnjJusho() {
		return knjJusho;
	}

	/**
	 * 住所の設定.
	 *
	 * @param 住所
	 */
	public void setKnjJusho(String knjJusho) {
		this.knjJusho = knjJusho;
	}

	/**
	 * 契約者名の取得.
	 *
	 * @return String 契約者名
	 */
	public String getKnjKeinam() {
		return knjKeinam;
	}

	/**
	 * 契約者名の設定.
	 *
	 * @param 契約者名
	 */
	public void setKnjKeinam(String knjKeinam) {
		this.knjKeinam = knjKeinam;
	}

	/**
	 * 検索用契約者名の取得.
	 *
	 * @return String 検索用契約者名
	 */
	public String getKnjKenkeinam() {
		return knjKenkeinam;
	}

	/**
	 * 検索用契約者名の設定.
	 *
	 * @param 検索用契約者名
	 */
	public void setKnjKenkeinam(String knjKenkeinam) {
		this.knjKenkeinam = knjKenkeinam;
	}

	public String getKnjKenkeinam_Kojin() {
		return knjKenkeinam_Kojin;
	}

	public void setKnjKenkeinam_Kojin(String knjKenkeinam_Kojin) {
		this.knjKenkeinam_Kojin = knjKenkeinam_Kojin;
	}

	/**
	 * 制度の取得.
	 *
	 * @return String 制度
	 */
	public String getKnjSeido() {
		return knjSeido;
	}

	/**
	 * 制度の設定.
	 *
	 * @param 制度
	 */
	public void setKnjSeido(String knjSeido) {
		this.knjSeido = knjSeido;
	}

	/**
	 * 屋号の取得.
	 *
	 * @return String 屋号
	 */
	public String getKnjYago() {
		return knjYago;
	}

	/**
	 * 屋号の設定.
	 *
	 * @param 屋号
	 */
	public void setKnjYago(String knjYago) {
		this.knjYago = knjYago;
	}

	/**
	 * 頭金の取得.
	 *
	 * @return String 頭金
	 */
	public String getNumAtamakin() {
		return numAtamakin;
	}

	/**
	 * 頭金の設定.
	 *
	 * @param 頭金
	 */
	public void setNumAtamakin(String numAtamakin) {
		this.numAtamakin = numAtamakin;
	}

	/**
	 * クレジット料の取得.
	 *
	 * @return String クレジット料
	 */
	public String getNumCreryo() {
		return numCreryo;
	}

	/**
	 * クレジット料の設定.
	 *
	 * @param クレジット料
	 */
	public void setNumCreryo(String numCreryo) {
		this.numCreryo = numCreryo;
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

	/**
	 * 契約回数の取得.
	 *
	 * @return String 契約回数
	 */
	public String getNumKeicnt() {
		return numKeicnt;
	}

	/**
	 * 契約回数の設定.
	 *
	 * @param 契約回数
	 */
	public void setNumKeicnt(String numKeicnt) {
		this.numKeicnt = numKeicnt;
	}

	/**
	 * 契約金額の取得.
	 *
	 * @return String 契約金額
	 */
	public String getNumKeikin() {
		return numKeikin;
	}

	/**
	 * 契約金額の設定.
	 *
	 * @param 契約金額
	 */
	public void setNumKeikin(String numKeikin) {
		this.numKeikin = numKeikin;
	}

	/**
	 * 差引残高の取得.
	 *
	 * @return String 差引残高
	 */
	public String getNumSashizan() {
		return numSashizan;
	}

	/**
	 * 差引残高の設定.
	 *
	 * @param 差引残高
	 */
	public void setNumSashizan(String numSashizan) {
		this.numSashizan = numSashizan;
	}

	/**
	 * 想定残高（後）の取得.
	 *
	 * @return String 想定残高（後）
	 */
	public String getNumSotzango() {
		return numSotzango;
	}

	/**
	 * 想定残高（後）の設定.
	 *
	 * @param 想定残高（後）
	 */
	public void setNumSotzango(String numSotzango) {
		this.numSotzango = numSotzango;
	}

	/**
	 * 想定残高（前）の取得.
	 *
	 * @return String 想定残高（前）
	 */
	public String getNumSotzanzen() {
		return numSotzanzen;
	}

	/**
	 * 想定残高（前）の設定.
	 *
	 * @param 想定残高（前）
	 */
	public void setNumSotzanzen(String numSotzanzen) {
		this.numSotzanzen = numSotzanzen;
	}

	/**
	 * @return numSotzangoDb
	 */
	public String getNumSotzangoDb() {
		return numSotzangoDb;
	}

	/**
	 * @param numSotzangoDb 設定する numSotzangoDb
	 */
	public void setNumSotzangoDb(String numSotzangoDb) {
		this.numSotzangoDb = numSotzangoDb;
	}

	/**
	 * 現在年月の取得.
	 *
	 * @return String 現在年月
	 */
	public String getNengetsu() {
		return nengetsu;
	}

	/**
	 * 現在年月の設定.
	 *
	 * @param 現在年月
	 */
	public void setNengetsu(String nengetsu) {
		this.nengetsu = nengetsu;
	}

	/**
	 * 前現在年月の取得.
	 *
	 * @return String 前現在年月
	 */
	public String getZennengetsu() {
		return zennengetsu;
	}

	/**
	 * 前現在年月の設定.
	 *
	 * @param 前現在年月
	 */
	public void setZennengetsu(String zennengetsu) {
		this.zennengetsu = zennengetsu;
	}

	/**
	 * 完了予定月の取得.
	 *
	 * @return String 完了予定月
	 */
	public String getKanryoNengetsu() {
		return kanryoNengetsu;
	}

	/**
	 * 完了予定月の設定.
	 *
	 * @param 完了予定月
	 */
	public void setKanryoNengetsu(String kanryoNengetsu) {
		this.kanryoNengetsu = kanryoNengetsu;
	}

	/**
	 * 検索契約者名の取得.
	 *
	 * @return String 検索契約者名
	 */
	public String getKensakuKeiyakusyaName() {
		return kensakuKeiyakusyaName;
	}

	/**
	 * 検索契約者名の設定.
	 *
	 * @param 検索契約者名
	 */
	public void setKensakuKeiyakusyaName(String kensakuKeiyakusyaName) {
		this.kensakuKeiyakusyaName = kensakuKeiyakusyaName;
	}

	/**
	 * 市区郡町村の取得.
	 *
	 * @return String 市区郡町村
	 */
	public String getKnjSkkanji() {
		return knjSkkanji;
	}

	/**
	 * 市区郡町村の設定.
	 *
	 * @param 市区郡町村
	 */
	public void setKnjSkkanji(String knjSkkanji) {
		this.knjSkkanji = knjSkkanji;
	}

	/**
	 * 注文番号の取得.
	 *
	 * @return String 注文番号
	 */
	public String getAnkTyumonNo() {
		return ankTyumonNo;
	}

	/**
	 * 注文番号の設定.
	 *
	 * @param 注文番号
	 */
	public void setAnkTyumonNo(String ankTyumonNo) {
		this.ankTyumonNo = ankTyumonNo;
	}

	/**
	 * 都道府県の取得.
	 *
	 * @return String 都道府県
	 */
	public String getKnjTdkanji() {
		return knjTdkanji;
	}

	/**
	 * 都道府県の設定.
	 *
	 * @param 都道府県
	 */
	public void setKnjTdkanji(String knjTdkanji) {
		this.knjTdkanji = knjTdkanji;
	}

	/**
	 * ストアコードの取得.
	 *
	 * @return String ストアコード
	 */
	public String getStoreCode() {
		return storeCode;
	}

	/**
	 * ストアコードの設定.
	 *
	 * @param ストアコード
	 */
	public void setStoreCode(String storeCode) {
		this.storeCode = storeCode;
	}

	/**
	 * 法人区分の取得.
	 *
	 * @return String 法人区分
	 */
	public String getHoujinKubun() {
		return houjinKubun;
	}

	/**
	 * 法人区分の設定.
	 *
	 * @param 法人区分
	 */
	public void setHoujinKubun(String houjinKubun) {
		this.houjinKubun = houjinKubun;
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

	/**
	 * 備考の取得.
	 *
	 * @return String 備考
	 */
	public String getBiko() {
		return biko;
	}

	/**
	 * 備考の設定.
	 *
	 * @param 備考
	 */
	public void setBiko(String biko) {
		this.biko = biko;
	}

	public String getFlag() {
		return flag;
	}

	public void setFlag(String flag) {
		this.flag = flag;
	}

	/**
	 * 検収番号の取得.
	 *
	 * @return String 検収番号
	 */
	public String getAnkKenno() {
		return ankKenno;
	}

	/**
	 * 検収番号の設定.
	 *
	 * @param 検収番号
	 */
	public void setAnkKenno(String ankKenno) {
		this.ankKenno = ankKenno;
	}

	/**
	 * 検索用申込日西暦
	 *
	 * @return String 注文番号前
	 */
	public String getAnkMouymSei() {
		return ankMouymSei;
	}

	/**
	 * 検索用申込日西暦
	 *
	 * @param 注文番号前
	 */
	public void setAnkMouymSei(String ankMouymSei) {
		this.ankMouymSei = ankMouymSei;
	}

	/**
	 * 検索用申込日和暦
	 *
	 * @return String 注文番号前
	 */
	public String getAnkMouymWa() {
		return ankMouymWa;
	}

	/**
	 * 検索用申込日和暦
	 *
	 * @param 注文番号前
	 */
	public void setAnkMouymWa(String ankMouymWa) {
		this.ankMouymWa = ankMouymWa;
	}

	public String getApplicantNo() {
		return applicantNo;
	}

	public void setApplicantNo(String applicantNo) {
		this.applicantNo = applicantNo;
	}

	public String getGaibutantouCd() {
		return gaibutantouCd;
	}

	public void setGaibutantouCd(String gaibutantouCd) {
		this.gaibutantouCd = gaibutantouCd;
	}

	public String getSumCd() {
		return sumCd;
	}

	public void setSumCd(String sumCd) {
		this.sumCd = sumCd;
	}

	public String getMoneyAmt() {
		return moneyAmt;
	}

	public void setMoneyAmt(String moneyAmt) {
		this.moneyAmt = moneyAmt;
	}

	public List<A006SubDto> getItemSub() {
		return itemSub;
	}

	public void setItemSub(List<A006SubDto> itemSub) {
		this.itemSub = itemSub;
	}

	public String getSelBtnFlg() {
		return selBtnFlg;
	}

	public void setSelBtnFlg(String selBtnFlg) {
		this.selBtnFlg = selBtnFlg;
	}

	public String getCloseFlg() {
		return closeFlg;
	}

	public void setCloseFlg(String closeFlg) {
		this.closeFlg = closeFlg;
	}

	public String getAnkKeino_p() {
		return ankKeino_p;
	}

	public void setAnkKeino_p(String ankKeino_p) {
		this.ankKeino_p = ankKeino_p;
	}

	public String getTaxkbn() {
		return taxkbn;
	}

	public void setTaxkbn(String taxkbn) {
		this.taxkbn = taxkbn;
	}

	public String getAnksts_a() {
		return anksts_a;
	}

	public void setAnksts_a(String anksts_a) {
		this.anksts_a = anksts_a;
	}

	/**
	 * @return ankHontencd
	 */
	public String getAnkHontencd() {
		return ankHontencd;
	}

	/**
	 * @param ankHontencd 設定する ankHontencd
	 */
	public void setAnkHontencd(String ankHontencd) {
		this.ankHontencd = ankHontencd;
	}

	public String getAnkKeino1() {
		return ankKeino1;
	}

	public void setAnkKeino1(String ankKeino1) {
		this.ankKeino1 = ankKeino1;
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

	/**
	 * @return syakukinmuKana
	 */
	public String getSyakukinmuKana() {
		return syakukinmuKana;
	}

	/**
	 * @param syakukinmuKana 設定する syakukinmuKana
	 */
	public void setSyakukinmuKana(String syakukinmuKana) {
		this.syakukinmuKana = syakukinmuKana;
	}

	/** 検索用サプライヤコード１３桁 */
	private String searchAnkSplCd13;
	/** 検索用サプライヤコード１３桁リスト */
	private List<String> searchAnkSplCd13List;
	
	/** CSVダウンロード用：入力引数.起動メニュー制御（社内社外区分） */
	private String sanyoAgent;

	public String getSanyoAgent() {
		return sanyoAgent;
	}

	public void setSanyoAgent(String sanyoAgent) {
		this.sanyoAgent = sanyoAgent;
	}

	public String getSearchAnkSplCd13() {
		return searchAnkSplCd13;
	}

	public void setSearchAnkSplCd13(String searchAnkSplCd13) {
		this.searchAnkSplCd13 = searchAnkSplCd13;
	}

	/** 検索用サプライヤ本社コード */
	private String searchAnkSplhonhanCd;

	/** 検索用サプライヤ営業所コード */
	private String searchAnkSplbuegyCd;

	/** サプライヤ本社コード */
	private String ankSplhonhanCd;

	/** サプライヤ営業所コード */
	private String ankSplbuegyCd;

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
	 * 検索用サプライヤ本社コードを取得する
	 */
	public String getSearchAnkSplhonhanCd() {
		return searchAnkSplhonhanCd;
	}

	/**
	 * 検索用サプライヤ本社コードをセットする
	 */
	public void setSearchAnkSplhonhanCd(String searchAnkSplhonhanCd) {
		this.searchAnkSplhonhanCd = searchAnkSplhonhanCd;
	}

	/**
	 * 検索用サプライヤ営業所コードを取得する
	 */
	public String getSearchAnkSplbuegyCd() {
		return searchAnkSplbuegyCd;
	}

	/**
	 * 検索用サプライヤ営業所コードをセットする
	 */
	public void setSearchAnkSplbuegyCd(String searchAnkSplbuegyCd) {
		this.searchAnkSplbuegyCd = searchAnkSplbuegyCd;
	}

	/**
	 * サプライヤ営業所コード取得する
	 */
	public String getAnkSplbuegyCd() {
		return ankSplbuegyCd;
	}

	/**
	 * サプライヤ営業所コードをセットする
	 */
	public void setAnkSplbuegyCd(String ankSplbuegyCd) {
		this.ankSplbuegyCd = ankSplbuegyCd;
	}

	/**
	 * サプライヤ本社コードを取得する
	 */
	public String getAnkSplhonhanCd() {
		return ankSplhonhanCd;
	}

	/**
	 * サプライヤ本社コードをセットする
	 */
	public void setAnkSplhonhanCd(String ankSplhonhanCd) {
		this.ankSplhonhanCd = ankSplhonhanCd;
	}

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

	/** is daikin flag */
	private String daikinFlag;
	/** 月額（初回） */
	private String getGakfst;
	/** 検収日 */
	private String ankKenmd;

	/**
	 * 検収日表示をセットする
	 */
	public String getAnkKenmd() {
		return ankKenmd;
	}

	/**
	 * 検収日表示をセットする
	 */
	public void setAnkKenmd(String ankKenmd) {
		this.ankKenmd = ankKenmd;
	}

	/**
	 * 月額（初回）表示をセットする
	 */
	public String getGetGakfst() {
		return getGakfst;
	}

	/**
	 * 月額（初回）表示をセットする
	 */
	public void setGetGakfst(String getGakfst) {
		this.getGakfst = getGakfst;
	}

	/**
	 * is daikin flag表示をセットする
	 */
	public String getDaikinFlag() {
		return daikinFlag;
	}

	/**
	 * is daikin flag表示をセットする
	 */
	public void setDaikinFlag(String daikinFlag) {
		this.daikinFlag = daikinFlag;
	}

	/** 検索用グループコード */
	private String searchAnkSplGrpCd;
	/** 入力引数・検収開始日 */
	private String inAnkkenmdFr;
	/** 入力引数・検収終了日 */
	private String inAnkkenmdTo;
	/** 入力引数・満了開始日 */
	private String inAnkmanriobiFr;
	/** 入力引数・満了終了日 */
	private String inAnkmanriobiTo;
	/** 参照範囲区分 */
	private String ankRange;

	public String getAnkRange() {
		return ankRange;
	}

	public void setAnkRange(String ankRange) {
		this.ankRange = ankRange;
	}

	public String getInAnkkenmdFr() {
		return inAnkkenmdFr;
	}

	public void setInAnkkenmdFr(String inAnkkenmdFr) {
		this.inAnkkenmdFr = inAnkkenmdFr;
	}

	public String getInAnkkenmdTo() {
		return inAnkkenmdTo;
	}

	public void setInAnkkenmdTo(String inAnkkenmdTo) {
		this.inAnkkenmdTo = inAnkkenmdTo;
	}

	public String getInAnkmanriobiFr() {
		return inAnkmanriobiFr;
	}

	public void setInAnkmanriobiFr(String inAnkmanriobiFr) {
		this.inAnkmanriobiFr = inAnkmanriobiFr;
	}

	public String getInAnkmanriobiTo() {
		return inAnkmanriobiTo;
	}

	public void setInAnkmanriobiTo(String inAnkmanriobiTo) {
		this.inAnkmanriobiTo = inAnkmanriobiTo;
	}

	public String getSearchAnkSplGrpCd() {
		return searchAnkSplGrpCd;
	}

	public void setSearchAnkSplGrpCd(String searchAnkSplGrpCd) {
		this.searchAnkSplGrpCd = searchAnkSplGrpCd;
	}

	/** 呼出元画面区分 (契約照会) */
	private String isContractFlg;

	public String getIsContractFlg() {
		return isContractFlg;
	}

	public void setIsContractFlg(String isContractFlg) {
		this.isContractFlg = isContractFlg;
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

	private String zangoMsg;

	public String getZangoMsg() {
		return zangoMsg;
	}

	public void setZangoMsg(String zangoMsg) {
		this.zangoMsg = zangoMsg;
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

	/* 電子契約区分 */
	private String digitalcontractFlag;
	/* 電子注文区分 */
	private String digitalorderfileFlag;
	/* 電子注文日検索用 */
	private String orderfileIssueDateTo;
	private String orderfileIssueDateFrom;
	/* 電子注文金額検索用 */
	private String orderfileAmountTo;
	private String orderfileAmountFrom;
	/* 電子契約区分表示名 */
	private String digitalcontractNm;
	/* 電子注文区分表示名 */
	private String digitalorderfileNm;
	/* 電子注文書ダウンロード区分 */
	private String orderfileDownloadFlag;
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
	/* サプライヤの電子注文区分 */
	private String storeDigitalorderfileFlag = "";

	/**
	 * @return the digitalcontractFlag
	 */
	public String getDigitalcontractFlag() {
		return digitalcontractFlag;
	}

	/**
	 * @param digitalcontractFlag the digitalcontractFlag to set
	 */
	public void setDigitalcontractFlag(String digitalcontractFlag) {
		this.digitalcontractFlag = digitalcontractFlag;
	}

	/**
	 * @return the digitalorderfileFlag
	 */
	public String getDigitalorderfileFlag() {
		return digitalorderfileFlag;
	}

	/**
	 * @param digitalorderfileFlag the digitalorderfileFlag to set
	 */
	public void setDigitalorderfileFlag(String digitalorderfileFlag) {
		this.digitalorderfileFlag = digitalorderfileFlag;
	}

	/**
	 * @return the orderfileIssueDateTo
	 */
	public String getOrderfileIssueDateTo() {
		return orderfileIssueDateTo;
	}

	/**
	 * @param orderfileIssueDateTo the orderfileIssueDateTo to set
	 */
	public void setOrderfileIssueDateTo(String orderfileIssueDateTo) {
		this.orderfileIssueDateTo = orderfileIssueDateTo;
	}

	/**
	 * @return the orderfileIssueDateFrom
	 */
	public String getOrderfileIssueDateFrom() {
		return orderfileIssueDateFrom;
	}

	/**
	 * @param orderfileIssueDateFrom the orderfileIssueDateFrom to set
	 */
	public void setOrderfileIssueDateFrom(String orderfileIssueDateFrom) {
		this.orderfileIssueDateFrom = orderfileIssueDateFrom;
	}

	/**
	 * @return the orderfileAmountTo
	 */
	public String getOrderfileAmountTo() {
		return orderfileAmountTo;
	}

	/**
	 * @param orderfileAmountTo the orderfileAmountTo to set
	 */
	public void setOrderfileAmountTo(String orderfileAmountTo) {
		this.orderfileAmountTo = orderfileAmountTo;
	}

	/**
	 * @return the orderfileAmountFrom
	 */
	public String getOrderfileAmountFrom() {
		return orderfileAmountFrom;
	}

	/**
	 * @param orderfileAmountFrom the orderfileAmountFrom to set
	 */
	public void setOrderfileAmountFrom(String orderfileAmountFrom) {
		this.orderfileAmountFrom = orderfileAmountFrom;
	}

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

	/**
	 * @return the storeDigitalorderfileFlag
	 */
	public String getStoreDigitalorderfileFlag() {
		return storeDigitalorderfileFlag;
	}

	/**
	 * @param storeDigitalorderfileFlag the storeDigitalorderfileFlag to set
	 */
	public void setStoreDigitalorderfileFlag(String storeDigitalorderfileFlag) {
		this.storeDigitalorderfileFlag = storeDigitalorderfileFlag;
	}

	/** メンテナンス業務手数料（税抜） */
	private String mf_subtotal;

	/** メンテナンス業務手数料（税抜）From */
	private String mf_subtotalFrom;

	/** メンテナンス業務手数料（税抜）To */
	private String mf_subtotalTo;

	/** 手数料（税抜） */
	private String hdl_subtotal;

	/** 手数料（税抜）From */
	private String hdl_subtotalFrom;

	/** 手数料（税抜）To */
	private String hdl_subtotalTo;

	/** 他請求（税抜） */
	private String cxl_subtotal;

	/** 他請求（税抜）From */
	private String cxl_subtotalFrom;

	/** 他請求（税抜）To */
	private String cxl_subtotalTo;

	/** 「メンテナンス業務手数料」の表示有無(1：表示、0：非表示) */
	private String mf_showFlg;

	/** 「手数料等」の表示有無(1：表示、0：非表示) */
	private String hdl_showFlg;

	/** 「他請求」の表示有無(1：表示、0：非表示) */
	private String cxl_showFlg;

	/** SQL検索条件に保守料の有無(1：有、0：無) */
	private String searchExists_mf;

	/** SQL検索条件に手数料の有無(1：有、0：無) */
	private String searchExists_hdl;

	/** SQL検索条件に他請求の有無(1：有、0：無) */
	private String searchExists_cxl;

	public String getMf_subtotal() {
		return mf_subtotal;
	}

	public void setMf_subtotal(String mf_subtotal) {
		this.mf_subtotal = mf_subtotal;
	}

	public String getMf_subtotalFrom() {
		return mf_subtotalFrom;
	}

	public void setMf_subtotalFrom(String mf_subtotalFrom) {
		this.mf_subtotalFrom = mf_subtotalFrom;
	}

	public String getMf_subtotalTo() {
		return mf_subtotalTo;
	}

	public void setMf_subtotalTo(String mf_subtotalTo) {
		this.mf_subtotalTo = mf_subtotalTo;
	}

	public String getHdl_subtotal() {
		return hdl_subtotal;
	}

	public void setHdl_subtotal(String hdl_subtotal) {
		this.hdl_subtotal = hdl_subtotal;
	}

	public String getHdl_subtotalFrom() {
		return hdl_subtotalFrom;
	}

	public void setHdl_subtotalFrom(String hdl_subtotalFrom) {
		this.hdl_subtotalFrom = hdl_subtotalFrom;
	}

	public String getHdl_subtotalTo() {
		return hdl_subtotalTo;
	}

	public void setHdl_subtotalTo(String hdl_subtotalTo) {
		this.hdl_subtotalTo = hdl_subtotalTo;
	}

	public String getCxl_subtotal() {
		return cxl_subtotal;
	}

	public void setCxl_subtotal(String cxl_subtotal) {
		this.cxl_subtotal = cxl_subtotal;
	}

	public String getCxl_subtotalFrom() {
		return cxl_subtotalFrom;
	}

	public void setCxl_subtotalFrom(String cxl_subtotalFrom) {
		this.cxl_subtotalFrom = cxl_subtotalFrom;
	}

	public String getCxl_subtotalTo() {
		return cxl_subtotalTo;
	}

	public void setCxl_subtotalTo(String cxl_subtotalTo) {
		this.cxl_subtotalTo = cxl_subtotalTo;
	}

	public String getMf_showFlg() {
		return mf_showFlg;
	}

	public void setMf_showFlg(String mf_showFlg) {
		this.mf_showFlg = mf_showFlg;
	}

	public String getHdl_showFlg() {
		return hdl_showFlg;
	}

	public void setHdl_showFlg(String hdl_showFlg) {
		this.hdl_showFlg = hdl_showFlg;
	}

	public String getCxl_showFlg() {
		return cxl_showFlg;
	}

	public void setCxl_showFlg(String cxl_showFlg) {
		this.cxl_showFlg = cxl_showFlg;
	}

	public String getSearchExists_mf() {
		return searchExists_mf;
	}

	public void setSearchExists_mf(String searchExists_mf) {
		this.searchExists_mf = searchExists_mf;
	}

	public String getSearchExists_hdl() {
		return searchExists_hdl;
	}

	public void setSearchExists_hdl(String searchExists_hdl) {
		this.searchExists_hdl = searchExists_hdl;
	}

	public String getSearchExists_cxl() {
		return searchExists_cxl;
	}

	public void setSearchExists_cxl(String searchExists_cxl) {
		this.searchExists_cxl = searchExists_cxl;
	}

	public List<String> getSearchAnkSplCd13List() {
		return searchAnkSplCd13List;
	}

	public void setSearchAnkSplCd13List(List<String> searchAnkSplCd13List) {
		this.searchAnkSplCd13List = searchAnkSplCd13List;
	}

}
