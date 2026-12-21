package jp.co.gesc.second.valueobject;

import java.io.Serializable;

/**
* 
* File Name: A039VO01.java (注文書物件情報VO)
*　　　　 
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2018/07/06		 ShanYi		         新規作成
**/

public class A039VO01 implements Serializable {

	/** 物件名、メーカー名、型式（品番） */
	private String propertyInf;
	
	/** 数量 */
	private String propertyNum;
	
	/** 単価 */
	private String propertyPrice;
	
	/** 金額 (単価*数量) */
	private String propertyPriceSum;

	public String getPropertyInf() {
		return propertyInf;
	}

	public void setPropertyInf(String propertyInf) {
		this.propertyInf = propertyInf;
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

	public String getPropertyPriceSum() {
		return propertyPriceSum;
	}

	public void setPropertyPriceSum(String propertyPriceSum) {
		this.propertyPriceSum = propertyPriceSum;
	}
	
}