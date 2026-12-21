package jp.co.smfl.second.service.impl;

import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.io.Writer;
import java.util.Enumeration;
import java.util.function.Supplier;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.stereotype.Service;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jp.co.smfl.base.constant.SystemConstantMessage;
import jp.co.smfl.second.dto.APIResponseDto;
import jp.co.smfl.second.dto.StatusDto;
import jp.co.smfl.second.service.APIService;
import jp.co.smfl.second.util.ByteArrayToBase64TypeAdapterUtil;
import jp.co.smfl.second.util.Common;

@Service
public class APIServiceImpl implements APIService {
	
	/** Log4jの配置 */
	private final Log logger = LogFactory.getLog(getClass());

	@Override
	public Object handle(HttpServletRequest request, HttpServletResponse response, Supplier<Object> action) throws IOException {
		String uuid = Common.createUUID();
    	long startTime = System.currentTimeMillis();
	    logger.info(uuid + "▼API Start▼:" + request.getRequestURL());
	    	
	    SystemConstantMessage systemConstant = new SystemConstantMessage();
	    systemConstant.init();
	
	    Enumeration<String> enums = request.getParameterNames();
	    while (enums.hasMoreElements()) {
	    	String paramName = enums.nextElement();
	        logger.debug(uuid + "△API Param:" + paramName + ">>" + request.getParameter(paramName));
	    }
	
	    Object forward = null;
	    try {
	    	forward = action.get();
		    long endTime = System.currentTimeMillis();
		    logger.info(uuid + "▲API End OK(" + (endTime-startTime) + "ms)▲:" + request.getRequestURL());
	    } catch (Exception e) {
		    long endTime = System.currentTimeMillis();
	        final Writer result = new StringWriter();
	        final PrintWriter printWriter = new PrintWriter(result);
	        e.printStackTrace(printWriter);
	        logger.error(uuid + "▲API End Err(" + (endTime-startTime) / 1000 + "s)▲:" + request.getRequestURL() + "/n" + result.toString());
		    APIResponseDto res = new APIResponseDto();
		    res.setStatus(StatusDto.ERROR_SYS);
		    res.setMessage(e.getMessage());
		    res.setTraceInfo(result.toString());
		    writeJsonString(response, res);
	    }
    	return forward;
	}
	
	@Override
	public void writeJsonString(HttpServletResponse response, Object object) throws IOException {
		Gson gson = new GsonBuilder().registerTypeHierarchyAdapter(byte[].class, new ByteArrayToBase64TypeAdapterUtil()).create();
        response.setContentType("application/json;charset=UTF-8");
        response.setHeader("Cache-Control", "no-cache");
        response.getWriter().println(gson.toJson(object));
        logger.debug(gson.toJson(object));
	}

}
