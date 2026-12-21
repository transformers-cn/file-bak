//Classification: GE Confidential
package jp.co.gesc.second.dao.impl;

import java.util.ArrayList;
import java.util.List;

import jp.co.gesc.second.dao.GetDataFromOtsukaDao;
import jp.co.gesc.second.valueobject.A027VO02;
import jp.co.gesc.second.valueobject.GetDataFromOtsukaVo;
import jp.co.gesc.second.valueobject.OtsukaToSecondHoujinVO;
import jp.co.gesc.second.valueobject.OtsukaToSecondHukkenVO;
import jp.co.gesc.second.valueobject.OtsukaToSecondMisekaVO;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.orm.ibatis.support.SqlMapClientDaoSupport;
/**
*
* File Name: GetDataFromOtsukaDaoImpl.java (大塚側からデータを取得)
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2013/03/12		Pang DeYong		新規作成
*	2.0		2013/05/22		Jiangmq			SBK:0009900016 物件名設定の修正
**/
public class GetDataFromOtsukaDaoImpl extends SqlMapClientDaoSupport implements GetDataFromOtsukaDao {

	/** Log4jの定義 */
	private final Log logger = LogFactory.getLog(getClass());
	
	/**
	 * Oracle登録
	 * <br>
	 * 大塚の申込を保存する
	 * <br>
	 * @param otsukaVo
	 * @return
	 */
	public int insertRequestInfoUN1M013(GetDataFromOtsukaVo otsukaVo) {
		logger.debug("GetDataFromOtsukaDaoImpl.insertRequestInfoUN1M013()--begin");
		
		int result = (Integer) getSqlMapClientTemplate().insert("insertRequestInfoUN1M013" , otsukaVo);
		
		logger.debug("GetDataFromOtsukaDaoImpl.insertRequestInfoUN1M013()--end");	
		return result;
	}
	
	/**
	 * 大塚の物件コードに有効の物件の情報を検索する
	 * <br>
	 * @param hukkenVo
	 * @return
	 */
	public List getToSecondHukkenVO(OtsukaToSecondHukkenVO hukkenVo) {
		logger.debug("GetDataFromOtsukaDaoImpl.getToSecondHukkenVO()--begin");
		
		List results = (List) getSqlMapClientTemplate().queryForList("selectListByUN1M015" , hukkenVo);
		
		logger.debug("GetDataFromOtsukaDaoImpl.getToSecondHukkenVO()--end");	
		return results;
	}
	
	/**
	 * 大塚の店課コードに有効の店課の情報を検索する
	 * <br>
	 * @param misekaVo
	 * @return
	 */
	public OtsukaToSecondMisekaVO getToSecondMisekaVO(OtsukaToSecondMisekaVO misekaVo) {
		logger.debug("GetDataFromOtsukaDaoImpl.getToSecondMisekaVO()--begin");
		
		List results = (List) getSqlMapClientTemplate().queryForList("selectListByUN1M017" , misekaVo);
		OtsukaToSecondMisekaVO result = null;
		if(results != null && !results.isEmpty()) {
			result = (OtsukaToSecondMisekaVO) results.get(0);
		}
		
		logger.debug("GetDataFromOtsukaDaoImpl.getToSecondMisekaVO()--end");	
		return result;
	}
	
	/**
	 * 大塚の法人の名前に有効の法人の情報を検索する
	 * <br>
	 * @param houjinVo
	 * @return
	 */
	public OtsukaToSecondHoujinVO getToSecondHoujinVO(OtsukaToSecondHoujinVO houjinVo) {
		logger.debug("GetDataFromOtsukaDaoImpl.getToSecondHoujinVO()--begin");
		
		List results = (List) getSqlMapClientTemplate().queryForList("selectListByUN1M016" , houjinVo);
		OtsukaToSecondHoujinVO result = null;
		if(results != null && !results.isEmpty()) {
			result = (OtsukaToSecondHoujinVO) results.get(0);
		}
		
		logger.debug("GetDataFromOtsukaDaoImpl.getToSecondHoujinVO()--end");	
		return result;
	}
	
	/**
	 * 大塚の郵便番号に有効の住所の情報を検索する
	 * <br>
	 * @param jyuusyoVo
	 * @return
	 */
	public List getToSecondJyuusyoVO(A027VO02 jyuusyoVo) {
		logger.debug("GetDataFromOtsukaDaoImpl.getToSecondJyuusyoVO()--begin");
		
		List results = (List) getSqlMapClientTemplate().queryForList("getZipListA027ForOtsuka" , jyuusyoVo);
		if(results == null || results.isEmpty()) {
			results = new ArrayList();
		}
		
		logger.debug("GetDataFromOtsukaDaoImpl.getToSecondJyuusyoVO()--end");	
		return results;
	}
	
	/**
	 * 大塚与信依頼データ取込処理
	 * 変更区分が変更の場合、整理番号を取得する
	 * @param lastIraino 初回依頼管理No
	 * @return seirino 整理番号
	 */
	public List getSEIRINOFromUN1M013ByLASTIRAINO(String lastIraino) {
		logger.debug("GetDataFromOtsukaDaoImpl.getSEIRINOFromUN1M013ByLASTIRAINO()--begin");
		
		List retList = getSqlMapClientTemplate().queryForList("getSEIRINOFromUN1M013ByLASTIRAINO", lastIraino);
		
		if (retList == null) {
			retList = new ArrayList();
		}
		
		logger.debug("GetDataFromOtsukaDaoImpl.getSEIRINOFromUN1M013ByLASTIRAINO()--end");	
		
		return retList;
	}
	
	//ADD 2013/05/22 Jiangmq SBK:0009900016 物件名設定の修正 Start
	/**
	 * 大塚からの物件名称未設定時、SECOND側マスタで名称取得できない場合、
	 * DBLINKを利用して、ITO機種マスタ（t_itomodemst@ITO_LNK）を参照して、機種名（ITEMKANJI_NM）を取得する
	 * @param itomodel_cd 
	 * @return List 
	 * @throws Exception
	 */
	public List getItemKanjiNmFromITO(String itomodel_cd) throws Exception {
		logger.debug("GetDataFromOtsukaDaoImpl.getItemKanji_NmFromITO()--begin");
		
		List retList = getSqlMapClientTemplate().queryForList("getItemKanjiNmFromITO", itomodel_cd);
		
		if (retList == null) {
			retList = new ArrayList();
		}
		
		logger.debug("GetDataFromOtsukaDaoImpl.getItemKanji_NmFromITO()--end");	
		
		return retList;
	}
	//ADD 2013/05/22 Jiangmq SBK:0009900016 物件名設定の修正 End
}