package jp.co.gesc.base.web.action;

import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintStream;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.io.Writer;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import jp.co.gesc.base.constant.MessageConstant;
import jp.co.gesc.base.exception.APIException;
import jp.co.gesc.base.util.MessagePropertyUtil;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.apache.struts.Globals;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.apache.struts.action.ActionMessage;
import org.apache.struts.action.ExceptionHandler;
import org.apache.struts.config.ExceptionConfig;

import com.google.gson.Gson;

public class APIExceptionHandler extends ExceptionHandler {
	/** Log4j‚Ì”z’u */
	private final Log logger = LogFactory.getLog(this.getClass());
	@Override
	public ActionForward execute(Exception ex, ExceptionConfig ae,
			ActionMapping mapping, ActionForm formInstance,
			HttpServletRequest request, HttpServletResponse response)
			throws ServletException {
		// handle APIException or exception from APIAction
		if (mapping.getType().endsWith("APIAction")
				|| ex instanceof APIException) {
			ActionStatus actionStatus = null;
			
			String expString = "";
			//APIException
			if (ex instanceof APIException) {
				APIException apiException = (APIException) ex;
				expString = apiException.getErrorCode() +  ":" + apiException.getErrorMessage() + "\r\n Stack:" + getStackTrace(ex.getCause()) ;;
				//System error
				if (apiException.getErrorCode().startsWith("ES")) {
					actionStatus = new ActionStatus(ActionStatus.ERROR_SYS,
							apiException.getData());
					//business error
				} else {
					actionStatus = new ActionStatus(
							ActionStatus.ERROR_BUSINESS, apiException.getData());
				}
				
				logger.info(expString);
				
				actionStatus.setMessageCode(apiException.getErrorCode());
				actionStatus.setMessage(apiException.getErrorMessage());
			//Exception
			} else {
				expString = ex.getMessage()  + "\r\n Stack:" + getStackTrace(ex.getCause()) ;;
				logger.info(expString);
				actionStatus = new ActionStatus(ActionStatus.ERROR_SYS, "");
				actionStatus.setMessageCode(MessageConstant.ES000001);
				actionStatus.setMessage(MessagePropertyUtil.getInstance().getEncodeProperty(MessageConstant.ES000001));
			}
			
			actionStatus.setTraceInfo(expString);
			
			Gson gson = new Gson();
			response.setContentType("text/json;charset=UTF-8");
			response.setHeader("Cache-Control", "no-cache");

			try {
				//return a Json actionStatus with error information
				response.getWriter().println(gson.toJson(actionStatus));
			} catch (IOException e) {
				e.printStackTrace();
				this.logException(e);
			}

			return null;
			// WEB exception
		} else {
			return super.execute(ex, ae, mapping, formInstance, request,
					response);
		}


	}
   public String getStackTrace(Throwable throwable) {
	    if (null == throwable) return "";
        final Writer result = new StringWriter();
        final PrintWriter printWriter = new PrintWriter(result);
        throwable.printStackTrace(printWriter);
        return result.toString();
      }
}
