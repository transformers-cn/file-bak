package jp.co.smfl.second.dto;

import java.util.List;

import jp.co.smfl.base.dto.LoginDto.BusinessMessage;
import lombok.Data;

@Data
public class A02704ResponseInfo {
	
	String nextPage;
	String errorKbn;
	List<BusinessMessage> businessMessages;
	List<A027ResponseDto02> a027ResponseDto02List;
	
	public A02704ResponseInfo() {
		this.nextPage = null;
		this.errorKbn = null;
		this.businessMessages = null;
		this.a027ResponseDto02List = null;
	}
	
	public A02704ResponseInfo(String nextPage, String errorKbn, List<BusinessMessage> businessMessages, List<A027ResponseDto02> a027ResponseDto02List) {
		this.nextPage = nextPage;
		this.errorKbn = errorKbn;
		this.businessMessages = businessMessages;
		this.a027ResponseDto02List = a027ResponseDto02List;
	}

}
