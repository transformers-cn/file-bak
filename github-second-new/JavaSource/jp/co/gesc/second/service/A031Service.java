package jp.co.gesc.second.service;

import java.util.List;

import jp.co.gesc.base.exception.ITODataNotExistException;
import jp.co.gesc.second.valueobject.A007VO;
import jp.co.gesc.second.valueobject.A028VO01;
import jp.co.gesc.second.valueobject.A031VO;


/**
*
* File Name: A031Service.java (ＷＥＢ申込(申込情報変更)サービス)
*　　　　 
* Created: 2012/9/15
* Original Author: CuiShunlin(DHC)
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
*	1.0		2012/9/15		CuiShunlin		新規作成
*	2.0		2015/1/19		SunJiaYang		ITO案件管理画面→SECONDの契約書出力画面遷移
**/

public interface A031Service {
	
	//Mod By SunJiaYang For ITO案件管理画面→SECONDの契約書出力画面遷移 2015/01/19 Start
	/**
	 *  申込整理番号により、申込照会Webサービスを利用して、申込情報を取得する。
	 *  
	 *  @param aplNo 申込整理番号,mode 遷移フラグ
	 *  @return 申込情報
	 * @throws ITODataNotExistException 
	 */
	public A031VO getMousikomiInfo(String aplNo,String mode) throws ITODataNotExistException;
	//Mod By SunJiaYang For ITO案件管理画面→SECONDの契約書出力画面遷移 2015/01/19 End
	
	/**
	 *  商品区分リストを検索する。
	 *  
	 *  @param なし
	 *  @return 商品区分リスト
	 */
	public List<A028VO01> getHinKbnList();
	
	/**
	 *  商品名リストを検索する。
	 *  
	 *  @param ankStrcd ストアコード
	 *  @return 商品名リスト
	 */
	public List<A028VO01> getHinNameList(String ankStrcd);
	
	/**
	 *  再判定チェックを行う。
	 *  
	 *  @param mousikomiInfo 申込情報
	 *  @return String 再判定フラグ 1：要、2：不要
	 */
	public String judgeAgain(A031VO mousikomiInfo);
	
	/**
	 *  申込内容変更Webserviceを呼び出す。
	 *  
	 *  @param mousikomiInfo 申込情報
	 *  @return String 更新結果 0：失敗、1：成功
	 */
	public String updateMousikomiInfo(A031VO mousikomiInfo);
	
	// 20160523 add by shanyi for セコムグループ EM特約デジ契対応 start
	public List getStoreCdbySecom(String storeCd);
	// 20160523 add by shanyi for セコムグループ EM特約デジ契対応 end
}
