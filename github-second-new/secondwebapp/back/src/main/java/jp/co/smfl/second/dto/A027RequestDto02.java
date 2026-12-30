package jp.co.smfl.second.dto;

import java.io.Serializable;

/**
 * 概要： A027RequestDto02.java (郵便番号・住所検索画面リクエストDTO)
 * 作成者： wd802648
 * 作成日: 2026/11/06
 */
public class A027RequestDto02 implements Serializable {

	private static final long serialVersionUID = 1L;
	
	/* 郵便番号 */
	private String ankZip;
	
	/* 都道府県コード */
	private String knjtkkPm;
	
	/* 市区町村コード */
	private String knjskkPm;

	/* 大字通称コード */
	private String kazatuusyoPm;

	/* 字丁目コード */
	private String kazacyomePm;
	
	/* 住所漢字 */
	private String addressNm;
	
	private String constazacyomenm1 = "丁目";

	private String constazacyomenm2 = "－";
	
	private String mode;
	
	/*都道府県コード*/
	private String anktodofukencd ="";
	
	/*市区町村コード*/
	private String anksikucyosncd ="";
	
	/*大字通称コード*/
	private String ankazatuusyocd ="";
	
	/*字丁目コード*/
	private String ankazacyomecd ="";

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

	public String getMode() {
		return mode;
	}

	public void setMode(String mode) {
		this.mode = mode;
	}

	public String getAnkZip() {
		return ankZip;
	}

	public void setAnkZip(String ankZip) {
		this.ankZip = ankZip;
	}

	public String getKnjtkkPm() {
		return knjtkkPm;
	}

	public void setKnjtkkPm(String knjtkkPm) {
		this.knjtkkPm = knjtkkPm;
	}

	public String getKnjskkPm() {
		return knjskkPm;
	}

	public void setKnjskkPm(String knjskkPm) {
		this.knjskkPm = knjskkPm;
	}

	public String getKazatuusyoPm() {
		return kazatuusyoPm;
	}

	public void setKazatuusyoPm(String kazatuusyoPm) {
		this.kazatuusyoPm = kazatuusyoPm;
	}

	public String getKazacyomePm() {
		return kazacyomePm;
	}

	public void setKazacyomePm(String kazacyomePm) {
		this.kazacyomePm = kazacyomePm;
	}

	public String getAddressNm() {
		return addressNm;
	}

	public void setAddressNm(String addressNm) {
		this.addressNm = addressNm;
	}

	public String getConstazacyomenm1() {
		return constazacyomenm1;
	}

	public void setConstazacyomenm1(String constazacyomenm1) {
		this.constazacyomenm1 = constazacyomenm1;
	}

	public String getConstazacyomenm2() {
		return constazacyomenm2;
	}

	public void setConstazacyomenm2(String constazacyomenm2) {
		this.constazacyomenm2 = constazacyomenm2;
	}
}
