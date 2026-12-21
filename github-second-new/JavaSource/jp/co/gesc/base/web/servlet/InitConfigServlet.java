package jp.co.gesc.base.web.servlet;

import java.net.MalformedURLException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;

import jp.co.gesc.base.service.SystemInfoService;
import jp.co.gesc.base.valueobject.CommonMasterVO;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.web.context.WebApplicationContext;
import org.springframework.web.context.support.WebApplicationContextUtils;

/**
 * アプリケーション起動の時、該当クラスのINITというメソッドがコールされる。
 * そのメソッドを利用して、CTSの初期化処理を行う
 */
public class InitConfigServlet extends HttpServlet {

	/** Log4jの配置 */
	private final Log logger = LogFactory.getLog(this.getClass());

	/**
	 * APPサーバーの起動とともに、このメソッドが実行されて
	 * CTS対象は順次にロード
	 */
	public void init() throws ServletException {
		//Springコンテキストの読み込み
		WebApplicationContext wac = WebApplicationContextUtils.getRequiredWebApplicationContext(getServletContext());
		
		//初期化を行うフラグ
		String initFlg = getInitParameter("CTSInit");
		if (logger.isDebugEnabled()) {
			logger.debug("CTS初期化のフラグ＝" + initFlg);
		}
		
		//Trueの場合、データをロードする
		if ("true".equalsIgnoreCase(initFlg)) {
			SystemInfoService userAppInfoService = (SystemInfoService)wac.getBean("SYS_INFO_SERVICE");
			userAppInfoService.loadAllData();
			//EDIT BY JiangYun 2010/03/18	ITO対応(契約検索一覧) START
			userAppInfoService.loadKnjtdkanjiList();
			//EDIT BY JiangYun 2010/03/18	ITO対応(契約検索一覧) END
			// 環境判断ロジック
			List propertyList = userAppInfoService.getCommonInfoFromCommonMaster("ENVIRONMENT_TYPE");
			String envType = "";
			if (propertyList.size() > 0) {
				CommonMasterVO commonMasterVO = (CommonMasterVO) propertyList.get(0);
				envType = commonMasterVO.getParamenter1();
				if ("DEV".equalsIgnoreCase(envType)||"STG".equalsIgnoreCase(envType)||"PRO".equalsIgnoreCase(envType)) {					
					this.getServletContext().setAttribute("envType", envType);
				}else {
					this.getServletContext().setAttribute("envType", "");					
				}
			}else {
				this.getServletContext().setAttribute("envType", "");
			}
		}
    }
}
