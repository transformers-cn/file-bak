package jp.co.gesc.base.web.action;

public class ActionStatus {

	public static final String NORMORL = "0";
	public static final String ERROR_BUSINESS = "1";
	public static final String ERROR_SYS = "99";

	String traceInfo = "";
	String message = "";
	String messageCode = "";
	String status = "";
	Object data = "";
	
	
	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public String getMessageCode() {
		return messageCode;
	}

	public void setMessageCode(String messageCode) {
		this.messageCode = messageCode;
	}
	public String getTraceInfo() {
		return traceInfo;
	}

	public void setTraceInfo(String traceInfo) {
		this.traceInfo = traceInfo;
	}

	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public Object getData() {
		return data;
	}
	public void setData(Object data) {
		this.data = data;
	}
	public ActionStatus() {
		this.status = "";
		data = "";
	}
	public ActionStatus(String status) {
		this.status = status;
		data = "";
	}
	public ActionStatus(String status, Object data) {
		this.status = status;
		this.data = data;
	}
}
