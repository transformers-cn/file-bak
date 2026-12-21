//Classification: GE Confidential
package jp.co.gesc.second.valueobject;

import java.io.Serializable;

/**
*
* File Name: A027VO02.java (‚v‚d‚a\(Šé‹Æî•ñ“ü—Í)VO)
*@@@@ 
* Created: 2010/04/08
* Original Author: HUDONG(DHC)
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date: 2009/02/24 07:45:37 $
* Last Modify $Modtime: $
* $Workfile: $
* $Revision: 1.1 $
* $Author: dhconadmin $
*-----------------------------------------------------------
*@Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2010/04/08			HUDONG			V‹Kì¬
**/
public class A027VO02 implements Serializable {

	/*s‹æƒR[ƒh*/
	private String ankShikucd = "";

	/*—X•Ö”Ô†*/
	private String ankZip = "";
	
	/*“s“¹•{Œ§Š¿š’n–¼*/
	private String knjTdkanji = "";
	
	/*“s“¹•{Œ§ƒJƒi’n–¼*/
	private String ankTdkana = "";
	
	/*s‹æŒS’¬‘ºŠ¿š’n–¼*/
	private String knjSkkanji = "";
	
	/*s‹æŒS’¬‘ºƒJƒi’n–¼*/
	private String ankSkkana = "";
	
	/*’¬ˆæŠ¿š’n–¼*/
	private String knjMckanji = "";
	
	/*’¬ˆæƒJƒi’n–¼*/
	private String ankMckana = "";

	private String selectId = "";
	
	private String dispName = "";
	

	/* Œ§ƒR[ƒh*/
	private String anktokencd = "";
	
	/*‚i‚h‚rƒR[ƒh*/
	private String ankjis = "";
	
	
	private String zipNo1 = "";
	private String zipNo2 = "";
	
	
	/**
	 * @return ankMckana
	 */
	public String getAnkMckana() {
		return ankMckana;
	}

	/**
	 * @param ankMckana İ’è‚·‚é ankMckana
	 */
	public void setAnkMckana(String ankMckana) {
		this.ankMckana = ankMckana;
	}

	/**
	 * @return ankShikucd
	 */
	public String getAnkShikucd() {
		return ankShikucd;
	}

	/**
	 * @param ankShikucd İ’è‚·‚é ankShikucd
	 */
	public void setAnkShikucd(String ankShikucd) {
		this.ankShikucd = ankShikucd;
	}

	/**
	 * @return ankSkkana
	 */
	public String getAnkSkkana() {
		return ankSkkana;
	}

	/**
	 * @param ankSkkana İ’è‚·‚é ankSkkana
	 */
	public void setAnkSkkana(String ankSkkana) {
		this.ankSkkana = ankSkkana;
	}

	/**
	 * @return ankTdkana
	 */
	public String getAnkTdkana() {
		return ankTdkana;
	}

	/**
	 * @param ankTdkana İ’è‚·‚é ankTdkana
	 */
	public void setAnkTdkana(String ankTdkana) {
		this.ankTdkana = ankTdkana;
	}

	/**
	 * @return ankZip
	 */
	public String getAnkZip() {
		return ankZip;
	}

	/**
	 * @param ankZip İ’è‚·‚é ankZip
	 */
	public void setAnkZip(String ankZip) {
		this.ankZip = ankZip;
	}

	/**
	 * @return knjMckanji
	 */
	public String getKnjMckanji() {
		return knjMckanji;
	}

	/**
	 * @param knjMckanji İ’è‚·‚é knjMckanji
	 */
	public void setKnjMckanji(String knjMckanji) {
		this.knjMckanji = knjMckanji;
	}

	/**
	 * @return knjSkkanji
	 */
	public String getKnjSkkanji() {
		return knjSkkanji;
	}

	/**
	 * @param knjSkkanji İ’è‚·‚é knjSkkanji
	 */
	public void setKnjSkkanji(String knjSkkanji) {
		this.knjSkkanji = knjSkkanji;
	}

	/**
	 * @return knjTdkanji
	 */
	public String getKnjTdkanji() {
		return knjTdkanji;
	}

	/**
	 * @param knjTdkanji İ’è‚·‚é knjTdkanji
	 */
	public void setKnjTdkanji(String knjTdkanji) {
		this.knjTdkanji = knjTdkanji;
	}

	/**
	 * @return dispName
	 */
	public String getDispName() {
		return dispName;
	}

	/**
	 * @param dispName İ’è‚·‚é dispName
	 */
	public void setDispName(String dispName) {
		this.dispName = dispName;
	}

	/**
	 * @return selectId
	 */
	public String getSelectId() {
		return selectId;
	}

	/**
	 * @param selectId İ’è‚·‚é selectId
	 */
	public void setSelectId(String selectId) {
		this.selectId = selectId;
	}

	public String getAnkjis() {
		return ankjis;
	}

	public void setAnkjis(String ankjis) {
		this.ankjis = ankjis;
	}

	public String getAnktokencd() {
		return anktokencd;
	}

	public void setAnktokencd(String anktokencd) {
		this.anktokencd = anktokencd;
	}

	public String getZipNo1() {
		return zipNo1;
	}

	public void setZipNo1(String zipNo1) {
		this.zipNo1 = zipNo1;
	}

	public String getZipNo2() {
		return zipNo2;
	}

	public void setZipNo2(String zipNo2) {
		this.zipNo2 = zipNo2;
	}	
	
	
}