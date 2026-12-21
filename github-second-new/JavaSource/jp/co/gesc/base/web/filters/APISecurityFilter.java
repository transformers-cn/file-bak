package jp.co.gesc.base.web.filters;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.FilterConfig;
import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import jp.co.gesc.base.constant.SystemConstant;
import jp.co.gesc.base.service.BaseBusinessService;
import jp.co.gesc.base.valueobject.UserAppVO;
import jp.co.gesc.second.service.APITokenService;
import jp.co.gesc.second.valueobject.APIToken;
import org.springframework.context.ApplicationContext;
import org.springframework.web.context.support.WebApplicationContextUtils;
import com.google.gson.Gson;

/**
 * API セキュリティフィルター
 */
public class APISecurityFilter implements Filter {
	ServletContext sc;
	ApplicationContext wac;
    public void init(FilterConfig filterConfig) throws ServletException {
    	System.out.println("init APISecurityFilter");
        this.sc = filterConfig.getServletContext();
    }
	/**
	 * フィルタを行う
	 *
	 * @param request 走ってるリクエスト
	 * @param response 生成のレスポンス
	 * @param chain 走ってるフィルターのchain
	 * @exception IOException Input/Outputエラーがある場合
	 * @exception ServletException Serlvetエラーがある場合
	 */
	public void doFilter(ServletRequest request, ServletResponse response,
			FilterChain chain) throws IOException, ServletException {
		
		HttpServletRequest httpServletRequest = (HttpServletRequest) request;    
	    HttpServletResponse httpServletResponse = (HttpServletResponse) response;
	    System.out.println(httpServletRequest.getServletPath());
	    if(httpServletRequest.getServletPath().endsWith("API.do") && !httpServletRequest.getServletPath().startsWith("/LoginAPI.do")){
			this.wac = WebApplicationContextUtils.getWebApplicationContext(sc);

//			String authToken = request.getHeader("auth_Token");
			String authToken = request.getParameter("auth_Token");
			
			APITokenService apiTokenService = (APITokenService)getService("API_TOKEN_SERVICE", (HttpServletRequest) request);
			
			APIToken checkedToken = apiTokenService.checkToken(authToken);
			
			if (null==checkedToken) {
				checkedToken = new APIToken();
				checkedToken.setStatus("-1");
				checkedToken.setErrorMessage("Invalid token, please login first.");
				Gson gson = new Gson();
				PrintWriter writer = response.getWriter();
				writer.print(gson.toJson(checkedToken));
				return;
			} else if (authToken.equals(checkedToken.getRefreshToken())) {
				//release new token
				HttpServletResponse res = (HttpServletResponse) response;
				res.setHeader("TOKEN", checkedToken.getAccessToken());
				chain.doFilter(request, response);
				return;
			} else {
				chain.doFilter(request, response);
				return;
			}	    	
	    }
		chain.doFilter(httpServletRequest, httpServletResponse);
	}

	@Override
	public void destroy() {
		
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
}
