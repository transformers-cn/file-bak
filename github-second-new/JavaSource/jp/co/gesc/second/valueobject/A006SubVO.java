package jp.co.gesc.second.valueobject;

import java.io.Serializable;

import jp.co.gesc.base.util.StringUtil;

/**
*
* File Name: A006SubVO.java (契約内容照会物件VO)
*　　　　 
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		  2008/7/8		   JiangHaoRan		新規作成
**/
public class A006SubVO implements Serializable {

	/**
	 * 物件番号
	 */
	private String ankbushucd;

	/**
	 * 商品名
	 */
	private String knjbushukjnm;

	/**
	 * メーカー
	 */
	private String knjmekanm;

	/**
	 * 製造番号
	 */
	private String ankseizaonum;

	/**
	 * 型式
	 */
	private String ankkata;

	/**
	 * 台数
	 */
	private String numtaisuu;

	/**
	 * 設置先
	 */
	private String knjsechijusho;

	/**
	 * 検収番号
	 */
	private String ankkenno;
	
	/** ステータス(物件) */
	private String anksts_b;

	/**
	 * @return ankbushucd
	 */
	public String getAnkbushucd() {
		return ankbushucd;
	}

	/**
	 * @param ankbushucd
	 *            設定する ankbushucd
	 */
	public void setAnkbushucd(String ankbushucd) {
		this.ankbushucd = ankbushucd;
	}

	/**
	 * @return ankkata
	 */
	public String getAnkkata() {
		return ankkata;
	}

	/**
	 * @param ankkata
	 *            設定する ankkata
	 */
	public void setAnkkata(String ankkata) {
		this.ankkata = ankkata;
	}

	/**
	 * @return ankseizaonum
	 */
	public String getAnkseizaonum() {
		return ankseizaonum;
	}

	/**
	 * @param ankseizaonum
	 *            設定する ankseizaonum
	 */
	public void setAnkseizaonum(String ankseizaonum) {
		this.ankseizaonum = ankseizaonum;
	}

	/**
	 * @return knjbushukjnm
	 */
	public String getKnjbushukjnm() {
		return knjbushukjnm;
	}

	/**
	 * @param knjbushukjnm
	 *            設定する knjbushukjnm
	 */
	public void setKnjbushukjnm(String knjbushukjnm) {
		this.knjbushukjnm = knjbushukjnm;
	}

	/**
	 * @return knjmekanm
	 */
	public String getKnjmekanm() {
		return knjmekanm;
	}

	/**
	 * @param knjmekanm
	 *            設定する knjmekanm
	 */
	public void setKnjmekanm(String knjmekanm) {
		this.knjmekanm = knjmekanm;
	}

	/**
	 * @return knjsechijusho
	 */
	public String getKnjsechijusho() {
		return knjsechijusho;
	}

	/**
	 * @param knjsechijusho
	 *            設定する knjsechijusho
	 */
	public void setKnjsechijusho(String knjsechijusho) {
		this.knjsechijusho = knjsechijusho;
	}

	/**
	 * @return numtaisuu
	 */
	public String getNumtaisuu() {
		return numtaisuu;
	}

	/**
	 * @param numtaisuu
	 *            設定する numtaisuu
	 */
	public void setNumtaisuu(String numtaisuu) {
		this.numtaisuu = numtaisuu;
	}

	/**
	 * @return ankkenno
	 */
	public String getAnkkenno() {
		return ankkenno;
	}

	/**
	 * @param ankkenno
	 *            設定する ankkenno
	 */
	public void setAnkkenno(String ankkenno) {
		this.ankkenno = ankkenno;
	}

	public String getAnksts_b() {
		return anksts_b;
	}

	public void setAnksts_b(String anksts_b) {
		this.anksts_b = anksts_b;
	}

}
