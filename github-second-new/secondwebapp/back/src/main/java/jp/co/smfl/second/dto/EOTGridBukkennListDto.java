package jp.co.smfl.second.dto;

import java.io.Serializable;

/**
 * 概要： EOTGridBukkennListDTO.java (満了予定契約)
 * 作成者： wd807033
 * 作成日: 2026/09/14
 * 変更履歴： 
 *   2026/09/14 wd807033 新規作成
 * 
 */
public class EOTGridBukkennListDto implements Serializable {

	private static final long serialVersionUID = 1L;

	/**
	 * 契約営業部コード
	 */
	private String ankkeieigcd;

	/**
	 * 契約番号
	 */
	private String ankkeino;

	/**
	 * 検収番号
	 */
	private String ankkenno;

	/**
	 * 業務区分
	 */
	private String ankgkbn;

	/**
	 * ステータス
	 */
	private String anksts_b;

	/**
	 * 物件番号
	 */
	private String ankbushucd;

	/**
	 * 物件名
	 */
	private String knjbushukjnm;

	/**
	 * メーカー名
	 */
	private String knjmekanm;

	/**
	 * 型式
	 */
	private String ankkata;

	/**
	 * 台数
	 */
	private String numtaisuu;

	/**
	 * 物件設置先住所
	 */
	private String knjsechijusho;

	/**
	 * 製造番号
	 */
	private String ankseizaonum;

	/**
	 * @return ankbushucd
	 */
	public String getAnkbushucd() {
		return ankbushucd;
	}

	/**
	 * @param ankbushucd 設定する ankbushucd
	 */
	public void setAnkbushucd(String ankbushucd) {
		this.ankbushucd = ankbushucd;
	}

	/**
	 * @return ankgkbn
	 */
	public String getAnkgkbn() {
		return ankgkbn;
	}

	/**
	 * @param ankgkbn 設定する ankgkbn
	 */
	public void setAnkgkbn(String ankgkbn) {
		this.ankgkbn = ankgkbn;
	}

	/**
	 * @return ankkata
	 */
	public String getAnkkata() {
		return ankkata;
	}

	/**
	 * @param ankkata 設定する ankkata
	 */
	public void setAnkkata(String ankkata) {
		this.ankkata = ankkata;
	}

	/**
	 * @return ankkeieigcd
	 */
	public String getAnkkeieigcd() {
		return ankkeieigcd;
	}

	/**
	 * @param ankkeieigcd 設定する ankkeieigcd
	 */
	public void setAnkkeieigcd(String ankkeieigcd) {
		this.ankkeieigcd = ankkeieigcd;
	}

	/**
	 * @return ankkeino
	 */
	public String getAnkkeino() {
		return ankkeino;
	}

	/**
	 * @param ankkeino 設定する ankkeino
	 */
	public void setAnkkeino(String ankkeino) {
		this.ankkeino = ankkeino;
	}

	/**
	 * @return ankkenno
	 */
	public String getAnkkenno() {
		return ankkenno;
	}

	/**
	 * @param ankkenno 設定する ankkenno
	 */
	public void setAnkkenno(String ankkenno) {
		this.ankkenno = ankkenno;
	}

	/**
	 * @return ankseizaonum
	 */
	public String getAnkseizaonum() {
		return ankseizaonum;
	}

	/**
	 * @param ankseizaonum 設定する ankseizaonum
	 */
	public void setAnkseizaonum(String ankseizaonum) {
		this.ankseizaonum = ankseizaonum;
	}

	/**
	 * @return anksts_b
	 */
	public String getAnksts_b() {
		return anksts_b;
	}

	/**
	 * @param anksts_b 設定する anksts_b
	 */
	public void setAnksts_b(String anksts_b) {
		this.anksts_b = anksts_b;
	}

	/**
	 * @return knjbushukjnm
	 */
	public String getKnjbushukjnm() {
		return knjbushukjnm;
	}

	/**
	 * @param knjbushukjnm 設定する knjbushukjnm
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
	 * @param knjmekanm 設定する knjmekanm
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
	 * @param knjsechijusho 設定する knjsechijusho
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
	 * @param numtaisuu 設定する numtaisuu
	 */
	public void setNumtaisuu(String numtaisuu) {
		this.numtaisuu = numtaisuu;
	}

}
