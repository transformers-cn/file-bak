package jp.co.gesc.base.web.filters;

import java.io.IOException;

import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.FilterConfig;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import jp.co.gesc.base.exception.UrlForbiddenException;

/**
 * URL訪問方法のチェック
 */
public class ChkEnterUrlMethodFilter implements Filter {

	/** フィルターのデフォルトCharset */
	protected String encoding = null;

	/** フィルターのインスタンス */
	protected FilterConfig filterConfig = null;

	/**
	 * Take this filter out of service.
	 */
	public void destroy() {
		this.encoding = null;
		this.filterConfig = null;
	}

	/**
	 * フィルタを行う
	 *
	 * @param request 走ってるリクエスト
	 * @param response 生成のレスポンス
	 * @param chain 走ってるフィルターのchain
	 *
	 * @exception IOException Input/Outputエラーがある場合
	 * @exception ServletException Serlvetエラーがある場合
	 */
	public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse,
			FilterChain chain) throws IOException, ServletException {
		
			HttpServletRequest request = (HttpServletRequest) servletRequest;    
		    HttpServletResponse response = (HttpServletResponse) servletResponse;  
		    if(request.getServletPath().startsWith("/A014.do") || request.getServletPath().startsWith("/A026.do") || request.getServletPath().startsWith("/A006L.do")
		    	|| request.getServletPath().startsWith("/A007.do")|| request.getServletPath().startsWith("/A008.do")|| request.getServletPath().startsWith("/assist.do")
		    	|| request.getServletPath().startsWith("/SearchShiten.do") 
		    	// 20180704 add by ShanYi for 社外ログイン後、C001.doでアクセスされません start
		    	//　社内ログイン後、C001.doでアクセスはできる。
		    	|| (request.getServletPath().startsWith("/C001.do") && "0".equals((String) request.getSession().getAttribute("SanyoAgent")))){
		    	// 20180704 add by ShanYi for 社外ログイン後、C001.doでアクセスされません end
				if(request.getHeader("Referer") == null || "".equals(request.getHeader("Referer"))){
					throw new UrlForbiddenException("");
					
				} else {
					chain.doFilter(request, response);
				}
		    } else {
		    	chain.doFilter(request, response);
		    }
	}

	/**
	 * フィルターの初期化
	 *
	 * @param filterConfig フィルターの配置クラス
	 */
	public void init(FilterConfig filterConfig) throws ServletException {

		this.filterConfig = filterConfig;
		this.encoding = filterConfig.getInitParameter("encoding");
	}
}
