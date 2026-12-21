package jp.co.smfl.second.dto;

/**
 * 概要： C001ResponseDto.java (SSO検索DTO)
 * 作成者： wd807033
 * 作成日: 2026/10/13
 * 変更履歴： 
 *   2026/10/13 wd807033 新規作成
 * 
 */
public class C001ResponseDto {
	/** 担当者コード */
	private String contact_CD;
	/** SSO ID */
	private String ssO;

	/** 担当者名 */
	private String contact;

	/** CSV抽出特権 */
	private String ankkk01;

	/** SECOND+ */
	private String ankkk06;

	public String getAnkkk06() {
		return ankkk06;
	}

	public void setAnkkk06(String ankkk06) {
		this.ankkk06 = ankkk06;
	}

	/**
	 * @return ankkk01
	 */
	public String getAnkkk01() {
		return ankkk01;
	}

	/**
	 * @param ankkk01 設定する ankkk01
	 */
	public void setAnkkk01(String ankkk01) {
		this.ankkk01 = ankkk01;
	}

	public String getContact_CD() {
		return contact_CD;
	}

	public void setContact_CD(String contact_CD) {
		this.contact_CD = contact_CD;
	}

	public String getSsO() {
		return ssO;
	}

	public void setSsO(String ssO) {
		this.ssO = ssO;
	}

	public String getContact() {
		return contact;
	}

	public void setContact(String contact) {
		this.contact = contact;
	}
}
