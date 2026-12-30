package jp.co.smfl.second.dto;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * 概要： A043ResponseDto.java (電子書面手続きログイン画面レスポンスDTO)
 * 作成者： wd802648
 * 作成日: 2026/12/23
 */
public class A043ResponseDto implements Serializable {

	private static final long serialVersionUID = 1L;
	
	private String downUuid;
	
	private String backFlg;
	
	private String aplNo;
	
	private String fromFlg;
	
	private String businessMessage;
	
	private String nextPage;
	
	private String errorKbn;
	
	private String cToken;
	
	private Map<String, Object> a044Data = new HashMap<String, Object>();

	public String getDownUuid() {
		return downUuid;
	}

	public void setDownUuid(String downUuid) {
		this.downUuid = downUuid;
	}

	public String getBackFlg() {
		return backFlg;
	}

	public void setBackFlg(String backFlg) {
		this.backFlg = backFlg;
	}

	public String getAplNo() {
		return aplNo;
	}

	public void setAplNo(String aplNo) {
		this.aplNo = aplNo;
	}

	public String getFromFlg() {
		return fromFlg;
	}

	public void setFromFlg(String fromFlg) {
		this.fromFlg = fromFlg;
	}

	public String getBusinessMessage() {
		return businessMessage;
	}

	public void setBusinessMessage(String businessMessage) {
		this.businessMessage = businessMessage;
	}

	public String getNextPage() {
		return nextPage;
	}

	public void setNextPage(String nextPage) {
		this.nextPage = nextPage;
	}

	public String getErrorKbn() {
		return errorKbn;
	}

	public void setErrorKbn(String errorKbn) {
		this.errorKbn = errorKbn;
	}

	public String getcToken() {
		return cToken;
	}

	public void setcToken(String cToken) {
		this.cToken = cToken;
	}

	public Map<String, Object> getA044Data() {
		return a044Data;
	}

	public void setA044Data(Map<String, Object> a044Data) {
		this.a044Data = a044Data;
	}

}
