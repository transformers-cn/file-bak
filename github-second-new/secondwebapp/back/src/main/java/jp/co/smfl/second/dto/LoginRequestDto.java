package jp.co.smfl.second.dto;

import java.util.Map;

import org.springframework.beans.support.PagedListHolder;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class LoginRequestDto {
	@NotBlank
	private String username;
	@NotBlank
	private String password;
	private String userAgent;
	private String accSelect;
	private String ankAccountId;
	private String loginPwd;
	private String pwdResetLoginEmail;
	private String loginFromA022;
	private Map<String, String> digitalContractUpdateParam;
	private String ankSplhonhancd;
	private String ankSplbuegycd;
	private String secondRKbn;
	private String canUseMousikomi;
	private String sanyoAgent;
	private String aplNo;
	private String mode;
	private String pageCountNum;
	private String pageSize;
	private PagedListHolder<A002Dto> pageList;
	private int maxRows;
	private String minPageNum;
	private int pagesCount;
	private String maxPageCount;
	private String maxPageNum;
	private String page;
	private String digitalContractUpdateAplno;
	private String canUseToriaduKkai;
	private String alert;
	private String loginIsEmail;
	private String selfChooseFlg;
	private String ankAcars;
	private String isFromC000;
	private String saveUserIDFlg;
	private String actType;
	private LoginResponseDto loginInfo;

}
