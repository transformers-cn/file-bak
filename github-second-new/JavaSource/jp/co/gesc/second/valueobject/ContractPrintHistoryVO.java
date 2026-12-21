package jp.co.gesc.second.valueobject;

import java.io.Serializable;

/**
* File Name: ContractPrintHistoryVO.java (契約書出力履歴VO)
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2014/04/08			Jiangmq		GEA3-SECOND No.28:デジタル契約書出力ステータスをITOへ反映
**/

public class ContractPrintHistoryVO implements Serializable {

	/**	整理番号 */
	private String ankseino;

	/** GUかどうか判定フラグ(0：GUなし、1：GUあり) */
	private String isGUcd;

	public String getAnkseino() {
		return ankseino;
	}

	public void setAnkseino(String ankseino) {
		this.ankseino = ankseino;
	}

	public String getIsGUcd() {
		return isGUcd;
	}

	public void setIsGUcd(String isGUcd) {
		this.isGUcd = isGUcd;
	}
}
