package jp.co.gesc.base.web.filters;

import java.io.IOException;
import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.FilterConfig;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;

/**
 * 画面からのリクエストの内容を指定したCharsetで変換する用クラス
 */
public class SetCharacterEncodingFilter implements Filter {

	/** フィルターのデフォルトCharset */
	protected String encoding = null;

	/** フィルターのインスタンス */
	protected FilterConfig filterConfig = null;

	/** フィルターが有効・無効のフラグ */
	protected boolean ignore = true;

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
	public void doFilter(ServletRequest request, ServletResponse response,
			FilterChain chain) throws IOException, ServletException {
		if (ignore || (request.getCharacterEncoding() == null)) {
			String encoding = selectEncoding(request);
			if (encoding != null)
				request.setCharacterEncoding(encoding);
		}
		chain.doFilter(request, response);
	}

	/**
	 * フィルターの初期化
	 *
	 * @param filterConfig フィルターの配置クラス
	 */
	public void init(FilterConfig filterConfig) throws ServletException {

		this.filterConfig = filterConfig;
		this.encoding = filterConfig.getInitParameter("encoding");
		String value = filterConfig.getInitParameter("ignore");
		if (value == null)
			this.ignore = true;
		else if (value.equalsIgnoreCase("true"))
			this.ignore = true;
		else if (value.equalsIgnoreCase("yes"))
			this.ignore = true;
		else
			this.ignore = false;
	}

	/**
	 * 運行してるリクエストのEncodingを返す
	 *
	 * @param request 運行しているリクエスト
	 */
	protected String selectEncoding(ServletRequest request) {
		return (this.encoding);
	}
}
