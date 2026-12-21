//Classification: GE Confidential
package jp.co.gesc.second.service;

import java.util.List;


import jp.co.gesc.base.valueobject.BaseCTSVO;
import jp.co.gesc.base.valueobject.CTSVO;
import jp.co.gesc.second.valueobject.A007VO;
import jp.co.gesc.second.valueobject.A027VO01;

/**
 * 
 * File Name: A02703Service.java (申し込み履歴用サビース)
 *-----------------------------------------------------------
 *　Version      When            Who            Why
 *-----------------------------------------------------------
 *	1.0			2014/10/29		Jiangmq		新規作成
 */
public interface A02703Service {

	/**
	 * 申し込み履歴検索
	 * 
	 * @param storeCode
	 * @param applicantkana_nm
	 * @param phone_no1
	 * @param phone_no2
	 * @param phone_no3
	 * @param sessionId
	 * @return List<A007VO>
	 */
	public List<A007VO> getAplHistroy(String storeCode, String applicantkana_nm, String phone_no1, String phone_no2, String phone_no3, String sessionId) throws Exception;
}