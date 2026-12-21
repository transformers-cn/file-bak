//Classification: GE Confidential
package jp.co.gesc.second.service;

import java.util.List;

import jp.co.gesc.second.valueobject.A026VO01;
import jp.co.gesc.second.valueobject.A027VO01;
import jp.co.gesc.second.valueobject.A028VO01;
import jp.co.gesc.second.valueobject.A028VO02;

/**
*
* File Name: A028Service.java (ＷＥＢ申込(物件情報・条件入力)サービスインタフェース)
*　　　　 
* Created: 2008/7/18
* Original Author: TengXiaoJun(DHC)
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date: 2009/11/03 22:42:29 $
* Last Modify $Modtime: $
* $Workfile: $
* $Revision: 1.2 $
* $Author: dhconadmin $
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2008/7/18		TengXiaoJun		新規作成
**/
public interface A028Service {		
	
	/**
	 * 処理を初期化します
	 * @param a027vo01
	 * @param a026vo01 
	 * @return A027VO01
	 */
	public A027VO01 init(A027VO01 a027vo01,String ukehou, A026VO01 a026vo01);
	
	/**
	 * 処理を初期化します
	 * @param a027vo01
	 * @param a026vo01 
	 * @return A027VO01
	 */
	public A027VO01 initAfter(A027VO01 a027vo01,String ukehou, A026VO01 a026vo01);
	
	/**
	 * BAKUP DATA
	 * @param a027vo01
	 * @return
	 */
	public A028VO02 bakUpData(A027VO01 a027vo01);
	
	/**
	 * reset data
	 * @param a027vo01
	 * @param a028vo02
	 * @return
	 */
	public A027VO01 resetData(A027VO01 a027vo01, A028VO02 a028vo02);
	
	/**
	 * 
	 * @param a027vo01
	 * @return
	 */
	public A027VO01 trimApartmentData(A027VO01 a027vo01);
	
	// ADD BY SUNJIAYANG FOR GEA2_SECOND 社内の場合、ＦＡＸ連絡区分flgの追加 2014/01/16
	public A027VO01 getAnkFaxRenkbn(A027VO01 a027vo01,A028VO01 a028vo01);
	
	
	//ADD 2014/10/20 Jiangmq For light_second 物件API Start
	public List<A028VO01> getItemType (String ukehou);
	
	public List<A028VO01> getItemName (String ukehou, String storeCode);
	//ADD 2014/10/20 Jiangmq For light_second 物件API End
}