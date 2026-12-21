package jp.co.smfl.second.service;

import jp.co.smfl.second.dto.A027Dto01;

/**
 * 概要： A027Service.java (ＷＥＢ申込(企業情報入力)サービスインタフェース)
 * 作成者： wd807033
 * 作成日: 2026/12/14
 * 変更履歴： 
 *   2026/12/14 wd807033 新規作成
 * 
 */
public interface A027Service {
	
	/**
	 * WebServiceへデータ送信し、WebServiceから値を取得する。
	 * @param a027vo01
	 * @return A027VO01
	 */
	public A027Dto01 getDataFromWebService(A027Dto01 a027vo01);

}
