package jp.co.gesc.second.valueobject;

import java.io.Serializable;

/**
* 
* File Name: A038VO01.java (FX注文書物件情報VO)
*　　　　 
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2016/9/18		 shanyi		         新規作成
**/

public class A038VO01 implements Serializable {
	
	/** 申込番号 */
	private String aplNo;

	/** 連番 */
	private String seqNo;
	
	/** 品名 */
	private String propertyInf;
	
	/** 納入場所 */
	private String instalationLocation;
	
	/** 数量 */
	private String propertyNum;
	
	/** 単価 */
	private String propertyPrice;
	
	/** 販売会社 */
	private String sallingCompany;
	
	/** 金額 */
	private String propertyPriceSum;

	public String getAplNo() {
		return aplNo;
	}

	public void setAplNo(String aplNo) {
		this.aplNo = aplNo;
	}

	public String getSeqNo() {
		return seqNo;
	}

	public void setSeqNo(String seqNo) {
		this.seqNo = seqNo;
	}

	public String getPropertyInf() {
		return propertyInf;
	}

	public void setPropertyInf(String propertyInf) {
		this.propertyInf = propertyInf;
	}

	public String getInstalationLocation() {
		return instalationLocation;
	}

	public void setInstalationLocation(String instalationLocation) {
		this.instalationLocation = instalationLocation;
	}

	public String getPropertyNum() {
		return propertyNum;
	}

	public void setPropertyNum(String propertyNum) {
		this.propertyNum = propertyNum;
	}

	public String getPropertyPrice() {
		return propertyPrice;
	}

	public void setPropertyPrice(String propertyPrice) {
		this.propertyPrice = propertyPrice;
	}

	public String getSallingCompany() {
		return sallingCompany;
	}

	public void setSallingCompany(String sallingCompany) {
		this.sallingCompany = sallingCompany;
	}

	public String getPropertyPriceSum() {
		return propertyPriceSum;
	}

	public void setPropertyPriceSum(String propertyPriceSum) {
		this.propertyPriceSum = propertyPriceSum;
	}
	
}