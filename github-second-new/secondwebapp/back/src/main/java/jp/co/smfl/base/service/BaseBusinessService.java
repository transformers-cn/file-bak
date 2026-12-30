package jp.co.smfl.base.service;

import java.util.List;

import jp.co.smfl.base.dto.UserAppDto;

/**
 * 概要： Gen3プロジェクトのビジネスロジックの具体な実現
 * 作成者： wd807033
 * 作成日: 2026/09/17
 * 変更履歴： 
 *   2026/09/17 wd807033 新規作成
 * 
 */
public interface BaseBusinessService {

	void setUserAppInfo(UserAppDto userApp);

	void addBusinessMessage(String message);

	List<String> getBusinessMessageList();

	void setBusinessMessageList(List<String> businessMessageList);

	void addBusinessMessage(String messageID, String replaceValue[]);

	String addAppMessage(String messageID, String replaceValue[]);
	
	/**********************************新規追加START**********************************/
	String addBusinessMessages(String messageID);
	String addBusinessMessages(String messageID, String replaceValue[]);
	/**********************************新規追加END  **********************************/
}
