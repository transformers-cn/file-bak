package jp.co.gesc.second.valueobject;

import java.io.Serializable;
import java.util.List;

import jp.co.gesc.base.util.StringUtil;

/**
*
* File Name: A006VO.java (契約内容照会VO)
*　　　　 
* Created: 2008/7/8
* Original Author: AiHui(DHC)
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
*	1.0		  2008/7/8		   AiHui		新規作成
*	2.0		2010/3/19		JiangYun	ITO対応(契約検索一覧)
*	3.0		2011/01/13		SunPeng		契約照会画面の承認番号対応
*	4.0     2012/09/28      YangGuang   GEA_SECOND改善
*	5.0		2013/06/06		SunJiaYang	S0130002 本店集計
*	6.0		2013/11/25		JiangHaoRan	 GU_OPTION
*	7.0		2014/03/27		Jiangmq		GEA3-SECOND No.8:契約照会画面で、検索条件「ステータス」を追加します
*	8.0		2014/04/02		Jiangmq		GEA3-SECOND No.30:最終引落日の選択が既契約の最終支払日を超えても選択できてしまう。最終支払日を超えた引落日の選択はできないようにした方が良いと思われます
*	9.0		2014/04/22		SunJiaYang	GEA3-SECOND No.11:見做し法人は引用申込（営業支援＋契約照会＋申込メニュー）できないようにする
*	10.0	2014/04/24		SunJiaYang	GEA3-SECOND No.6:契約照会のCSV出力
*   11.0	2014/10/06		SunJiaYang	GEA3_SECOND No.26:ローンDC＆個人事業主DC
*	12.0	2014/12/28		Jiangmq		本店集計UAT後対応 出力項目追加
**/
public class A006VO implements Serializable {

//	---------------------- private ------------------------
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
	//EDIT BY SunPeng 契約照会画面の承認番号対応　20110113---Start
	/** 検索用申込日西暦 */
	private String ankMouymSei;
	/** 検索用申込日和暦 */
	private String ankMouymWa;
	//EDIT BY SunPeng 契約照会画面の承認番号対応　20110113---End
	
	//	ADD BY YANGGUANG  2012/09/25 FOR GEA_SECOND改善--START
	/** 本社コード */
	private String sumCd;
	//月額/支払総額
	private String moneyAmt;
	
	/** ITO取引先コード */
	private String applicantNo;
	
	/** 外部申込担当者コード */
	private String gaibutantouCd;
	//	ADD BY YANGGUANG  2012/09/25 FOR GEA_SECOND改善--END

	// ADD BY SUNJIAYANG FOR S0130002 本店集計　2013/06/06 START
	/** 検索用支店/営業所 */
	private String searchShiten;
	
	/** 事業所名 */
	private String knjjiGyosyonamn;
	
	/** 住所*/
	private String storeAddress;
	
	/** フラグ(1:本店集計)　*/
	private String hotenFlag;
	
	/** ステータス(契約) */
	private String anksts_a;
	
	//Add By SunJiaYang For 本店集計の修正 2014/12/09
	/** 本店ストアコード*/
	private String ankHontencd;
	//ADD 2014/03/27 Jiangmq For 契約照会画面で、検索条件「ステータス」を追加します Start
	/** ステータス(契約照会画面で検索条件) */
	private String contractState;
	
	public String getContractState() {
		return contractState;
	}

	public void setContractState(String contractState) {
		this.contractState = contractState;
	}
	//ADD 2014/03/27 Jiangmq For 契約照会画面で、検索条件「ステータス」を追加します End
	/** ストア検索(契約照会画面で検索条件) */
	private String searchStoreCD;
	
	public String getSearchStoreCD() {
		return searchStoreCD;
	}

	public void setSearchStoreCD(String searchStoreCD) {
		this.searchStoreCD = searchStoreCD;
	}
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
	
	//ADD 2014/04/02 Jiangmq For GEA3-SECOND No.30 DBから取得した完了年月と支払日保存 Start
	/**完了年月(DBから値)*/
	private String ankkanym_DB;
	
	public String getAnkkanym_DB() {
		return ankkanym_DB;
	}

	public void setAnkkanym_DB(String ankkanym_DB) {
		this.ankkanym_DB = ankkanym_DB;
	}
	//ADD 2014/04/02 Jiangmq For GEA3-SECOND No.30 DBから取得した完了年月と支払日保存 End
	// Add by Sunjiayang for GEA3_SECOND No.26:ローンDC＆個人事業主DC 2014/10/06 Start
	//賃借人（甲）　勤務先部署名カナ
	private String syakukinmuKana;
	// Add by Sunjiayang for GEA3_SECOND No.26:ローンDC＆個人事業主DC 2014/10/06 End
	// Add By Sunjiayang 2014/04/22 for GEA3-SECOND No.11:見做し法人は引用申込（営業支援＋契約照会＋申込メニュー）できないようにする Start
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
	// Add By Sunjiayang 2014/04/22 for GEA3-SECOND No.11:見做し法人は引用申込（営業支援＋契約照会＋申込メニュー）できないようにする End
	
	// Add By Jiangmq 2014/08/15 For GEA3-SECOND No.6 Start
	private String CSVFlg;
	
	public String getCSVFlg() {
		return CSVFlg;
	}

	public void setCSVFlg(String flg) {
		CSVFlg = flg;
	}
	// Add By Jiangmq 2014/08/15 For GEA3-SECOND No.6 End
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
	// ADD BY SUNJIAYANG FOR S0130002 本店集計　2013/06/06 END
	
	// ADD BY JIANGHAORAN FOR GU_OPTION 2013/11/25 start
	/** 物件一覧 */
	private List itemSub;
	
	/** 選択ボタンフラグ */
	private String selBtnFlg;
	
	/** 解約フラグ */
	private String closeFlg;
	
	/** 契約番号（引数） */
	private String ankKeino_p;

	/** 税率区分 */
	private String taxkbn;
	// ADD BY JIANGHAORAN FOR GU_OPTION 2013/11/25 end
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
	//EDIT BY SunPeng 契約照会画面の承認番号対応　20110113---Start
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
	
	//EDIT BY SunPeng 契約照会画面の承認番号対応　20110113---End
	
	//	ADD BY YANGGUANG  2012/09/25 FOR GEA_SECOND改善--START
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
	//	ADD BY YANGGUANG  2012/09/25 FOR GEA_SECOND改善--END

	public String getMoneyAmt() {
		return moneyAmt;
	}

	public void setMoneyAmt(String moneyAmt) {
		this.moneyAmt = moneyAmt;
	}

	// ADD BY JIANGHAORAN FOR GU_OPTION 2013/11/25 start
	public List getItemSub() {
		return itemSub;
	}

	public void setItemSub(List itemSub) {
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
	//Add By SunJiaYang For 本店集計の修正 2014/12/09 Start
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
	//Add By SunJiaYang For 本店集計の修正 2014/12/09 End
	public String getAnkKeino1() {
		return ankKeino1;
	}

	public void setAnkKeino1(String ankKeino1) {
		this.ankKeino1 = ankKeino1;
	}
	
	// ADD BY JIANGHAORAN FOR GU_OPTION 2013/11/25 end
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
	// Add by Sunjiayang for GEA3_SECOND No.26:ローンDC＆個人事業主DC 2014/10/06 Start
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
	// Add by Sunjiayang for GEA3_SECOND No.26:ローンDC＆個人事業主DC 2014/10/06 End
}
