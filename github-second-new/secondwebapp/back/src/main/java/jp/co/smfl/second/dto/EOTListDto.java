package jp.co.smfl.second.dto;

import java.io.Serializable;

/**
 * 概要： EOTListDTO.java (満了予定契約件数)
 * 作成者： wd807033
 * 作成日: 2026/09/16
 * 変更履歴： 
 *   2026/09/16 wd807033 新規作成
 * 
 */
public class EOTListDto implements Serializable {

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
