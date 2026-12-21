package jp.co.gesc.base.web.form;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import jp.co.gesc.base.constant.MessageConstant;
import jp.co.gesc.base.util.MessagePropertyUtil;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.ActionError;
import org.apache.struts.action.ActionErrors;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.upload.MultipartRequestHandler;

/**
 * ActionFormの基底クラス。
 * 全てのアプリケーションに共通に行われる機能を提供する。
 */
public class BaseActionForm extends ActionForm {

	/** Log4jの定義 */
	protected final Log logger = LogFactory.getLog(getClass());
	/** 処理モード名 **/
	protected String mode = null;
	
	//ファイル存在判断 ,0は不存在,1は存在
	private String isFileExist;
	/**
	 * <p>バリデーションのテンプレートメソッド</p>
	 *
	 * @param mapping 当面なアクションマッピング
	 * @param request リクエスト 
	 */
	public ActionErrors validate(ActionMapping mapping,	HttpServletRequest request) {
		ActionErrors actionErrors = null;
		ArrayList errorList = new ArrayList();
		
		//ファイルアップロードの場合、サイズ制限のチェックを行う
		Boolean maxLengthExceeded = (Boolean) request.getAttribute(MultipartRequestHandler.ATTRIBUTE_MAX_LENGTH_EXCEEDED);
		if ((maxLengthExceeded != null) && (maxLengthExceeded.booleanValue())) {
			addBusinessMessage(errorList, MessageConstant.ERROR007);  //chenxf 2009.7.21 mod MESSAGE001⇒ERROR007
		}
		
		doValidate(mapping, request, errorList);
		
		request.setAttribute("errors", errorList);
		if (!errorList.isEmpty()) {
			actionErrors = new ActionErrors();
			actionErrors.add(ActionErrors.GLOBAL_ERROR, new ActionError("global.error"));
		}
		return actionErrors;
	}

	/**
	 * <p>バリデーションを行ったら、このメソッドを実現しなければならない</p>
	 *
	 * @param mapping 当面なアクションマッピング
	 * @param request リクエスト 
	 * @param errors  エラーの情報 
	 */
	public void doValidate(ActionMapping mapping, HttpServletRequest request,	List errors) {
	}

	/**
	 * <p>エラーが発生する場合、このメソッドを使って、エラー情報を引数のerrorsに入れる</p>
	 *
	 * @param errors エラー情報
	 * @param message エラーメッセージ 
	 * @param value  チェックをするアイテム 
	 */
	public void addErrorIfStringEmpty(List errors, String messageID,	String value) {
		if (value == null || value.trim().length() < 1) {
			addBusinessMessage(errors, messageID);
		}
	}
	
	protected void addBusinessMessage(List errors, String messageID) {
//		errors.add("ERROR:" + "(" + messageID + ")" + MessagePropertyUtil.getInstance().getPropertyString(messageID));
		errors.add("ERROR:" + "(" + messageID + ")" + MessagePropertyUtil.getInstance().getEncodeProperty(messageID));// chenxf 2009.7.21 mod エンコード変換対応
	}

	public String getMode() {
		return mode;
	}

	public void setMode(String mode) {
		this.mode = mode;
	}
	
	public String getIsFileExist() {
		return isFileExist;
	}

	public void setIsFileExist(String isFileExist) {
		this.isFileExist = isFileExist;
	}
}
