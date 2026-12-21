package jp.co.gesc.base.web.action;

import java.io.IOException;
import java.io.StringWriter;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Map;
import java.util.Properties;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import jp.co.gesc.base.constant.MessageConstant;
import jp.co.gesc.base.constant.SystemConstant;
import jp.co.gesc.base.util.FreeMarkerPropertyUtil;
import jp.co.gesc.base.util.MailInfo;
import jp.co.gesc.base.util.MailPropertyUtil;
import jp.co.gesc.base.util.MessagePropertyUtil;
import jp.co.gesc.base.util.SendMail;
import jp.co.gesc.base.util.StringUtil;
import jp.co.gesc.second.valueobject.A016WinFormVO;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import freemarker.template.Configuration;
import freemarker.template.Template;


/**
 * APIActionの基底クラス。
 * 全てのアプリケーションに共通に行われる機能を提供する。
 *
 * @see org.springframework.web.context.support.WebApplicationContextUtils#getRequiredWebApplicationContext
 */
public abstract class APIBaseAction extends BaseAction{

	/** Log4jの配置 */
	protected final Log logger = LogFactory.getLog(getClass());

	public <T> T GetObjectFromJsonString(HttpServletRequest request, String para) {
		Gson gson = new Gson();
		String jsonString = request.getParameter(para);	
		
		if (StringUtil.isEmpty(jsonString)) return null;
		
		return gson.fromJson(jsonString, new TypeToken<T>(){}.getType() );
	}
	
	public void WriteNormalEnd(HttpServletResponse response, Object data) throws IOException {
		ActionStatus as = new ActionStatus(ActionStatus.NORMORL,data);
		as.setMessageCode(MessageConstant.IF000001);
		as.setMessage(MessagePropertyUtil.getInstance().getEncodeProperty(MessageConstant.IF000001));
		WriteJsonString(response,as);
	}
	public void WriteBusErrorEnd(HttpServletResponse response, Object data, String messageCode) throws IOException {
		ActionStatus as = new ActionStatus(ActionStatus.ERROR_BUSINESS,data);
		as.setMessageCode(messageCode);
		as.setMessage(MessagePropertyUtil.getInstance().getEncodeProperty(messageCode));
		WriteJsonString(response,as);
	}
}
