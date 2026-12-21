package jp.co.smfl.second.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jp.co.smfl.base.dto.LoginDto.Result;
import jp.co.smfl.second.dto.LoginResponseInfo;
import jp.co.smfl.second.service.LoginService;

/**
 * 概要： ExternalSystemLoginController.java (ITOログイン)
 * 作成者： wd807033
 * 作成日: 2026/10/29
 * 変更履歴： 
 *   2026/10/29 wd807033 新規作成
 * 
 */
@RestController
@RequestMapping("/api")
public class ExternalSystemLoginController {
	
	/** Log4jの配置 */
	private final Logger logger = LoggerFactory.getLogger(getClass());

	@Autowired
	private LoginService loginService;
	
	/*
	 * ITOログイン
	 */
	@GetMapping("itoLogin")
	public Result<LoginResponseInfo> internalLogin(HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		LoginResponseInfo loginResponseInfo = new LoginResponseInfo();
		
		loginResponseInfo = loginService.login(request, response);
		
		return Result.success(new LoginResponseInfo(loginResponseInfo.getNextPage(), loginResponseInfo.getBusinessMessages(), loginResponseInfo.getLoginResponseDto()));
		
	}

}
