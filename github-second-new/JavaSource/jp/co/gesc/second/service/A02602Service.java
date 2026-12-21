//Classification: GE Confidential
package jp.co.gesc.second.service;

import java.util.List;

import jp.co.gesc.second.valueobject.A026VO01;

public interface A02602Service {

	/**
	 * <p>案件担当者名によって登録済担当者情報を検索する</p>
	 * @param storeCode ストアCD
	 * @param userName 案件担当者名
	 * @return List
	 */
	// mod 2015/06/30 Jiangmq for second+000アカウント無視
	public List getStoreUserMailsList(String storeCode, String userName, String ankacars);
}