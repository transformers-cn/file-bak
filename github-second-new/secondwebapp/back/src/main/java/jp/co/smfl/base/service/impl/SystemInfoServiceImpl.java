package jp.co.smfl.base.service.impl;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import jp.co.smfl.base.constant.SystemConstant;
import jp.co.smfl.base.dto.CTSDto;
import jp.co.smfl.base.dto.CommonMasterDto;
import jp.co.smfl.base.dto.ISinforDto;
import jp.co.smfl.base.dto.IndyoshiKiDto;
import jp.co.smfl.base.dto.UserAppDto;
import jp.co.smfl.base.mapper.SystemInfoMapper;
import jp.co.smfl.base.service.SystemInfoService;
import jp.co.smfl.base.util.StringUtil;

/**
 * 概要： ビジネス以外のシステム共用のサービス層の具体な実現
 * 作成者： wd807033
 * 作成日: 2026/09/17
 * 変更履歴： 
 *   2026/09/17 wd807033 新規作成
 * 
 */
@Service
public class SystemInfoServiceImpl extends BaseBusinessServiceImpl implements SystemInfoService {

	@Autowired
	SystemInfoMapper systemInfoMapper;

	/**
	 * <p>
	 * 登録ユーザーのIDによって、ユーザーの情報を取る
	 * </p>
	 * 
	 * @param userid  登録ユーザーID
	 * @param userpwd 登録ユーザーパスワード
	 */
	public UserAppDto getUserInfoByID(String userid, String userpwd) {
		Map<String, String> para = new HashMap<>();
		para.put("userid", userid);
		para.put("userpwd", userpwd);

		return this.systemInfoMapper.getUserInfoByID(para);
	}

	/**
	 * <p>
	 * Secondシステムお知らせ内容を取る
	 * </p>
	 * 
	 */
	public List<ISinforDto> getSIInformationList() {
		return this.systemInfoMapper.getSIInformationList();
	}

	// 現行では使っていないため、コメントアウト
//	/**
//	 * <p>登録ユーザーのアクセス権限を読み取る</p>
//	 * 
//	 * @param userid			登録ユーザーID
//	 */
//	public Map getUserAccessInfoByID(String userid) {
//		return this.systemInfoMapper.getUserAccessInfoByID(userid);
//	}

	/**
	 * getCTSCommonTable()メソッドをコールして、取ったCollectionを配列に変換する。
	 *
	 * @param collectionID 共通マスタの区分ID
	 */
	private CTSDto[] getALLElements(ArrayList<CTSDto> list, String collectionID) {
		CTSDto[] element = new CTSDto[list.size() + 1];
		element[0] = new CTSDto();
		element[0].setElementID("");
		element[0].setElementName("");
		for (int i = 1; i < list.size() + 1; i++) {
			element[i] = (CTSDto) list.get(i - 1);
		}
		return element;
	}

	/**
	 * getCTSCommonTable()メソッドをコールして、取ったCollectionを配列に変換する。
	 *
	 * @param collectionID 共通マスタの区分ID
	 */
	public CTSDto[] getALLElements(String collectionID) {
		ArrayList<CTSDto> list = (ArrayList<CTSDto>) getCTSCommonTable(collectionID);
		return getALLElements(list, collectionID);
	}

	/**
	 * getCTSCommonTable()メソッドをコールして、取ったCollectionを配列に変換する。 与えられた配列を取り除く作用をする機能をもつ
	 *
	 * @param collectionID 共通マスタの区分ID
	 * @param filterArray  フィルタしよう配列
	 */
	public CTSDto[] getALLElements(String collectionID, String[] filterArray) {
		ArrayList<CTSDto> realList = (ArrayList<CTSDto>) getCTSCommonTable(collectionID);
		ArrayList<CTSDto> list = new ArrayList<CTSDto>();
		boolean equalsFlg = false;
		for (int a = 0; a < realList.size(); a++) {
			equalsFlg = false;
			for (int b = 0; b < filterArray.length; b++) {
				if (filterArray[b].equals(((CTSDto) realList.get(a)).getElementID())) {
					equalsFlg = true;
					break;
				}
			}
			if (!equalsFlg) {
				list.add(realList.get(a));
			}
		}

		return getALLElements(list, collectionID);
	}

	/**
	 * getCTSCommonTable()メソッドをコールして、取ったCollectionを配列に変換する。 与えられた配列を取り除く作用をする機能をもつ
	 *
	 * @param collectionID 共通マスタの区分ID
	 * @param filterArray  フィルタしよう配列
	 */
	public CTSDto[] getALLElements(String collectionID, String filterString) {
		return getALLElements(collectionID, StringUtil.split(filterString, ","));
	}

	/**
	 * 指定の区分IDにより、DBまたはメモリからCTSのデータを読み出す。 Ibatisが提供したキャッシュ機能を使うため、App起動の際、DBをアクセスする。
	 * 上記以外の場合、メモリからデータを取得
	 *
	 * @param collectionID 共通マスタの区分ID
	 */
	private Collection<CTSDto> getCTSCommonTable(String collectionID) {
		if ((collectionID == null) || ("".equals(collectionID))) {
			if (logger.isDebugEnabled()) {
				logger.debug("指定のTableIDはNULLです。");
			}
			return null;
		}
		long startTime = System.currentTimeMillis();
		Map<String, String> para = new HashMap<>();
		para.put("SELECTOR_ID", collectionID);
		List<CTSDto> ret = systemInfoMapper.getCTSCommonTable(para);
		long endTime = System.currentTimeMillis();
		if (logger.isDebugEnabled()) {
			logger.debug(collectionID + "の取得時間は" + (endTime - startTime) + "ミリ秒です。");
		}
		return ret;
	}

	/**
	 * アプリケーション起動の初期、DBに存在しているテーブルIDをすべて読み出す。 そうすると、Ibatisが提供したキャッシュ機能を利用して、
	 * その後の処理では、メモリから直接的にデータを取得することが出来る
	 */
	public void loadAllData() {
		ArrayList<String> allCtsTable = (ArrayList<String>) systemInfoMapper.getAllCTSCommonTable();
		Iterator<String> ite = allCtsTable.iterator();
		while (ite.hasNext()) {
			getCTSCommonTable((String) ite.next());
		}
	}

	/**
	 * アプリケーション起動の初期、都道府県DBに存在しているデータをすべて読み出す。 そうすると、Ibatisが提供したキャッシュ機能を利用して、
	 * その後の処理では、メモリから直接的にデータを取得することが出来る
	 */
	public void loadKnjtdkanjiList() {

		systemInfoMapper.getKnjtdkanjiList();
	}

	/**
	 * Ibatisが提供したキャッシュ機能を利用して、都道府県データを検索する
	 *
	 */
	public CTSDto[] getKnjtdkanjiList() {
		ArrayList<CTSDto> ret = (ArrayList<CTSDto>) systemInfoMapper.getKnjtdkanjiList();
		return getALLElements(ret, "UN2M033");
	}

	/**
	 * 契約照会画面で、検索条件「ステータス」を取得します
	 *
	 */
	public CTSDto[] getStateListForContractSearch() {
		ArrayList<CTSDto> ret = (ArrayList<CTSDto>) systemInfoMapper.getStateListForContractSearch();
		CTSDto[] arryContractState = getALLElements(ret, "");
		if (arryContractState != null && arryContractState.length > 0) {
			if (StringUtil.isEmpty(arryContractState[0].getElementID())) {
				arryContractState[0].setElementName(SystemConstant.CONTRACT_STATE_ALL);
			}
		}
		return arryContractState;
	}

	/**
	 * <p>
	 * 指定フィールドとCTSコードでCTS名称を取得
	 * </p>
	 * 
	 */
	public String getCodeName(String field, String code) {
		// 指定フィールドのCTSオブジェックト集合を取得
		CTSDto[] baseCTSDto = this.getALLElements(field);

		// CTS集合をループして（コード="",名称="-"というオブジェックトをフィルタする）、
		// 指定区分コードで対応の区分名称を取得
		for (int i = 1; i < baseCTSDto.length; i++) {
			CTSDto objCTSDto = (CTSDto) baseCTSDto[i];
			if (code != null && code.equals(objCTSDto.getElementID())) {
				return objCTSDto.getElementName();
			}
		}
		return "";
	}

	@Override
	public CTSDto[] getAllCompanyStoresByStoreCode(String anksplcd) {
		ArrayList<CTSDto> ret = (ArrayList<CTSDto>) systemInfoMapper.getAllCompanyStoresByStoreCode(anksplcd);
		CTSDto[] arryStoreInfo = getALLElements(ret, "");
		if (arryStoreInfo != null && arryStoreInfo.length > 0) {
			if (StringUtil.isEmpty(arryStoreInfo[0].getElementID())) {
				arryStoreInfo[0].setElementName(SystemConstant.STORE_CODE_SEARCH_ALL);
			}
		}
		return arryStoreInfo;
	}

	@Override
	public CTSDto[] getAllCompanyStoresByStoreCode2(String ankSplhonhancd) {
		ArrayList<CTSDto> ret = (ArrayList<CTSDto>) systemInfoMapper.getAllCompanyStoresByStoreCode(ankSplhonhancd);
		CTSDto[] arryStoreInfo = new CTSDto[ret.size()];
		for (int i = 0; i < ret.size(); i++) {
			arryStoreInfo[i] = (CTSDto) ret.get(i);
		}
		return arryStoreInfo;
	}

	@Override
	public CTSDto[] getCompanyStoresByStoreCode(List<CTSDto> list) {
		CTSDto[] arryStoreInfo = new CTSDto[list.size()];
		for (int i = 0; i < list.size(); i++) {
			arryStoreInfo[i] = (CTSDto) list.get(i);
		}
		return arryStoreInfo;
	}

	@Override
	public List<CommonMasterDto> getCommonInfoFromCommonMaster(String infoType) {
		return systemInfoMapper.getCommonInfoFromCommonMaster(infoType);
	}

	@Override
	public CTSDto[] getTalkStateListForCampaign(String stateCd) {
		ArrayList<CTSDto> ret = (ArrayList<CTSDto>) systemInfoMapper.getTalkStateListForCampaign(stateCd);
		CTSDto[] arryTalkState = getALLElements(ret, "");
		return arryTalkState;
	}

	@Override
	public Map<String, IndyoshiKiDto> getIndyoshiKiMap() {
		Map<String, IndyoshiKiDto> indyoshiKiMap = new HashMap<>();
		List<Map<String, String>> indyoshiKi = systemInfoMapper.getIndyoshiKiList();
		for (Map<String, String> object : indyoshiKi) {
			IndyoshiKiDto indyoshiKidto = new IndyoshiKiDto();
			indyoshiKidto.setItoYoshikiCd(object.get("itoYoshikiCd"));
			indyoshiKidto.setScrumYoshikiCd(object.get("scrumYoshikiCd"));
			indyoshiKidto.setIndYoshikiKd(object.get("indYoshikiKd"));
			indyoshiKidto.setIndYoshikiName(object.get("indYoshikiName"));
			indyoshiKidto.setDealkdkbn(object.get("torihikisyuruikbn"));
			indyoshiKiMap.put(object.get("key"), indyoshiKidto);
		}
		return indyoshiKiMap;
	}

	@Override
	public boolean isHolidayDate(String param) {
		String times = systemInfoMapper.HolidayDateCheck(param);
		if (StringUtil.equals(times, "0")) {
			return false;
		} else {
			return true;
		}
	}
}
