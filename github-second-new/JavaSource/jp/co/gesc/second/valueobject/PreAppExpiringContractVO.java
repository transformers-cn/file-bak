package jp.co.gesc.second.valueobject;

import java.io.Serializable;

public class PreAppExpiringContractVO implements Serializable {

	private static final long serialVersionUID = 1L;

	
	// exception message
	private String exceptionMessage;

	public String getExceptionMessage() {
		return exceptionMessage;
	}

	public void setExceptionMessage(String exceptionMessage) {
		this.exceptionMessage = exceptionMessage;
	}

}