package jp.co.smfl.second.dto;

import java.io.Serializable;

/**
 * 概要： C002Dto.java (ｽﾄｱ入力DTO)
 * 作成者： wd807033
 * 作成日: 2026/09/29
 * 変更履歴： 
 *   2026/09/29 wd807033 新規作成
 * 
 */
public class C002Dto implements Serializable {

	private static final long serialVersionUID = -8562361405447236189L;

	/* ストアコード */
	private String ankStrcd;

	/* ストア名(カナ) */
	private String knjStrnam;

	/* ストア名(漢字) */
	private String knjStrnamN;

	/* 引受書有無 */
	private String ankHikiuke;

	/* SECOND利用区分 */
	private String ankSecondRkbn;

	/* 取消日 */
	private String ankTksymd;

	/* 法人呼称区分 */
	private String ankHokoKbn;

	/* 法人呼称前後区分 */
	private String ankHokoZgKbn;

	/* 本店コード */
	private String ankHontencd;

	/** サプライヤ本社コード */
	private String ankSplHonhanCd;

	/** サプライヤ営業所コード */
	private String ankSplBuegyCd;

	/** サプライヤグループコード */
	private String ankSplgrpCd;

	/** サプライヤグループ名 */
	private String ankSplgrpNm;

	private String ankMstrFlg;
	private String isDaikinFlg;

	public String getIsDaikinFlg() {
		return isDaikinFlg;
	}

	public void setIsDaikinFlg(String isDaikinFlg) {
		this.isDaikinFlg = isDaikinFlg;
	}

	public String getAnkMstrFlg() {
		return ankMstrFlg;
	}

	public void setAnkMstrFlg(String ankMstrFlg) {
		this.ankMstrFlg = ankMstrFlg;
	}

	/* 電話番号 */
	private String ankTelno;
	/* 電話番号1 */
	private String ankTelno1;
	/* 電話番号2 */
	private String ankTelno2;
	/* 電話番号3 */
	private String ankTelno3;

	/* 電話申込利用区分 */
	private String ankTelRkbn;

	/* ソース順 */
	private String sort;

	/* 最大検索件数 */
	private String maxItems;

	/* 住所以下 */
	private String knjjushon;

	/* 住所以下ｶﾅ */
	private String knjjusho;

	/* 取消理由ｺｰﾄﾞ */
	private String ankTksrycd;

	/* seoncd+ */
	private String ankacars;

	// Store満了画面表示フラグ
	private String GupStoreFlg;

	// 管理者０００のＩＤ
	private String adminId;

	// ストア有効無効フラグ
	private String deleteFlg;

	// FX注文書利用
	private String ankOrderFlag;

	/** 電子注文書利用区分 */
	private String digitalOrderFlag;
	// 電子注文書利用可否
	private String digitalChumonSyoFlg;

	/**
	 * @return the ankOrderFlag
	 */
	public String getAnkOrderFlag() {
		return ankOrderFlag;
	}

	/**
	 * @param ankOrderFlag the ankOrderFlag to set
	 */
	public void setAnkOrderFlag(String ankOrderFlag) {
		this.ankOrderFlag = ankOrderFlag;
	}

	public String getDeleteFlg() {
		return deleteFlg;
	}

	public void setDeleteFlg(String deleteFlg) {
		this.deleteFlg = deleteFlg;
	}

	public String getAdminId() {
		return adminId;
	}

	public void setAdminId(String adminId) {
		this.adminId = adminId;
	}

	public String getGupStoreFlg() {
		return GupStoreFlg;
	}

	public void setGupStoreFlg(String gupStoreFlg) {
		GupStoreFlg = gupStoreFlg;
	}

	/* knjjiGyosyonamn+ */
	private String knjjiGyosyonamn;

	public String getKnjjiGyosyonamn() {
		return knjjiGyosyonamn;
	}

	public void setKnjjiGyosyonamn(String knjjiGyosyonamn) {
		this.knjjiGyosyonamn = knjjiGyosyonamn;
	}

	public String getAnkacars() {
		return ankacars;
	}

	public void setAnkacars(String ankacars) {
		this.ankacars = ankacars;
	}

	/**
	 * @return the ankTksrycd
	 */
	public String getAnkTksrycd() {
		return ankTksrycd;
	}

	/**
	 * @param anktksrycd the anktksrycd to set
	 */
	public void setAnkyakkbn(String anktksrycd) {
		this.ankTksrycd = anktksrycd;
	}

	/**
	 * @param setSort 設定する setSort
	 */
	public void setSort(String sort) {
		this.sort = sort;
	}

	/**
	 * @return the ankTelRkbn
	 */
	public String getSort() {
		return sort;
	}

	/**
	 * @param maxItems the maxItems to set
	 */
	public void setMaxItems(String maxItems) {
		this.maxItems = maxItems;
	}

	/**
	 * @return the maxItems
	 */
	public String getMaxItems() {
		return maxItems;
	}

	/**
	 * @return the ankTelno
	 */
	public String getAnkTelno() {
		return ankTelno;
	}

	/**
	 * @param ankTelno the ankTelno to set
	 */
	public void setAnkTelno(String ankTelno) {
		this.ankTelno = ankTelno;
	}

	/**
	 * @return the ankTelno1
	 */
	public String getAnkTelno1() {
		return ankTelno1;
	}

	/**
	 * @param ankTelno1 the ankTelno1 to set
	 */
	public void setAnkTelno1(String ankTelno1) {
		this.ankTelno1 = ankTelno1;
	}

	/**
	 * @return the ankTelno2
	 */
	public String getAnkTelno2() {
		return ankTelno2;
	}

	/**
	 * @param ankTelno2 the ankTelno2 to set
	 */
	public void setAnkTelno2(String ankTelno2) {
		this.ankTelno2 = ankTelno2;
	}

	/**
	 * @return the ankTelno3
	 */
	public String getAnkTelno3() {
		return ankTelno3;
	}

	/**
	 * @param ankTelno3 the ankTelno3 to set
	 */
	public void setAnkTelno3(String ankTelno3) {
		this.ankTelno3 = ankTelno3;
	}

	/**
	 * @return the ankTelRkbn
	 */
	public String getAnkTelRkbn() {
		return ankTelRkbn;
	}

	/**
	 * @param ankTelRkbn the ankTelRkbn to set
	 */
	public void setAnkTelRkbn(String ankTelRkbn) {
		this.ankTelRkbn = ankTelRkbn;
	}

	/**
	 * @return ankHikiuke
	 */
	public String getAnkHikiuke() {
		return ankHikiuke;
	}

	/**
	 * @param ankHikiuke 設定する ankHikiuke
	 */
	public void setAnkHikiuke(String ankHikiuke) {
		this.ankHikiuke = ankHikiuke;
	}

	/**
	 * @return ankHokoKbn
	 */
	public String getAnkHokoKbn() {
		return ankHokoKbn;
	}

	/**
	 * @param ankHokoKbn 設定する ankHokoKbn
	 */
	public void setAnkHokoKbn(String ankHokoKbn) {
		this.ankHokoKbn = ankHokoKbn;
	}

	/**
	 * @return ankHokoZgKbn
	 */
	public String getAnkHokoZgKbn() {
		return ankHokoZgKbn;
	}

	/**
	 * @param ankHokoZgKbn 設定する ankHokoZgKbn
	 */
	public void setAnkHokoZgKbn(String ankHokoZgKbn) {
		this.ankHokoZgKbn = ankHokoZgKbn;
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
	 * @return ankTksymd
	 */
	public String getAnkTksymd() {
		return ankTksymd;
	}

	/**
	 * @param ankTksymd 設定する ankTksymd
	 */
	public void setAnkTksymd(String ankTksymd) {
		this.ankTksymd = ankTksymd;
	}

	/**
	 * @return knjStrnam
	 */
	public String getKnjStrnam() {
		return knjStrnam;
	}

	/**
	 * @param knjStrnam 設定する knjStrnam
	 */
	public void setKnjStrnam(String knjStrnam) {
		this.knjStrnam = knjStrnam;
	}

	/**
	 * @return knjStrnamN
	 */
	public String getKnjStrnamN() {
		return knjStrnamN;
	}

	/**
	 * @param knjStrnamN 設定する knjStrnamN
	 */
	public void setKnjStrnamN(String knjStrnamN) {
		this.knjStrnamN = knjStrnamN;
	}

	/**
	 * @return the ankSecondRkbn
	 */
	public String getAnkSecondRkbn() {
		return ankSecondRkbn;
	}

	/**
	 * @param ankSecondRkbn the ankSecondRkbn to set
	 */
	public void setAnkSecondRkbn(String ankSecondRkbn) {
		this.ankSecondRkbn = ankSecondRkbn;
	}

	/**
	 * @return the ankHontencd
	 */
	public String getAnkHontencd() {
		return ankHontencd;
	}

	/**
	 * @param ankHontencd the ankHontencd to set
	 */
	public void setAnkHontencd(String ankHontencd) {
		this.ankHontencd = ankHontencd;
	}

	/**
	 * @return the knjjusho
	 */
	public String getKnjjusho() {
		return knjjusho;
	}

	/**
	 * @param knjjusho 設定する knjjusho
	 */
	public void setKnjjusho(String knjjusho) {
		this.knjjusho = knjjusho;
	}

	/**
	 * @return the knjjushon
	 */
	public String getKnjjushon() {
		return knjjushon;
	}

	/**
	 * @param knjjushon 設定する knjjushon
	 */
	public void setKnjjushon(String knjjushon) {
		this.knjjushon = knjjushon;
	}

	/**
	 * サプライヤ本社コード を取得する
	 */
	public String getAnkSplHonhanCd() {
		return ankSplHonhanCd;
	}

	/**
	 * サプライヤ本社コード をセットする
	 */
	public void setAnkSplHonhanCd(String ankSplHonhanCd) {
		this.ankSplHonhanCd = ankSplHonhanCd;
	}

	/**
	 * サプライヤ営業所コード を取得する
	 */
	public String getAnkSplBuegyCd() {
		return ankSplBuegyCd;
	}

	/**
	 * サプライヤ営業所コード をセットする
	 */
	public void setAnkSplBuegyCd(String ankSplBuegyCd) {
		this.ankSplBuegyCd = ankSplBuegyCd;
	}

	/**
	 * サプライヤグループコード を取得する
	 */
	public String getAnkSplgrpCd() {
		return ankSplgrpCd;
	}

	/**
	 * サプライヤグループコード をセットする
	 */
	public void setAnkSplgrpCd(String ankSplgrpCd) {
		this.ankSplgrpCd = ankSplgrpCd;
	}

	/**
	 * サプライヤグループ名 を取得する
	 */
	public String getAnkSplgrpNm() {
		return ankSplgrpNm;
	}

	/**
	 * サプライヤグループ名 をセットする
	 */
	public void setAnkSplgrpNm(String ankSplgrpNm) {
		this.ankSplgrpNm = ankSplgrpNm;
	}

	/** サプライヤコード */
	private String supplierCd;

	/**
	 * サプライヤコード を取得する
	 */
	public String getSupplierCd() {
		return supplierCd;
	}

	/**
	 * サプライヤコード をセットする
	 */
	public void setSupplierCd(String supplierCd) {
		this.supplierCd = supplierCd;
	}

	/** 電子契約書利用区分 */
	private String digitalContractFlag;

	/**
	 * 電子契約書利用区分を取得する
	 */
	public String getDigitalContractFlag() {
		return digitalContractFlag;
	}

	/**
	 * 電子契約書利用区分をセットする
	 */
	public void setDigitalContractFlag(String digitalContractFlag) {
		this.digitalContractFlag = digitalContractFlag;
	}

	public String getDigitalOrderFlag() {
		return digitalOrderFlag;
	}

	public void setDigitalOrderFlag(String digitalOrderFlag) {
		this.digitalOrderFlag = digitalOrderFlag;
	}

	public String getDigitalChumonSyoFlg() {
		return digitalChumonSyoFlg;
	}

	public void setDigitalChumonSyoFlg(String digitalChumonSyoFlg) {
		this.digitalChumonSyoFlg = digitalChumonSyoFlg;
	}
}
