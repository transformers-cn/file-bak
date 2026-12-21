package jp.co.gesc.second.valueobject;

import java.io.Serializable;

/**
*
* File Name: UN1M059VO.java
*　　　　 
* Created: 2016/09/06
* Original Author: YinDedong
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2016/09/06		   YinDedong	FX注文書対応新規作成
**/
public class A037VO implements Serializable {

	private static final long serialVersionUID = 1L;

	private String id;// IP区分
	private String ipKbn;// IP区分
	private String ipAddress;// IPアドレス
	
	
	/**
	 * @return the id
	 */
	public String getId() {
		return id;
	}
	/**
	 * @param id the id to set
	 */
	public void setId(String id) {
		this.id = id;
	}
	/**
	 * @return the ipKbn
	 */
	public String getIpKbn() {
		return ipKbn;
	}
	/**
	 * @param ipKbn the ipKbn to set
	 */
	public void setIpKbn(String ipKbn) {
		this.ipKbn = ipKbn;
	}
	/**
	 * @return the ipAddress
	 */
	public String getIpAddress() {
		return ipAddress;
	}
	/**
	 * @param ipAddress the ipAddress to set
	 */
	public void setIpAddress(String ipAddress) {
		this.ipAddress = ipAddress;
	}
	
	

}