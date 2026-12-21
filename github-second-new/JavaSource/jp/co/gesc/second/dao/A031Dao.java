//Classification: GE Confidential
package jp.co.gesc.second.dao;

import java.util.List;

import jp.co.gesc.second.valueobject.A031VO;
import jp.co.gesc.second.valueobject.ChangeApplyThingsVO;

/**
*
* File Name: A031Dao.java (契約書出力用Daoインタフェース)
*　　　　 
* Created: 2012/10/22
* Original Author: Jiangmq(DHC)
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2012/10/22		   Jiangmq		新規作成
*   2.0     2013/11/18         LIQIANG      審査結果一覧（既存申込改修)
*   3.0     2014/07/24         SUNJIAYANG	GEA3_SECOND No.26:ローンDC＆個人事業主DC
**/
public interface A031Dao {
	
	/**
	 * ストアコードで、契約書出力用情報を検索する
	 * @param  storeCd <code>storeCd</code>
	 * @return 検索結果 <code>A031VO</code>
	 */
	public List getKeiyakisyoSyuturyokuInfoA031(String storeCd);
	
	// ADD BY LIQIANG 20131118 FOR 審査結果一覧（既存申込改修) START
	/**
	 * <p>申込変更履歴NUMSEQ</p>
	 * @return A031VO
	 * */
	public A031VO getNumseqA031();
	
	/**
	 * 申込変更履歴追加
	 * @param mousikomiInfo 申込情報
	 */
	public void insertChangeApplyChangeRecord(A031VO mousikomiInfo);
	
	/**
	 * Second申込履歴追加
	 * @param mousikomiInfo 申込情報
	 */
	public void insertChangeApplyRecord(A031VO mousikomiInfo);
	
	/**
	 * 申込物件情報追加
	 * @param changeApplyThingsVO 申込情報
	 */
	public void insertChangeApplyThings(ChangeApplyThingsVO changeApplyThingsVO);
	
	// ADD BY LIQIANG 20131118 FOR 審査結果一覧（既存申込改修) END
	
	// Add by sunjiayang for GEA3_SECOND No.26:ローンDC＆個人事業主DC 2014/09/24 Start
	/**
	 * 勤務先市町村名称を検索する
	 * @param shiTyouSonCD 勤務先市町村名称コード
	 */
	public List getShiTyouSonNMList(String shiTyouSonCD);
	// Add by sunjiayang for GEA3_SECOND No.26:ローンDC＆個人事業主DC 2014/09/24 End
	
	// 20160523 add by shanyi for セコムグループ EM特約デジ契対応 start
	public List getStoreCdbySecom(String storeCd);
	// 20160523 add by shanyi for セコムグループ EM特約デジ契対応 end
		
}