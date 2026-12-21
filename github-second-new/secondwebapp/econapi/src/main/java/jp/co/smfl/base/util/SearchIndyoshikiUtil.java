package jp.co.smfl.base.util;

import java.util.Map;

import jp.co.smfl.base.dto.IndyoshiKiDto;
import jp.co.smfl.base.service.SystemInfoService;

/**
 * 概要： SearchIndyoshikiUtil.java(様式名称取得)
 * 作成者： wd807033
 * 作成日: 2026/09/20
 * 変更履歴： 
 *   2026/09/20 wd807033 新規作成
 * 
 */
public class SearchIndyoshikiUtil {

	private Map<String, IndyoshiKiDto> indyoshiKiMap = null;

	public SearchIndyoshikiUtil(SystemInfoService systemInfoService) {
		// 様式マッピングリスト取得
		indyoshiKiMap = systemInfoService.getIndyoshiKiMap();
	}

	/**
	 * 
	 * @param dealkdkbn      SCRUM取引種類区分
	 * @param itoyoshikicd   ITO様式コード
	 * @param scrumyoshikicd SCRUM様式コード
	 * @param coopmsno       提携マス番号
	 * @return
	 */
	public IndyoshiKiDto getIndyoshiKiDto(String dealkdkbn, String itoyoshikicd, String scrumyoshikicd, String coopmsno) {
		IndyoshiKiDto ret = null;
		String keyDealKdkbn = dealkdkbn;
		if (StringUtil.equals(dealkdkbn, "4") || StringUtil.equals(dealkdkbn, "5")) {
			dealkdkbn = "1";
			keyDealKdkbn = "1";
		}
		if (!StringUtil.equals(dealkdkbn, "1") && !StringUtil.equals(dealkdkbn, "2")
				&& !StringUtil.equals(dealkdkbn, "3")) {
			keyDealKdkbn = "9";
		}
		// 提携マス番号
		if (!StringUtil.isEmpty(coopmsno)) {
			// 1.提携マス番号のみ
			ret = indyoshiKiMap.get(coopmsno.trim());
			if (ret != null) {
				return ret;
			}

			// 2.提携マス番号 + 取引種類区分
			ret = indyoshiKiMap.get(coopmsno.trim() + keyDealKdkbn);
			if (ret != null) {
				return ret;
			}
		}
		if (!StringUtil.isEmpty(itoyoshikicd)) {
			// 3.ITO様式コード
			ret = indyoshiKiMap.get(itoyoshikicd);
			if (ret != null) {
				return ret;
			}
		}
		if (!StringUtil.isEmpty(scrumyoshikicd)) {
			// 4.SCRUM様式コード + 取引種類区分
			ret = indyoshiKiMap.get(scrumyoshikicd.trim() + keyDealKdkbn);
			if (ret != null) {
				return ret;
			}
		}
		// 5.取引種類区分
		ret = indyoshiKiMap.get(keyDealKdkbn);
		if (ret != null) {
			return ret;
		}
		ret = new IndyoshiKiDto();
		ret.setCoopmsNo("");
		ret.setDealkdkbn("");
		ret.setIndYoshikiKd("");
		ret.setIndYoshikiName("");
		ret.setItoYoshikiCd("");
		ret.setScrumYoshikiCd("");
		return ret;
	}
}
