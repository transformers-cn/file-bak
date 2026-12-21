package jp.co.gesc.base.service.impl;

import java.util.HashMap;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import jp.co.gesc.base.service.BaseBusinessService;
import jp.co.gesc.base.util.MessagePropertyUtil;
import jp.co.gesc.base.valueobject.UserAppVO;

/**
 * Gen3サンプルのビジネスロジックの具体な実現
 */
public class BaseBusinessServiceImpl implements BaseBusinessService {

	/** Log4jの配置 */
	protected final Log logger = LogFactory.getLog(getClass());
	private List businessMessageList;
	private UserAppVO userAppInfo;
	public UserAppVO getUserAppInfo() {
		return userAppInfo;
	}
	public void setUserAppInfo(UserAppVO userAppInfo) {
		this.userAppInfo = userAppInfo;
	}
	public List getBusinessMessageList() {
		return businessMessageList;
	}
	public void setBusinessMessageList(List businessMessageList) {
		this.businessMessageList = businessMessageList;
	}
	public void addBusinessMessage(String messageID) {
//		businessMessageList.add(MessagePropertyUtil.getInstance().getPropertyString(messageID));
		businessMessageList.add(MessagePropertyUtil.getInstance().getEncodeProperty(messageID)); //chenxf 2009.7.21 mod エンコード変換対応
	}
	public void addBusinessMessage(String messageID, String replaceValue[]) {
		
//		String ret = MessagePropertyUtil.getInstance().getPropertyString(messageID);
		String ret = MessagePropertyUtil.getInstance().getEncodeProperty(messageID);//chenxf 2009.7.21 mod エンコード変換対応
		for (int i=0; i<replaceValue.length; i++) {
			ret = ret.replaceAll("\\{"+i+"\\}", replaceValue[i]);
		}
		businessMessageList.add(ret);
	}
	//ADD BY SUNJIAYANG FOR サーバのチェックメッセジー内容表示位置調整 20130121 START
	public void addBusinessMessage(String messageID, String type) {
		businessMessageList.add(MessagePropertyUtil.getInstance().getEncodeProperty(messageID)+":"+type);
	}
	public void addBusinessMessage(String messageID, String replaceValue[], String type) {
		String ret = MessagePropertyUtil.getInstance().getEncodeProperty(messageID);
		for (int i=0; i<replaceValue.length; i++) {
			ret = ret.replaceAll("\\{"+i+"\\}", replaceValue[i]);
		}
		businessMessageList.add(ret+":"+type);
	}
	//ADD BY SUNJIAYANG FOR サーバのチェックメッセジー内容表示位置調整 20130121 START
	/**
	 * 業務メッセージ編集
	 * @param messageID メッセージID
	 * @param 具体な内容を追加
	 * @return 編集した後メッセージ
	 */ 
	public String addAppMessage(String messageID, String replaceValue[]) {		
//		String ret = MessagePropertyUtil.getInstance().getPropertyString(messageID);
		String ret = MessagePropertyUtil.getInstance().getEncodeProperty(messageID);// chenxf 2009.7.9 mod エンコード変換対応
		for (int i=0; i<replaceValue.length; i++) {
			ret = ret.replaceAll("\\{"+i+"\\}", replaceValue[i]);
		}
		return ret;
	}
	
}
