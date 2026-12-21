package jp.co.gesc.second.valueobject;

import java.io.Serializable;

/**
 * 
 * File Name: EOTListVO.java (満了予定契約件数)
*-----------------------------------------------------------
* When        CHG.NUM  		Who            Why
*-----------------------------------------------------------
*　1.0		2013/11/12		liq   　     新規作成
**/
public class EOTListVO implements Serializable {
	
	private static final long serialVersionUID = 1L;
	
	/** 年 */
	private String ankyear;
	
	/** 一次リース件数 */
	private String oneankmanriocount;
	
	/** 再リース件数 */
	private String twoankmanriocount;
	
	public String getAnkyear() {
		return ankyear;
	}
	public void setAnkyear(String ankyear) {
		this.ankyear = ankyear;
	}
	public String getOneankmanriocount() {
		return oneankmanriocount;
	}
	public void setOneankmanriocount(String oneankmanriocount) {
		this.oneankmanriocount = oneankmanriocount;
	}
	public String getTwoankmanriocount() {
		return twoankmanriocount;
	}
	public void setTwoankmanriocount(String twoankmanriocount) {
		this.twoankmanriocount = twoankmanriocount;
	}
}
