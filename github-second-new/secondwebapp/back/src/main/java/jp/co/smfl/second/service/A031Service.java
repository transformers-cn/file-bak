package jp.co.smfl.second.service;

import jp.co.smfl.second.dto.LoginResponseInfo;

/**
 * 概要： A031Service.java (A031タフェース)
 * 作成者： wd807033
 * 作成日: 2026/10/22
 * 変更履歴： 
 *   2026/10/22 wd807033 新規作成
 * 
 */
public interface A031Service {
	
	public LoginResponseInfo a031getData (String ankSplHonhanCd, String ankSplBuegyCd, String ankseirino) throws Exception;

}
