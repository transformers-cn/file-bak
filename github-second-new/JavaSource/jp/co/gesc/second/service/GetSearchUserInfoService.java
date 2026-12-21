package jp.co.gesc.second.service;

import java.util.List;

import jp.co.gesc.second.valueobject.GetSearchUserInfoVO; 
/**
*
* File Name: GetSearchUserInfoService.java (ユーザーデータを取得)
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2013/03/12		Meng Dehe		新規作成
**/
public interface GetSearchUserInfoService {
	
		public List getSerachList(GetSearchUserInfoVO getSearchUserInfoVO);
}
