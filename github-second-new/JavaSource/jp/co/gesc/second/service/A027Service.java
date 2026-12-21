//Classification: GE Confidential
package jp.co.gesc.second.service;

import jp.co.gesc.base.valueobject.BaseCTSVO;
import jp.co.gesc.second.valueobject.A027VO01;
import jp.co.gesc.second.valueobject.EOTGridKeiyakuListVO;

/**
*
* File Name: A027Service.java (ＷＥＢ申込(企業情報入力)サービスインタフェース)
*　　　　 
* Created: 2008/7/16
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
*	1.0		2008/7/16		TengXiaoJun		新規作成
*	2.0		2010/06/15		HUDONG			ITO対応（WEBサービス－実装UNT002）
*	3.0		2012/06/22		HUDONG			TDB引用（WEBサービス－実装）
**/
public interface A027Service {

	/**
	 * <p>郵便番号によって住所を探します</p>
	 * 
	 * @param a027vo01
	 * @return A027VO01
	 */
	public A027VO01 getAddrList(A027VO01 a027vo01);
	
	/**
	 * 処理を初期化します
	 * @param a027vo01
	 * @return A027VO01
	 */
	public A027VO01 initAfter(A027VO01 a027vo01);	
	
	/**
	 * 変えてグループを数えます
	 * @param selectCollection
	 * @return BaseCTSVO[]
	 */
	public BaseCTSVO[] convertSelectCollection(BaseCTSVO[] selectCollection);
	
	/**
	 * WebServiceへデータ送信し、WebServiceから値を取得する。
	 * @param a027vo01
	 * @return A027VO01
	 */
	public A027VO01 getDataFromWebService(A027VO01 a027vo01);
	
	/**
	 * 
	 * @param a027vo01
	 * @return
	 */
	public  A027VO01 trimCompanyData(A027VO01 a027vo01);
	
	//ADD BY HUDONG 20120622 FOR TDB引用 START
	/**
	 * WebServiceへデータ送信し、WebServiceから値を取得する。
	 * @param a027vo01
	 * @return A027VO01
	 */
	public A027VO01 getDataFromESBTDBService(A027VO01 a027vo01);
	
	/**
	 * 既契約引用の電話番号をチェックする。
	 * @param a027vo01
	 * @return boolean
	 */
	public boolean checkKiKeiyakuDenwaBangou(A027VO01 a027vo01);
	
	/**
	 * 既契約引用の法人名（カナ）をチェックする。
	 * @param a027vo01
	 * @return boolean
	 */
	public boolean checkKiKeiyakuHojin(A027VO01 a027vo01);
	//ADD BY HUDONG 20120622 FOR TDB引用 END
	/**
	 * 登録用契約者住所(ﾌﾘｶﾅ)を返却する.
	 * @return 登録用契約者住所(ﾌﾘｶﾅ) <code>String</code>
	 */
	public String getKeiJuShoByObject(EOTGridKeiyakuListVO eot);
}