package jp.co.gesc.second.valueobject;

import java.io.Serializable;

/**
*
* File Name: UpdateDateVO.java (ログイン)
*　　　　 
* Created: 2008/7/15
* Original Author: WangJiaQiang(DHC)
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
*	1.0		2008/7/15		WangJiaQiang		新規作成
**/
public class UpdateDateVO implements Serializable {
	
	private String ankTblKsnymd;

	public String getAnkTblKsnymd() {
		return ankTblKsnymd;
	}

	public void setAnkTblKsnymd(String ankTblKsnymd) {
		this.ankTblKsnymd = ankTblKsnymd;
	}

}
