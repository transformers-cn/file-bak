package jp.co.gesc.second.valueobject;
/**
*
* File Name: CodeMeishoHenkanVO.java (コード名称変換)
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
public class CodeMeishoHenkanVO {

	
    /** コード種別 */
    private String		ankId;
    
    /** 2桁数コード */
    private String		code;
    
    /** コード */
    private String		ankCd;
	
    /** コード名称（漢字） */
	private String knjNamN;

	/**
	 * @return the ankCd
	 */
	public String getAnkCd() {
		return ankCd;
	}

	/**
	 * @param ankCd the ankCd to set
	 */
	public void setAnkCd(String ankCd) {
		this.ankCd = ankCd;
	}

	/**
	 * @return the ankId
	 */
	public String getAnkId() {
		return ankId;
	}

	/**
	 * @param ankId the ankId to set
	 */
	public void setAnkId(String ankId) {
		this.ankId = ankId;
	}

	/**
	 * @return the knjNamN
	 */
	public String getKnjNamN() {
		return knjNamN;
	}

	/**
	 * @param knjNamN the knjNamN to set
	 */
	public void setKnjNamN(String knjNamN) {
		this.knjNamN = knjNamN;
	}

	/**
	 * @return the code
	 */
	public String getCode() {
		return code;
	}

	/**
	 * @param code the code to set
	 */
	public void setCode(String code) {
		this.code = code;
	}

}
