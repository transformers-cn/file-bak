package jp.co.gesc.second.valueobject;

public class A016WinFormVO extends A016VO {

	private static final long serialVersionUID = 1L;

	// exception message
	private String exceptionMessage;
	private String rowNUM;
	private String storeCode;

	public String getStoreCode() {
		return storeCode;
	}

	public void setStoreCode(String storeCode) {
		this.storeCode = storeCode;
	}
	
	public String getRowNUM() {
		return rowNUM;
	}

	public void setRowNUM(String rowNUM) {
		this.rowNUM = rowNUM;
	}

	public String getExceptionMessage() {
		return exceptionMessage;
	}

	public void setExceptionMessage(String exceptionMessage) {
		this.exceptionMessage = exceptionMessage;
	}

}