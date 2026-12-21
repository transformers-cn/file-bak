package jp.co.smfl.second.controller;

import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jp.co.smfl.base.common.LoggerUserInfoProvider;
import jp.co.smfl.base.common.LoggerUserInfoProvider.LoggerUserInfo;
import jp.co.smfl.base.common.SecondBizMonitor;
import jp.co.smfl.base.dto.LoginDto.Result;
import jp.co.smfl.base.security.config.JwtCookieSettings;
import jp.co.smfl.base.util.JwtTokenUtil;
import jp.co.smfl.second.dto.LoginResponseInfo;
import jp.co.smfl.second.service.LoginService;
import jp.co.smfl.second.service.SecondService;

/**
 * 概要： InternalLoginController.java (社員ログイン)
 * 作成者： wd807033
 * 作成日: 2026/10/13
 * 変更履歴： 
 *   2026/10/13 wd807033 新規作成
 * 
 */
@RestController
@RequestMapping("/api")
public class InternalLoginController extends BaseController {

	/** Log4jの配置 */
	private final Logger logger = LoggerFactory.getLogger(getClass());

	@Autowired
	private LoginService loginService;
	@Autowired
	private SecondService secondService;
	@Autowired
	private LoggerUserInfoProvider loggerUserInfoProvider;
	@Autowired
	private SecondBizMonitor secondBizMonitor;
	
	private final JwtTokenUtil jwtUtil;
	private final JwtCookieSettings jwtCookieService;
	
	public InternalLoginController(JwtTokenUtil jwtUtil, JwtCookieSettings jwtCookieService) {
		this.jwtUtil = jwtUtil;
		this.jwtCookieService = jwtCookieService;
	}
	
	/*
	 * 社員ログイン
	 */
	@GetMapping("/internalLogin")
	public Result<LoginResponseInfo> internalLogin(HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		LoginResponseInfo loginResponseInfo = new LoginResponseInfo();
		
		loginResponseInfo = loginService.login(request, response);
		
		return Result.success(new LoginResponseInfo(loginResponseInfo.getNextPage(), loginResponseInfo.getBusinessMessages(), loginResponseInfo.getLoginResponseDto()));
		
	}
	
	/*
	 * 社内ログアウト
	 */
	@PostMapping("/internalLogout")
	public Result<Void> logout(HttpServletRequest request, HttpServletResponse response) {
		
		if(!"SAMEORIGIN".equals(response.getHeader("x-frame-options"))){
			response.addHeader("x-frame-options", "SAMEORIGIN");
		}
		
		LoggerUserInfo loggerUserInfo = loggerUserInfoProvider.getLoggerUserInfo();
		String ipAddress = getIpAddress(request);
		secondBizMonitor.loadSecondBizAccessInfo(
				ipAddress, loggerUserInfo == null ? null : loggerUserInfo.accountId(), null, loggerUserInfo == null ? null : loggerUserInfo.id(), null, 
				"社内", "ログアウト", "社内のlogoutの開始");
		
		// Cookieをクリア
		response.addHeader("Set-Cookie", jwtCookieService.clear().toString());

		secondBizMonitor.loadSecondBizAccessInfo(
				ipAddress, loggerUserInfo == null ? null : loggerUserInfo.accountId(), null, loggerUserInfo == null ? null : loggerUserInfo.id(), null, 
				"社内", "ログアウト", "社内のlogoutの終了");
		
		return Result.success(null);
	}
	
	/*
	 * リクエストからIPアドレスを取得
	 */
	private String getIpAddress(HttpServletRequest request) {
		StringBuffer ipString = new StringBuffer();

		String ipClient = secondService.getIpAddr(request);
		if (!StringUtils.isEmpty(ipClient.toString())) {
			String[] ipArray = ipClient.toString().split(",");
			for (String perId : ipArray) {
				if (perId == null) {
					continue;
				}
				ipString.append("'" + perId.trim() + "',");
			}
		}
		return ipString.substring(0, ipString.length() - 1);
	}
	
}
