package jp.co.gesc.second.api.base;

import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.List;

import javax.servlet.ServletContext;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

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
import com.google.gson.GsonBuilder;

import jp.co.gesc.base.constant.SystemConstant;
import jp.co.gesc.base.constant.SystemConstantMessage;
import jp.co.gesc.base.service.BaseBusinessService;
import jp.co.gesc.base.web.action.ActionStatus;
import jp.co.gesc.second.api.util.Common;


public abstract class APIAction extends Action {

      /** Log4jの配置 */
      protected final Log logger = LogFactory.getLog(getClass());

      /** Springの初期化のコンテキスト **/
      private WebApplicationContext wac;


    public APIAction() {
        // TODO 自動生成されたコンストラクター・スタブ
    }

    public final ActionForward execute(ActionMapping mapping, ActionForm form,
            HttpServletRequest request, HttpServletResponse response)
            throws Exception {
	    
    	String uuid = Common.createUUID();
    	long startTime = System.currentTimeMillis();
	    logger.info(uuid+"▼API Start▼:"+request.getRequestURL());
	    	
	    SystemConstantMessage systemConstant = new SystemConstantMessage();
	    systemConstant.init();
	
	    Enumeration<String> enums = request.getParameterNames();
	    while (enums.hasMoreElements()) {
	    	String paramName = enums.nextElement();
	        logger.debug(uuid+"△API Param:"+paramName+">>"+request.getParameter(paramName));
	    }
	
	    ActionForward forward = null;
	    try {
	    	forward = doExecute(mapping, form, request, response);
		    long endTime = System.currentTimeMillis();
		    logger.info(uuid+"▲API End OK("+(endTime-startTime)+"ms)▲:"+request.getRequestURL());
	    }catch (Exception e) {
		    long endTime = System.currentTimeMillis();
	        final Writer result = new StringWriter();
	        final PrintWriter printWriter = new PrintWriter(result);
	        e.printStackTrace(printWriter);
	        logger.error(uuid+"▲API End Err("+(endTime-startTime)/1000+"s)▲:"+request.getRequestURL()+"/n"+result.toString());
		    APIResponse res = new APIResponse();
		    res.setStatus(ActionStatus.ERROR_SYS);
		    res.setMessage(e.getMessage());
		    res.setTraceInfo(result.toString());
		    WriteJsonString(response,res);
	    }
    	return forward;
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

        public void WriteJsonString(HttpServletResponse response, Object object) throws IOException {
            //Gson gson = new Gson();
            Gson gson = new GsonBuilder().registerTypeHierarchyAdapter(byte[].class,new ByteArrayToBase64TypeAdapter()).create();
            response.setContentType("application/json;charset=UTF-8");
            response.setHeader("Cache-Control", "no-cache");
            response.getWriter().println(gson.toJson(object));
            logger.debug(gson.toJson(object));
        }
}
