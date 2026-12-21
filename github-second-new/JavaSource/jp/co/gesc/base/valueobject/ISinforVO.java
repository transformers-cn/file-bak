package jp.co.gesc.base.valueobject;

import java.io.Serializable;

import jp.co.gesc.base.util.StringUtil;

/**
*
* File Name: F001VO.java (お知らせ内容VO)
*　　　　 
* Created: 2011/02/22
* Original Author: HUDONG(DHC)
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date: 
* Last Modify $Modtime: 
* $Workfile:
* $Revision: 
* $Author: 
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*　    1.0       2011/02/22   HUDONG(DHC)    　新規作成
*-----------------------------------------------------------
**/
public class ISinforVO implements Serializable {

	
	/*お知らせ区分*/
	private String ankinforflag;
	
	/*お知らせ区分名称*/
	private String knjinforflagname;
	
	/*お知らせ内容*/
	private String knjinfor;
	
	/*登録ユーザ*/
	private String ankupdateuserid;
	
	/*登録時間*/
	private String ankinforupdated;

	/**
	 * @return ankinforflag
	 */
	public String getAnkinforflag() {
		return ankinforflag;
	}

	/**
	 * @param ankinforflag 設定する ankinforflag
	 */
	public void setAnkinforflag(String ankinforflag) {
		this.ankinforflag = ankinforflag;
	}

	/**
	 * @return ankinforupdated
	 */
	public String getAnkinforupdated() {
		return ankinforupdated;
	}

	/**
	 * @param ankinforupdated 設定する ankinforupdated
	 */
	public void setAnkinforupdated(String ankinforupdated) {
		this.ankinforupdated = ankinforupdated;
	}

	/**
	 * @return ankupdateuserid
	 */
	public String getAnkupdateuserid() {
		return ankupdateuserid;
	}

	/**
	 * @param ankupdateuserid 設定する ankupdateuserid
	 */
	public void setAnkupdateuserid(String ankupdateuserid) {
		this.ankupdateuserid = ankupdateuserid;
	}

	/**
	 * @return knjinfor
	 */
	public String getKnjinfor() {
		if (StringUtil.isBlank(knjinfor)) {
			knjinfor = "";
		}
		return knjinfor;
	}

	/**
	 * @param knjinfor 設定する knjinfor
	 */
	public void setKnjinfor(String knjinfor) {
		this.knjinfor = knjinfor;
	}

	/**
	 * @return knjinforflagname
	 */
	public String getKnjinforflagname() {
		return knjinforflagname;
	}

	/**
	 * @param knjinforflagname 設定する knjinforflagname
	 */
	public void setKnjinforflagname(String knjinforflagname) {
		this.knjinforflagname = knjinforflagname;
	}

	
}