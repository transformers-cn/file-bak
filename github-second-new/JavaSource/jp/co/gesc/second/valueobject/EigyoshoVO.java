package jp.co.gesc.second.valueobject;
/**
*
* File Name: EigyoshoVO.java (営業所情報)
*　　　　 
* Created: 2008/8/10
* Original Author: Will(DHC)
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
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2008/8/10		Will(DHC)		新規作成
**/
public class EigyoshoVO {

	
    /** 会社コード */
    private String		ankKaishacd;
    
    /** 営業所コード */
    private String		ankEigcd;
	
	/**営業所名*/
	private String knjEignamN;
	
	/**営業所電話番号*/
	private String ankTelno;

	/**
	 * @return the ankEigcd
	 */
	public String getAnkEigcd() {
		return ankEigcd;
	}

	/**
	 * @param ankEigcd the ankEigcd to set
	 */
	public void setAnkEigcd(String ankEigcd) {
		this.ankEigcd = ankEigcd;
	}

	/**
	 * @return the ankKaishacd
	 */
	public String getAnkKaishacd() {
		return ankKaishacd;
	}

	/**
	 * @param ankKaishacd the ankKaishacd to set
	 */
	public void setAnkKaishacd(String ankKaishacd) {
		this.ankKaishacd = ankKaishacd;
	}

	/**
	 * @return the ankTelno
	 */
	public String getAnkTelno() {
		return ankTelno;
	}

	/**
	 * @param ankTelno the ankTelno to set
	 */
	public void setAnkTelno(String ankTelno) {
		this.ankTelno = ankTelno;
	}

	/**
	 * @return the knjEignamN
	 */
	public String getKnjEignamN() {
		return knjEignamN;
	}

	/**
	 * @param knjEignamN the knjEignamN to set
	 */
	public void setKnjEignamN(String knjEignamN) {
		this.knjEignamN = knjEignamN;
	}

}
