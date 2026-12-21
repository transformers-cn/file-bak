package jp.co.gesc.second.valueobject;
import java.io.Serializable;

/**
* Classification: GE Confidential
* File Name: SecondVO.java (SecondVO)
*　　　　 
* Created: 2008/7/30
* Original Author: Sun Yao(DHC)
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
*	1.0		2008/7/30		Sun Yao		新規作成
**/
public class SecondVO implements Serializable {
	
	//SECONDサービスで利用されるテーブル名
	private String anktblname;
	
	//処理フラグ
	private int numFlag;
	
	public int getNumFlag() {
		return numFlag;
	}

	public void setNumFlag(int numFlag) {
		this.numFlag = numFlag;
	}
	//コードレビュー対応 by WANGZHEN START	
	//public String getAnktblname() {
	public String[] getAnktblname() {
		//return anktblname;
		if (anktblname == null || "".equals(anktblname)){
			return null;
		}
		return anktblname.substring(1, (anktblname.length()-1)).replace("'","").split(",");
	}
	//コードレビュー対応 by WANGZHEN end
	
	public void setAnktblname(String anktblname) {
		this.anktblname = anktblname;
	}
}