package jp.co.gesc.second.service.impl;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.List;

import jp.co.gesc.base.cache.CacheBase;
import jp.co.gesc.base.constant.SystemConstant;
import jp.co.gesc.base.service.impl.BaseBusinessServiceImpl;
import jp.co.gesc.base.util.DateUtil;
import jp.co.gesc.base.util.StringUtil;
import jp.co.gesc.second.cache.EotGridListCache;
import jp.co.gesc.second.dao.GetCacheDataFromDBDao;
import jp.co.gesc.second.service.A027Service;
import jp.co.gesc.second.service.EOTGridListService;
import jp.co.gesc.second.valueobject.A027VO01;
import jp.co.gesc.second.valueobject.EOTGridKeiyakuListVO;
import jp.co.gesc.second.valueobject.EOTGridListVO;
/**
*
* File Name: EOTGridListServiceImpl.java (満了予定契約)
*
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2013/11/11		JiangHaoRan		新規作成
*	2.0		2015/06/02		Jiangmq			GUP
**/
public class EOTGridListServiceImpl extends BaseBusinessServiceImpl implements EOTGridListService {

	/** GetCacheDataFromDBDao */
	private GetCacheDataFromDBDao getCacheDataFromDB;


	public GetCacheDataFromDBDao getGetCacheDataFromDB() {
		return getCacheDataFromDB;
	}

	public void setGetCacheDataFromDB(GetCacheDataFromDBDao getCacheDataFromDB) {
		this.getCacheDataFromDB = getCacheDataFromDB;
	}
	
	private A027Service a027Service;
	
	public A027Service getA027Service() {
		return a027Service;
	}

	public void setA027Service(A027Service a027Service) {
		this.a027Service = a027Service;
	}
	/**
	 * 満了予定契約を取得する
	 *
	 * @param storeId　ストアコード
	 * @return List 満了予定契約
	 */
	//MOD 2014/11/03 Jiangmq For light second 満了予定契約API
	@SuppressWarnings("unchecked")
	// mod 2015/06/02 Jiangmq for GUP Start
	public List getEotGridList(String storeId, String searchFlg) {
		// 成約件数、金額のCacheを作る為のクラス
		EotGridListCache eotgridlistCache = new EotGridListCache();

		// 検索条件の設定
		eotgridlistCache.setStoreId(storeId);
		
		if (!StringUtil.isBlank(searchFlg) && searchFlg.startsWith("GUP")) {
			eotgridlistCache.setSearchFlg(searchFlg);
			if ("GUPGE".equals(searchFlg)) {
				eotgridlistCache.setGeFlg("GE");
			}
			
			List<EOTGridKeiyakuListVO> eotGridList = eotgridlistCache.getFromDatabase(getCacheDataFromDB);
			List<EOTGridKeiyakuListVO> retList = new ArrayList<EOTGridKeiyakuListVO>();
			
			if (eotGridList == null) {
				return retList;
			}
			
			for (EOTGridKeiyakuListVO eotGridKeiyakuListVO : eotGridList) {
				if (!StringUtil.isBlank(eotGridKeiyakuListVO.getItoAnkkeino())) {
					EOTGridListVO eotVO = getCacheDataFromDB.getitoModelCdByContractCd(eotGridKeiyakuListVO.getItoAnkkeino());
					if (eotVO != null) {
						eotGridKeiyakuListVO.setStorecd(eotVO.getStorecd());
						eotGridKeiyakuListVO.setStorenm(eotVO.getStorenm());
						eotGridKeiyakuListVO.setAutofaxflg(eotVO.getAutofaxflg());
						eotGridKeiyakuListVO.setPartnerscd(eotVO.getPartnerscd());
						eotGridKeiyakuListVO.setApplicantno(eotVO.getApplicantno());
						eotGridKeiyakuListVO.setStorehqcd(eotVO.getStorehqcd());
						eotGridKeiyakuListVO.setGaibutantoucd(eotVO.getGaibutantoucd());
						eotGridKeiyakuListVO.setWorkdeptkanjinm(eotVO.getWorkdeptkanjinm());
						eotGridKeiyakuListVO.setRepkananm(eotVO.getRepkananm());
						eotGridKeiyakuListVO.setRepnm(eotVO.getRepnm());
						eotGridKeiyakuListVO.setEstdt(eotVO.getEstdt());
						eotGridKeiyakuListVO.setCapital(eotVO.getCapital());
						eotGridKeiyakuListVO.setAnnualsales(eotVO.getAnnualsales());
						eotGridKeiyakuListVO.setDeliveryscheduledt(eotVO.getDeliveryscheduledt());
						eotGridKeiyakuListVO.setSecondcomment(eotVO.getSecondcomment());
						eotGridKeiyakuListVO.setAplcomment(eotVO.getAplcomment());
						eotGridKeiyakuListVO.setRcptmean(eotVO.getRcptmean());
						eotGridKeiyakuListVO.setRcptdt(eotVO.getRcptdt());
						eotGridKeiyakuListVO.setRcpttm(eotVO.getRcpttm());
						eotGridKeiyakuListVO.setTdbcd(eotVO.getTdbcd());
						eotGridKeiyakuListVO.setItoModelCd(eotVO.getItomodelcd());
						eotGridKeiyakuListVO.setPropertynm(eotVO.getPropertynm());
						eotGridKeiyakuListVO.setPropertymodel(eotVO.getPropertymodel());
						eotGridKeiyakuListVO.setPropertynum(eotVO.getPropertynum());
						eotGridKeiyakuListVO.setMakernm(eotVO.getMakernm());
						eotGridKeiyakuListVO.setManufacturingno(eotVO.getManufacturingno());
						eotGridKeiyakuListVO.setInstalationplacecls(eotVO.getInstalationplacecls());
						eotGridKeiyakuListVO.setInstalationpostalcd(eotVO.getInstalationpostalcd());
						eotGridKeiyakuListVO.setInstalationmunicipalitycd(eotVO.getInstalationmunicipalitycd());
						eotGridKeiyakuListVO.setInstalationlocaiondetailnm(eotVO.getInstalationlocaiondetailnm());
						eotGridKeiyakuListVO.setAnkhonsyacd(eotVO.getAnkhonsyacd());
						
						retList.add(eotGridKeiyakuListVO);
					}
				}
				
				//get ten records if GUP pop form,or get all data for GUP error list form
				if ("GUP".equals(searchFlg) && retList.size() == 10)
					break;
			}
			return retList;
		} else {

			// CacheのKey値を設定
			String EotGridCacheKey = storeId + SystemConstant.GRAPH_CACHE_EOTGRIDLIST;

			// Cacheから成約件数、金額データを抽出する
			return CacheBase.getListFromCache(SystemConstant.GRAPH_CACHE, EotGridCacheKey, eotgridlistCache, getCacheDataFromDB);
		}
	}
	// mod 2015/06/02 Jiangmq for GUP End

}
