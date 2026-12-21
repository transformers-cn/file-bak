package jp.co.gesc.second.dao;

import java.util.List;

import jp.co.gesc.second.valueobject.A039VO;

/**
*
* File Name: A039Dao.java (SECOM注文書ダウンロード用Daoインタフェース)
* 
* -----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2018/07/06		  ShanYi		新規作成
*
************************************************************/

public interface A039Dao {
	
	/**
	 * @param downUuid
	 * @return
	 */
	public List getDownloadInfo(String downUuid);
	
	/**
	 * 申込情報取得
	 * @param aplNo　整理番号
	 * @return
	 */
	public A039VO getChumonSyoMousikomiInfo(A039VO a039vo);
	
	/**
	 * 物件情報取得
	 * @param aplNo　整理番号
	 * @param seqNo	連番
	 * @return
	 */
	public List getChumonSyoBukkenList(A039VO a039vo);
	
	/**
	 * ITO DBリンクで「セコム注文書ステータス」を更新する。
	 * @param a039vo
	 * @return
	 */
	public int updateSecomOrderFileStatus(A039VO a039vo);

	/**
	 * T_ORDER_BLOBにデータを削除する。
	 * @param aplNo 整理番号
	 * @return
	 */
	public int delOrderBlob(String aplNo);
	
	/**
	 * T_ORDER_BLOBにデータを追加する。
	 * @param a039vo (aplNo 整理番号、seqNo　連番)
	 */
    public void insertOrderBlob(A039VO a039vo);	
	
    /**
     * 注文書ファイルを取得する。
     * @param a039vo　(aplNo 整理番号、seqNo　連番)
     * @return
     */
	public A039VO getPdfFile(A039VO a039vo);
	
	/**
	 * ダウンロード回数+1に更新
	 * @param downloadUuid	ダウンロードUUID
	 * @return
	 */
	public int updateDownloadCntForSECOM(String downloadUuid);
}