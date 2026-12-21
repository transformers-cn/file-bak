package jp.co.gesc.base.service;

import java.util.List;

import jp.co.gesc.base.valueobject.UserAppVO;

/**
 * Gen3プロジェクトのビジネスロジックの具体な実現
 */
public interface BaseBusinessService {
	void setUserAppInfo(UserAppVO userApp);
	void addBusinessMessage(String message);
	List getBusinessMessageList();
	void setBusinessMessageList(List businessMessageList);
	void addBusinessMessage(String messageID, String replaceValue[]);
	String addAppMessage(String messageID, String replaceValue[]);
}
