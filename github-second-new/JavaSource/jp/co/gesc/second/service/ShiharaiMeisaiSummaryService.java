package jp.co.gesc.second.service;

import java.util.ArrayList;

import jp.co.gesc.second.valueobject.A010VO;
import jp.co.gesc.second.valueobject.MeisaiSummaryVO;
/**
 * 
 * File Name: ShiharaiMeisaiSummaryService.java (集計情報分類、加算)
 *　　　　 
* Created: 2008/08/01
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
* When        CHG.NUM  		Who            Why
*-----------------------------------------------------------
*　1.0		2008/08/01		Will(DHC)    　新規作成
**/
public interface ShiharaiMeisaiSummaryService {

	
	/**
	 * 明細の情報をサマリ情報に追加します。
	 * 
	 * @param ioSumList
	 *            (I/O) サマリ情報 (ArrayList[])
	 * @param a010VO
	 *            (IN) 支払予定明細情報
	 */
	void summaryMeisai(ArrayList sumList, A010VO shiharaiMeisai);

	
	/**
	 * 内訳として出力すべき集計かどうかを判定します。 <BR>
	 * 次の条件をすべて満たす場合に出力対象となります。
	 * <UL>
	 * <LI>集計キー(債権外コード)が設定されていて "00" 以外
	 * <LI>内訳の金額が０でない
	 * <LI>消費税の合計が０でない
	 * </UL>
	 * 
	 * @param summary   サマリ情報
	 * @return true：出力対象／false：対象外
	 */
	boolean isPrintSummary(MeisaiSummaryVO summary);

}