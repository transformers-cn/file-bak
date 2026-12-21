package jp.co.smfl.second.dto;

import java.io.Serializable;

/**
 * 概要： A027Dto03.java (ＷＥＢ申込(企業情報入力-物件)DTO)
 * 作成者： wd807033
 * 作成日: 2026/09/21
 * 変更履歴： 
 *   2026/09/21 wd807033 新規作成
 * 
 */
public class A027Dto03 implements Serializable {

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

	/**
	 * 商品区分名<br>
	 * 「物件情報」
	 */
	private String kbnNam = "";

	/** 数量（表示用） */
	private String suDisp = "";

	/** 設置先区分(設置場所)（表示用） */
	private String sechiKbnDisp = "";

	/** 物件削除用フラグ */
	private String bukkenSakujyoHidden = "";
	/** 隠.設置先都道府県コード */
	private String instalationPrefectureCd = "";
	/** 隠.設置先市区町村コード */
	private String instalationMunicipalityCd = "";
	/** 隠.設置先字通称コード */
	private String instalationPopularNameCd = "";
	/** 隠.設置先字丁目コード */
	private String instalationChomeCd = "";

	/**
	 * 隠.設置先都道府県コードを取得する
	 */
	public String getInstalationPrefectureCd() {
		return instalationPrefectureCd;
	}

	/**
	 * 隠.設置先都道府県コードをセットする
	 */
	public void setInstalationPrefectureCd(String instalationPrefectureCd) {
		this.instalationPrefectureCd = instalationPrefectureCd;
	}

	/**
	 * 隠.設置先市区町村コードを取得する
	 */
	public String getInstalationMunicipalityCd() {
		return instalationMunicipalityCd;
	}

	/**
	 * 隠.設置先市区町村コードをセットする
	 */
	public void setInstalationMunicipalityCd(String instalationMunicipalityCd) {
		this.instalationMunicipalityCd = instalationMunicipalityCd;
	}

	/**
	 * 隠.設置先字通称コードを取得する
	 */
	public String getInstalationPopularNameCd() {
		return instalationPopularNameCd;
	}

	/**
	 * 隠.設置先字通称コードをセットする
	 */
	public void setInstalationPopularNameCd(String instalationPopularNameCd) {
		this.instalationPopularNameCd = instalationPopularNameCd;
	}

	/**
	 * 隠.設置先字丁目コードを取得する
	 */
	public String getInstalationChomeCd() {
		return instalationChomeCd;
	}

	/**
	 * 隠.設置先字丁目コードをセットする
	 */
	public void setInstalationChomeCd(String instalationChomeCd) {
		this.instalationChomeCd = instalationChomeCd;
	}

	/**
	 * @return freeInput
	 */
	public String getFreeInput() {
		return freeInput;
	}

	/**
	 * @param freeInput 設定する freeInput
	 */
	public void setFreeInput(String freeInput) {
		this.freeInput = freeInput;
	}

	/**
	 * @return hinCd
	 */
	public String getHinCd() {
		return hinCd;
	}

	/**
	 * @param hinCd 設定する hinCd
	 */
	public void setHinCd(String hinCd) {
		this.hinCd = hinCd;
	}

	/**
	 * @return hinKbn
	 */
	public String getHinKbn() {
		return hinKbn;
	}

	/**
	 * @param hinKbn 設定する hinKbn
	 */
	public void setHinKbn(String hinKbn) {
		this.hinKbn = hinKbn;
	}

	/**
	 * @return hinKbnNm
	 */
	public String getHinKbnNm() {
		return hinKbnNm;
	}

	/**
	 * @param hinKbnNm 設定する hinKbnNm
	 */
	public void setHinKbnNm(String hinKbnNm) {
		this.hinKbnNm = hinKbnNm;
	}

	/**
	 * @return hinNm
	 */
	public String getHinNm() {
		return hinNm;
	}

	/**
	 * @param hinNm 設定する hinNm
	 */
	public void setHinNm(String hinNm) {
		this.hinNm = hinNm;
	}

	/**
	 * @return hinNum
	 */
	public String getHinNum() {
		return hinNum;
	}

	/**
	 * @param hinNum 設定する hinNum
	 */
	public void setHinNum(String hinNum) {
		this.hinNum = hinNum;
	}

	/**
	 * @return kata
	 */
	public String getKata() {
		return kata;
	}

	/**
	 * @param kata 設定する kata
	 */
	public void setKata(String kata) {
		this.kata = kata;
	}

	/**
	 * @return makerNm
	 */
	public String getMakerNm() {
		return makerNm;
	}

	/**
	 * @param makerNm 設定する makerNm
	 */
	public void setMakerNm(String makerNm) {
		this.makerNm = makerNm;
	}

	/**
	 * @return manufacturingNo
	 */
	public String getManufacturingNo() {
		return manufacturingNo;
	}

	/**
	 * @param manufacturingNo 設定する manufacturingNo
	 */
	public void setManufacturingNo(String manufacturingNo) {
		this.manufacturingNo = manufacturingNo;
	}

	/**
	 * @return price
	 */
	public String getPrice() {
		return price;
	}

	/**
	 * @param price 設定する price
	 */
	public void setPrice(String price) {
		this.price = price;
	}

	/**
	 * @return sechiJuShoDetail
	 */
	public String getSechiJuShoDetail() {
		return sechiJuShoDetail;
	}

	/**
	 * @param sechiJuShoDetail 設定する sechiJuShoDetail
	 */
	public void setSechiJuShoDetail(String sechiJuShoDetail) {
		this.sechiJuShoDetail = sechiJuShoDetail;
	}

	/**
	 * @return sechiJuShoDetailHidden
	 */
	public String getSechiJuShoDetailHidden() {
		return sechiJuShoDetailHidden;
	}

	/**
	 * @param sechiJuShoDetailHidden 設定する sechiJuShoDetailHidden
	 */
	public void setSechiJuShoDetailHidden(String sechiJuShoDetailHidden) {
		this.sechiJuShoDetailHidden = sechiJuShoDetailHidden;
	}

	/**
	 * @return sechiJuShoKanji
	 */
	public String getSechiJuShoKanji() {
		return sechiJuShoKanji;
	}

	/**
	 * @param sechiJuShoKanji 設定する sechiJuShoKanji
	 */
	public void setSechiJuShoKanji(String sechiJuShoKanji) {
		this.sechiJuShoKanji = sechiJuShoKanji;
	}

	/**
	 * @return sechiKbn
	 */
	public String getSechiKbn() {
		return sechiKbn;
	}

	/**
	 * @param sechiKbn 設定する sechiKbn
	 */
	public void setSechiKbn(String sechiKbn) {
		this.sechiKbn = sechiKbn;
	}

	/**
	 * @return sechiKbnNm
	 */
	public String getSechiKbnNm() {
		return sechiKbnNm;
	}

	/**
	 * @param sechiKbnNm 設定する sechiKbnNm
	 */
	public void setSechiKbnNm(String sechiKbnNm) {
		this.sechiKbnNm = sechiKbnNm;
	}

	/**
	 * @return sechishikucd
	 */
	public String getSechishikucd() {
		return sechishikucd;
	}

	/**
	 * @param sechishikucd 設定する sechishikucd
	 */
	public void setSechishikucd(String sechishikucd) {
		this.sechishikucd = sechishikucd;
	}

	/**
	 * @return sechizipNo
	 */
	public String getSechizipNo() {
		return sechizipNo;
	}

	/**
	 * @param sechizipNo 設定する sechizipNo
	 */
	public void setSechizipNo(String sechizipNo) {
		this.sechizipNo = sechizipNo;
	}

	/**
	 * @return sechizipNo1
	 */
	public String getSechizipNo1() {
		return sechizipNo1;
	}

	/**
	 * @param sechizipNo1 設定する sechizipNo1
	 */
	public void setSechizipNo1(String sechizipNo1) {
		this.sechizipNo1 = sechizipNo1;
	}

	/**
	 * @return sechizipNo2
	 */
	public String getSechizipNo2() {
		return sechizipNo2;
	}

	/**
	 * @param sechizipNo2 設定する sechizipNo2
	 */
	public void setSechizipNo2(String sechizipNo2) {
		this.sechizipNo2 = sechizipNo2;
	}

	/**
	 * @return kbnNam
	 */
	public String getKbnNam() {
		return kbnNam;
	}

	/**
	 * @param kbnNam 設定する kbnNam
	 */
	public void setKbnNam(String kbnNam) {
		this.kbnNam = kbnNam;
	}

	/**
	 * @return sechiKbnDisp
	 */
	public String getSechiKbnDisp() {
		return sechiKbnDisp;
	}

	/**
	 * @param sechiKbnDisp 設定する sechiKbnDisp
	 */
	public void setSechiKbnDisp(String sechiKbnDisp) {
		this.sechiKbnDisp = sechiKbnDisp;
	}

	/**
	 * @return suDisp
	 */
	public String getSuDisp() {
		return suDisp;
	}

	/**
	 * @param suDisp 設定する suDisp
	 */
	public void setSuDisp(String suDisp) {
		this.suDisp = suDisp;
	}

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

	/* 年式 */
	private String yearInput;
	/* 車両種類 */
	private String carType;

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

}