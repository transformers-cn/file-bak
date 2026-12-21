//Classification: GE Confidential
package jp.co.gesc.second.dao;

import java.util.List;

import jp.co.gesc.second.valueobject.A027VO02;
import jp.co.gesc.second.valueobject.GetDataFromOtsukaVo;
import jp.co.gesc.second.valueobject.OtsukaToSecondHoujinVO;
import jp.co.gesc.second.valueobject.OtsukaToSecondHukkenVO;
import jp.co.gesc.second.valueobject.OtsukaToSecondMisekaVO;

/**
*
* File Name: GetDataFromOtsukaDao.java (大塚側からデータを取得)
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2013/03/12		Pang DeYong		新規作成
*	2.0		2013/05/22		Jiangmq			SBK:0009900016 物件名設定の修正
**/
public interface GetDataFromOtsukaDao {
	
	/**
	 * 大塚の郵便番号に有効の住所の情報を検索する
	 * <br>
	 * @param list
	 * @return
	 */
	public List getToSecondJyuusyoVO(A027VO02 jyuusyoVo);
	
	/**
	 * 大塚の法人の名前に有効の法人の情報を検索する
	 * <br>
	 * @param houjinVo
	 * @return
	 */
	public OtsukaToSecondHoujinVO getToSecondHoujinVO(OtsukaToSecondHoujinVO houjinVo);
	
	/**
	 * 大塚の物件コードに有効の物件の情報を検索する
	 * <br>
	 * @param hukkenVo
	 * @return
	 */
	public List getToSecondHukkenVO(OtsukaToSecondHukkenVO hukkenVo);
	
	/**
	 * 大塚の店課コードに有効の店課の情報を検索する
	 * <br>
	 * @param misekaVo
	 * @return
	 */
	public OtsukaToSecondMisekaVO getToSecondMisekaVO(OtsukaToSecondMisekaVO misekaVo);
	
	/**
	 * Oracle登録
	 * <br>
	 * 大塚の申込を保存する
	 * <br>
	 * @param otsukaVo
	 * @return
	 */
	public int insertRequestInfoUN1M013(GetDataFromOtsukaVo otsukaVo);
	
	/**
	 * 大塚与信依頼データ取込処理
	 * 変更区分が変更の場合、整理番号を取得する
	 * @param lastIraino 初回依頼管理No
	 * @return seirino 整理番号
	 */
	public List getSEIRINOFromUN1M013ByLASTIRAINO(String lastIraino);
	
	//ADD 2013/05/22 Jiangmq SBK:0009900016 物件名設定の修正 Start
	/**
	 * 大塚からの物件名称未設定時、SECOND側マスタで名称取得できない場合、
	 * DBLINKを利用して、ITO機種マスタ（t_itomodemst@ITO_LNK）を参照して、機種名（ITEMKANJI_NM）を取得する
	 * @param itomodel_cd 
	 * @return List 
	 * @throws Exception
	 */
	public List getItemKanjiNmFromITO(String itomodel_cd) throws Exception;
	//ADD 2013/05/22 Jiangmq SBK:0009900016 物件名設定の修正 End
}