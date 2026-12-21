package jp.co.smfl.second.dto;

import java.util.List;

import jp.co.smfl.base.dto.LoginDto.BusinessMessage;
import lombok.Data;

@Data
public class LoginResponseInfo {

	String nextPage;
	
	List<BusinessMessage> businessMessages;
	
	LoginResponseDto loginResponseDto;

	public LoginResponseInfo() {
		this.nextPage = null;
		this.businessMessages = null;
		this.loginResponseDto = null;
	}
	
	public LoginResponseInfo(String nextPage, List<BusinessMessage> businessMessages, LoginResponseDto dto) {
		this.nextPage = nextPage;
		this.businessMessages = businessMessages;
		this.loginResponseDto = dto;
	}
	
}