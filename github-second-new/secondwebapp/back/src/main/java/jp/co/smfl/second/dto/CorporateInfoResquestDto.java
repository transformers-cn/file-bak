package jp.co.smfl.second.dto;

import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Data;

/**
 * 概要： CorporateInfoResquestDto.java (法人検索条件DTO) 
 * 作成者： wd807033 
 * 作成日: 2026/12/01
 * 変更履歴： 
 * 	2026/12/01 wd807033 新規作成
 * 
 */
//@Data
public class CorporateInfoResquestDto implements Serializable {

	private static final long serialVersionUID = 5997502572955719431L;

	// 商号又は名称
	private String name;
	// 所在地
	private String address;
	// 電話番号
	private String telephone;
	// 郵便番号
	private String postCode;
	// 業種
	private String industry;
	// 支店を含む
	private boolean branch;
	// 閉鎖を含む
	private boolean closed;
	// レスポンスをソート
	private String sortOrder;
	// 昇順でソート
	private boolean isPositiveOrder;
	// 都道府県名
	private String prefecture;
	
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public String getTelephone() {
		return telephone;
	}
	public void setTelephone(String telephone) {
		this.telephone = telephone;
	}
	public String getPostCode() {
		return postCode;
	}
	public void setPostCode(String postCode) {
		this.postCode = postCode;
	}
	public String getIndustry() {
		return industry;
	}
	public void setIndustry(String industry) {
		this.industry = industry;
	}
	public boolean isBranch() {
		return branch;
	}
	public void setBranch(boolean branch) {
		this.branch = branch;
	}
	public boolean isClosed() {
		return closed;
	}
	public void setClosed(boolean closed) {
		this.closed = closed;
	}
	public String getSortOrder() {
		return sortOrder;
	}
	public void setSortOrder(String sortOrder) {
		this.sortOrder = sortOrder;
	}
	@JsonProperty("isPositiveOrder")
	public boolean isPositiveOrder() {
		return isPositiveOrder;
	}
	@JsonProperty("isPositiveOrder")
	public void setIsPositiveOrder(boolean isPositiveOrder) {
		this.isPositiveOrder = isPositiveOrder;
	}
	public String getPrefecture() {
		return prefecture;
	}
	public void setPrefecture(String prefecture) {
		this.prefecture = prefecture;
	}

}
