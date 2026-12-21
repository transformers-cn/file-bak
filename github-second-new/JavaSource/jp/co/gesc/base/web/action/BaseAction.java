package jp.co.gesc.base.web.action;


import java.io.IOException;
import java.io.StringWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import javax.servlet.ServletContext;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import jp.co.gesc.base.constant.MessageConstant;
import jp.co.gesc.base.constant.SystemConstant;
import jp.co.gesc.base.constant.SystemConstantMessage;
import jp.co.gesc.base.exception.BaseRuntimeException;
import jp.co.gesc.base.exception.LocalRuntimeException;
import jp.co.gesc.base.exception.SessionTimeoutException;
import jp.co.gesc.base.service.BaseBusinessService;
import jp.co.gesc.base.service.LogCommandService;
import jp.co.gesc.base.util.ClassUtilSimplestTime;
import jp.co.gesc.base.util.EnvPropertyUtil;
import jp.co.gesc.base.util.FreeMarkerPropertyUtil;
import jp.co.gesc.base.util.MailInfo;
import jp.co.gesc.base.util.MailPropertyUtil;
import jp.co.gesc.base.util.MessagePropertyUtil;
import jp.co.gesc.base.util.ObjectConverterUtil;
import jp.co.gesc.base.util.SendMail;
import jp.co.gesc.base.util.StringUtil;
import jp.co.gesc.base.valueobject.UserAppVO;
import jp.co.gesc.base.web.action.token.TokenControl;
import jp.co.gesc.base.web.form.BaseSearchActionForm;

import org.apache.commons.beanutils.BeanUtils;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.Action;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.action.ActionServlet;
import org.springframework.web.context.WebApplicationContext;
import org.springframework.web.context.support.WebApplicationContextUtils;

import com.google.gson.Gson;

import freemarker.template.Configuration;
import freemarker.template.Template;


/**
 * Actionの基底クラス。
 * 全てのアプリケーションに共通に行われる機能を提供する。
 *
 * @see org.springframework.web.context.support.WebApplicationContextUtils#getRequiredWebApplicationContext
 */
public abstract class BaseAction extends Action {

	/** Log4jの配置 */
	protected final Log logger = LogFactory.getLog(getClass());

	/** Springの初期化のコンテキスト **/
	private WebApplicationContext wac;

	/** ユーザID取得方法名 **/
	private static final String HTTP_HEADER = "HTTP_HEADER";
	/** ユーザID取得方法名 **/
	private static final String HTTP_INPUT_DATA = "HTTP_INPUT_DATA";
	/** ユーザID取得方法名 **/
	private static final String HTTP_COOKIE = "COOKIE";

	//login from mobile
	String isFromMobile = "0";
	/**
	 * アクションの入り口メソッド
	 * 
	 * @see org.apache.struts.action.Action#execute(org.apache.struts.action.ActionMapping,
	 *      org.apache.struts.action.ActionForm,
	 *      javax.servlet.http.HttpServletRequest,
	 *      javax.servlet.http.HttpServletResponse)
	 */
	public final ActionForward execute(ActionMapping mapping, ActionForm form,
			HttpServletRequest request, HttpServletResponse response)
			throws Exception {
		
		//start time
		String startTime = ClassUtilSimplestTime.StampNow6();
		request.setAttribute("startTime", startTime);
		//SET REQUEST PATH
		request.setAttribute("reqPath", mapping.getPath());
		
		//log appInfo
		LogCommandService logService = (LogCommandService)getService("LOGCOMMAND_SERVICE", request);
		logService.logAppInfoBeforeExecute(mapping, request);
				
		//前画面にエンコードされたActionFormが存在するかどうかを判断
		String encodeActionFormKey = request.getParameter(SystemConstant.RELOAD_ACTIONFORM);
		String strQueryString = (String)request.getQueryString();
		if (strQueryString == null) {
			strQueryString = "";
		}
		String strSessionForm = (String)request.getSession().getAttribute(SystemConstant.RELOAD_ACTIONFORM);
		if (!StringUtil.isBlank(strSessionForm) && !StringUtil.isBlank(encodeActionFormKey)) {
			if (logger.isInfoEnabled()) {
				logger.info("エンコードされたアクションフォームを復旧する。");
			}
			//存在の場合、デコードして回復する。
			form = (ActionForm)ObjectConverterUtil.decode(encodeActionFormKey);
			request.setAttribute(mapping.getName(), form);
			
			request.setAttribute("ALERT", "");
		}

		//前処理
		// 2017/08/31 add by pactera for smart Second Api start
		//beforeExecute(mapping, form, request, response);
		if(!request.getServletPath().startsWith("/download")){
			beforeExecute(mapping, form, request, response);
		}
		// 2017/08/31 add by pactera for smart Second Api end

		if("1".equals(isFromMobile)){
			return mapping.findForward("mobielLogin");
		}
		//主処理
		ActionForward forward = doExecute(mapping, form, request, response);

		//後処理
		afterExecute(mapping, form, request, response);		
			
		logService.logAppInfoAfterExecute(mapping, forward, request);
		
		//業務チェック
		List errorList = (List)request.getAttribute(SystemConstant.BUSINESS_MESSAGE);
		List<String> errorList_client = new ArrayList<String>();
		List<String> errorList_errors = new ArrayList<String>();
		List<String> key = new ArrayList<String>();
		String message = "";
		if ((errorList != null) && (errorList.size() > 0)) {
			for(int i = 0; i < errorList.size() ;i++){
				message = errorList.get(i).toString();
				if(message.indexOf(":")>0){
					errorList_client.add(message);
				}else{
					errorList_errors.add(message);
				}
			}
		}
		if ((errorList_client != null) && (errorList_client.size() > 0)) {
			for(int i = 0;i < errorList_client.size() ;i++) {
				message = errorList_client.get(i);
				if(!key.contains(message.split(":")[1])){
					key.add(message.split(":")[1]);
				}
			}
			for(int j = 0;j<key.size();j++) {
				List<String> temp = new ArrayList<String>();
				for(int i = 0;i < errorList_client.size() ;i++) {
					message = errorList_client.get(i);
					if(key.get(j).equals(message.split(":")[1])) {
						temp.add(message.split(":")[0]);
						request.setAttribute("errors"+message.split(":")[1],temp);
						String test = message.split(":")[1];
					}
				}
			}
		}
		if ((errorList_errors != null) && (errorList_errors.size() > 0)) {
			request.setAttribute("errors", errorList_errors);
		}
		return forward;
	}

	/**
	 * executeActionメソッドの主処理として、Overwriteすること
	 * 
	 */
	protected abstract ActionForward doExecute(
				ActionMapping mapping, 
				ActionForm form, 
				HttpServletRequest request, 
				HttpServletResponse response)
				throws Exception;
	
	/**
	 * 前処理
	 * <li>処理区分の取得</li>
	 * <li>AS400のみなし日付の取得</li>
	 * <li>ユーザ情報の判断</li>
	 * <li>セッションにの内容をクリア</li>
	 */
	private void beforeExecute(ActionMapping mapping, 
								ActionForm form, 
								HttpServletRequest request, 
								HttpServletResponse response) {
		
		// onloadにALERTの処理
		request.setAttribute("ALERT", "");		
				
		SystemConstantMessage systemConstant = new SystemConstantMessage();
		
		systemConstant.init();
		
		isFromMobile = "0";
		//リクエストのURLの先頭は”/index”だったら、ユーザーの情報をDBから取得
		//リクエストのURLの先頭は”/B001” メンテナンス登録の場合
		//リクエストのURLの先頭は”/C001”　社員ログイン登録の場合
		//リクエストのURLの先頭は”/D001”　携帯情報メンテログイン登録の場合
		if(request.getServletPath().startsWith("/m/")){
			request.getSession().setAttribute("isFromMS", "1");
		}else{
			request.getSession().setAttribute("isFromMS", "0");
		}
		if (request.getServletPath().startsWith("/login")||request.getServletPath().startsWith("/B001")
				||request.getServletPath().startsWith("/C001")||request.getServletPath().startsWith("/D001")
				//Add by sunjiayang for ユーザＩＤ,PASSを忘れた場合にメール通知 2013/4/25 start
				||request.getServletPath().startsWith("/SendPasswordResetL")||request.getServletPath().startsWith("/PasswordReset")) {	//chenxf 2009/6/30 　D001を追加
				//Add by sunjiayang for ユーザＩＤ,PASSを忘れた場合にメール通知 2013/4/25	end
			creatUserAppInfo(request);
		} else if (
				request.getServletPath().startsWith("/m/ms.do")
				|| request.getServletPath().startsWith("/m/msLogin.do")){
				creatUserAppInfo(request);
				request.getSession().setAttribute("mobile","1");
		}else if (request.getServletPath().startsWith("/m/mD")) {
			logger.debug("/m/mD==="+request.getServletPath());
		}else if (
				   request.getServletPath().startsWith("/m/loan")
					|| request.getServletPath().startsWith("/m/auto")
					|| request.getServletPath().startsWith("/m/reform")
					|| request.getServletPath().startsWith("/m/zansai")
					){
				logger.debug("request.getServletPath()==="+request.getServletPath());
		}else if (request.getServletPath().startsWith("/ediOtsuka")){
			/*
			 *  大塚の申込の為、|| request.getServletPath().startsWith("/edi/otsuka")、この判断条件を追加する
			 *  2013/03/19 by pangdeyong DHC
			 */
			logger.debug("request.getServletPath()==="+request.getServletPath());
			logger.debug("大塚リース与信依頼データ");
		}else if (request.getServletPath().endsWith("API.do")){
			logger.debug("API");
		}//20151027 add by shanyi start
		else if(request.getServletPath().startsWith("/Campaign")){
			logger.debug("request.getServletPath()==="+request.getServletPath());
		}else if(request.getServletPath().startsWith("/OtsukaCampaign.do")){
			logger.debug("request.getServletPath()==="+request.getServletPath());
		}
		//20151027 add by shanyi end
		//campaign201 link start
		else if(request.getServletPath().startsWith("/PdfDownload")){
			logger.debug("request.getServletPath()==="+request.getServletPath());
		}
		//campaign201 link end
		// 2018/07 add by ShanYi for SECOM注文書ダウンロード start
		else if(request.getServletPath().startsWith("/ChumonSyoDownload")){
			logger.debug("request.getServletPath()==="+request.getServletPath());
		}
		// 2018/07 add by ShanYi for SECOM注文書ダウンロード end
		else {
			UserAppVO userAppInfo = (UserAppVO)request.getSession().getAttribute(SystemConstant.USER_APP_INFO_KEY);
			//セッションのタイムアウトの判断
			if("1".equals((String)request.getSession().getAttribute("mobile"))  ){

			}else {
				if(request.getServletPath().startsWith("/m/m")){
					isFromMobile = "1";
				}else if (userAppInfo == null) {
					request.setAttribute("errorCode", "ERR01");
					throw new SessionTimeoutException("セッションタイムアウトが発生しました。");				
				}
			}
		}

		String mode = null;
		// 処理区分の読み出し
		if (form != null) {
			try {
				mode = BeanUtils.getProperty(form, "mode");
			} catch (Exception e) {}
		}
		if (mode == null) {
			mode = request.getParameter("mode");
		}		

		//INIモードの場合、Exceptionの戻り機能ために、セッションにメニューのURL情報をセットする
		if ("INI".equals(mode)) {
			//セッションにの内容をクリア
			removeSession(request);
			request.getSession().setAttribute(SystemConstant.MENU_PATH, request.getServletPath().
					substring(1, request.getServletPath().length()) + "?" + request.getQueryString());
		}
		
		if ("INIT".equals(mode)) {
			request.getSession().setAttribute(SystemConstant.RELOAD_PATH, request.getServletPath().
					substring(1, request.getServletPath().length()) + "?" + request.getQueryString() + "&mode=INIT");
			request.getSession().setAttribute(SystemConstant.RELOAD_ACTIONFORM,  ObjectConverterUtil.encode(form));
		}
		
		if ((mode != null && mode.startsWith("UP"))||("INS".equals(mode))||("DEL".equals(mode))) {
			if (!checkToken(request)) {
				//業務ロジックをコールする前、リクエストにあるトークンとセッションに保管しているトークンの値を比較する
				TokenControl tControl = new TokenControl();
				if (tControl.checkTokenId(request)) {
					tControl.saveTokenId(request);
				} else {
					//一致しない場合、トークンの値は改めて設定
					resetToken(request);
					throw new LocalRuntimeException(MessageConstant.ERROR006, "二重送信エラーが発生しました。");
		        }
			}
			
			if ((mode != null && mode.startsWith("UP")) || "DEL".equals(mode)) {
				request.getSession().setAttribute(SystemConstant.RELOAD_PATH, request.getServletPath().
						substring(1, request.getServletPath().length()) + "?" + request.getQueryString() + "&mode=REF");
				try {
					BeanUtils.setProperty(form, "mode", "REF");
				} catch (Exception e) {}
				request.getSession().setAttribute(SystemConstant.RELOAD_ACTIONFORM,  ObjectConverterUtil.encode(form));
				try {
					BeanUtils.setProperty(form, "mode", mode);
				} catch (Exception e) {}
				
			}
		}

	}

	/**
	 * セッション内、キー＝”XXXForm”のオブジェクトを削除する。
	 * 
	 * @param request リクエスト
	 */
	protected void removeSession(HttpServletRequest request) {
		String mappingName = null;
		ArrayList array = new ArrayList();
		for(Enumeration enu = request.getSession().getAttributeNames();	enu.hasMoreElements();) {
			mappingName = (String) enu.nextElement();
//			if ((mappingName.endsWith(SystemConstant.ACTIONFORM_SUFFIX))&&(!mappingName.equals(mapping.getName()))) {
			if (mappingName.endsWith(SystemConstant.ACTIONFORM_SUFFIX)) {
				if (logger.isInfoEnabled()) {
					logger.info("セッションから削除の対象："+mappingName);
				}
				array.add(mappingName);
			}
		}
		Iterator ite = array.iterator();
		while (ite.hasNext()) {
			request.getSession().removeAttribute((String)ite.next());
		}
	}

	/**
	 * Tokenチェックを行う必要があるかをチェックする
	 * 
	 * @param request
	 * @return チェック要の場合True
	 */
	private boolean checkToken(HttpServletRequest request) {
		//パラメータにtokenIgnore=yesが設定されている場合、Tokenのチェックを行わない
		boolean chkToken = false;
		String ignore = (String) request.getParameter("tokenIgnore");
		if(ignore != null && ignore.equalsIgnoreCase("yes")){
			chkToken = true;
		}
		return chkToken;
	}

	/**
	 * ユーザー情報をDBから読んでから、セッションに保存
	 * 
	 * @param request リクエスト
	 */
	private void creatUserAppInfo(HttpServletRequest request) {
		String[] userInfo = getCredentialUserID(request);
		// ユーザーID
		String credentialUserID = userInfo[0];
		// ユーザーパスワード
		String credentialUserPwd = userInfo[1];

		//以下はユーザー情報の取得
//		SystemInfoService userAppInfoService = (SystemInfoService)getService("SYS_INFO_SERVICE", request);
		// ユーザ基礎情報取得メソッドの実行
		UserAppVO userAppInfo = new UserAppVO();
		userAppInfo.setHrShainCode(credentialUserID);
		// TODO
//		UserAppVO userAppInfo = userAppInfoService.getUserInfoByID(credentialUserID, credentialUserPwd);
//		if ((userAppInfo == null)||(userAppInfo.getHrShainCode() == null)) {
//			throw new LocalRuntimeException(MessageConstant.ERROR002, "ユーザー情報が0件です。");
//		}
		
		// アプリID関連情報取得メソッドの実行
//		Map userAccessInfo = userAppInfoService.getUserAccessInfoByID(credentialUserID);
//		userAppInfo.setAppliIDs(userAccessInfo);
		
		//TODO テスト用 Begin 権限
		Map userAccessInfo = new HashMap();
		userAccessInfo.put("R_WEB", "R_WEB");
		userAppInfo.setAppliIDs(userAccessInfo);
		//ユーザー情報とアプリケーション情報をセッションに入れる
		request.getSession().setAttribute(SystemConstant.USER_APP_INFO_KEY, userAppInfo);
	}

	/**
	 * ユーザ認証IDの取得
	 * 環境設定ファイルからユーザーIDの取得キーを読み出して、
	 * 取得したキーで環境設定ファイルに定義した認証データの取得方法により、ユーザ情報取得を行う
	 * プロパティに認証データ取得方法が設定しない場合、以下の優先順でデータ取得を行う
	 * 1. HTTP Header
	 * 2. Cookie
	 * 3. HTTP Input Data
	 * 
	 * @param request リクエスト
	 */
	private String[] getCredentialUserID(HttpServletRequest request) throws BaseRuntimeException {
		// ユーザID取得用のKEYを環境情報設定ファイルから取得
		//コードレビュー対応 by WANGZHEN START     属性ファイルからキーの値をクラスに実装するよう修正
		//String userIdKey = EnvPropertyUtil.getInstance().getPropertyString(SystemConstant.CREDENTIAL_USERID_KEY);
		String userIdKey = SystemConstant.CREDENTIAL_USERID_KEY;		 
		// ユーザパスワード取得用のKEYを環境情報設定ファイルから取得
		//String userPwdKey = EnvPropertyUtil.getInstance().getPropertyString(SystemConstant.CREDENTIAL_USERPWD_KEY);
		String userPwdKey = SystemConstant.CREDENTIAL_USERPWD_KEY;
		// 認証データ取得方法(HTTP Header or HTTP Data)
		//String methodForGetUserId = EnvPropertyUtil.getInstance().getPropertyString(SystemConstant.CREDENTIAL_ID_METHOD);
		String methodForGetUserId = SystemConstant.CREDENTIAL_ID_METHOD;
		//コードレビュー対応 by WANGZHEN END
		
		// 認証ID デフォルトセット
		String credentialUserID = null;
		// 認証パスワード デフォルトセット
		String credentialUserPwd = null;
		if ((methodForGetUserId == null)||("".equals(methodForGetUserId))) {
			// 以下の優先順でユーザ情報取得を行う。
			// 1. HTTP Header
			credentialUserID = request.getHeader(userIdKey);
			credentialUserPwd = request.getHeader(userPwdKey);
			// 2. Cookie
			if (credentialUserID == null || credentialUserPwd == null) {
				credentialUserID = getDataFromCookie(request, userIdKey);
				credentialUserPwd = getDataFromCookie(request, userPwdKey);
			}
			// 3. HTTP Input Data
			if (credentialUserID == null || credentialUserPwd == null) {
				credentialUserID = getDataFromRequest(request, userIdKey);
				credentialUserPwd = getDataFromRequest(request, userPwdKey);
			}
		// HTTP Headerから取得する場合
		} else if (methodForGetUserId.equals(HTTP_HEADER)) {
			credentialUserID = request.getHeader(userIdKey);
			credentialUserPwd = request.getHeader(userPwdKey);
		}
		// HTTP Input Dataから取得する場合
		else if (methodForGetUserId.equals(HTTP_INPUT_DATA)) {
			credentialUserID = getDataFromRequest(request, userIdKey);
			credentialUserPwd = getDataFromRequest(request, userPwdKey);
		}
		// Cookieから取得する場合
		else if (methodForGetUserId.equals(HTTP_COOKIE)) {
			credentialUserID = getDataFromCookie(request, userIdKey);
			credentialUserPwd = getDataFromCookie(request, userPwdKey);
		}
//		// 4. others
//		if (credentialUserID == null || "".equals(credentialUserID) ||
//				credentialUserPwd == null || "".equals(credentialUserPwd) ) {
//			throw new LocalRuntimeException(MessageConstant.ERROR003, "全てのユーザ情報取得に失敗しました。");
//		}
		return new String[] {credentialUserID, credentialUserPwd};
	}

	/**
	 * 前画面のリクエストから、paraと対応しているオブジェクトを取る
	 * 
	 * @param request リクエスト
	 * @param para キー
	 */
	private String getDataFromRequest(HttpServletRequest request, String para) {
		String retValue = null;
		//メンバのrequestオブジェクトからデータを取得
		String[] reqAry = request.getParameterValues(para);
		if(reqAry != null){
			// 該当するvalueが１つしかない場合
			if (reqAry.length == 1) {
				retValue = reqAry[0];
			}
			// 該当するvalueが複数存在する場合
			else {
				StringBuffer sb = new StringBuffer();
				for (int i = 0; i < reqAry.length; i++) {
					if (i == 0) {
						sb.append(reqAry[i]);
					}
					else {
						sb.append(";"+reqAry[i]);
					}
				}
				retValue = sb.toString();
			}
		}
		return retValue;
	}
	
	/**
	 * Cookieから、paraと対応しているオブジェクトを取る
	 * 
	 * @param request リクエスト
	 * @param para キー
	 */
	private String getDataFromCookie(HttpServletRequest request, String para) {
		String retValue = null;
		Cookie[] reqck = request.getCookies();
		Cookie ck;
		int i;
		if (reqck != null) {
			for (i = 0; i < reqck.length; i++) {
				ck = reqck[i];

				// UserID取得用のCookieNameである場合
				if (ck.getName().equals(para)) {
					retValue = ck.getValue();
					break;
				}
			}
		}
		return retValue;
	}

	/**
	 * 後処理
	 * サーチ処理の場合、BaseSearchActionFormの前後ページ遷移のメソッドを呼び出す
	 * 
	 * @param mapping
	 * @param form
	 * @param request
	 * @param response
	 */
	private void afterExecute(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) {
		if (form instanceof BaseSearchActionForm) {
			BaseSearchActionForm baseSearchForm = (BaseSearchActionForm)form;
			//前、次、先頭、最後ページの設定
			baseSearchForm.setPageFunction();
		}
		
		String mode = null;
		// 処理区分の読み出し
		if (form != null) {
			try {
				mode = BeanUtils.getProperty(form, "mode");
			} catch (Exception e) {}
		}
		if (mode == null) {
			mode = request.getParameter("mode");
		}		
		if (!"INS".equals(mode) && !"INIT".equals(mode)) {
			request.getSession().removeAttribute(SystemConstant.RELOAD_ACTIONFORM);
		}
	}

    /**
     * <p>Web.xmlからのcontextConfigLocationのプロパティを読み込んで、
     * Springのコンテキストの初期化を行う</p>
     *
     * @param actionServlet 
     */
	public void setServlet(ActionServlet actionServlet) {
		super.setServlet(actionServlet);
		if (actionServlet != null) {
			ServletContext servletContext = actionServlet.getServletContext();
			wac = WebApplicationContextUtils.getRequiredWebApplicationContext(servletContext);
		}
	}

    /**
     * <p>引数により、SpringのAOPで定義したオブジェクトの返し</p>
     *
     * @param beanName サービスオブジェクトの名前 
     */
	protected Object getService(String beanName, HttpServletRequest request) {
		List businessMessageList = (List)request.getAttribute(SystemConstant.BUSINESS_MESSAGE);
		if (businessMessageList == null) {
			businessMessageList = new ArrayList();
			request.setAttribute(SystemConstant.BUSINESS_MESSAGE, businessMessageList);
		}
		Object obj = wac.getBean(beanName);
		if (obj instanceof BaseBusinessService) {			
			((BaseBusinessService)obj).setBusinessMessageList(businessMessageList);
			((BaseBusinessService)obj).setUserAppInfo(getUserInfo(request));
		}
		return obj;
	}

	/**
     * セッションのメモリから、登録ユーザーの基本情報とアクセス権限を取って返す
     *
     * @param request リクエスト 
     */
	public UserAppVO getUserInfo(HttpServletRequest request) {
		return (UserAppVO)request.getSession().getAttribute(SystemConstant.USER_APP_INFO_KEY);
	}
	public void addBusinessMessage(HttpServletRequest request, String messageID) {
		List businessMessageList = (List)request.getAttribute(SystemConstant.BUSINESS_MESSAGE);
		if (businessMessageList == null) {
			businessMessageList = new ArrayList();
			request.setAttribute(SystemConstant.BUSINESS_MESSAGE, businessMessageList);
		}
//		businessMessageList.add(MessagePropertyUtil.getInstance().getPropertyString(messageID));
		businessMessageList.add(MessagePropertyUtil.getInstance().getEncodeProperty(messageID));// chenxf 2009.7.21 mod エンコード変換対応
	}
	
	public void addBusinessMessage(HttpServletRequest request, String messageID, String replaceValue[]) {
		List businessMessageList = (List)request.getAttribute(SystemConstant.BUSINESS_MESSAGE);
		if (businessMessageList == null) {
			businessMessageList = new ArrayList();
			request.setAttribute(SystemConstant.BUSINESS_MESSAGE, businessMessageList);
		}
		String ret = MessagePropertyUtil.getInstance().getEncodeProperty(messageID);
		for (int i=0; i<replaceValue.length; i++) {
			ret = ret.replaceAll("\\{"+i+"\\}", replaceValue[i]);
		}
		businessMessageList.add(ret);
	}	
	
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
	
	//second+
	public Boolean sendMail(String to, String titleKey, Map map, String templateName) {
		//send mail
		SimpleDateFormat sysdate = new SimpleDateFormat("yyyyMMddHHmmss");
		//メール情報
		MailInfo mailInfo = new MailInfo();
		//メールのHOSTを設定
		mailInfo.setHost(MailPropertyUtil.getInstance().getPropertyString(
				SystemConstant.MAIL_HOST));

		//メールのFROMを設定
		mailInfo.setFrom(MailPropertyUtil.getInstance().getPropertyString(
				SystemConstant.MAIL_FROM));

		//メールのSubjectを設定
		mailInfo.setSubject(MessagePropertyUtil.getInstance().getEncodeProperty(titleKey));
		
		mailInfo.setContent(getMailContent(map, templateName));
	    mailInfo.setTo(to);
	  
		try {
			//メールアドレスに送信する
			if (mailInfo.getTo() != null && !"".equals(mailInfo.getTo())) {
				SendMail.sendMail(mailInfo);
				return true;
			}
			return false;
	
		} catch (Exception e) {
			this.logger.info(e);
			return false;
		}
	}
	
	public Boolean sendMail(String to, String titleKey, Map map, String templateName, String[] fileNames) {
		//send mail
		SimpleDateFormat sysdate = new SimpleDateFormat("yyyyMMddHHmmss");
		//メール情報
		MailInfo mailInfo = new MailInfo();
		//メールのHOSTを設定
		mailInfo.setHost(MailPropertyUtil.getInstance().getPropertyString(
				SystemConstant.MAIL_HOST));

		//メールのFROMを設定
		mailInfo.setFrom(MailPropertyUtil.getInstance().getPropertyString(
				SystemConstant.MAIL_FROM));

		//メールのSubjectを設定
		mailInfo.setSubject(MessagePropertyUtil.getInstance().getEncodeProperty(titleKey));
		
		mailInfo.setContent(getMailContent(map, templateName));
	    mailInfo.setTo(to);
	  
		try {
			//メールアドレスに送信する
			if (mailInfo.getTo() != null && !"".equals(mailInfo.getTo())) {
				SendMail.sendMail(mailInfo,fileNames);
				return true;
			}
			return false;
	
		} catch (Exception e) {
			this.logger.info(e);
			return false;
		}
	}
	public String getMailContent(Map map, String templateName) {
		StringWriter out = new StringWriter();
	    try {
		    Configuration cfg = new Configuration(); 

		    cfg.setSettings(FreeMarkerPropertyUtil.getInstance().getProperties()); 
		    cfg.setServletContextForTemplateLoading(getServlet().getServletContext(), "WEB-INF/templates");
		   
		    //cfg.setEncoding(Locale.JAPANESE,"UTF-8");
		    Template t = cfg.getTemplate(templateName);
		  
		    t.process(map, out);
		} catch (Exception e) {
			e.printStackTrace();
			this.logger.error(e);
		} 
	    return out.toString();
		
	}
	
	public void WriteJsonString(HttpServletResponse response, Object object) throws IOException {
		Gson gson = new Gson();
		response.setContentType("text/json;charset=UTF-8");  
		response.setHeader("Cache-Control", "no-cache");  
		response.getWriter().println(gson.toJson(object));
	}
	
	/**
	 * 2018/07/18 add by ShanYi
	 * HTML書式に送信
	 * @param to
	 * @param titleKey
	 * @param map
	 * @param templateName
	 * @return
	 */
	public Boolean sendMailForHtml(String to, String titleKey, Map map, String templateName, String[] fileNames) {
		// メール情報
		MailInfo mailInfo = new MailInfo();
		// メールのHOSTを設定
		mailInfo.setHost(MailPropertyUtil.getInstance().getPropertyString(
				SystemConstant.MAIL_HOST));

		// メールのFROMを設定
		mailInfo.setFrom(MailPropertyUtil.getInstance().getPropertyString(
				SystemConstant.MAIL_FROM));

		// メールのSubjectを設定
		mailInfo.setSubject(MessagePropertyUtil.getInstance()
				.getEncodeProperty(titleKey));

		mailInfo.setContent(getMailContent(map, templateName));
		mailInfo.setTo(to);

		try {
			// メールアドレスに送信する
			if (mailInfo.getTo() != null && !"".equals(mailInfo.getTo())) {
				SendMail.sendMailForHtml(mailInfo,fileNames);// 添附ファイルを追加　2018/08 add by Shan
				return true;
			}
			return false;

		} catch (Exception e) {
			this.logger.info(e);
			return false;
		}
	}

}
