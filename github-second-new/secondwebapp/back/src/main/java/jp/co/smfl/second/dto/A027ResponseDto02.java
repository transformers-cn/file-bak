package jp.co.smfl.second.dto;

import java.io.Serializable;

/**
 * 概要： A027ResponseDto02.java (郵便番号・住所検索画面レスポンスDTO)
 * 作成者： wd802648
 * 作成日: 2026/11/06
 */
public class A027ResponseDto02 implements Serializable {

	private static final long serialVersionUID = 1L;

	/*　↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓ A02702機能使用 ↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓ */
	/* 郵便番号 */
	private String ankZip = "";

	/* 住所コード */
	private String ankjyusyocd = "";

	/* 都道府県コード */
	private String anktodofukencd = "";

	/* 市区町村コード */
	private String anksikucyosncd = "";

	/* 大字通称コード */
	private String ankazatuusyocd = "";

	/* 字丁目コード */
	private String ankazacyomecd = "";

	/* 都道府県名 */
	private String anktodofukennm = "";

	/* 市区町村名 */
	private String anksikucyosnnm = "";

	/* 大字通称名 */
	private String ankazatuusyonm = "";

	/* 字丁目名 */
	private String ankazacyomenm = "";

	/* 都道府県カナ */
	private String anktodofukenkn = "";

	/* 市区町村カナ */
	private String anksikucyosnkn = "";

	/* 大字通称カナ */
	private String ankazatuusyokn = "";

	/* 字丁目カナ */
	private String ankazacyomekn = "";
	
	/* 住所漢字 */
	private String addressKanjiNm;
	
	/* 住所カナ */
	private String addressKanaNm;
	
	public String getAnkZip() {
		return ankZip;
	}

	public void setAnkZip(String ankZip) {
		this.ankZip = ankZip;
	}

	public String getAnkjyusyocd() {
		return ankjyusyocd;
	}

	public void setAnkjyusyocd(String ankjyusyocd) {
		this.ankjyusyocd = ankjyusyocd;
	}

	public String getAnktodofukencd() {
		return anktodofukencd;
	}

	public void setAnktodofukencd(String anktodofukencd) {
		this.anktodofukencd = anktodofukencd;
	}

	public String getAnksikucyosncd() {
		return anksikucyosncd;
	}

	public void setAnksikucyosncd(String anksikucyosncd) {
		this.anksikucyosncd = anksikucyosncd;
	}

	public String getAnkazatuusyocd() {
		return ankazatuusyocd;
	}

	public void setAnkazatuusyocd(String ankazatuusyocd) {
		this.ankazatuusyocd = ankazatuusyocd;
	}

	public String getAnkazacyomecd() {
		return ankazacyomecd;
	}

	public void setAnkazacyomecd(String ankazacyomecd) {
		this.ankazacyomecd = ankazacyomecd;
	}

	public String getAnktodofukennm() {
		return anktodofukennm;
	}

	public void setAnktodofukennm(String anktodofukennm) {
		this.anktodofukennm = anktodofukennm;
	}

	public String getAnksikucyosnnm() {
		return anksikucyosnnm;
	}

	public void setAnksikucyosnnm(String anksikucyosnnm) {
		this.anksikucyosnnm = anksikucyosnnm;
	}

	public String getAnkazatuusyonm() {
		return ankazatuusyonm;
	}

	public void setAnkazatuusyonm(String ankazatuusyonm) {
		this.ankazatuusyonm = ankazatuusyonm;
	}

	public String getAnkazacyomenm() {
		return ankazacyomenm;
	}

	public void setAnkazacyomenm(String ankazacyomenm) {
		this.ankazacyomenm = ankazacyomenm;
	}

	public String getAnktodofukenkn() {
		return anktodofukenkn;
	}

	public void setAnktodofukenkn(String anktodofukenkn) {
		this.anktodofukenkn = anktodofukenkn;
	}

	public String getAnksikucyosnkn() {
		return anksikucyosnkn;
	}

	public void setAnksikucyosnkn(String anksikucyosnkn) {
		this.anksikucyosnkn = anksikucyosnkn;
	}

	public String getAnkazatuusyokn() {
		return ankazatuusyokn;
	}

	public void setAnkazatuusyokn(String ankazatuusyokn) {
		this.ankazatuusyokn = ankazatuusyokn;
	}

	public String getAnkazacyomekn() {
		return ankazacyomekn;
	}

	public void setAnkazacyomekn(String ankazacyomekn) {
		this.ankazacyomekn = ankazacyomekn;
	}

	public String getAddressKanjiNm() {
		return addressKanjiNm;
	}

	public void setAddressKanjiNm(String addressKanjiNm) {
		this.addressKanjiNm = addressKanjiNm;
	}

	public String getAddressKanaNm() {
		return addressKanaNm;
	}

	public void setAddressKanaNm(String addressKanaNm) {
		this.addressKanaNm = addressKanaNm;
	}
	/*　↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑ A02702機能使用 ↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑↑ */


	/*　↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓ A02702以外の機能使用 ↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓↓ */
	/* 市区コード */
	private String ankShikucd = "";

	/* 都道府県漢字地名 */
	private String knjTdkanji = "";

	/* 都道府県カナ地名 */
	private String ankTdkana = "";

	/* 市区郡町村漢字地名 */
	private String knjSkkanji = "";

	/* 市区郡町村カナ地名 */
	private String ankSkkana = "";

	/* 町域漢字地名 */
	private String knjMckanji = "";

	/* 町域カナ地名 */
	private String ankMckana = "";

	private String selectId = "";

	private String dispName = "";

	/* 県コード */
	private String anktokencd = "";

	/* ＪＩＳコード */
	private String ankjis = "";

	private String zipNo1 = "";
	private String zipNo2 = "";

	/* 住所漢字 */
	private String addressNm = "";
	/* 大字通称 */
	private String kazatuusyo = "";

	/* 字丁目 */
	private String kazacyome = "";
	/* 都道府県コード */
	private String knjtkkPm = "";

	/* 市区町村コード */
	private String knjskkPm = "";

	/* 大字通称コード */
	private String kazatuusyoPm = "";

	/* 字丁目コード */
	private String kazacyomePm = "";

	/** 法人カナ名 */
	private String applicantKanaNm;

	/** 番地以降漢字 */
	private String addRikaNm;

	private String constazacyomenm1 = "丁目";

	private String constazacyomenm2 = "－";
	
	/**漢字（一段目）複数*/
	private String knjAddr1 = "";
	
	/**漢字（二段目）複数*/
	private String knjAddr2 = "";
	
	/**カナ（一段目）複数*/
	private String ankAddr1 = "";
	
	/**カナ（二段目）複数*/
	private String ankAddr2 = "";
	
	/** 検索結果の郵便番号1 */
	private String resultZipNo1 = "";
	
	/** 検索結果の郵便番号2 */
	private String resultZipNo2 = "";

	

	/**
	 * @return 都道府県コード
	 */
	public String getKnjtkkPm() {
		return knjtkkPm;
	}

	/**
	 * @param 都道府県コードをセットする
	 */
	public void setKnjtkkPm(String knjtkkPm) {
		this.knjtkkPm = knjtkkPm;
	}

	/**
	 * @return 市区町村
	 */
	public String getKnjskkPm() {
		return knjskkPm;
	}

	/**
	 * @param 市区町村をセットする
	 */
	public void setKnjskkPm(String knjskkPm) {
		this.knjskkPm = knjskkPm;
	}

	/**
	 * @return 大字通称
	 */
	public String getKazatuusyoPm() {
		return kazatuusyoPm;
	}

	/**
	 * @param 大字通称をセットする
	 */
	public void setKazatuusyoPm(String kazatuusyoPm) {
		this.kazatuusyoPm = kazatuusyoPm;
	}

	/**
	 * @return 字丁目
	 */
	public String getKazacyomePm() {
		return kazacyomePm;
	}

	/**
	 * @param 字丁目をセットする
	 */
	public void setKazacyomePm(String kazacyomePm) {
		this.kazacyomePm = kazacyomePm;
	}

	/**
	 * @return 大字通称
	 */
	public String getKazatuusyo() {
		return kazatuusyo;
	}

	/**
	 * @param kazatuusyo 大字通称
	 */
	public void setKazatuusyo(String kazatuusyo) {
		this.kazatuusyo = kazatuusyo;
	}

	/**
	 * @return 字丁目
	 */
	public String getKazacyome() {
		return kazacyome;
	}

	/**
	 * @param kazacyome 字丁目
	 */
	public void setKazacyome(String kazacyome) {
		this.kazacyome = kazacyome;
	}

	/**
	 * 住所漢字を取得する
	 */
	public String getAddressNm() {
		return addressNm;
	}

	/**
	 * 住所漢字をセットする
	 */
	public void setAddressNm(String addressNm) {
		this.addressNm = addressNm;
	}

	/**
	 * @return ankMckana
	 */
	public String getAnkMckana() {
		return ankMckana;
	}

	/**
	 * @param ankMckana 設定する ankMckana
	 */
	public void setAnkMckana(String ankMckana) {
		this.ankMckana = ankMckana;
	}

	/**
	 * @return ankShikucd
	 */
	public String getAnkShikucd() {
		return ankShikucd;
	}

	/**
	 * @param ankShikucd 設定する ankShikucd
	 */
	public void setAnkShikucd(String ankShikucd) {
		this.ankShikucd = ankShikucd;
	}

	/**
	 * @return ankSkkana
	 */
	public String getAnkSkkana() {
		return ankSkkana;
	}

	/**
	 * @param ankSkkana 設定する ankSkkana
	 */
	public void setAnkSkkana(String ankSkkana) {
		this.ankSkkana = ankSkkana;
	}

	/**
	 * @return ankTdkana
	 */
	public String getAnkTdkana() {
		return ankTdkana;
	}

	/**
	 * @param ankTdkana 設定する ankTdkana
	 */
	public void setAnkTdkana(String ankTdkana) {
		this.ankTdkana = ankTdkana;
	}

	/**
	 * @return knjMckanji
	 */
	public String getKnjMckanji() {
		return knjMckanji;
	}

	/**
	 * @param knjMckanji 設定する knjMckanji
	 */
	public void setKnjMckanji(String knjMckanji) {
		this.knjMckanji = knjMckanji;
	}

	/**
	 * @return knjSkkanji
	 */
	public String getKnjSkkanji() {
		return knjSkkanji;
	}

	/**
	 * @param knjSkkanji 設定する knjSkkanji
	 */
	public void setKnjSkkanji(String knjSkkanji) {
		this.knjSkkanji = knjSkkanji;
	}

	/**
	 * @return knjTdkanji
	 */
	public String getKnjTdkanji() {
		return knjTdkanji;
	}

	/**
	 * @param knjTdkanji 設定する knjTdkanji
	 */
	public void setKnjTdkanji(String knjTdkanji) {
		this.knjTdkanji = knjTdkanji;
	}

	/**
	 * @return dispName
	 */
	public String getDispName() {
		return dispName;
	}

	/**
	 * @param dispName 設定する dispName
	 */
	public void setDispName(String dispName) {
		this.dispName = dispName;
	}

	/**
	 * @return selectId
	 */
	public String getSelectId() {
		return selectId;
	}

	/**
	 * @param selectId 設定する selectId
	 */
	public void setSelectId(String selectId) {
		this.selectId = selectId;
	}

	public String getAnkjis() {
		return ankjis;
	}

	public void setAnkjis(String ankjis) {
		this.ankjis = ankjis;
	}

	public String getAnktokencd() {
		return anktokencd;
	}

	public void setAnktokencd(String anktokencd) {
		this.anktokencd = anktokencd;
	}

	public String getZipNo1() {
		return zipNo1;
	}

	public void setZipNo1(String zipNo1) {
		this.zipNo1 = zipNo1;
	}

	public String getZipNo2() {
		return zipNo2;
	}

	public void setZipNo2(String zipNo2) {
		this.zipNo2 = zipNo2;
	}

	/**
	 * 法人カナ名 を取得する
	 */
	public String getApplicantKanaNm() {
		return applicantKanaNm;
	}

	/**
	 * 法人カナ名 をセットする
	 */
	public void setApplicantKanaNm(String applicantKanaNm) {
		this.applicantKanaNm = applicantKanaNm;
	}

	/**
	 * 番地以降漢字 を取得する
	 */
	public String getAddRikaNm() {
		return addRikaNm;
	}

	/**
	 * 番地以降漢字 をセットする
	 */
	public void setAddRikaNm(String addRikaNm) {
		this.addRikaNm = addRikaNm;
	}

	/**
	 * @return the constazacyomenm1
	 */
	public String getConstazacyomenm1() {
		return constazacyomenm1;
	}

	/**
	 * @param constazacyomenm1 the constazacyomenm1 to set
	 */
	public void setConstazacyomenm1(String constazacyomenm1) {
		this.constazacyomenm1 = constazacyomenm1;
	}

	/**
	 * @return the constazacyomenm2
	 */
	public String getConstazacyomenm2() {
		return constazacyomenm2;
	}

	/**
	 * @param constazacyomenm2 the constazacyomenm2 to set
	 */
	public void setConstazacyomenm2(String constazacyomenm2) {
		this.constazacyomenm2 = constazacyomenm2;
	}

	public String getKnjAddr1() {
		return knjAddr1;
	}

	public void setKnjAddr1(String knjAddr1) {
		this.knjAddr1 = knjAddr1;
	}

	public String getKnjAddr2() {
		return knjAddr2;
	}

	public void setKnjAddr2(String knjAddr2) {
		this.knjAddr2 = knjAddr2;
	}

	public String getAnkAddr1() {
		return ankAddr1;
	}

	public void setAnkAddr1(String ankAddr1) {
		this.ankAddr1 = ankAddr1;
	}

	public String getAnkAddr2() {
		return ankAddr2;
	}

	public void setAnkAddr2(String ankAddr2) {
		this.ankAddr2 = ankAddr2;
	}

	public String getResultZipNo1() {
		return resultZipNo1;
	}

	public void setResultZipNo1(String resultZipNo1) {
		this.resultZipNo1 = resultZipNo1;
	}

	public String getResultZipNo2() {
		return resultZipNo2;
	}

	public void setResultZipNo2(String resultZipNo2) {
		this.resultZipNo2 = resultZipNo2;
	}

}