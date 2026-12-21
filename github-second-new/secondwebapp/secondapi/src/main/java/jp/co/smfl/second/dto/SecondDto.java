package jp.co.smfl.second.dto;

import java.io.Serializable;

/**
 * 概要： SecondDTO.java (SecondDTO)
 * 作成者： wd807033
 * 作成日: 2026/09/16
 * 変更履歴： 
 *   2026/09/16 wd807033 新規作成
 * 
 */
public class SecondDto implements Serializable {

	private static final long serialVersionUID = 1L;

	// SECONDサービスで利用されるテーブル名
	private String anktblname;

	// 処理フラグ
	private int numFlag;

	public int getNumFlag() {
		return numFlag;
	}

	public void setNumFlag(int numFlag) {
		this.numFlag = numFlag;
	}

	public String[] getAnktblname() {
		// return anktblname;
		if (anktblname == null || "".equals(anktblname)) {
			return null;
		}
		return anktblname.substring(1, (anktblname.length() - 1)).replace("'", "").split(",");
	}

	public void setAnktblname(String anktblname) {
		this.anktblname = anktblname;
	}
}