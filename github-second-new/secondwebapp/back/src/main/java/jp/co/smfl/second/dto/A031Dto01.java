package jp.co.smfl.second.dto;

import java.io.Serializable;

/**
 * 概要： A031Dto01.java (ＷＥＢ申込(申込情報変更-物件)DTO)
 * 作成者： wd807033
 * 作成日: 2026/10/20
 * 変更履歴： 
 *   2026/10/20 wd807033 新規作成
 * 
 */
public class A031Dto01 implements Serializable {

	private static final long serialVersionUID = 1L;

	/* 商品区分 */
	private String hinKbn;

	/* 商品区分名称 */
	private String hinKbnNm;

	/* 商品名コード */
	private String hinCd;

	/* 商品名 */
	private String hinNm;

	/* 自由入力 */
	private String freeInput;

	/* 数量 */
	private String hinNum;

	/* 型式[任意] */
	private String kata;

	/* メーカー[任意] */
	private String makerNm;

	/* 物件単価[任意] */
	private String price;

	/* 製造番号[任意] */
	private String manufacturingNo;

	/* 設置先区分 */
	private String sechiKbn;

	/* 設置先区分名称 */
	private String sechiKbnNm;

	/* 設置先郵便番号 */
	private String sechizipNo;

	/* 設置先郵便番号1(入力欄) */
	private String sechizipNo1;

	/* 設置先郵便番号2(入力欄) */
	private String sechizipNo2;

	/* 設置先市区コード */
	private String sechishikucd;

	/* 設置先住所市区以下（漢字） */
	private String sechiJuShoKanji;

	/* 設置先住所市区以下（詳細） */
	private String sechiJuShoDetail;

	/* 設置先住所市区以下（詳細）HIDDEN */
	private String sechiJuShoDetailHidden;

	/* 申込済の商品区分 */
	private String mousikomiSumiHinKbn;

	/* 申込済の商品名コード */
	private String mousikomiSumiHinCd;

	/* 申込済の商品名 */
	private String mousikomiSumiHinNm;

	/* 申込済商品の耐用年数 */
	private String durableyears;

	/** 物件削除用フラグ */
	private String bukkenSakujyoHidden = "";

	/**
	 * @return bukkenSakujyoHidden
	 */
	public String getBukkenSakujyoHidden() {
		return bukkenSakujyoHidden;
	}

	/**
	 * @param bukkenSakujyoHidden 設定する bukkenSakujyoHidden
	 */
	public void setBukkenSakujyoHidden(String bukkenSakujyoHidden) {
		this.bukkenSakujyoHidden = bukkenSakujyoHidden;
	}

	public String getHinCd() {
		return hinCd;
	}

	public void setHinCd(String hinCd) {
		this.hinCd = hinCd;
	}

	public String getHinKbn() {
		return hinKbn;
	}

	public void setHinKbn(String hinKbn) {
		this.hinKbn = hinKbn;
	}

	public String getHinNm() {
		return hinNm;
	}

	public void setHinNm(String hinNm) {
		this.hinNm = hinNm;
	}

	public String getHinNum() {
		return hinNum;
	}

	public void setHinNum(String hinNum) {
		this.hinNum = hinNum;
	}

	public String getKata() {
		return kata;
	}

	public void setKata(String kata) {
		this.kata = kata;
	}

	public String getMakerNm() {
		return makerNm;
	}

	public void setMakerNm(String makerNm) {
		this.makerNm = makerNm;
	}

	public String getManufacturingNo() {
		return manufacturingNo;
	}

	public void setManufacturingNo(String manufacturingNo) {
		this.manufacturingNo = manufacturingNo;
	}

	public String getPrice() {
		return price;
	}

	public void setPrice(String price) {
		this.price = price;
	}

	public String getSechiJuShoDetail() {
		return sechiJuShoDetail;
	}

	public void setSechiJuShoDetail(String sechiJuShoDetail) {
		this.sechiJuShoDetail = sechiJuShoDetail;
	}

	public String getSechiJuShoKanji() {
		return sechiJuShoKanji;
	}

	public void setSechiJuShoKanji(String sechiJuShoKanji) {
		this.sechiJuShoKanji = sechiJuShoKanji;
	}

	public String getSechiKbn() {
		return sechiKbn;
	}

	public void setSechiKbn(String sechiKbn) {
		this.sechiKbn = sechiKbn;
	}

	public String getSechishikucd() {
		return sechishikucd;
	}

	public void setSechishikucd(String sechishikucd) {
		this.sechishikucd = sechishikucd;
	}

	public String getSechizipNo() {
		return sechizipNo;
	}

	public void setSechizipNo(String sechizipNo) {
		this.sechizipNo = sechizipNo;
	}

	public String getMousikomiSumiHinCd() {
		return mousikomiSumiHinCd;
	}

	public void setMousikomiSumiHinCd(String mousikomiSumiHinCd) {
		this.mousikomiSumiHinCd = mousikomiSumiHinCd;
	}

	public String getMousikomiSumiHinKbn() {
		return mousikomiSumiHinKbn;
	}

	public void setMousikomiSumiHinKbn(String mousikomiSumiHinKbn) {
		this.mousikomiSumiHinKbn = mousikomiSumiHinKbn;
	}

	public String getMousikomiSumiHinNm() {
		return mousikomiSumiHinNm;
	}

	public void setMousikomiSumiHinNm(String mousikomiSumiHinNm) {
		this.mousikomiSumiHinNm = mousikomiSumiHinNm;
	}

	public String getHinKbnNm() {
		return hinKbnNm;
	}

	public void setHinKbnNm(String hinKbnNm) {
		this.hinKbnNm = hinKbnNm;
	}

	public String getSechiKbnNm() {
		return sechiKbnNm;
	}

	public void setSechiKbnNm(String sechiKbnNm) {
		this.sechiKbnNm = sechiKbnNm;
	}

	public String getSechizipNo1() {
		return sechizipNo1;
	}

	public void setSechizipNo1(String sechizipNo1) {
		this.sechizipNo1 = sechizipNo1;
	}

	public String getSechizipNo2() {
		return sechizipNo2;
	}

	public void setSechizipNo2(String sechizipNo2) {
		this.sechizipNo2 = sechizipNo2;
	}

	public String getFreeInput() {
		return freeInput;
	}

	public void setFreeInput(String freeInput) {
		this.freeInput = freeInput;
	}

	public String getSechiJuShoDetailHidden() {
		return sechiJuShoDetailHidden;
	}

	public void setSechiJuShoDetailHidden(String sechiJuShoDetailHidden) {
		this.sechiJuShoDetailHidden = sechiJuShoDetailHidden;
	}

	public String getDurableyears() {
		return durableyears;
	}

	public void setDurableyears(String durableyears) {
		this.durableyears = durableyears;
	}

	/** 設置先住所コード */
	private String ankJoShoCd;

	/**
	 * @return the ankJoShoCd
	 */
	public String getAnkJoShoCd() {
		return ankJoShoCd;
	}

	/**
	 * @param ankJoShoCd the ankJoShoCd to set
	 */
	public void setAnkJoShoCd(String ankJoShoCd) {
		this.ankJoShoCd = ankJoShoCd;
	}

	// 設置先都道府県コード
	private String anktodofukencd;
	// 設置先市区町村コード
	private String anksikucyosncd;
	// 設置先字通称コード
	private String ankazatuusyocd;
	// 設置先字丁目コード
	private String ankazacyomecd;

	/**
	 * @return the anktodofukencd
	 */
	public String getAnktodofukencd() {
		return anktodofukencd;
	}

	/**
	 * @param anktodofukencd the anktodofukencd to set
	 */
	public void setAnktodofukencd(String anktodofukencd) {
		this.anktodofukencd = anktodofukencd;
	}

	/**
	 * @return the anksikucyosncd
	 */
	public String getAnksikucyosncd() {
		return anksikucyosncd;
	}

	/**
	 * @param anksikucyosncd the anksikucyosncd to set
	 */
	public void setAnksikucyosncd(String anksikucyosncd) {
		this.anksikucyosncd = anksikucyosncd;
	}

	/**
	 * @return the ankazatuusyocd
	 */
	public String getAnkazatuusyocd() {
		return ankazatuusyocd;
	}

	/**
	 * @param ankazatuusyocd the ankazatuusyocd to set
	 */
	public void setAnkazatuusyocd(String ankazatuusyocd) {
		this.ankazatuusyocd = ankazatuusyocd;
	}

	/**
	 * @return the ankazacyomecd
	 */
	public String getAnkazacyomecd() {
		return ankazacyomecd;
	}

	/**
	 * @param ankazacyomecd the ankazacyomecd to set
	 */
	public void setAnkazacyomecd(String ankazacyomecd) {
		this.ankazacyomecd = ankazacyomecd;
	}

	/** 製造者取引先コード */
	private String manufacturerCd;

	/** 製造者取引先部署コード */
	private String manufacturerDepartmentCd;

	/** 製造者名 */
	private String manufacturerNm;

	/** 中古区分 */
	private String secondHandCls;

	/** 少額資産区分 */
	private String smallAssetKbn;

	/**
	 * @return the manufacturerCd
	 */
	public String getManufacturerCd() {
		return manufacturerCd;
	}

	/**
	 * @param manufacturerCd the manufacturerCd to set
	 */
	public void setManufacturerCd(String manufacturerCd) {
		this.manufacturerCd = manufacturerCd;
	}

	/**
	 * @return the manufacturerDepartmentCd
	 */
	public String getManufacturerDepartmentCd() {
		return manufacturerDepartmentCd;
	}

	/**
	 * @param manufacturerDepartmentCd the manufacturerDepartmentCd to set
	 */
	public void setManufacturerDepartmentCd(String manufacturerDepartmentCd) {
		this.manufacturerDepartmentCd = manufacturerDepartmentCd;
	}

	/**
	 * @return the manufacturerNm
	 */
	public String getManufacturerNm() {
		return manufacturerNm;
	}

	/**
	 * @param manufacturerNm the manufacturerNm to set
	 */
	public void setManufacturerNm(String manufacturerNm) {
		this.manufacturerNm = manufacturerNm;
	}

	/**
	 * @return the secondHandCls
	 */
	public String getSecondHandCls() {
		return secondHandCls;
	}

	/**
	 * @param secondHandCls the secondHandCls to set
	 */
	public void setSecondHandCls(String secondHandCls) {
		this.secondHandCls = secondHandCls;
	}

	/**
	 * @return the smallAssetKbn
	 */
	public String getSmallAssetKbn() {
		return smallAssetKbn;
	}

	/**
	 * @param smallAssetKbn the smallAssetKbn to set
	 */
	public void setSmallAssetKbn(String smallAssetKbn) {
		this.smallAssetKbn = smallAssetKbn;
	}

	/* 商品名コード */
	private String hiddenHinCd;

	/* 商品名 */
	private String hiddenHinNm;

	public String getHiddenHinCd() {
		return hiddenHinCd;
	}

	public void setHiddenHinCd(String hiddenHinCd) {
		this.hiddenHinCd = hiddenHinCd;
	}

	public String getHiddenHinNm() {
		return hiddenHinNm;
	}

	public void setHiddenHinNm(String hiddenHinNm) {
		this.hiddenHinNm = hiddenHinNm;
	}

	/* 年式 */
	private String yearInput;
	/* 車両種類 */
	private String carType;
	/* 台数(変更前) */
	private String hiddenHinNum;

	/**
	 * @return the yearInput
	 */
	public String getYearInput() {
		return yearInput;
	}

	/**
	 * @param yearInput the yearInput to set
	 */
	public void setYearInput(String yearInput) {
		this.yearInput = yearInput;
	}

	/**
	 * @return the carType
	 */
	public String getCarType() {
		return carType;
	}

	/**
	 * @param carType the carType to set
	 */
	public void setCarType(String carType) {
		this.carType = carType;
	}

	/**
	 * @return the hiddenHinNum
	 */
	public String getHiddenHinNum() {
		return hiddenHinNum;
	}

	/**
	 * @param hiddenHinNum the hiddenHinNum to set
	 */
	public void setHiddenHinNum(String hiddenHinNum) {
		this.hiddenHinNum = hiddenHinNum;
	}

	/** 残価保証区分 */
	private String rvwarrantCls;

	/** 残価保証区分（表示漢字） */
	private String rvwarrantCls_nm;

	/** 購入選択権区分 */
	private String buyCls;

	/** 購入選択権区分（表示漢字） */
	private String buyCls_nm;

	/** 物件残価 */
	private String propertyrv;

	/** メンテナンス有無（表示漢字） */
	private String mmtNotargetFlg_nm;

	public String getRvwarrantCls() {
		return rvwarrantCls;
	}

	public void setRvwarrantCls(String rvwarrantCls) {
		this.rvwarrantCls = rvwarrantCls;
	}

	public String getRvwarrantCls_nm() {
		return rvwarrantCls_nm;
	}

	public void setRvwarrantCls_nm(String rvwarrantCls_nm) {
		this.rvwarrantCls_nm = rvwarrantCls_nm;
	}

	public String getBuyCls() {
		return buyCls;
	}

	public void setBuyCls(String buyCls) {
		this.buyCls = buyCls;
	}

	public String getBuyCls_nm() {
		return buyCls_nm;
	}

	public void setBuyCls_nm(String buyCls_nm) {
		this.buyCls_nm = buyCls_nm;
	}

	public String getPropertyrv() {
		return propertyrv;
	}

	public void setPropertyrv(String propertyrv) {
		this.propertyrv = propertyrv;
	}

	public String getMmtNotargetFlg_nm() {
		return mmtNotargetFlg_nm;
	}

	public void setMmtNotargetFlg_nm(String mmtNotargetFlg_nm) {
		this.mmtNotargetFlg_nm = mmtNotargetFlg_nm;
	}

}