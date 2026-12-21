//Classification: GE Confidential
package jp.co.gesc.second.service;

import jp.co.gesc.second.valueobject.A026VO01;
import jp.co.gesc.second.valueobject.A027VO01;

/**
*
* File Name: A030Service.java (ＷＥＢ申込の完了サービスインタフェース)
*　　　　 
* Created: 2008/7/28
* Original Author: TengXiaoJun(DHC)
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date: 2009/02/24 07:45:59 $
* Last Modify $Modtime: $
* $Workfile: $
* $Revision: 1.1 $
* $Author: dhconadmin $
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2008/7/28		TengXiaoJun		新規作成
**/
public interface A030Service {
	
	/**
	 * 処理を初期化します
	 * @param a027vo01
	 * @return A027VO01
	 */
	public A027VO01 init(A026VO01 a026vo01, A027VO01 a027vo01);
	
}