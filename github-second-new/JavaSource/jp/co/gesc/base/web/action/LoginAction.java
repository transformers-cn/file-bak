package jp.co.gesc.base.web.action;

import java.util.ArrayList;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.List;

import javax.servlet.ServletContext;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import jp.co.gesc.base.constant.SystemConstant;
import jp.co.gesc.base.service.BaseBusinessService;
import jp.co.gesc.base.service.LogCommandService;
import jp.co.gesc.base.service.SystemInfoService;
import jp.co.gesc.base.util.StringUtility;
import jp.co.gesc.base.valueobject.ISinforVO;
import jp.co.gesc.second.web.form.LoginForm;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.action.Action;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.action.ActionServlet;
import org.springframework.web.context.WebApplicationContext;
import org.springframework.web.context.support.WebApplicationContextUtils;

/**
*
* File Name: LoginAction.java (ログイン)
*　　　　 
* Created: 2008/7/15
* Original Author: WangJiaQiang(DHC)
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date: 2009/07/29 03:15:35 $
* Last Modify $Modtime: $
* $Workfile: $
* $Revision: 1.2 $
* $Author: dhconadmin $
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2008/7/15		WangJiaQiang		新規作成
*	2.0		2011/02/22		HUDONG				お知らせ内容取得
*	3.0		2015/01/06		SunJiaYang			ITO案件管理画面→SECONDの契約書出力画面遷移
**/

public class LoginAction extends Action {
	
  /** Log4jの配置 */
  protected final Log logger = LogFactory.getLog(getClass());
	
  /** Springの初期化のコンテキスト **/
  private WebApplicationContext wac;
	
  /* Public Methods */
  public ActionForward execute(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) {
	  
	  LoginForm loginForm = (LoginForm)form;
	  
	  //log appInfo
	  LogCommandService logService = (LogCommandService)getService("LOGCOMMAND_SERVICE", request);
	  
	  // ADD BY HUDONG 20110222 FOR お知らせ内容取得 START
	  SystemInfoService systemInfoService = (SystemInfoService)getService("SYS_INFO_SERVICE", request);
	  // ADD BY HUDONG 20110222 FOR お知らせ内容取得 END
	  
	  logService.logAppInfoBeforeExecute(mapping, request);
	  
	  // セッションをクリア
	  
	  HttpSession session = request.getSession();

	  Enumeration enumeration = session.getAttributeNames();
	  
	  while (enumeration.hasMoreElements()) {
		  
		  session.removeAttribute((String)enumeration.nextElement());
		  
	  }
	  
	  session.invalidate();
	  
	  // ADD BY HUDONG 20110222 FOR お知らせ内容取得 START
	  session = request.getSession();
	  List infoList = systemInfoService.getSIInformationList();
	  Iterator ito = infoList.iterator();
	  ISinforVO isInofrVO = null;
	  while (ito.hasNext()) {
		  isInofrVO = (ISinforVO)ito.next();
		  session.setAttribute(isInofrVO.getAnkinforflag(), StringUtility.formatKnjMckanji(isInofrVO.getKnjinfor()));
	  }
	  // ADD BY HUDONG 20110222 FOR お知らせ内容取得 END
		  
	  request.setAttribute("ALERT","");	  
	  
	  //業務チェック
	  List errorList = (List)request.getAttribute(SystemConstant.BUSINESS_MESSAGE);
	  if ((errorList != null)&&(errorList.size() > 0)) {
		  request.setAttribute("errors", errorList);
	  }
	  
	  // Logout
	  if (loginForm != null && "LOGOUT".equals(loginForm.getMode())) {
		  return mapping.findForward("logout");
	  // Mod By SunJiaYang For ITO案件管理画面→SECONDの契約書出力画面遷移 2015/01/06 Start
	  // login
	  } else if(loginForm != null && "ITOclick".equals(request.getParameter("mode"))) {
		  request.getSession().setAttribute("ITOStoreCode",request.getParameter("StoreCode"));
		  request.getSession().setAttribute("ankseirino",request.getParameter("ankseirino"));
		  request.getSession().setAttribute("mode","ITOclick");
		  return mapping.findForward("success");  
	  } else {
		  request.getSession().setAttribute("mode","INI");
		  return mapping.findForward("success");
	  }	  	 
	  // Mod By SunJiaYang For ITO案件管理画面→SECONDの契約書出力画面遷移 2015/01/06 End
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
			if (logger.isDebugEnabled()) {
				logger.debug("この対象はBaseBusinessServiceの子クラスです。"+beanName);
			}
			((BaseBusinessService)obj).setBusinessMessageList(businessMessageList);
		}
		return obj;
	}
	
}
