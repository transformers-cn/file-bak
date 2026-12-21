package jp.co.smfl.second.dto;

import java.util.List;

import jp.co.smfl.base.dto.LoginDto.BusinessMessage;
import lombok.Data;

@Data
public class A006ResponseInfo {
	String nextPage;
	String errorKbn;
	List<BusinessMessage> businessMessages;
	A006ResponseDto a006ResponseDto;
	
	public A006ResponseInfo() {
		this.nextPage = null;
		this.errorKbn = null;
		this.businessMessages = null;
		this.a006ResponseDto = null;
	}
	
	public A006ResponseInfo(String nextPage, String errorKbn, List<BusinessMessage> businessMessages, A006ResponseDto a006ResponseDto) {
		this.nextPage = nextPage;
		this.errorKbn = errorKbn;
		this.businessMessages = businessMessages;
		this.a006ResponseDto = a006ResponseDto;
	}

}
