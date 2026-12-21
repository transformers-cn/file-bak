//Classification: GE Confidential
package jp.co.gesc.second.dao;

import java.util.List;

import jp.co.gesc.second.valueobject.A027VO01;
import jp.co.gesc.second.valueobject.A027VO02;

/**
*
* File Name: A027Dao.java (ＷＥＢ申込(企業情報入力)Daoインタフェース)
*　　　　 
* Created: 2010/04/08
* Original Author: HUDONG(DHC)
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date: 2009/02/24 07:46:58 $
* Last Modify $Modtime: $
* $Workfile: $
* $Revision: 1.1 $
* $Author: dhconadmin $
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2010/04/08			HUDONG			新規作成
*	2.0		2012/06/22			HUDONG			TDB引用（WEBサービス－実装）
**/
public interface A027Dao {
	
	/**
	 * <p>郵便番号によって住所を探します</p>
	 * @param a027_02vo03
	 * @return List
	 */
	public List getAddrList(A027VO02 a027vo02);
		
	//ADD BY HUDONG 20120622 FOR TDB引用 START
	/**
	 * <p>法人呼称によって法人呼称を探します</p>
	 * @param a027vo01
	 * @return List
	 */
	public List getKnjCodeName(A027VO01 a027vo01);
	//ADD BY HUDONG 20120622 FOR TDB引用 END
}