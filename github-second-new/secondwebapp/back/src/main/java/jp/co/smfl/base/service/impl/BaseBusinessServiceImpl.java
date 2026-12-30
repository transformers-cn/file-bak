package jp.co.smfl.base.service.impl;

import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.stereotype.Service;

import jp.co.smfl.base.dto.UserAppDto;
import jp.co.smfl.base.service.BaseBusinessService;
import jp.co.smfl.base.util.MessagePropertyUtil;

/**
 * 概要： Gen3サンプルのビジネスロジックの具体な実現
 * 作成者： wd807033
 * 作成日: 2026/09/17
 * 変更履歴： 
 *   2026/09/17 wd807033 新規作成
 * 
 */
@Service
public class BaseBusinessServiceImpl implements BaseBusinessService {

	/** Log4jの配置 */
	protected final Log logger = LogFactory.getLog(getClass());

	private List<String> businessMessageList;

	public List<String> getBusinessMessageList() {
		return businessMessageList;
	}

	public void setBusinessMessageList(List<String> businessMessageList) {
		this.businessMessageList = businessMessageList;
	}

	private UserAppDto userAppInfo;

	public UserAppDto getUserAppInfo() {
		return userAppInfo;
	}

	public void setUserAppInfo(UserAppDto userAppInfo) {
		this.userAppInfo = userAppInfo;
	}

	public void addBusinessMessage(String messageID) {
		businessMessageList.add(MessagePropertyUtil.getInstance().getEncodeProperty(messageID));
	}

	public void addBusinessMessage(String messageID, String replaceValue[]) {

		String ret = MessagePropertyUtil.getInstance().getEncodeProperty(messageID);
		for (int i = 0; i < replaceValue.length; i++) {
			ret = ret.replaceAll("\\{" + i + "\\}", replaceValue[i]);
		}
		businessMessageList.add(ret);
	}

	public void addBusinessMessage(String messageID, String type) {
		businessMessageList.add(MessagePropertyUtil.getInstance().getEncodeProperty(messageID) + ":" + type);
	}

	public void addBusinessMessage(String messageID, String replaceValue[], String type) {
		String ret = MessagePropertyUtil.getInstance().getEncodeProperty(messageID);
		for (int i = 0; i < replaceValue.length; i++) {
			ret = ret.replaceAll("\\{" + i + "\\}", replaceValue[i]);
		}
		businessMessageList.add(ret + ":" + type);
	}

	/**
	 * 業務メッセージ編集
	 * 
	 * @param messageID メッセージID
	 * @param 具体な内容を追加
	 * @return 編集した後メッセージ
	 */
	public String addAppMessage(String messageID, String replaceValue[]) {
		String ret = MessagePropertyUtil.getInstance().getEncodeProperty(messageID);
		for (int i = 0; i < replaceValue.length; i++) {
			ret = ret.replaceAll("\\{" + i + "\\}", replaceValue[i]);
		}
		return ret;
	}

	/**
	 * メッセージの内容を設定する
	 * 
	 * @param メッセージ内容
	 */
	public void addBusinessMessageByString(String message) {
		businessMessageList.add(message);
	}
	
	/**********************************************新規追加START**********************************************/
	public String addBusinessMessages(String messageID) {
		return (MessagePropertyUtil.getInstance().getEncodeProperty(messageID));
	}
	
	public String addBusinessMessages(String messageID, String replaceValue[]) {

		String ret = MessagePropertyUtil.getInstance().getEncodeProperty(messageID);
		for (int i = 0; i < replaceValue.length; i++) {
			ret = ret.replaceAll("\\{" + i + "\\}", replaceValue[i]);
		}
		return ret;
	}
	/**********************************************新規追加END  **********************************************/
	
}
