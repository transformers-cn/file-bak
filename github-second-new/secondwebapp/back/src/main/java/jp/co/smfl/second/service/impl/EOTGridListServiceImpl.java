package jp.co.smfl.second.service.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import jp.co.smfl.base.cache.CacheBase;
import jp.co.smfl.base.constant.SystemConstant;
import jp.co.smfl.base.service.impl.BaseBusinessServiceImpl;
import jp.co.smfl.base.util.StringUtil;
import jp.co.smfl.second.cache.EotGridListCache;
import jp.co.smfl.second.dto.EOTGridKeiyakuListDto;
import jp.co.smfl.second.dto.EOTGridListDto;
import jp.co.smfl.second.mapper.GetCacheDataFromDBMapper;
import jp.co.smfl.second.service.EOTGridListService;

/**
 * 概要： EOTGridListServiceImpl.java (満了予定契約サービス実装)
 * 作成者： wd807033
 * 作成日: 2026/09/14
 * 変更履歴： 
 *   2026/09/14 wd807033 新規作成
 * 
 */
@Service
public class EOTGridListServiceImpl extends BaseBusinessServiceImpl implements EOTGridListService {

	@Autowired
	GetCacheDataFromDBMapper getCacheDataFromDBMapper;

	/**
	 * 満了予定契約を取得する
	 *
	 * @param storeId ストアコード
	 * @return List 満了予定契約
	 */
	@SuppressWarnings("unchecked")
	public List<EOTGridKeiyakuListDto> getEotGridList(String anksplhonhancd, String anksplbuegycd, String searchFlg) {
		// 成約件数、金額のCacheを作る為のクラス
		EotGridListCache eotgridlistCache = new EotGridListCache();

		// 検索条件の設定
		eotgridlistCache.setAnksplhonhancd(anksplhonhancd);
		eotgridlistCache.setAnksplbuegycd(anksplbuegycd);

		if (!StringUtil.isBlank(searchFlg) && searchFlg.startsWith("GUP")) {
			eotgridlistCache.setSearchFlg(searchFlg);
			if ("GUPGE".equals(searchFlg)) {
				eotgridlistCache.setGeFlg("GE");
			}

			List<EOTGridKeiyakuListDto> eotGridList = eotgridlistCache.getFromDatabase(getCacheDataFromDBMapper);
			List<EOTGridKeiyakuListDto> retList = new ArrayList<EOTGridKeiyakuListDto>();

			if (eotGridList == null) {
				return retList;
			}

			for (EOTGridKeiyakuListDto eotGridKeiyakuListDto : eotGridList) {
				if (!StringUtil.isBlank(eotGridKeiyakuListDto.getItoAnkkeino())) {
					EOTGridListDto eotDto = getCacheDataFromDBMapper
							.getitoModelCdByContractCd(eotGridKeiyakuListDto.getItoAnkkeino());
					if (eotDto != null) {
						// サプライヤ営業所コード
						eotGridKeiyakuListDto.setStoreeigyocd(eotDto.getStoreeigyocd());
						eotGridKeiyakuListDto.setStorenm(eotDto.getStorenm());
						eotGridKeiyakuListDto.setAutofaxflg(eotDto.getAutofaxflg());
						eotGridKeiyakuListDto.setPartnerscd(eotDto.getPartnerscd());
						eotGridKeiyakuListDto.setApplicantno(eotDto.getApplicantno());
						// サプライヤ本社コード
						eotGridKeiyakuListDto.setStorehqcd(eotDto.getStorehqcd());
						eotGridKeiyakuListDto.setGaibutantoucd(eotDto.getGaibutantoucd());
						eotGridKeiyakuListDto.setWorkdeptkanjinm(eotDto.getWorkdeptkanjinm());
						eotGridKeiyakuListDto.setRepkananm(eotDto.getRepkananm());
						eotGridKeiyakuListDto.setRepnm(eotDto.getRepnm());
						eotGridKeiyakuListDto.setEstdt(eotDto.getEstdt());
						eotGridKeiyakuListDto.setCapital(eotDto.getCapital());
						eotGridKeiyakuListDto.setAnnualsales(eotDto.getAnnualsales());
						eotGridKeiyakuListDto.setDeliveryscheduledt(eotDto.getDeliveryscheduledt());
						eotGridKeiyakuListDto.setSecondcomment(eotDto.getSecondcomment());
						eotGridKeiyakuListDto.setAplcomment(eotDto.getAplcomment());
						eotGridKeiyakuListDto.setRcptmean(eotDto.getRcptmean());
						eotGridKeiyakuListDto.setRcptdt(eotDto.getRcptdt());
						eotGridKeiyakuListDto.setRcpttm(eotDto.getRcpttm());
						eotGridKeiyakuListDto.setTdbcd(eotDto.getTdbcd());
						eotGridKeiyakuListDto.setItoModelCd(eotDto.getItomodelcd());
						eotGridKeiyakuListDto.setPropertynm(eotDto.getPropertynm());
						eotGridKeiyakuListDto.setPropertymodel(eotDto.getPropertymodel());
						eotGridKeiyakuListDto.setPropertynum(eotDto.getPropertynum());
						eotGridKeiyakuListDto.setMakernm(eotDto.getMakernm());
						eotGridKeiyakuListDto.setManufacturingno(eotDto.getManufacturingno());
						eotGridKeiyakuListDto.setInstalationplacecls(eotDto.getInstalationplacecls());
						eotGridKeiyakuListDto.setInstalationpostalcd(eotDto.getInstalationpostalcd());
						eotGridKeiyakuListDto.setInstalationmunicipalitycd(eotDto.getInstalationmunicipalitycd());
						eotGridKeiyakuListDto.setInstalationlocaiondetailnm(eotDto.getInstalationlocaiondetailnm());
						eotGridKeiyakuListDto.setAnkhonsyacd(eotDto.getAnkhonsyacd());
						// SECONDレコード.設置先都道府県コード
						eotGridKeiyakuListDto.setToDoFuKenCd(eotDto.getInstalationprefecturescd());
						// SECONDレコード.設置先都道府県コード
						eotGridKeiyakuListDto.setSikuCyosnCd(eotDto.getInstalationcitycd());
						// SECONDレコード.設置先都道府県コード
						eotGridKeiyakuListDto.setTuusyoCd(eotDto.getInstalationtowncd());
						// SECONDレコード.設置先都道府県コード
						eotGridKeiyakuListDto.setCyomeCd(eotDto.getInstalationchomecd());

						retList.add(eotGridKeiyakuListDto);
					}
				}

				if ("GUP".equals(searchFlg) && retList.size() == 10)
					break;
			}
			return retList;
		} else {

			// CacheのKey値を設定
			String EotGridCacheKey = anksplhonhancd + anksplbuegycd + SystemConstant.GRAPH_CACHE_EOTGRIDLIST;

			// Cacheから成約件数、金額データを抽出する
			return CacheBase.getListFromCache(EotGridCacheKey, eotgridlistCache, getCacheDataFromDBMapper);
		}
	}

}
