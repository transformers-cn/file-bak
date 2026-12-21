<%@ page language="java" contentType="text/html;charset=Windows-31J" %>
<%@ page isErrorPage="true" %>
<%@ page import = "java.io.PrintWriter, 
				   java.io.StringWriter, 
				   java.io.Writer,
				   com.google.gson.Gson,
				   com.google.gson.GsonBuilder,
				   jp.co.gesc.second.api.base.APIResponse,
				   jp.co.gesc.second.api.base.ByteArrayToBase64TypeAdapter" %>
<%!
	org.apache.commons.logging.Log logger = org.apache.commons.logging.LogFactory.getLog(this.getClass());
%>
<%
	long endTime = System.currentTimeMillis();
	final Writer result = new StringWriter();
	final PrintWriter printWriter = new PrintWriter(result);
	
	exception.printStackTrace(printWriter);
	logger.error("£API End Err£:"+request.getRequestURL()+"/n"+result.toString());
	
	APIResponse res = new APIResponse();
	res.setStatus(APIResponse.ERROR_SYS);
	res.setMessage(exception.getMessage());
	res.setTraceInfo(result.toString());
	
    Gson gson = new GsonBuilder().registerTypeHierarchyAdapter(byte[].class,new ByteArrayToBase64TypeAdapter()).create();
    response.setContentType("application/json;charset=UTF-8");
    response.setHeader("Cache-Control", "no-cache");
    response.getWriter().println(gson.toJson(res));
    logger.debug(gson.toJson(res));
%>