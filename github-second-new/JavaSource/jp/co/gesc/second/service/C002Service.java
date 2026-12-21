package jp.co.gesc.second.service;

import java.util.List;

import jp.co.gesc.second.valueobject.C002VO;
/**
*
* File Name: C002Service.java (社員ログイン)
*　　　　 
* Created: 2008/07/17
* Original Author: Will(DHC)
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
*　    1.0        2008/07/17   Will    　新規作成
*-----------------------------------------------------------
**/
public interface C002Service {

	/**
	 * <p>ストアマスタの情報を取得する</p>
	 * 
	 * @param C002VO c002vo
	 * INパラメーター:
	 * ANKSTRCD				ストアコード
	 * OUT:
	 * KNJSTRNAM			ストア名(カナ)
	 * KNJSTRNAMN			ストア名(漢字)
	 * ANKHIKIUKE			引受書有無
	 * ANKTKSYMD			取消日
	 * ANKHOKOKBN			法人呼称区分
	 * ANKHOKOZGKBN			法人呼称前後区分
	 */
	public List getC002VOList(C002VO c002vo);
	// ADD BY CHENXF FOR 電話申込対応 2009/10/09　START
	/**
	 * <p>ストアマスタの情報を検索する</p>
	 * 
	 * @param C002VO c002vo
	 * INパラメーター:
	 * ANKHONTENCD			本店コード
	 * KNJKENSTRNAM			ストア名（カナ）
	 * ANKKENTELNO			電話番号
	 * OUT:
	 * ANKSTRCD				ストアコード
	 * KNJSTRNAMN			ストア名(漢字)
	 */
	public List getSearchList(C002VO c001vo02);
	/**
	 * <p>ストアコード検索のチェック関数</p>
	 * 
	 * @param C002VO
	 * @return String
	 */
	public String checkInput(C002VO c002vo);
	// ADD BY CHENXF FOR 電話申込対応 2009/10/09　 END

}