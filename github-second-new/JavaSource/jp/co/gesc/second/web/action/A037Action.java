package jp.co.gesc.second.web.action;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.ServletContext;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import jp.co.gesc.base.constant.SystemConstant;
import jp.co.gesc.base.service.BaseBusinessService;
import jp.co.gesc.second.service.A037Service;
import jp.co.gesc.second.valueobject.A037VO;

import org.apache.commons.lang.StringUtils;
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
* File Name: IpCheckAction.java 
*　　　　 
* Created: 2016/09/06
* Original Author: YinDedong
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2016/09/06		YinDedong		FX注文書対応_IPチェツク新規作成
**/
public class A037Action extends Action {

	  /** Log4jの配置 */
	  protected final Log logger = LogFactory.getLog(getClass());
		
	  /** Springの初期化のコンテキスト **/
	  private WebApplicationContext wac;
	
	public ActionForward execute(ActionMapping mapping, ActionForm form,
			HttpServletRequest request, HttpServletResponse response)
			throws Exception {
		A037Service a037Service = (A037Service) getService(
				"A037_SERVICE", request);

		logger.info("------------------------ IP Check Start ------------------------");
		List<A037VO> ipList = new ArrayList<A037VO>();
		StringBuffer ipString = new StringBuffer();
		// IP Header
		String[] ipFrom = { "x-forwarded-for", "Proxy-Client-IP",
				"WL-Proxy-Client-IP", "Other" };
		
		// SEQの取得する。
		String seqNum = a037Service.getSeqNum();
		seqNum = StringUtils.leftPad(seqNum, 10, "0");
		logger.info("------------------------ SEQの取得する。:" + seqNum);
		
		for (String ipkbn : ipFrom) {
			A037VO vo = new A037VO();
			String ipAddr = "";
			
			// IPアドレスの取得する。
			if (!ipkbn.equals("Other")) {
				ipAddr = request.getHeader(ipkbn);
			} else {
				ipAddr = request.getRemoteAddr();
			}
			vo.setIpKbn(ipkbn);
			vo.setIpAddress(ipAddr);
			vo.setId(seqNum);

			// SQL用IPアドレス
			if (ipAddr != null && ipAddr.length() > 0
					&& !"unknown".equalsIgnoreCase(ipAddr)) {
				ipString.append("'" + ipAddr + "',");
			}
			ipList.add(vo);
		}
		logger.info("IP List:"
				+ ipString.toString().substring(0,
						ipString.toString().length() - 1));

		// IPチェツクログ
		a037Service.exeInsertCheckLog(ipList);
		// IPチェツク行う
		if (a037Service.ipCheck(ipString.toString().substring(0,
				ipString.toString().length() - 1))) {
			response.getWriter().print("1");
		} else {
			response.getWriter().print("0");
		}
		logger.info("------------------------ IP Check End ------------------------");
		return null;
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
			wac = WebApplicationContextUtils
					.getRequiredWebApplicationContext(servletContext);
		}
	}

	  /**
	   * <p>引数により、SpringのAOPで定義したオブジェクトの返し</p>
	   *
	   * @param beanName サービスオブジェクトの名前 
	   */
	protected Object getService(String beanName, HttpServletRequest request) {
		List businessMessageList = (List) request
				.getAttribute(SystemConstant.BUSINESS_MESSAGE);
		if (businessMessageList == null) {
			businessMessageList = new ArrayList();
			request.setAttribute(SystemConstant.BUSINESS_MESSAGE,
					businessMessageList);
		}
		Object obj = wac.getBean(beanName);
		if (obj instanceof BaseBusinessService) {
			if (logger.isDebugEnabled()) {
				logger.debug("この対象はBaseBusinessServiceの子クラスです。" + beanName);
			}
			((BaseBusinessService) obj)
					.setBusinessMessageList(businessMessageList);
		}
		return obj;
	}
	
}
