package jp.co.smfl.second.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.support.PagedListHolder;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import jp.co.smfl.base.util.JwtTokenUtil;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import jp.co.smfl.base.common.LoggerUserInfoProvider;
import jp.co.smfl.base.common.LoggerUserInfoProvider.LoggerUserInfo;
import jp.co.smfl.base.common.SecondBizMonitor;
import jp.co.smfl.base.constant.MessageConstant;
import jp.co.smfl.base.constant.SystemConstant;
import jp.co.smfl.base.constant.SystemConstantMessage;
import jp.co.smfl.base.dto.CTSDto;
import jp.co.smfl.base.dto.ISinforDto;
import jp.co.smfl.base.dto.LoginDto.BusinessMessage;
import jp.co.smfl.base.dto.LoginDto.Result;
import jp.co.smfl.base.service.SystemInfoService;
import jp.co.smfl.base.util.Hiduke;
import jp.co.smfl.base.util.MessagePropertyUtil;
import jp.co.smfl.base.util.PwdUtil;
import jp.co.smfl.base.util.StringUtil;
import jp.co.smfl.base.util.StringUtility;
import jp.co.smfl.base.util.SystemConstantPropertyUtil;
import jp.co.smfl.second.dto.A002Dto;
import jp.co.smfl.second.dto.A026Dto01;
import jp.co.smfl.second.dto.EOTGridKeiyakuListDto;
import jp.co.smfl.second.dto.GuideInfoDto;
import jp.co.smfl.second.dto.LoginRequestDto;
import jp.co.smfl.second.dto.LoginResponseDto;
import jp.co.smfl.second.dto.LoginResponseInfo;
import jp.co.smfl.second.dto.SendPasswordResetDto;
import jp.co.smfl.second.dto.StoreCodeDto;
import jp.co.smfl.second.dto.UN1M058Dto;
import jp.co.smfl.second.service.A001Service;
import jp.co.smfl.second.service.A002Service;
import jp.co.smfl.second.service.A006Service;
import jp.co.smfl.second.service.A026Service;
import jp.co.smfl.second.service.C003Service;
import jp.co.smfl.second.service.EOTGridListService;
import jp.co.smfl.second.service.SecondService;
import jp.co.smfl.second.service.SendPasswordResetService;
import jp.co.smfl.second.service.StoreCodeCheckService;
import jp.co.smfl.base.util.AjaxTokenCheck;
import jp.co.smfl.base.util.EnvPropertyUtil;
import java.io.UnsupportedEncodingException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.apache.commons.lang3.StringUtils;
import java.util.Arrays;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import jp.co.smfl.base.security.config.JwtCookieSettings;

@RestController
@RequestMapping("/api/auth")
public class A001Controller extends BaseController {
	/** Log4jの定義 */
	private final Logger logger = LoggerFactory.getLogger(getClass());

	@Autowired
	private A001Service a001Service;
	@Autowired
	private A002Service a002Service;
	@Autowired
	private SecondService secondService;
	@Autowired
	private A006Service a006Service;
	@Autowired
	private EOTGridListService eotGridListService;
	@Autowired
	private SendPasswordResetService sendPasswordResetService;
	@Autowired
	private SystemInfoService systemInfoService;
	@Autowired
	private C003Service c003Service;
	@Autowired
	private StoreCodeCheckService storeCodeCheckService;
	@Autowired
	private A026Service a026Service;
	@Autowired
	private SecondBizMonitor secondBizMonitor;
	@Autowired
	private LoggerUserInfoProvider loggerUserInfoProvider;
	private final JwtTokenUtil jwtUtil;
	private final JwtCookieSettings jwtCookieService;
	private LoginResponseDto loginResponseDto;

	/*
	 * コンストラクタ
	 */
	public A001Controller(
			JwtTokenUtil jwtUtil,
			JwtCookieSettings jwtCookieService) {
		this.jwtUtil = jwtUtil;
		this.jwtCookieService = jwtCookieService;
	}

	/*
	 * ログアウト
	 */
	@PostMapping("/logout")
	public Result<Void> logout(
			HttpServletRequest request,
			HttpServletResponse response) {
		LoggerUserInfo loggerUserInfo = loggerUserInfoProvider.getLoggerUserInfo();
		String ipAddress = getIpAddress(request);
		secondBizMonitor.loadSecondBizAccessInfo(
				ipAddress, null, loggerUserInfo == null ? null : loggerUserInfo.accountId(), loggerUserInfo == null ? null : loggerUserInfo.id(), null, 
				"A001", "ログアウト", "A001のlogoutの開始");
		
			response.addHeader("Set-Cookie", jwtCookieService.clearAccessToken().toString());
			response.addHeader("Set-Cookie", jwtCookieService.clearRefreshToken().toString());

		secondBizMonitor.loadSecondBizAccessInfo(
				ipAddress, null, loggerUserInfo == null ? null : loggerUserInfo.accountId(), loggerUserInfo == null ? null : loggerUserInfo.id(), null, 
				"A001", "ログアウト", "A001のlogoutの終了");
		
		return Result.success(null);
	}
	
	/*
	 * トークンのリフレッシュ
	 */
	@PostMapping("/refresh")
	public ResponseEntity<Result<Map<String, String>>> refresh(
			HttpServletRequest request,
			HttpServletResponse response) {
		String ipAddress = getIpAddress(request);
		secondBizMonitor.loadSecondBizAccessInfo(
				ipAddress, null, null, null, null,
				"A001", "トークンリフレッシュ", "A001のrefreshの開始");

		String refreshToken = null;
		if (request.getCookies() != null) {
			for (jakarta.servlet.http.Cookie c : request.getCookies()) {
				if (JwtTokenUtil.REFRESH_TOKEN_COOKIE.equals(c.getName())) {
					refreshToken = c.getValue();
					break;
				}
			}
		}

		if (refreshToken == null || refreshToken.isBlank()) {
			return ResponseEntity
					.status(HttpStatus.UNAUTHORIZED)
					.body(Result.error(HttpStatus.UNAUTHORIZED.value(), "Refresh token is missing.", "HTTP_ERROR", "REFRESH_TOKEN_MISSING"));
		}

		try {
			io.jsonwebtoken.Claims claims = jwtUtil.parseAndValidateRefreshToken(refreshToken);
			String username = claims.getSubject();
			String accountId = claims.get(JwtTokenUtil.ACCOUNTID, String.class);
			String jwtUiPwd = claims.get(JwtTokenUtil.JWT_UIPWD, String.class);

			String newJti = UUID.randomUUID().toString();
			String newCsrf = UUID.randomUUID().toString();
			String newAccessToken = jwtUtil.generateAccessToken(username, accountId, jwtUiPwd, newJti, newCsrf, null);
			String newRefreshToken = jwtUtil.generateRefreshToken(username, accountId, jwtUiPwd, newJti);

			response.addHeader("Set-Cookie", jwtCookieService.createAccessToken(newAccessToken).toString());
			response.addHeader("Set-Cookie", jwtCookieService.createRefreshToken(newRefreshToken).toString());

			secondBizMonitor.loadSecondBizAccessInfo(
					ipAddress, null, accountId, newJti, null,
					"A001", "トークンリフレッシュ", "A001のrefreshの終了");

			Map<String, String> tokenData = new HashMap<>();
			tokenData.put("csrfToken", newCsrf);
			return ResponseEntity.ok(Result.success(tokenData));

		} catch (io.jsonwebtoken.ExpiredJwtException e) {
			response.addHeader("Set-Cookie", jwtCookieService.clearAccessToken().toString());
			response.addHeader("Set-Cookie", jwtCookieService.clearRefreshToken().toString());
			return ResponseEntity
					.status(HttpStatus.UNAUTHORIZED)
					.body(Result.error(HttpStatus.UNAUTHORIZED.value(), "Refresh token has expired.", "HTTP_ERROR", "REFRESH_TOKEN_EXPIRED"));
		} catch (io.jsonwebtoken.JwtException | IllegalArgumentException e) {
			response.addHeader("Set-Cookie", jwtCookieService.clearAccessToken().toString());
			response.addHeader("Set-Cookie", jwtCookieService.clearRefreshToken().toString());
			return ResponseEntity
					.status(HttpStatus.UNAUTHORIZED)
					.body(Result.error(HttpStatus.UNAUTHORIZED.value(), "Invalid refresh token.", "HTTP_ERROR", "INVALID_REFRESH_TOKEN"));
		}
	}

	/*
	 * CSRFを戻る
	 */
	@GetMapping("/csrf")
	public Result<String> csrf(HttpServletRequest request) {
		LoggerUserInfo loggerUserInfo = loggerUserInfoProvider.getLoggerUserInfo();
		String ipAddress = getIpAddress(request);
		secondBizMonitor.loadSecondBizAccessInfo(
				ipAddress, null, loggerUserInfo == null ? null : loggerUserInfo.accountId(), loggerUserInfo == null ? null : loggerUserInfo.id(), null, 
				"A001", "CSRF取得", "A001のcsrfの開始");
		secondBizMonitor.loadSecondBizAccessInfo(
				ipAddress, null, loggerUserInfo == null ? null : loggerUserInfo.accountId(), loggerUserInfo == null ? null : loggerUserInfo.id(), null, 
				"A001", "CSRF取得", "A001のcsrfの終了");

		return Result.success((String) request.getAttribute(JwtTokenUtil.JWT_CSRF_TOKEN));
	}

	/*
	 * 申込情報がない場合、ログイン画面の初期表示
	 */
	@GetMapping("/init")
	public Result<LoginResponseInfo> init(
			HttpServletRequest request,
			HttpServletResponse response) {
		LoggerUserInfo loggerUserInfo = loggerUserInfoProvider.getLoggerUserInfo();
		String ipAddress = getIpAddress(request);
		// 社外の場合、contactCode：null、accountId:この時点メールアドレスをログに出力しない
		secondBizMonitor.loadSecondBizAccessInfo(
				ipAddress, null, 
				loggerUserInfo == null ? null : loggerUserInfo.accountId(), 
				loggerUserInfo == null ? null : loggerUserInfo.id(), 
				null, "A001", "ログイン初期表示", "A001の初期表示の開始");
		
		// Front側に戻るDto
		loginResponseDto = new LoginResponseDto();
		// 現行DB->ログファイルに出力 上に開始ログを出力したためここは出力しない
		//logCommandService.logAppInfoBeforeExecute(mapping, request);
		if (!"SAMEORIGIN".equals(response.getHeader("x-frame-options"))) {
			response.addHeader("x-frame-options", "SAMEORIGIN");
		}

		// 申込情報:
		//   1.申込整理番号aplNo
	    //   2.サプライヤ本社コードANKSPLHONHANCD
	    //   3.サプライヤ営業所コードANKSPLBUEGYCD
	    //   4.申込変更区分KEIYAKUFILEFLAG
	    //   5.動作区分mode
		//String aplNo = null;
		//Map<String, String> aplparam = new HashMap<String, String>();
		//if (body.getDigitalContractUpdateAplno() != null) {
		//	aplNo = body.getDigitalContractUpdateAplno();
		//	aplparam = body.getDigitalContractUpdateParam();
		//}
		// updFlagはindex.do?updFlag=1のように渡される
		//String updFlag = (String) request.getParameter("updFlag");
		//if (!StringUtil.isBlank(aplNo) && StringUtil.equals("1", updFlag)) {
		//	loginResponseDto.setDigitalContractUpdateAplno(aplNo);
		//	loginResponseDto.setDigitalContractUpdateParam(aplparam);
		//}
		
		// お知らせ情報を取得して、Dtoに設定
		List<ISinforDto> infoList = systemInfoService.getSIInformationList();
		java.util.Iterator<ISinforDto> ito = infoList.iterator();
		ISinforDto iSinforDto = null;
		while (ito.hasNext()) {
			iSinforDto = (ISinforDto) ito.next();
			if ("IS01".equals(iSinforDto.getAnkinforflag())) {
				loginResponseDto.setIs01(StringUtility.formatKnjMckanji(iSinforDto.getKnjinfor()));
			} else if ("IS02".equals(iSinforDto.getAnkinforflag())) {
				loginResponseDto.setIs02(StringUtility.formatKnjMckanji(iSinforDto.getKnjinfor()));
			} else if ("IS03".equals(iSinforDto.getAnkinforflag())) {
				loginResponseDto.setIs03(StringUtility.formatKnjMckanji(iSinforDto.getKnjinfor()));
			}
		}

		loginResponseDto.setAlert("");
		
		// 業務チェック
		Object obj = request.getAttribute(SystemConstant.BUSINESS_MESSAGE);
		if (obj instanceof List<?> errorList) {
			if ((errorList != null) && (errorList.size() > 0)) {
				loginResponseDto.setErrors(errorList);
			}			
		}

		secondBizMonitor.loadSecondBizAccessInfo(
				ipAddress, null, 
				loggerUserInfo == null ? null : loggerUserInfo.accountId(), 
				loggerUserInfo == null ? null : loggerUserInfo.id(), 
				null, "A001", "ログイン初期表示", "A001の初期表示の終了");
		return Result.success(new LoginResponseInfo("Top_page_store", null, loginResponseDto));	
	}

	/*
	 * 申込情報がある場合、ログイン画面の初期表示
	 */
	@PostMapping("/init")
	public Result<LoginResponseInfo> init(
			@RequestBody LoginRequestDto body, 
			HttpServletRequest request,
			HttpServletResponse response) {
		LoggerUserInfo loggerUserInfo = loggerUserInfoProvider.getLoggerUserInfo();
		String ipAddress = getIpAddress(request);
		// 社外の場合、contactCode：null、accountId:この時点メールアドレスをログに出力しない
		secondBizMonitor.loadSecondBizAccessInfo(
				ipAddress, null, 
				loggerUserInfo == null ? null : loggerUserInfo.accountId(), 
				loggerUserInfo == null ? null : loggerUserInfo.id(), 
				null, "A001", "ログイン初期表示", "A001の初期表示の開始");
		
		// Front側に戻るDto
		loginResponseDto = new LoginResponseDto();
		// 現行DB->ログファイルに出力　上に開始ログを出力したためここは出力しない
		//logCommandService.logAppInfoBeforeExecute(mapping, request);
		if (!"SAMEORIGIN".equals(response.getHeader("x-frame-options"))) {
			response.addHeader("x-frame-options", "SAMEORIGIN");
		}

		// 申込情報:
		//   1.申込整理番号aplNo
	    //   2.サプライヤ本社コードANKSPLHONHANCD
	    //   3.サプライヤ営業所コードANKSPLBUEGYCD
	    //   4.申込変更区分KEIYAKUFILEFLAG
	    //   5.動作区分mode
		String aplNo = null;
		Map<String, String> aplparam = new HashMap<String, String>();
		if (body.getDigitalContractUpdateAplno() != null) {
			aplNo = body.getDigitalContractUpdateAplno();
			aplparam = body.getDigitalContractUpdateParam();
		}
		
		// updFlagはindex.do?updFlag=1のように渡される
		String updFlag = (String) request.getParameter("updFlag");
		if (!StringUtil.isBlank(aplNo) && StringUtil.equals("1", updFlag)) {
			loginResponseDto.setDigitalContractUpdateAplno(aplNo);
			loginResponseDto.setDigitalContractUpdateParam(aplparam);
		}
		
		// お知らせ情報を取得して、Dtoに設定
		List<ISinforDto> infoList = systemInfoService.getSIInformationList();
		java.util.Iterator<ISinforDto> ito = infoList.iterator();
		ISinforDto iSinforDto = null;
		while (ito.hasNext()) {
			iSinforDto = (ISinforDto) ito.next();
			if ("IS01".equals(iSinforDto.getAnkinforflag())) {
				loginResponseDto.setIs01(StringUtility.formatKnjMckanji(iSinforDto.getKnjinfor()));
			} else if ("IS02".equals(iSinforDto.getAnkinforflag())) {
				loginResponseDto.setIs02(StringUtility.formatKnjMckanji(iSinforDto.getKnjinfor()));
			} else if ("IS03".equals(iSinforDto.getAnkinforflag())) {
				loginResponseDto.setIs03(StringUtility.formatKnjMckanji(iSinforDto.getKnjinfor()));
			}
		}

		loginResponseDto.setAlert("");
		
		// 業務チェック
		Object obj = request.getAttribute(SystemConstant.BUSINESS_MESSAGE);
		if (obj instanceof List<?> errorList) {
			if ((errorList != null) && (errorList.size() > 0)) {
				loginResponseDto.setErrors(errorList);
			}			
		}

		secondBizMonitor.loadSecondBizAccessInfo(
				ipAddress, null, 
				loggerUserInfo == null ? null : loggerUserInfo.accountId(), 
				loggerUserInfo == null ? null : loggerUserInfo.id(), 
				null, "A001", "ログイン初期表示", "A001の初期表示の終了");
		return Result.success(new LoginResponseInfo("Top_page_store", null, loginResponseDto));	
	}

	/*
	 * テストのため、削除予定
	 */
	@PostMapping("/testLogin")
	public void testLogin(@Valid @RequestBody LoginRequestDto body, HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		System.out.println("@RequestBody.username=" + body.getUsername());
		System.out.println("@RequestBody.password=" + body.getPassword());
	}

	/*
	 * テストのため、削除予定
	 */
	@GetMapping("/testGuard")
	public Result<LoginResponseInfo> testGuard(
			@RequestParam String splHonhanCd, 
			@RequestParam String splBuegyCd, 
			HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		System.out.println("@@RequestParam.splHonhanCd=" + splHonhanCd);
		System.out.println("@@RequestParam.splBuegyCd=" + splBuegyCd);
		LoginResponseInfo loginResponseInfo = a001Service.createLoginResponseDto("kin-s1@smfl.co.jp", "", request);
		return Result.success(new LoginResponseInfo("Top_page_store", null, loginResponseInfo.getLoginResponseDto()));
	}
	
	/*
	 * F5時、ユーザ情報を再度取得して戻る
	 * 1.Augular側でリクエストを投げる。 Get /api/auth/me
	 * 2.ブラウザはCookieの送信条件を満たす場合、HttpOnly属性が設定されたJWTを自動的に送信。
	 * 3.Springboot側のJWT FilterでJWTを検証
	 * 4.認証情報から該当ユーザ情報を取得
	 * 5.Angularに戻る
	 */
	@GetMapping("/me")
	public ResponseEntity<Result<LoginResponseInfo>> me(HttpServletRequest request) throws Exception {
		LoggerUserInfo loggerUserInfo = loggerUserInfoProvider.getLoggerUserInfo();
		String ipAddress = getIpAddress(request);
		secondBizMonitor.loadSecondBizAccessInfo(
				ipAddress, null, 
				loggerUserInfo == null ? null : loggerUserInfo.accountId(), 
				loggerUserInfo == null ? null : loggerUserInfo.id(), 
				null, "A001", "認証ユーザ情報取得", "A001のmeの開始");
		// 認証失敗の場合、401
		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
		if (authentication == null 
				|| !authentication.isAuthenticated() 
				|| authentication instanceof AnonymousAuthenticationToken) {
			secondBizMonitor.loadSecondBizAccessInfo(
					ipAddress, null, 
					loggerUserInfo == null ? null : loggerUserInfo.accountId(), 
					loggerUserInfo == null ? null : loggerUserInfo.id(), null, 
					"A001", "認証ユーザ情報取得", "認証失敗");
			return ResponseEntity
					.status(HttpStatus.UNAUTHORIZED)
					.body(Result.error(HttpStatus.UNAUTHORIZED.value(), "Unauthorized"));
		}
		
		String username = null;
		String encryptedPwd = null;
		Object principal = authentication.getPrincipal();
		if (principal instanceof LoggerUserInfo) {
			username = loggerUserInfo.username();
			encryptedPwd = loggerUserInfo.encryptedPwd();
			System.out.println("###me() username=" + username);
			System.out.println("###me() encryptedPwd=" + encryptedPwd);
		}
		// SignalStoreを回復するため、ユーザ情報を再取得
		LoginResponseInfo loginResponseInfo = 
				a001Service.createLoginResponseDto(username, encryptedPwd, request);

		secondBizMonitor.loadSecondBizAccessInfo(
				ipAddress, null, 
				loggerUserInfo == null ? null : loggerUserInfo.accountId(), 
				loggerUserInfo == null ? null : loggerUserInfo.id(), 
				null, "A001", "認証ユーザ情報取得", "A001のmeの終了");
		return ResponseEntity.ok(
				Result.success(new LoginResponseInfo("Top_page_store", null, loginResponseInfo.getLoginResponseDto())));
	}

	/*
	 * ログイン画面のログイン処理
	 * Postmanで実施の時、
	 * GET http://localhost:8088/api/auth/csrf 
	 *   { "token": "戻ってくるtoken文字列"} 
	 * Header: 
	 *   Content-Type: application/json 
	 *   X-XSRF-TOKEN: 戻ってくるtoken文字列 
	 * Body: ->raw->json 
	 *   {"username": "", "password": ""}
	 *   
	 *   acctForm -> loginResponseDto
	 *   request.getHeader()-> 保持
	 *   request.getAttribute()-> 保持
	 *   request.setAttribute()-> 同じRequestの場合、保持
	 *   request.getParameter()->　Front側からRequest方式による。URLまたはFormの場合、保持。Jsonの場合、@RequestBodyから取得
	 *   request.setParameter()-> 存在しない
	 *   request.getSession().getAttribute()-> @RequestBodyから取得
	 *   request.getSession().setAttribute()-> ResponseDtoに設定して返す
	 */
	@PostMapping("/login")
	public ResponseEntity<Result<LoginResponseInfo>> login(
			@RequestBody LoginRequestDto body, 
			HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		System.out.println("@RequestBody.username=" + body.getUsername());
		System.out.println("@RequestBody.password=" + body.getPassword());
		System.out.println("@RequestBody.userAgent=" + body.getUserAgent());
		System.out.println("@RequestBody.accSelect=" + body.getAccSelect());
		System.out.println("@RequestBody.saveUserIDFlg=" + body.getSaveUserIDFlg());
		System.out.println("@RequestBody.actType=" + body.getActType());
		System.out.println("@RequestBody.ankAccountId=" + body.getAnkAccountId());
		LoggerUserInfo loggerUserInfo = loggerUserInfoProvider.getLoggerUserInfo();
		String ipAddress = getIpAddress(request);
		secondBizMonitor.loadSecondBizAccessInfo(
				ipAddress, null, null, loggerUserInfo == null ? null : loggerUserInfo.id(), null, 
				"A001", "ログイン", "A001のloginの開始");
		// ログのカスタマイズ情報
		String comment = null;
		String jwtUiPwd = null;
		List<BusinessMessage> businessErrors = new ArrayList<>();
		
		// アカウント選択の場合、前回のログイン情報を利用する
		if (body.getLoginInfo() != null) {
			loginResponseDto = body.getLoginInfo();
			// 現行環境と一致される（アカウント選択の場合、現行環境にUserIdは廃止項目です、設定されない）
			loginResponseDto.setUserId(null);
		} else {
			loginResponseDto = new LoginResponseDto();
			loginResponseDto.setUserId(body.getUsername());
			loginResponseDto.setUserPwd(body.getPassword());
		}
		String inEmail = body.getUsername();
		
		if (request.getHeader("referer") == null) {
			return ResponseEntity.ok(Result.businessMessage(
					new LoginResponseInfo("GlobalError", null, loginResponseDto)));	
		}

		String ankSecondPlusKbn = "";
		A002Dto sedA002VO = new A002Dto();
		String alert = "";
		boolean isDiff = false;

		// クライアントタイプ判断
		//if (request.getSession().getAttribute("userAgent") == null) {
		if (loginResponseDto.getUserAgent() == null) {
			//request.getSession().setAttribute("userAgent", request.getParameter("userAgent"));
			loginResponseDto.setUserAgent(body.getUserAgent());
		}
		boolean isEmail = false;

		StringBuffer ipString = new StringBuffer();

		String ipClient = secondService.getIpAddr(request);
		if (!StringUtils.isEmpty(ipClient.toString())) {
			String[] ipArray = ipClient.toString().split(",");
			for (String perId : ipArray) {
				if (perId == null) {
					continue;
				}
				ipString.append("" + perId.trim() + ",");
			}
		}
		boolean ipChkFlg = false;
		//logger.info("Request IP Address:" + ipString.toString().substring(0, ipString.toString().length() - 1));
		// ログにIpアドレスを出力するため、ここはコメントアウト
		//comment = "Request IP Address:" + ipString.toString().substring(0, ipString.toString().length() - 1);
		//logger.info(secondBizMonitor.loadSecondBizAppInfo(null, loggerUserInfo == null ? null : loggerUserInfo.accountId(), loggerUserInfo == null ? null : loggerUserInfo.id(),comment));
		
		// SignalStore->@RequestBody->getAccSelect()
		if ("1".equals(request.getParameter("accSelect"))) {
			// acctForm.setUserPwd((String)request.getSession().getAttribute("login_pwd"));
			body.setPassword(body.getLoginPwd());
			isEmail = true;
		}

		// 現行ではA022Actionから渡される、新ではgetParameterで取得
		//if (!StringUtil.isBlank(request.getAttribute("pwdReset_login_email"))) {
		if (!StringUtil.isBlank(request.getParameter("pwdReset_login_email"))) {
			// acctForm.setUserId((String)request.getAttribute("pwdReset_login_email"));
			body.setUsername(request.getParameter("pwdReset_login_email").toString());
		}

		//logger.debug("ログインのユーザー　＞＞＞" + body.getUsername());
		comment = "ログインのユーザー　＞＞＞" + body.getUsername();
		logger.debug(secondBizMonitor.loadSecondBizAppInfo(null, loggerUserInfo == null ? null : loggerUserInfo.accountId(), loggerUserInfo == null ? null : loggerUserInfo.id(),comment));

		// お知らせ情報を取得して、Dtoに設定
		List<ISinforDto> infoList = systemInfoService.getSIInformationList();
		java.util.Iterator<ISinforDto> ito = infoList.iterator();
		ISinforDto iSinforDto = null;
		while (ito.hasNext()) {
			iSinforDto = (ISinforDto) ito.next();
			if ("IS01".equals(iSinforDto.getAnkinforflag())) {
				loginResponseDto.setIs01(StringUtility.formatKnjMckanji(iSinforDto.getKnjinfor()));
			} else if ("IS02".equals(iSinforDto.getAnkinforflag())) {
				loginResponseDto.setIs02(StringUtility.formatKnjMckanji(iSinforDto.getKnjinfor()));
			} else if ("IS03".equals(iSinforDto.getAnkinforflag())) {
				loginResponseDto.setIs03(StringUtility.formatKnjMckanji(iSinforDto.getKnjinfor()));
			}
		}
		
		// メールを入力の場合
		if (body.getUsername().contains("@")) {
			boolean isDaikinLogin = false;
			// String inEmail = acctForm.getUserId();
			inEmail = body.getUsername();
			if (a002Service.isDaikinGroupByMail(inEmail)) {
				isDaikinLogin = true;
				// Sessionがなくなったので、新では下記Check不要
				//if (!StringUtil.equals(request.getSession().getId(), (String) request.getParameter("sessionid"))) {
					// sedA002Service.setMessage(MessageConstant.ERR501);
					//body.setUsername("");
					//body.setPassword("");
					//return new LoginResponse("ng",
					//		List.of(new jp.co.gesc.second.controller.A001Controller.ApiError(
					//				MessageConstant.ERR501, 
					//				MessagePropertyUtil.getInstance().getEncodeProperty(MessageConstant.ERR501))),
					//		loginResponseDto);
				//}
			}
			isEmail = true;
			// 現行A022Actionから渡されたパラメータ、getParameterで取得
			//if (!StringUtil.isBlank(request.getAttribute("newUserPwdNormal"))) {
			if (!StringUtil.isBlank(request.getParameter("newUserPwdNormal"))) {
				// acctForm.setUserPwd(request.getAttribute("newUserPwdNormal").toString());
				loginResponseDto.setUserPwd(request.getParameter("newUserPwdNormal"));
			}
			//request.getSession().setAttribute("login_is_email", "1");
			//request.getSession().setAttribute("login_email", inEmail);
			//request.getSession().setAttribute("login_pwd", inPassword);
			loginResponseDto.setLoginIsEmail("1");
			loginResponseDto.setLoginEmail(body.getUsername());
			loginResponseDto.setLoginPwd(body.getPassword());
			//logger.info("login email:" + body.getUsername());
			comment = "login email:" + body.getUsername();
			logger.info(secondBizMonitor.loadSecondBizAppInfo(null, loggerUserInfo == null ? null : loggerUserInfo.accountId(), loggerUserInfo == null ? null : loggerUserInfo.id(),comment));
			sedA002VO.setAnkEmail(body.getUsername());
			// 遡及データには、サプライヤ本社―営業所に読み替えないアカウントについて、ログイン時下記のメッセージを出力してください。
			Integer tmpNoSplCnt = a002Service.getNoSplCount(body.getUsername());
			if (tmpNoSplCnt > 0) {
				//a002Service.setMessage(MessageConstant.ERR505);
				body.setUsername("");
				body.setPassword("");
				businessErrors = new ArrayList<>();
				businessErrors.add(new BusinessMessage("",
						MessageConstant.ERR505, 
						MessagePropertyUtil.getInstance().getEncodeProperty(MessageConstant.ERR505)));
				return ResponseEntity.ok(Result.businessMessage(
						new LoginResponseInfo("ng", businessErrors, loginResponseDto)));	
			}

			// 別ストア（本）にあるかチェック
			String count = a002Service.getStoreCountByMail(sedA002VO);
			if (Integer.parseInt(count) > 1) {
				//a002Service.setMessage(MessageConstant.ERR115);
				body.setUsername("");
				body.setPassword("");
				businessErrors = new ArrayList<>();
				businessErrors.add(new BusinessMessage("",
						MessageConstant.ERR115, 
						MessagePropertyUtil.getInstance().getEncodeProperty(MessageConstant.ERR115)));
				return ResponseEntity.ok(Result.businessMessage(
						new LoginResponseInfo("ng", businessErrors, loginResponseDto)));	
			}

			// 重複のメールアドレスのチェック
			count = "0";
			count = a002Service.getAccountCountByMail(sedA002VO);
			List<A002Dto> accountList = a002Service.getAccountListByEmail(sedA002VO);

			A002Dto a002VO = null;
			Boolean isSecondPlus = false;
			for (Object ojb : accountList) {
				a002VO = (A002Dto) ojb;
				if ("1".equals(a002VO.getAnkAcars())) {
					isSecondPlus = true;
					break;
				}
			}

			if (!isSecondPlus) {
				//request.setAttribute("ownError", MessagePropertyUtil.getInstance().getEncodeProperty(MessageConstant.ERR006));
				body.setUsername("");
				body.setPassword("");
				businessErrors = new ArrayList<>();
				businessErrors.add(new BusinessMessage("",
						MessageConstant.ERR006, 
						MessagePropertyUtil.getInstance().getEncodeProperty(MessageConstant.ERR006)));
				return ResponseEntity.ok(Result.businessMessage(
						new LoginResponseInfo("ng", businessErrors, loginResponseDto)));
			}

			if (Integer.parseInt(count) == 1) {
				A002Dto userA002VO = (A002Dto) accountList.get(0);
				sedA002VO.setAnkAccountId(userA002VO.getAnkAccountId());
				sedA002VO.setAnksplhonhancd(userA002VO.getAnksplhonhancd());
				sedA002VO.setAnksplbuegycd(userA002VO.getAnksplbuegycd());
				ankSecondPlusKbn = "";
				ankSecondPlusKbn = a002Service.getSecondPlusKbn(
						userA002VO.getAnksplhonhancd(),
						userA002VO.getAnksplbuegycd());
				if ("0".equals(ankSecondPlusKbn)) {
					//a002Service.setMessage(MessageConstant.ERR141);
					body.setUsername("");
					body.setPassword("");
					businessErrors = new ArrayList<>();
					businessErrors.add(new BusinessMessage("",
							MessageConstant.ERR141, 
							MessagePropertyUtil.getInstance().getEncodeProperty(MessageConstant.ERR141)));
					return ResponseEntity.ok(Result.businessMessage(
							new LoginResponseInfo("ng", businessErrors, loginResponseDto)));
				}
				//logger.info("login ID from email:" + body.getUsername());
				//request.getSession().setAttribute("login_id_from_email", inEmail);
				loginResponseDto.setLoginIdFromEmail(body.getUsername());
				//logger.debug("ankFxStoreFlag: " + userA002VO.getAnkipchkkbn());
				//logger.debug("ankIpAppKbn: " + userA002VO.getAnkIpAppKbn());
				comment = "login ID from email:" + body.getUsername();
				logger.info(secondBizMonitor.loadSecondBizAppInfo(null, loggerUserInfo == null ? null : loggerUserInfo.accountId(), loggerUserInfo == null ? null : loggerUserInfo.id(),comment));
				comment = "ankFxStoreFlag: " + userA002VO.getAnkipchkkbn();
				logger.debug(secondBizMonitor.loadSecondBizAppInfo(null, loggerUserInfo == null ? null : loggerUserInfo.accountId(), loggerUserInfo == null ? null : loggerUserInfo.id(),comment));
				comment = "ankIpAppKbn: " + userA002VO.getAnkIpAppKbn();
				logger.debug(secondBizMonitor.loadSecondBizAppInfo(null, loggerUserInfo == null ? null : loggerUserInfo.accountId(), loggerUserInfo == null ? null : loggerUserInfo.id(),comment));
				if (!"0".equals(userA002VO.getAnkipchkkbn())
						// IPアプリ区分 1：両方（SECOND、スマセコ）、2：SECONDのみ、3：スマセコのみ
						&& ("1".equals(userA002VO.getAnkIpAppKbn()) || "2".equals(userA002VO.getAnkIpAppKbn()))) {
					UN1M058Dto un1m058Dto = new UN1M058Dto();
					un1m058Dto.setAnkkobetukb(userA002VO.getAnkkobetukb());
					un1m058Dto.setAnksplhonhancd(userA002VO.getAnksplhonhancd());
					un1m058Dto.setAnksplbuegycd(userA002VO.getAnksplbuegycd());
					un1m058Dto.setAnkipaddress(ipString.substring(0, ipString.length() - 1));
					String ipAddressString = un1m058Dto.getAnkipaddress();
					List<String> ipAddressList = Arrays.stream(ipAddressString.split(",")).map(String::trim).toList();
					un1m058Dto.setAnkipaddressList(ipAddressList);
					if (!a002Service.isIPCheckByStoreKbn(un1m058Dto)) {
						// ダイキンアカウントの場合、ダイキン専用エラー画面に遷移する。（ＶＰＮ接続エラー画面を参照）
						// 以外は既存ソースの通り
						if (isDaikinLogin) {
							return ResponseEntity.ok(Result.businessMessage(
									new LoginResponseInfo("iperr_daikin", null, loginResponseDto)));
						} else {
							//a002Service.setMessage(MessageConstant.ERR118);
							body.setUsername("");
							body.setPassword("");
							businessErrors = new ArrayList<>();
							businessErrors.add(new BusinessMessage("",
									MessageConstant.ERR118, 
									MessagePropertyUtil.getInstance().getEncodeProperty(MessageConstant.ERR118)));
							return ResponseEntity.ok(Result.businessMessage(
									new LoginResponseInfo("ng", businessErrors, loginResponseDto)));
						}
					}
				}

			// 重複のメールアドレスの場合				
			// 同じメールアドレスのユーザが複数で、同じサプライヤ本社コード(例：002205000)、異なった部署コード(例：SJ10とSJ11)
			// アカウント選択(Account_selection)画面へ遷移
			} else if (Integer.parseInt(count) > 1) {
				// PWD check
				String uiPwd = "";
				List<A002Dto> accountListEmail = new ArrayList<A002Dto>();
				int loginMaxFailCount = 0;
				UN1M058Dto un1m058Dto = new UN1M058Dto();
				for (Object ojb : accountList) {
					a002VO = (A002Dto) ojb;
					//logger.debug("ankFxStoreFlag: " + a002VO.getAnkipchkkbn());
					//logger.debug("ankIpAppKbn: " + a002VO.getAnkIpAppKbn());
					comment = "ankFxStoreFlag: " + a002VO.getAnkipchkkbn();
					logger.debug(secondBizMonitor.loadSecondBizAppInfo(null, loggerUserInfo == null ? null : loggerUserInfo.accountId(), loggerUserInfo == null ? null : loggerUserInfo.id(),comment));
					comment = "ankIpAppKbn: " + a002VO.getAnkIpAppKbn();
					logger.debug(secondBizMonitor.loadSecondBizAppInfo(null, loggerUserInfo == null ? null : loggerUserInfo.accountId(), loggerUserInfo == null ? null : loggerUserInfo.id(),comment));
					if (!"0".equals(a002VO.getAnkipchkkbn())
							// IPアプリ区分 1：両方（SECOND、スマセコ）、2：SECONDのみ、3：スマセコのみ
							&& ("1".equals(a002VO.getAnkIpAppKbn()) || "2".equals(a002VO.getAnkIpAppKbn()))) {
						ipChkFlg = true;
						un1m058Dto.setAnkkobetukb(a002VO.getAnkkobetukb());
						un1m058Dto.setAnksplhonhancd(a002VO.getAnksplhonhancd());
						un1m058Dto.setAnksplbuegycd(a002VO.getAnksplbuegycd());
						un1m058Dto.setAnkipaddress(ipString.substring(0, ipString.length() - 1));
						String ipAddressString = un1m058Dto.getAnkipaddress();
						List<String> ipAddressList = Arrays.stream(ipAddressString.split(",")).map(String::trim).toList();
						un1m058Dto.setAnkipaddressList(ipAddressList);
					}
					if (a002VO.getAnkUserPwd() == null)
						continue;
					uiPwd = "";
					// 画面入力したパスワードを新アルゴリズムでエンコードする
					if (StringUtil.equals(a002VO.getAnkPwdFlg(), "1")) {
						uiPwd = PwdUtil
								.ConvertToHash(a002VO.getAnkUserId(), body.getPassword(), SystemConstant.ALG_SHA256)
								.trim();
					} else {
						uiPwd = PwdUtil.ConvertToHash(a002VO.getAnkAccountId(), body.getPassword(),
								SystemConstant.ALG_SHA256).trim();
					}
					jwtUiPwd = uiPwd;
					if (uiPwd.compareTo(a002VO.getAnkUserPwd()) == 0) {
						sedA002VO.setAnkAccountId(a002VO.getAnkAccountId());
						sedA002VO.setAnksplhonhancd(a002VO.getAnksplhonhancd());
						sedA002VO.setAnksplbuegycd(a002VO.getAnksplbuegycd());
						accountListEmail.add(a002VO);
						ankSecondPlusKbn = "";
						ankSecondPlusKbn = a002Service.getSecondPlusKbn(
								a002VO.getAnksplhonhancd(),
								a002VO.getAnksplbuegycd());
						if ("0".equals(ankSecondPlusKbn)) {
							//a002Service.setMessage(MessageConstant.ERR141);
							body.setUsername("");
							body.setPassword("");
							businessErrors = new ArrayList<>();
							businessErrors.add(new BusinessMessage("",
									MessageConstant.ERR141, 
									MessagePropertyUtil.getInstance().getEncodeProperty(MessageConstant.ERR141)));
							return ResponseEntity.ok(Result.businessMessage(
									new LoginResponseInfo("ng", businessErrors, loginResponseDto)));
						}
					}
					// get max fail count
					if ("1".equals(a002VO.getAnkUserPwdInitFlg())) {
						int tempCnt = StringUtil.isBlank(a002VO.getAnkpwdfailedcnt()) ? 0
								: Integer.parseInt(a002VO.getAnkpwdfailedcnt());
						loginMaxFailCount = tempCnt > loginMaxFailCount ? tempCnt : loginMaxFailCount;
					}
				}
				// プロパーティファイルからパスワードの最大失敗入力回数を取得
				String maxPwdFailedCNT = SystemConstantMessage.getPropertyString(SystemConstant.MAX_PWD_FAILED_CNT);
				// 最大失敗入力回数はヌル、ゼロ以外の場合、チェックを行う
				if (!StringUtil.isBlank(maxPwdFailedCNT) && !"0".equals(maxPwdFailedCNT)) {
					// パスワード入力失敗回数 >= 最大失敗回数 ⇒ ログイン不可
					if (loginMaxFailCount >= Integer.parseInt(maxPwdFailedCNT)) {
						// set fail count = maxPwdFailedCNT
						for (Object ojb : accountList) {
							a002VO = (A002Dto) ojb;
							// 失敗回数=最大失敗回数、DBに書き込む。
							a002VO.setAnkpwdfailedcnt(maxPwdFailedCNT);
							a002Service.updatePwdFailedCNT(a002VO);
						}
						// パスワード誤り、アカウントロック共通メッセージ
						//request.setAttribute("ownError", MessagePropertyUtil.getInstance().getEncodeProperty(MessageConstant.ERR006));
						body.setUsername("");
						body.setPassword("");
						businessErrors = new ArrayList<>();
						businessErrors.add(new BusinessMessage("",
								MessageConstant.ERR006, 
								MessagePropertyUtil.getInstance().getEncodeProperty(MessageConstant.ERR006)));
						return ResponseEntity.ok(Result.businessMessage(
								new LoginResponseInfo("Account_selection", businessErrors, loginResponseDto)));
					}
				}
				if (ipChkFlg) {
					if (!a002Service.isIPCheckByStoreKbn(un1m058Dto)) {
						// ダイキンアカウントの場合、ダイキン専用エラー画面に遷移する。（ＶＰＮ接続エラー画面を参照）
						// 以外は既存ソースの通り
						if (isDaikinLogin) {
							return ResponseEntity.ok(Result.businessMessage(
									new LoginResponseInfo("iperr_daikin", null, loginResponseDto)));
						} else {
							//a002Service.setMessage(MessageConstant.ERR118);
							body.setUsername("");
							body.setPassword("");
							businessErrors = new ArrayList<>();
							businessErrors.add(new BusinessMessage("",
									MessageConstant.ERR118, 
									MessagePropertyUtil.getInstance().getEncodeProperty(MessageConstant.ERR118)));
							return ResponseEntity.ok(Result.businessMessage(
									new LoginResponseInfo("Account_selection", businessErrors, loginResponseDto)));
						}
					}
				}
				// PWD unmatched
				if (accountListEmail.size() == 0) {
					// update fail count
					// パスワードは間違ったら、且つ 入力失敗回数は99より小さいの場合、入力失敗回数＋１、DBに書き込む。
					if (99 > loginMaxFailCount) {
						// アカウントロック初回
						if (loginMaxFailCount + 1 == Integer.parseInt(maxPwdFailedCNT)) {
							A002Dto userInfoVo = (A002Dto) accountList.get(0);
							if (!StringUtil.isBlank(userInfoVo.getAnkEmail())) {
								// アカウントロック通知メールを送信する。
								this.pwdFirstLockedSendmail(userInfoVo, sendPasswordResetService, request, loggerUserInfo);
							}
						}
						// set fail count+1
						for (Object ojb : accountList) {
							a002VO = (A002Dto) ojb;
							// 入力したパスワードが間違っています、失敗回数+1、DBに書き込む。
							a002VO.setAnkpwdfailedcnt(String.valueOf(loginMaxFailCount + 1));
							a002Service.updatePwdFailedCNT(a002VO);
						}
					}
					// パスワード誤り、アカウントロック共通メッセージ
					//request.setAttribute("ownError", MessagePropertyUtil.getInstance().getEncodeProperty(MessageConstant.ERR006));
					body.setUsername("");
					body.setPassword("");
					businessErrors = new ArrayList<>();
					businessErrors.add(new BusinessMessage("",
							MessageConstant.ERR006, 
							MessagePropertyUtil.getInstance().getEncodeProperty(MessageConstant.ERR006)));
					return ResponseEntity.ok(Result.businessMessage(
							new LoginResponseInfo("Account_selection", businessErrors, loginResponseDto)));
				// single email
				} else if (accountListEmail.size() == 1) {
					A002Dto userA002VO = (A002Dto) accountListEmail.get(0);
					sedA002VO.setAnkAccountId(userA002VO.getAnkAccountId());
					sedA002VO.setAnksplhonhancd(userA002VO.getAnksplhonhancd());
					sedA002VO.setAnksplbuegycd(userA002VO.getAnksplbuegycd());
					ankSecondPlusKbn = "";
					ankSecondPlusKbn = a002Service.getSecondPlusKbn(
							userA002VO.getAnksplhonhancd(),
							userA002VO.getAnksplbuegycd());
					if ("0".equals(ankSecondPlusKbn)) {
						//a002Service.setMessage(MessageConstant.ERR141);
						body.setUsername("");
						body.setPassword("");
						businessErrors = new ArrayList<>();
						businessErrors.add(new BusinessMessage("",
								MessageConstant.ERR141, 
								MessagePropertyUtil.getInstance().getEncodeProperty(MessageConstant.ERR141)));
						return ResponseEntity.ok(Result.businessMessage(
								new LoginResponseInfo("Account_selection", businessErrors, loginResponseDto)));
					}
					//logger.info("login ID from email:" + body.getUsername());
					comment = "login ID from email:" + body.getUsername();
					logger.info(secondBizMonitor.loadSecondBizAppInfo(null, loggerUserInfo == null ? null : loggerUserInfo.accountId(), loggerUserInfo == null ? null : loggerUserInfo.id(),comment));
					//request.getSession().setAttribute("login_id_from_email", inEmail);
					loginResponseDto.setLoginIdFromEmail(body.getUsername());
					if ("0".equals(userA002VO.getAnkUserPwdInitFlg())) {
						// 初期ログインの場合、正しいパスワードを入力したら、入力失敗回数はクリアし、DBに書き込む。
						sedA002VO.setAnkpwdfailedcnt("0");
						a002Service.updatePwdFailedCNT(sedA002VO);
					}
					// パスワードAESCODEを更新する。
					userA002VO.setAnkUserAESPwd(PwdUtil.encryptB64(body.getPassword()).trim());
					a002Service.updateAnkUserAESPwd(userA002VO);
					// 支店count取得
					String cnt = a002Service.getStoreCntByHontenCd(userA002VO);
					if (Integer.parseInt(cnt) > 0) {
						//request.getSession().setAttribute("canBusyoUpdate", "1");
						loginResponseDto.setCanBusyoUpdate("1");
					} else {
						//request.getSession().setAttribute("canBusyoUpdate", "0");
						loginResponseDto.setCanBusyoUpdate("0");
					}
				// more then one
				} else {
					// clear fail count
					for (Object ojb : accountList) {
						a002VO = (A002Dto) ojb;
						// 正しいパスワードを入力したら、入力失敗回数はクリアし、DBに書き込む。
						a002VO.setAnkpwdfailedcnt("0");
						a002Service.updatePwdFailedCNT(a002VO);
					}
					// アカント選択画面へ
					//request.getSession().setAttribute("is_account_sel", "1");
					loginResponseDto.setIsAccountSel("1");
					//logger.info("have to select one for login:");
					comment = "have to select one for login:";
					logger.info(secondBizMonitor.loadSecondBizAppInfo(null, loggerUserInfo == null ? null : loggerUserInfo.accountId(), loggerUserInfo == null ? null : loggerUserInfo.id(),comment));
					//request.setAttribute("accList", accountListEmail);
					loginResponseDto.setAccList(accountListEmail);
					
					//if ("1".equals(request.getSession().getAttribute("loginFromA022"))) {
					if ("1".equals(body.getLoginFromA022())) {
						A002Dto voNewAcc = new A002Dto();
						//voNewAcc.setAnkAccountId((String) request.getAttribute("newAnkAccountId"));
						voNewAcc.setAnkAccountId((String) request.getParameter("newAnkAccountId"));
						voNewAcc = a002Service.getUserInfo(voNewAcc);
						sedA002VO.setAnkAccountId(voNewAcc.getAnkAccountId());
						sedA002VO.setAnksplhonhancd(voNewAcc.getAnksplhonhancd());
						sedA002VO.setAnksplbuegycd(voNewAcc.getAnksplbuegycd());
						ankSecondPlusKbn = "";
						ankSecondPlusKbn = a002Service.getSecondPlusKbn(
								a002VO.getAnksplhonhancd(),
								a002VO.getAnksplbuegycd());
						if ("0".equals(ankSecondPlusKbn)) {
							//a002Service.setMessage(MessageConstant.ERR141);
							body.setUsername("");
							body.setPassword("");
							businessErrors = new ArrayList<>();
							businessErrors.add(new BusinessMessage("",
									MessageConstant.ERR141, 
									MessagePropertyUtil.getInstance().getEncodeProperty(MessageConstant.ERR141)));
							return ResponseEntity.ok(Result.businessMessage(
									new LoginResponseInfo("Account_selection", businessErrors, loginResponseDto)));
						}
					} else {
						// 正常に遷移
						this.setJwtCookie(body.getUsername(), loginResponseDto.getAnkAccountId(), jwtUiPwd, response);
						secondBizMonitor.loadSecondBizAccessInfo(
								ipAddress, null, loginResponseDto.getAnkAccountId(), loggerUserInfo == null ? null : loggerUserInfo.id(), null, 
								"A001", "ログイン", "A001のloginの終了");
						return ResponseEntity.ok(Result.success(new LoginResponseInfo("Account_selection", null, loginResponseDto)));
					}
				}
			}
		// アカウント選択から遷移の場合
		} else if (!StringUtil.isEmpty(request.getParameter("ankAccountId")) 
				&& StringUtil.equals("1", request.getParameter("accSelect"))) {
			ankSecondPlusKbn = "";
			A002Dto tmpVo = new A002Dto();
			tmpVo.setAnkAccountId(request.getParameter("ankAccountId"));
			tmpVo = a002Service.getUserInfo(tmpVo);
			if (tmpVo != null) {
				ankSecondPlusKbn = tmpVo.getAnksecondpluskbn();
			} else {
				// パスワード誤り、アカウントロック共通メッセージ
				//request.setAttribute("ownError", MessagePropertyUtil.getInstance().getEncodeProperty(MessageConstant.ERR006));
				body.setUsername("");
				body.setPassword("");
				businessErrors = new ArrayList<>();
				businessErrors.add(new BusinessMessage("",
						MessageConstant.ERR006, 
						MessagePropertyUtil.getInstance().getEncodeProperty(MessageConstant.ERR006)));
				return ResponseEntity.ok(Result.businessMessage(
						new LoginResponseInfo("ng", businessErrors, loginResponseDto)));
			}
			if ("0".equals(ankSecondPlusKbn)) {
				//a002Service.setMessage(MessageConstant.ERR141);
				body.setUsername("");
				body.setPassword("");
				businessErrors = new ArrayList<>();
				businessErrors.add(new BusinessMessage("",
						MessageConstant.ERR141, 
						MessagePropertyUtil.getInstance().getEncodeProperty(MessageConstant.ERR141)));
				return ResponseEntity.ok(Result.businessMessage(
						new LoginResponseInfo("ng", businessErrors, loginResponseDto)));
			}
			sedA002VO.setAnkAccountId(tmpVo.getAnkAccountId());
			sedA002VO.setAnksplhonhancd(tmpVo.getAnksplhonhancd());
			sedA002VO.setAnksplbuegycd(tmpVo.getAnksplbuegycd());
		// ユーザーIDを入力の場合
		} else {
			// 遡及データには、サプライヤ本社―営業所に読み替えないアカウントについて、ログイン時下記のメッセージを出力してください。
			Integer tmpNoSplCnt = a002Service.getNoSplCount(body.getUsername());
			if (tmpNoSplCnt > 0) {
				//a002Service.setMessage(MessageConstant.ERR505);
				body.setUsername("");
				body.setPassword("");
				businessErrors = new ArrayList<>();
				businessErrors.add(new BusinessMessage("",
						MessageConstant.ERR505, 
						MessagePropertyUtil.getInstance().getEncodeProperty(MessageConstant.ERR505)));
				return ResponseEntity.ok(Result.businessMessage(
						new LoginResponseInfo("ng", businessErrors, loginResponseDto)));
			}
			ankSecondPlusKbn = "";
			if (body.getUsername().length() >= 6) {
				A002Dto tmpVo = new A002Dto();
				tmpVo.setAnkUserId(body.getUsername());
				tmpVo = a002Service.getUserInfo(tmpVo);
				if (tmpVo != null) {
					ankSecondPlusKbn = tmpVo.getAnksecondpluskbn();
				}
			}
			if ("0".equals(ankSecondPlusKbn)) {
				//a002Service.setMessage(MessageConstant.ERR141);
				body.setUsername("");
				body.setPassword("");
				businessErrors = new ArrayList<>();
				businessErrors.add(new BusinessMessage("",
						MessageConstant.ERR141, 
						MessagePropertyUtil.getInstance().getEncodeProperty(MessageConstant.ERR141)));
				return ResponseEntity.ok(Result.businessMessage(
						new LoginResponseInfo("ng", businessErrors, loginResponseDto)));
			}

			//request.getSession().setAttribute("login_is_email", "0");
			//request.getSession().setAttribute("login_email", "");
			loginResponseDto.setLoginIsEmail("0");
			loginResponseDto.setLoginEmail("");

			A002Dto a002VO = new A002Dto();
			a002VO.setAnkUserId(body.getUsername());
			a002VO = a002Service.getSearchA002VO(a002VO);
			if (a002VO != null) {
				sedA002VO.setAnkAccountId(a002VO.getAnkAccountId());
				sedA002VO.setAnksplhonhancd(a002VO.getAnksplhonhancd());
				sedA002VO.setAnksplbuegycd(a002VO.getAnksplbuegycd());
				if ("1".equals(a002VO.getAnkAcars()) && !"1".equals(request.getParameter("accSelect"))) {
					// パスワード誤り、アカウントロック共通メッセージ
					//request.setAttribute("ownError", MessagePropertyUtil.getInstance().getEncodeProperty(MessageConstant.ERR006));
					body.setUsername("");
					body.setPassword("");
					businessErrors = new ArrayList<>();
					businessErrors.add(new BusinessMessage("",
							MessageConstant.ERR006, 
							MessagePropertyUtil.getInstance().getEncodeProperty(MessageConstant.ERR006)));
					return ResponseEntity.ok(Result.businessMessage(
							new LoginResponseInfo("ng", businessErrors, loginResponseDto)));
				}
			} else {
				// パスワード誤り、アカウントロック共通メッセージ
				//request.setAttribute("ownError", MessagePropertyUtil.getInstance().getEncodeProperty(MessageConstant.ERR006));
				body.setUsername("");
				body.setPassword("");
				businessErrors = new ArrayList<>();
				businessErrors.add(new BusinessMessage("",
						MessageConstant.ERR006, 
						MessagePropertyUtil.getInstance().getEncodeProperty(MessageConstant.ERR006)));
				return ResponseEntity.ok(Result.businessMessage(
						new LoginResponseInfo("ng", businessErrors, loginResponseDto)));
			}
		}

		//if (null != request.getAttribute("newUserPwdNormal")) {
		if (null != request.getParameter("newUserPwdNormal")) {
			// acctForm.setUserPwd(request.getAttribute("newUserPwdNormal").toString());
			body.setPassword(request.getParameter("newUserPwdNormal").toString());
		}

		String uiPwd = body.getPassword();

		sedA002VO.setAnkUserPwd(uiPwd);

		boolean isHave;
		isHave = false;

		isHave = a002Service.isHaveUser(sedA002VO, 2);

		if (isHave == false) {
			body.setUsername("");
			body.setPassword("");
			return ResponseEntity.ok(Result.businessMessage(
					new LoginResponseInfo("ng", null, loginResponseDto)));
		}

		if (!StringUtil.endsWith(sedA002VO.getAnkAccountId(), SystemConstant.THREE_ZERO)) {
			A002Dto tmpVo = new A002Dto();
			tmpVo.setAnkAccountId(
					sedA002VO.getAnksplhonhancd() + sedA002VO.getAnksplbuegycd() + SystemConstant.THREE_ZERO);
			isHave = a002Service.isHaveUser(tmpVo, 2);
			if (isHave == false) {
				body.setUsername("");
				body.setPassword("");
				return ResponseEntity.ok(Result.businessMessage(
						new LoginResponseInfo("ng", null, loginResponseDto)));
			}
			//request.getSession().setAttribute("isStoreAgent", "0");
			loginResponseDto.setIsStoreAgent("0");
		} else {
			// このユーザがストア代表の場合は
			//request.getSession().setAttribute("isStoreAgent", "1");
			loginResponseDto.setIsStoreAgent("1");
		}

		// テーブル名前のリスト
		List<String> tableNameList = new ArrayList<String>();
		tableNameList.add(SystemConstant.TB_STOREMASTER);
		int tableFlag = secondService.IsDBEnale(tableNameList);
		if (tableFlag == 0) {
			// テーブル利用不可能能の場合
			return ResponseEntity.ok(Result.businessMessage(
					new LoginResponseInfo("dbUnable", null, loginResponseDto)));
		}

		// ストアコードが存在するか確認を行う
		isHave = a002Service.isHaveStore(sedA002VO);

		if (isHave == false) {
			// ストアコードが存在しないの場合
			body.setUsername("");
			body.setPassword("");
			return ResponseEntity.ok(Result.businessMessage(
					new LoginResponseInfo("ng", businessErrors, loginResponseDto)));
		}
		// 入力されたユーザＩＤがＳＥＣＯＮＤサービス使用可能かを判定する処理

		A002Dto sedA002StoreVO = new A002Dto();
		sedA002StoreVO.setAnksplhonhancd(sedA002VO.getAnksplhonhancd());
		sedA002StoreVO.setAnksplbuegycd(sedA002VO.getAnksplbuegycd());
		// ストアマスタより、SECOND利用区分、引受書有無、取消日、を取得する
		sedA002StoreVO = a002Service.getSearchStoreA002VO(sedA002StoreVO);
		//logger.debug("ankFxStoreFlag: " + sedA002StoreVO.getAnkipchkkbn());
		//logger.debug("ankIpAppKbn: " + sedA002StoreVO.getAnkIpAppKbn());
		comment = "ankFxStoreFlag: " + sedA002StoreVO.getAnkipchkkbn();
		logger.debug(secondBizMonitor.loadSecondBizAppInfo(null, loggerUserInfo == null ? null : loggerUserInfo.accountId(), loggerUserInfo == null ? null : loggerUserInfo.id(),comment));
		comment = "ankIpAppKbn: " + sedA002StoreVO.getAnkIpAppKbn();
		logger.debug(secondBizMonitor.loadSecondBizAppInfo(null, loggerUserInfo == null ? null : loggerUserInfo.accountId(), loggerUserInfo == null ? null : loggerUserInfo.id(),comment));
		if (!"0".equals(sedA002StoreVO.getAnkipchkkbn())
				// IPアプリ区分 1：両方（SECOND、スマセコ）、2：SECONDのみ、3：スマセコのみ
				&& ("1".equals(sedA002StoreVO.getAnkIpAppKbn()) || "2".equals(sedA002StoreVO.getAnkIpAppKbn()))) {
			UN1M058Dto un1m058Dto = new UN1M058Dto();
			un1m058Dto.setAnkkobetukb(sedA002StoreVO.getAnkkobetukb());
			un1m058Dto.setAnksplhonhancd(sedA002StoreVO.getAnksplhonhancd());
			un1m058Dto.setAnksplbuegycd(sedA002StoreVO.getAnksplbuegycd());
			un1m058Dto.setAnkipaddress(ipString.substring(0, ipString.length() - 1));
			String ipAddressString = un1m058Dto.getAnkipaddress();
			List<String> ipAddressList = Arrays.stream(ipAddressString.split(",")).map(String::trim).toList();
			un1m058Dto.setAnkipaddressList(ipAddressList);
			if (!a002Service.isIPCheckByStoreKbn(un1m058Dto)) {
				// ダイキンアカウントの場合、ダイキン専用エラー画面に遷移する。（ＶＰＮ接続エラー画面を参照）
				// 以外は既存ソースの通り
				if (StringUtil.equals(sedA002StoreVO.getIsdaikinflg(), "1")) {
					return ResponseEntity.ok(Result.businessMessage(new LoginResponseInfo("iperr_daikin", null, loginResponseDto)));
				} else {
					//a002Service.setMessage(MessageConstant.ERR118);
					body.setUsername("");
					body.setPassword("");
					businessErrors = new ArrayList<>();
					businessErrors.add(new BusinessMessage("",
							MessageConstant.ERR118, 
							MessagePropertyUtil.getInstance().getEncodeProperty(MessageConstant.ERR118)));
					return ResponseEntity.ok(Result.businessMessage(
							new LoginResponseInfo("ng", businessErrors, loginResponseDto)));
				}
			}
		}

		if (sedA002StoreVO.getAnkSecondRkbn() == null) {
			sedA002StoreVO.setAnkSecondRkbn("");
		}
		// 取得した値の確認ストアユーザマスタ、ストアマスタより取得した各値が、一つでも以下の条件に該当するかを確認する
		if (sedA002VO.getAnkStatusSecondStarted() == null) {
			sedA002VO.setAnkStatusSecondStarted("");
		}
		if (sedA002StoreVO.getAnkSecondRkbn() == null) {
			sedA002StoreVO.setAnkSecondRkbn("");
		}
		if (sedA002StoreVO.getAnkHikiuke() == null) {
			sedA002StoreVO.setAnkHikiuke("");
		}
		// システム日付を取得
		String simpleDateFormat = new SimpleDateFormat("yyyyMMdd").format(new java.util.Date());
		Hiduke todayHiduke = new Hiduke(simpleDateFormat);

		// 初期化ユーザーが期限切れになる日付を取得
		sedA002VO = a002Service.getSearchA002VO(sedA002VO);
		String userPwd = sedA002VO.getAnkUserPwd();
		// TODO BaseController.javaに移行？
		SystemConstantMessage systemConstant = new SystemConstantMessage();
		systemConstant.init();
		// プロパーティファイルからパスワードの最大失敗入力回数を取得
		String maxPwdFailedCNT = SystemConstantMessage.getPropertyString(SystemConstant.MAX_PWD_FAILED_CNT);
		// 最大失敗入力回数はヌル、ゼロ以外の場合、チェックを行う
		if (!StringUtil.isBlank(maxPwdFailedCNT) && !"0".equals(maxPwdFailedCNT)) {
			// パスワード入力失敗回数 >= 最大失敗回数 ⇒ ログイン不可
			if (Integer.parseInt(sedA002VO.getAnkpwdfailedcnt()) >= Integer.parseInt(maxPwdFailedCNT)) {
				// パスワード誤り、アカウントロック共通メッセージ
				//request.setAttribute("ownError", MessagePropertyUtil.getInstance().getEncodeProperty(MessageConstant.ERR006));
				alert = "";
				//request.setAttribute("ALERT", alert);
				loginResponseDto.setAlert(alert);
				body.setUsername("");
				body.setPassword("");
				businessErrors = new ArrayList<>();
				businessErrors.add(new BusinessMessage("",
						MessageConstant.ERR006, 
						MessagePropertyUtil.getInstance().getEncodeProperty(MessageConstant.ERR006)));
				return ResponseEntity.ok(Result.businessMessage(
						new LoginResponseInfo("ng", businessErrors, loginResponseDto)));
			}
		}

		if (userPwd == null) {
			userPwd = "";
		}

		// 入力されたパスワードをハッシュ値に変換し
		String uiPwd2 = "";

		// 画面入力したパスワードを新アルゴリズムでエンコードする
		// パスワード暗号化区分の通り、暗号化を行う
		// 1：既存暗号化ルール(userid + pwd)
		// 2:新暗号化ルール(accountid + pwd)
		if (StringUtil.equals(sedA002VO.getAnkPwdFlg(), "1")) {
			uiPwd2 = PwdUtil.ConvertToHash(sedA002VO.getAnkUserId(), uiPwd, SystemConstant.ALG_SHA256).trim();
		} else {
			uiPwd2 = PwdUtil.ConvertToHash(sedA002VO.getAnkAccountId(), uiPwd, SystemConstant.ALG_SHA256).trim();
		}
		// 000アカウント & DBのパスワード=ブランク & 初期化パスワードキー≠ブランクの場合：入力パスワード＝ストアコード+初期化パスワードキー
		if (StringUtil.endsWith(sedA002VO.getAnkUserId(), SystemConstant.THREE_ZERO) && "".equals(userPwd)
				&& !StringUtil.isBlank(sedA002VO.getAnkInitPwdKey())) {
			if (!uiPwd.equals(sedA002VO.getAnkStrCd() + sedA002VO.getAnkInitPwdKey())) {
				// パスワードは間違ったら、且つ 入力失敗回数は99より小さいの場合、入力失敗回数＋１、DBに書き込む。
				if (99 > Integer.parseInt(sedA002VO.getAnkpwdfailedcnt())) {
					// アカウントロック初回
					if (Integer.parseInt(sedA002VO.getAnkpwdfailedcnt()) + 1 == Integer.parseInt(maxPwdFailedCNT)) {
						if (!StringUtil.isBlank(sedA002VO.getAnkEmail())) {
							// アカウントロック通知メールを送信する。
							this.pwdFirstLockedSendmail(sedA002VO, sendPasswordResetService, request, loggerUserInfo);
						}
					}
					// 入力したパスワードが間違っています、失敗回数+1、DBに書き込む。
					sedA002VO.setAnkpwdfailedcnt(String.valueOf(Integer.parseInt(sedA002VO.getAnkpwdfailedcnt()) + 1));
					a002Service.updatePwdFailedCNT(sedA002VO);
				}

				// パスワード誤り、アカウントロック共通メッセージ
				//request.setAttribute("ownError", MessagePropertyUtil.getInstance().getEncodeProperty(MessageConstant.ERR006));
				alert = "";
				//request.setAttribute("ALERT", alert);
				loginResponseDto.setAlert(alert);
				body.setUsername("");
				body.setPassword("");
				businessErrors = new ArrayList<>();
				businessErrors.add(new BusinessMessage("",
						MessageConstant.ERR006, 
						MessagePropertyUtil.getInstance().getEncodeProperty(MessageConstant.ERR006)));
				return ResponseEntity.ok(Result.businessMessage(
						new LoginResponseInfo("ng", businessErrors, loginResponseDto)));

			} else {
				// 初期ログインの場合、正しいパスワードを入力したら、入力失敗回数はクリアし、DBに書き込む。
				sedA002VO.setAnkpwdfailedcnt("0");
				a002Service.updatePwdFailedCNT(sedA002VO);
			}

		} else {
			// パスワードは設定済み 又は 入力されたユーザIDとパスワードが不一致
			if (!"".equals(userPwd) || !StringUtil.equals(sedA002VO.getAnkUserId(), uiPwd)) {
				// 入力されたパスワードとストアユーザマスタのパスワードが同じかを判定
				if (uiPwd2.compareTo(userPwd) != 0) {
					// 入力されたパスワードとストアユーザマスタのパスワードが異なるの場合
					// パスワードは間違ったら、且つ 入力失敗回数は99より小さいの場合、入力失敗回数＋１、DBに書き込む。
					if (99 > Integer.parseInt(sedA002VO.getAnkpwdfailedcnt())) {
						// アカウントロック初回
						if (Integer.parseInt(sedA002VO.getAnkpwdfailedcnt()) + 1 == Integer.parseInt(maxPwdFailedCNT)) {
							if (!StringUtil.isBlank(sedA002VO.getAnkEmail())) {
								// アカウントロック通知メールを送信する。
								this.pwdFirstLockedSendmail(sedA002VO, sendPasswordResetService, request, loggerUserInfo);
							}
						}
						// 入力したパスワードが間違っています、失敗回数+1、DBに書き込む。
						sedA002VO.setAnkpwdfailedcnt(
								String.valueOf(Integer.parseInt(sedA002VO.getAnkpwdfailedcnt()) + 1));
						a002Service.updatePwdFailedCNT(sedA002VO);
					}
					// パスワード誤り、アカウントロック共通メッセージ
					//request.setAttribute("ownError", MessagePropertyUtil.getInstance().getEncodeProperty(MessageConstant.ERR006));
					alert = "";
					//request.setAttribute("ALERT", alert);
					loginResponseDto.setAlert(alert);
					body.setUsername("");
					body.setPassword("");
					businessErrors = new ArrayList<>();
					businessErrors.add(new BusinessMessage("",
							MessageConstant.ERR006, 
							MessagePropertyUtil.getInstance().getEncodeProperty(MessageConstant.ERR006)));
					return ResponseEntity.ok(Result.businessMessage(
							new LoginResponseInfo("ng", businessErrors, loginResponseDto)));
				} else {
					// 正しいパスワードを入力したら、入力失敗回数はクリアし、DBに書き込む。
					sedA002VO.setAnkpwdfailedcnt("0");
					a002Service.updatePwdFailedCNT(sedA002VO);
				}
			} else {
				// 初期ログインの場合、正しいパスワードを入力したら、入力失敗回数はクリアし、DBに書き込む。
				sedA002VO.setAnkpwdfailedcnt("0");
				a002Service.updatePwdFailedCNT(sedA002VO);
			}
		}

		// パスワードの初期化有効期チェックは稼動状態チェックの後で実行するように修正
		A002Dto a002Vo = new A002Dto();

		String accountId000 = sedA002VO.getAnksplhonhancd() + sedA002VO.getAnksplbuegycd() + SystemConstant.THREE_ZERO;
		a002Vo.setAnkAccountId(accountId000);

		a002Vo = a002Service.getSearchA002VO(a002Vo);
		// ・SECONDサービス開始フラグが”１”の場合
		if ("1".equals(a002Vo.getAnkStatusSecondStarted())) {
			// ・取引区分”９”の場合
			if ("9".equals(sedA002StoreVO.getAnkHikiuke())) {

				// 取消理由判断を行う
				a002Vo = a002Service.getHikiukeA002VO(a002Vo, sedA002StoreVO);

				// ・取引理由コードにSECODN項目が”○”の場合、照会のみ可能
				if ("1".equals(a002Vo.getAnkFlg0())) {

					// SECOND利用区分 ” ” ・・・・ SECONDの利用は不可 停止のメッセージ
					if (sedA002StoreVO.getAnkSecondRkbn() == null
							|| "".equals(sedA002StoreVO.getAnkSecondRkbn().trim())) {
						// *** Second利用不可 ********************
						//a002Service.setMessage(MessageConstant.ERR005);
						alert = "";
						//request.setAttribute("ALERT", alert);
						loginResponseDto.setAlert(alert);
						body.setUsername("");
						body.setPassword("");
						businessErrors = new ArrayList<>();
						businessErrors.add(new BusinessMessage("",
								MessageConstant.ERR005, 
								MessagePropertyUtil.getInstance().getEncodeProperty(MessageConstant.ERR005)));
						return ResponseEntity.ok(Result.businessMessage(
								new LoginResponseInfo("ng", businessErrors, loginResponseDto)));
						// *** Second利用不可 ********************

						// SECOND利用区分 ”０” ・・・・ SECONDの利用は不可 停止のメッセージ
					} else if ("0".equals(sedA002StoreVO.getAnkSecondRkbn())) {
						// *** Second利用不可 ********************
						//a002Service.setMessage(MessageConstant.ERR005);
						alert = "";
						//request.setAttribute("ALERT", alert);
						loginResponseDto.setAlert(alert);
						body.setUsername("");
						body.setPassword("");
						businessErrors = new ArrayList<>();
						businessErrors.add(new BusinessMessage("",
								MessageConstant.ERR005, 
								MessagePropertyUtil.getInstance().getEncodeProperty(MessageConstant.ERR005)));
						return ResponseEntity.ok(Result.businessMessage(
								new LoginResponseInfo("ng", businessErrors, loginResponseDto)));
						// *** Second利用不可 ********************

						// SECOND利用区分 ”１” ・・・・ SECONDの利用は可 （WEB申込み、申込内容一覧照会のリンクなし 利用不可）
					} else if ("1".equals(sedA002StoreVO.getAnkSecondRkbn())) {
						sedA002VO.setAnkCanUseWebmousikom("0");
						sedA002VO.setAnkCanUseMousikomisy("0");
						// SECOND利用区分 ”２”又は”３”、４、５、６ ・・・・ SECONDの利用は可 （WEB申込みのリンク、申込内容一覧照会なし 利用不可）
					} else if ("2".equals(sedA002StoreVO.getAnkSecondRkbn())
							|| "3".equals(sedA002StoreVO.getAnkSecondRkbn())
							|| SystemConstant.ANKSECONDRKBN_4.equals(sedA002StoreVO.getAnkSecondRkbn())
							|| SystemConstant.ANKSECONDRKBN_5.equals(sedA002StoreVO.getAnkSecondRkbn())
							|| SystemConstant.ANKSECONDRKBN_6.equals(sedA002StoreVO.getAnkSecondRkbn())) {
						sedA002VO.setAnkCanUseWebmousikom("0");
						sedA002VO.setAnkCanUseMousikomisy("0");
						// SECOND利用区分 ”９” ・・・・ SECONDの利用は不可 停止のメッセージ
					} else if ("9".equals(sedA002StoreVO.getAnkSecondRkbn())) {
						// *** Second利用不可 ********************
						//a002Service.setMessage(MessageConstant.ERR005);
						alert = "";
						//request.setAttribute("ALERT", alert);
						loginResponseDto.setAlert(alert);
						body.setUsername("");
						body.setPassword("");
						businessErrors = new ArrayList<>();
						businessErrors.add(new BusinessMessage("",
								MessageConstant.ERR005, 
								MessagePropertyUtil.getInstance().getEncodeProperty(MessageConstant.ERR005)));
						return ResponseEntity.ok(Result.businessMessage(
								new LoginResponseInfo("ng", businessErrors, loginResponseDto)));
						// *** Second利用不可 ********************
					}
					// ・取引理由コードに上記のSECODN項目が” ”の場合、SECONDの利用は不可 停止のメッセージ
				} else {
					// *** Second利用不可 ********************
					//a002Service.setMessage(MessageConstant.ERR005);
					alert = "";
					//request.setAttribute("ALERT", alert);
					loginResponseDto.setAlert(alert);
					body.setUsername("");
					body.setPassword("");
					businessErrors = new ArrayList<>();
					businessErrors.add(new BusinessMessage("",
							MessageConstant.ERR005, 
							MessagePropertyUtil.getInstance().getEncodeProperty(MessageConstant.ERR005)));
					return ResponseEntity.ok(Result.businessMessage(
							new LoginResponseInfo("ng", businessErrors, loginResponseDto)));
					// *** Second利用不可 ********************
				}

				// ・取引区分”９”以外の場合
			} else {
				// ・取消日がブランクではない場合
				if (!StringUtil.isEmpty(sedA002StoreVO.getAnkTksymd())) {

					// SECONDの利用は不可 停止のメッセージ
					// *** Second利用不可 ********************
					//a002Service.setMessage(MessageConstant.ERR005);
					alert = "";
					//request.setAttribute("ALERT", alert);
					loginResponseDto.setAlert(alert);
					body.setUsername("");
					body.setPassword("");
					businessErrors = new ArrayList<>();
					businessErrors.add(new BusinessMessage("",
							MessageConstant.ERR005, 
							MessagePropertyUtil.getInstance().getEncodeProperty(MessageConstant.ERR005)));
					return ResponseEntity.ok(Result.businessMessage(
							new LoginResponseInfo("ng", businessErrors, loginResponseDto)));
					// *** Second利用不可 ********************

					// ・取消日がブランクの場合
				} else {
					// SECOND利用区分 ” ” ・・・・ SECONDの利用は不可 停止のメッセージ
					if (sedA002StoreVO.getAnkSecondRkbn() == null
							|| "".equals(sedA002StoreVO.getAnkSecondRkbn().trim())) {
						// *** Second利用不可 ********************
						//a002Service.setMessage(MessageConstant.ERR005);
						alert = "";
						//request.setAttribute("ALERT", alert);
						loginResponseDto.setAlert(alert);
						body.setUsername("");
						body.setPassword("");
						businessErrors = new ArrayList<>();
						businessErrors.add(new BusinessMessage("",
								MessageConstant.ERR005, 
								MessagePropertyUtil.getInstance().getEncodeProperty(MessageConstant.ERR005)));
						return ResponseEntity.ok(Result.businessMessage(
								new LoginResponseInfo("ng", businessErrors, loginResponseDto)));
						// *** Second利用不可 ********************

						// SECOND利用区分 ”０” ・・・・ SECONDの利用は不可 停止のメッセージ
					} else if ("0".equals(sedA002StoreVO.getAnkSecondRkbn())) {
						// *** Second利用不可 ********************
						//a002Service.setMessage(MessageConstant.ERR005);
						alert = "";
						//request.setAttribute("ALERT", alert);
						loginResponseDto.setAlert(alert);
						body.setUsername("");
						body.setPassword("");
						businessErrors = new ArrayList<>();
						businessErrors.add(new BusinessMessage("",
								MessageConstant.ERR005, 
								MessagePropertyUtil.getInstance().getEncodeProperty(MessageConstant.ERR005)));
						return ResponseEntity.ok(Result.businessMessage(
								new LoginResponseInfo("ng", businessErrors, loginResponseDto)));
						// *** Second利用不可 ********************

						// SECOND利用区分 ”１” ・・・・ SECONDの利用は可 （WEB申込みのリンクなし）
					} else if ("1".equals(sedA002StoreVO.getAnkSecondRkbn())) {
						sedA002VO.setAnkCanUseWebmousikom("0");

						// SECOND利用区分 ”２”又は”３”、４、５、６ ・・・・ SECONDの利用は可 （WEB申込みのリンクあり） WEB申込み可
					} else if ("2".equals(sedA002StoreVO.getAnkSecondRkbn())
							|| "3".equals(sedA002StoreVO.getAnkSecondRkbn())
							|| SystemConstant.ANKSECONDRKBN_4.equals(sedA002StoreVO.getAnkSecondRkbn())
							|| SystemConstant.ANKSECONDRKBN_5.equals(sedA002StoreVO.getAnkSecondRkbn())
							|| SystemConstant.ANKSECONDRKBN_6.equals(sedA002StoreVO.getAnkSecondRkbn())) {
						if ("0".equals(sedA002VO.getAnkCanUseWebmousikom())) {
							sedA002VO.setAnkCanUseWebmousikom("2");
						} else {
							sedA002VO.setAnkCanUseWebmousikom(sedA002VO.getAnkCanUseWebmousikom());
						}

						// 営業支援のDashBoard表示用設定
						if ("3".equals(sedA002StoreVO.getAnkSecondRkbn())
								|| SystemConstant.ANKSECONDRKBN_5.equals(sedA002StoreVO.getAnkSecondRkbn())) {
							// 満了のみ
							sedA002VO.setDashboardOutputFlag("1");

						} else if (SystemConstant.ANKSECONDRKBN_2.equals(sedA002StoreVO.getAnkSecondRkbn())
								|| SystemConstant.ANKSECONDRKBN_4.equals(sedA002StoreVO.getAnkSecondRkbn())
								|| SystemConstant.ANKSECONDRKBN_6.equals(sedA002StoreVO.getAnkSecondRkbn())) {
							// すべて
							sedA002VO.setDashboardOutputFlag("2");
						}

						// SECOND利用区分 ”９” ・・・・ SECONDの利用は不可 停止のメッセージ
					} else if ("9".equals(sedA002StoreVO.getAnkSecondRkbn())) {
						// *** Second利用不可 ********************
						//a002Service.setMessage(MessageConstant.ERR005);
						alert = "";
						//request.setAttribute("ALERT", alert);
						loginResponseDto.setAlert(alert);
						body.setUsername("");
						body.setPassword("");
						businessErrors = new ArrayList<>();
						businessErrors.add(new BusinessMessage("",
								MessageConstant.ERR005, 
								MessagePropertyUtil.getInstance().getEncodeProperty(MessageConstant.ERR005)));
						return ResponseEntity.ok(Result.businessMessage(
								new LoginResponseInfo("ng", businessErrors, loginResponseDto)));
						// *** Second利用不可 ********************
					}
				}
			}
			// ・SECONDサービス開始フラグが ”1”以外の場合
		} else {
			// SECONDの利用は不可 停止のメッセージ
			// *** Second利用不可 ********************
			//a002Service.setMessage(MessageConstant.ERR005);
			alert = "";
			//request.setAttribute("ALERT", alert);
			loginResponseDto.setAlert(alert);
			body.setUsername("");
			body.setPassword("");
			businessErrors = new ArrayList<>();
			businessErrors.add(new BusinessMessage("",
					MessageConstant.ERR005, 
					MessagePropertyUtil.getInstance().getEncodeProperty(MessageConstant.ERR005)));
			return ResponseEntity.ok(Result.businessMessage(
					new LoginResponseInfo("ng", businessErrors, loginResponseDto)));
			// *** Second利用不可 ********************
		}

		String pwdSetDate = sedA002VO.getAnkPwdSetDate();
		Hiduke expireSyokiHiduke = new Hiduke(pwdSetDate);
		expireSyokiHiduke.addDay(Integer
				.parseInt(SystemConstantPropertyUtil.getInstance().getPropertyString(SystemConstant.TERM_SYOKI_PWD)));
		expireSyokiHiduke.addDay(-1);
		// パスワード暗号化区分の通り、暗号化を行う
		// 1：既存暗号化ルール(userid + pwd)
		// 2:新暗号化ルール(accountid + pwd)
		String mailPwd = null;
		if (StringUtil.equals(sedA002VO.getAnkPwdFlg(), "1")) {
			mailPwd = PwdUtil
					.ConvertToHash(sedA002VO.getAnkUserId(), sedA002VO.getAnkEmail(), SystemConstant.ALG_SHA256).trim();
		} else {
			mailPwd = PwdUtil
					.ConvertToHash(sedA002VO.getAnkAccountId(), sedA002VO.getAnkEmail(), SystemConstant.ALG_SHA256)
					.trim();
		}
		if (userPwd == null 
				|| "".equals(userPwd) 
				|| mailPwd.equals(sedA002VO.getAnkUserPwd())
				|| "0".equals(sedA002VO.getAnkUserPwdInitFlg())) {
			if ((StringUtil.isBlank(sedA002VO.getAnkInitPwdKey()) 
					&& StringUtil.equals(sedA002VO.getAnkUserId(), uiPwd)) // 初期化パスワードキー＝ブランクの場合：入力されたユーザIDとパスワードが同じかを判定
					|| (!StringUtil.isBlank(sedA002VO.getAnkInitPwdKey())
							&& uiPwd.equals(sedA002VO.getAnkStrCd() + sedA002VO.getAnkInitPwdKey())) // 初期化パスワードキー≠ブランクの場合：入力されたパスワード＝ストアコード + 初期化パスワードキー
					|| mailPwd.equals(sedA002VO.getAnkUserPwd()) || "0".equals(sedA002VO.getAnkUserPwdInitFlg())) {
				// 当日日付がパスワード有効期間の判定
				if (todayHiduke.isAfter(expireSyokiHiduke)) {
					//a002Service.setMessage(MessageConstant.ERR001);
					//request.setAttribute("ownError", MessagePropertyUtil.getInstance().getEncodeProperty(MessageConstant.ERR002));
					alert = "";
					//request.setAttribute("ALERT", alert);
					loginResponseDto.setAlert(alert);
					body.setUsername("");
					body.setPassword("");
					businessErrors = new ArrayList<>();
					businessErrors.add(new BusinessMessage("",
							MessageConstant.ERR001, 
							MessagePropertyUtil.getInstance().getEncodeProperty(MessageConstant.ERR001)));
					businessErrors.add(new BusinessMessage("",
							MessageConstant.ERR002, 
							MessagePropertyUtil.getInstance().getEncodeProperty(MessageConstant.ERR002)));
					return ResponseEntity.ok(Result.businessMessage(
							new LoginResponseInfo("ng", businessErrors, loginResponseDto)));
				} else {
					this.setLoginResponseDto(sedA002VO, sedA002StoreVO, loggerUserInfo);
					if (!"".equals(alert)) {
						//logCommandService.insertLog("A002", "ログイン", "ログイン", request);
						comment = "A002" + "ログイン" + "ログイン";
						logger.info(secondBizMonitor.loadSecondBizAppInfo(
								null, 
								loggerUserInfo == null ? null : loggerUserInfo.accountId(), 
								loggerUserInfo == null ? null : loggerUserInfo.id(),
								comment));
						body.setUsername("");
						body.setPassword("");
						return ResponseEntity.ok(Result.businessMessage(
								new LoginResponseInfo("ng", null, loginResponseDto)));
					}
					if (isEmail) {
						// 支店count取得
						String cnt = a002Service.getStoreCntByHontenCd(sedA002VO);
						if (Integer.parseInt(cnt) > 0) {
							//request.getSession().setAttribute("canBusyoUpdate", "1");
							loginResponseDto.setCanBusyoUpdate("1");
						} else {
							//request.getSession().setAttribute("canBusyoUpdate", "0");
							loginResponseDto.setCanBusyoUpdate("0");
						}
					} else {
						//request.getSession().setAttribute("canBusyoUpdate", "0");
						loginResponseDto.setCanBusyoUpdate("0");
					}
					//logCommandService.insertLog("A002", "ログイン", "ログイン", request);
					comment = "A002" + "ログイン" + "ログイン";
					logger.info(secondBizMonitor.loadSecondBizAppInfo(
							null, 
							loggerUserInfo == null ? null : loggerUserInfo.accountId(), 
							loggerUserInfo == null ? null : loggerUserInfo.id(),
							comment));
					this.setJwtCookie(body.getUsername(), loginResponseDto.getAnkAccountId(), jwtUiPwd, response);
					secondBizMonitor.loadSecondBizAccessInfo(
							ipAddress, null, loginResponseDto.getAnkAccountId(), loggerUserInfo == null ? null : loggerUserInfo.id(), null, 
							"A001", "ログイン", "A001のloginの終了");
					// 正常にログイン
					return ResponseEntity.ok(Result.success(new LoginResponseInfo("A003", null, loginResponseDto)));
				}
			}
		}

		Hiduke expireTujyoHiduke = new Hiduke(pwdSetDate);
		expireTujyoHiduke.addMonth(Integer
				.parseInt(SystemConstantPropertyUtil.getInstance().getPropertyString(SystemConstant.TERM_TUJYO_PWD)));
		Hiduke alertStartHiduke = new Hiduke(expireTujyoHiduke);
		alertStartHiduke.addDay(10 * -1);
		// 通常ユーザーのパスワード切れチェック
		if (todayHiduke.isAfter(expireTujyoHiduke)) {
			// パスワード有効期限を超えたため、現在ご利用を停止させて頂いております。SECONDお問い合わせ窓口までご連絡ください。
			//a002Service.setMessage(MessageConstant.ERR001);
			//request.setAttribute("ownError", MessagePropertyUtil.getInstance().getEncodeProperty(MessageConstant.ERR002));
			body.setUsername("");
			body.setPassword("");
			businessErrors = new ArrayList<>();
			businessErrors.add(new BusinessMessage("",
					MessageConstant.ERR001, 
					MessagePropertyUtil.getInstance().getEncodeProperty(MessageConstant.ERR001)));
			businessErrors.add(new BusinessMessage("",
					MessageConstant.ERR002, 
					MessagePropertyUtil.getInstance().getEncodeProperty(MessageConstant.ERR002)));
			return ResponseEntity.ok(Result.businessMessage(
					new LoginResponseInfo("ng", businessErrors, loginResponseDto)));
		}
		// 有効期間内
		// パスワードの期限切れまでの日数を算出
		long diff = (expireTujyoHiduke.getTime().getTime() - todayHiduke.getTime().getTime()) / 1000 / 60 / 60 / 24;
		if (diff <= Integer.parseInt(SystemConstantPropertyUtil.getInstance().getPropertyString("TERM_ALERT_PWD"))) {
			// 算出した日数が10日以下
			alert = addAppMessage(MessageConstant.MSG005, new String[] { expireTujyoHiduke.getHidukeString("/") });
			//request.getSession().setAttribute("ALERT", alert);
			loginResponseDto.setAlert(alert);
			isDiff = true;
		}

		//request.getSession().removeAttribute("RELOGIN");
		loginResponseDto.setRelogin(null);

		if (!"".equals(alert)) {
			if (isDiff) {
				this.setLoginResponseDto(sedA002VO, sedA002StoreVO, loggerUserInfo);
				//logCommandService.insertLog("A002", "ログイン", "ログイン", request);
				comment = "A002" + "ログイン" + "ログイン";
				logger.info(secondBizMonitor.loadSecondBizAppInfo(
						null, 
						loggerUserInfo == null ? null : loggerUserInfo.accountId(), 
						loggerUserInfo == null ? null : loggerUserInfo.id(),
						comment));
			}
		}
		this.setLoginResponseDto(sedA002VO, sedA002StoreVO, loggerUserInfo);
		// パスワードAESCODEを更新する。
		sedA002VO.setAnkUserAESPwd(PwdUtil.encryptB64(
				// acctForm.getUserPwd()).trim());
				body.getPassword().trim()));
		a002Service.updateAnkUserAESPwd(sedA002VO);
		if (isEmail) {
			// 支店count取得
			String cnt = a002Service.getStoreCntByHontenCd(sedA002VO);
			if (Integer.parseInt(cnt) > 0) {
				//request.getSession().setAttribute("canBusyoUpdate", "1");
				loginResponseDto.setCanBusyoUpdate("1");
			} else {
				//request.getSession().setAttribute("canBusyoUpdate", "0");
				loginResponseDto.setCanBusyoUpdate("0");
			}
		} else {
			//request.getSession().setAttribute("canBusyoUpdate", "0");
			loginResponseDto.setCanBusyoUpdate("0");
		}
		// SECOND最終ログイン日（UN1M001.ANKSCDLASTLOGINDATE）を更新
		a002Service.updAnkSCDLastLoginDate(sedA002VO.getAnkAccountId());

		//logCommandService.insertLog("A002", "ログイン", "ログイン", request);
		comment = "A002" + "ログイン" + "ログイン";
		logger.info(secondBizMonitor.loadSecondBizAppInfo(
				null, 
				loggerUserInfo == null ? null : loggerUserInfo.accountId(), 
				loggerUserInfo == null ? null : loggerUserInfo.id(),
				comment));

		// success -> <forward name="Top_page_store" path="/store.do?mode=XREF"/>
		// -> C003Action.java
		Result<LoginResponseInfo> c003Return = this.loginStoreXref(body, request, response, loggerUserInfo);

		this.setJwtCookie(body.getUsername(), loginResponseDto.getAnkAccountId(), jwtUiPwd, response);
		secondBizMonitor.loadSecondBizAccessInfo(
				ipAddress, null, loginResponseDto.getAnkAccountId(), loggerUserInfo == null ? null : loggerUserInfo.id(), null, 
				"A001", "ログイン", "A001のloginの終了");
		// 正常に遷移
		return ResponseEntity.ok(Result.success(new LoginResponseInfo(c003Return.getData().getNextPage(), null, loginResponseDto)));
	}
	
	/*
	 * JWT Tokenを生成して、レスポンスにCookieを設定
	 */
	private void setJwtCookie(String username, String accountId, String jwtUiPwd, HttpServletResponse response) {
		String jti = UUID.randomUUID().toString();
		String csrf = UUID.randomUUID().toString();
		String accessToken = jwtUtil.generateAccessToken(username, accountId, jwtUiPwd, jti, csrf, null);
		String refreshToken = jwtUtil.generateRefreshToken(username, accountId, jwtUiPwd, jti);
		response.addHeader("Set-Cookie", jwtCookieService.createAccessToken(accessToken).toString());
		response.addHeader("Set-Cookie", jwtCookieService.createRefreshToken(refreshToken).toString());
	}
	
	/*
	 * mode=XREF OR REF場合の処理
	 */
	private Result<LoginResponseInfo> loginStoreXref(
			LoginRequestDto body,
			HttpServletRequest request,
			HttpServletResponse response,
			LoggerUserInfo loggerUserInfo) throws Exception {

		String comment = null;
		//request.getSession().setAttribute("page", "");
		body.setPage("");

		// ユーザ情報を取得する
		// サプライヤ本社コード/サプライヤ営業所コード（ログインユーザに対するデータ）
		String ankSplHonhanCdInSessLogin = loginResponseDto.getUserAnksplhonhancd();
		String ankSplBuegyCdInSessLogin = loginResponseDto.getUserAnksplbuegycd();
		String ankSplHonhanCdInSess = loginResponseDto.getAnkSplhonhancd();
		String ankSplBuegyCdInSess = loginResponseDto.getAnkSplbuegycd();
		// ログインのアカウントID
		String ankAccountId = loginResponseDto.getAnkAccountId();
		// 参照範囲区分
		String ankRange = loginResponseDto.getAnkRange();
		// 申込情報CSVダウンロード
		String mousikomiCsv = loginResponseDto.getAnkCanDlCsvMousikomisy();
		// 契約情報CSVダウンロード
		String keiyakuCsv = loginResponseDto.getAnkCanDlCsvsHiharaisyo();
		// 支払情報CSVダウンロード
		String paymentCsv = loginResponseDto.getAnkCanDlCsvPaymentplan();
		// モバイル環境の場合判定
		String userAgent = request.getHeader("User-Agent");
		// CSVダウンロードモバイル利用区分
		String mobileCsvDl = loginResponseDto.getAnkMobileCsvdl();
		// 社外
		String tokenKey = ankAccountId;
		// 社内
		if (StringUtil.isEmpty(tokenKey)) {
			tokenKey = ankSplHonhanCdInSess + ankSplBuegyCdInSess;
		}

		//if(request.getSession().getAttribute("digitalContractUpdateAplno") != null) {
		if(loginResponseDto.getDigitalContractUpdateAplno() != null) {
			//acctForm.setAplNo((String)request.getSession().getAttribute("digitalContractUpdateAplno"));
			loginResponseDto.setAplNo(loginResponseDto.getDigitalContractUpdateAplno());
		}
		// 様式フラグ
		//request.getSession().setAttribute("YOSHIKIFLG", checkYoshiki(ankSplHonhanCdInSess, ankSplBuegyCdInSess, request));
		loginResponseDto.setYoshikiFlg(checkYoshiki(ankSplHonhanCdInSess, ankSplBuegyCdInSess, request));

		//String canUseToriaduKkai = (String) request.getSession().getAttribute("canUseToriaduKkai");
		String canUseToriaduKkai = loginResponseDto.getCanUseToriadukkai();
		
		A002Dto sedA002StoreVO = new A002Dto();
		
		//boolean isRELOGIN = false;
		
		// 利用無しとなる
		String tokenId = AjaxTokenCheck.getTokenId(tokenKey);
		loginResponseDto.setAjaxTokenId(tokenId);
		//取得したtokenをsessionにセットする
		//request.getSession().setAttribute(SystemConstant.AJAX_TOKEN_ID, tokenId);
		
		//日本GEからの案内情報を取得する
		//GuideInfoDto guideInfoVO = secondService.getGuideInfo(ankSplHonhanCdInSess, ankSplBuegyCdInSess);
		// 画面の案内情報をセットする
		// A001Controller.login()で設定済みなので、Skip
		//request.getSession().setAttribute(SystemConstant.GUIDE_INFO_MESSAGE, guideInfoVO.getFormatMessage());
		//request.getSession().setAttribute(SystemConstant.GUIDE_INFO_PHOTO, guideInfoVO.getPhotoFilePath());
		//request.getSession().setAttribute(SystemConstant.GUIDE_INFO_HYOUJIFLG, guideInfoVO.getHyujiFlg());
		
		//String alert = "";
		//if (request.getSession().getAttribute("ALERT") != null) {
			//alert = (String)request.getSession().getAttribute("ALERT");
			//request.getSession().setAttribute("ALERT", "");
		//}
		if (!"REP".equals(body.getMode()) && !"REP2".equals(body.getMode())) {
			// ストアコードにユーザIDをなる。
			sedA002StoreVO.setAnksplhonhancd(ankSplHonhanCdInSessLogin);
			sedA002StoreVO.setAnksplbuegycd(ankSplBuegyCdInSessLogin);
			//if ("1".equals(request.getSession().getAttribute("RELOGIN"))) {
			//	isRELOGIN = true;
			//	request.getSession().removeAttribute("RELOGIN");
			//}			
		}
		
		// dbUnable2が存在しない
		//if ("NG".equals(acctForm.getMode())) {
		//	return mapping.findForward("dbUnable2");
		//}
		
		if ("REF".equals(body.getMode())) {
			// 参照範囲区分は「00：グループ内全て」以外の場合、このチェックを行う
			if (!StringUtil.equals(ankRange, SystemConstant.ANKRANGE_GROUP)) {
				StoreCodeDto storeCodeDto = (StoreCodeDto)storeCodeCheckService.getStoreCodeCount(
						ankSplHonhanCdInSess, 
						ankSplBuegyCdInSess, 
						body.getAnkSplhonhancd(), 
						body.getAnkSplbuegycd());
				// 2019/01/29 mod by cuihe for Olympia アカウント体系変更 end
				if(storeCodeDto.getStoreCount() == 0) {
					//return mapping.findForward("failure");
					return Result.businessMessage(new LoginResponseInfo("failure", null, loginResponseDto));
				}
			}
			A002Dto sedA002VO = new A002Dto();
			// ストア選択場合
			sedA002VO.setAnkAccountId(ankAccountId);
			sedA002VO = a002Service.getSearchA002VO(sedA002VO);
			//sedA002StoreVO.setAnksplhonhancd(acctForm.getAnksplhonhancd());
			//sedA002StoreVO.setAnksplbuegycd(acctForm.getAnksplbuegycd());
			sedA002StoreVO.setAnksplhonhancd(body.getAnkSplhonhancd());
			sedA002StoreVO.setAnksplbuegycd(body.getAnkSplbuegycd());
			sedA002StoreVO = a002Service.getSearchStoreA002VO(sedA002StoreVO);
// A001Controller.login()で設定済みなので、Skip
//			// サプライヤグループコード（ログイン時）（C003選択時）
//			request.getSession().setAttribute("ANKSPLGRPCD", sedA002VO.getAnksplgrpcd());
//			// サプライヤグループ名（ログイン時）（C003選択時）
//			request.getSession().setAttribute("ANKSPLGRPNM", sedA002VO.getAnksplgrpnm());
//			// サプライヤ本社コード
//			request.getSession().setAttribute("ANKSPLHONHANCD", sedA002StoreVO.getAnksplhonhancd());
//			// サプライヤ営業所コード （ログイン時）（C003選択時）
//			request.getSession().setAttribute("ANKSPLBUEGYCD", sedA002StoreVO.getAnksplbuegycd());
//			// サプライヤ漢字名 （ログイン時）（C003選択時）
//			request.getSession().setAttribute("KNJSTRNAMN", sedA002StoreVO.getKnjStrNamN());
//			//電子契約書利用区分（C003選択時）
//			request.getSession().setAttribute("DIGITALCONTRACTFLAG", sedA002StoreVO.getDigitalContractFlag());
//
//			List<String> secomSplcdList = a006Service.getSecomOrderSplCode("SECOM_ORDER");
//			//itoシステムにのセコムサプライヤ場合：電子注文利用可
//			if (secomSplcdList.contains((sedA002StoreVO.getAnksplhonhancd()))) {
//				request.getSession().setAttribute("DIGITALORDERFLAG", "01");
//			}else {
//				request.getSession().setAttribute("DIGITALORDERFLAG", sedA002StoreVO.getDigitalOrderFlag());
//			}
			
			
			// 様式フラグ
			//request.getSession().setAttribute("YOSHIKIFLG", checkYoshiki(sedA002StoreVO.getAnksplhonhancd(), sedA002StoreVO.getAnksplbuegycd(), request));
			loginResponseDto.setYoshikiFlg(checkYoshiki(sedA002StoreVO.getAnksplhonhancd(), sedA002StoreVO.getAnksplbuegycd(), request));
			
			// 取引区分
			if (sedA002StoreVO.getAnkHikiuke() == null) {
				sedA002StoreVO.setAnkHikiuke("");
			}
			//request.getSession().setAttribute("ankHikiuke", sedA002StoreVO.getAnkHikiuke());
			loginResponseDto.setAnkHikiuke(sedA002StoreVO.getAnkHikiuke());
			if(!StringUtil.isBlank(sedA002StoreVO.getAnkHikiuke()) && "9".equals(sedA002StoreVO.getAnkHikiuke())){
				// ＷＥＢ申込利用
				sedA002VO.setAnkCanUseWebmousikom("0");
				// 申込内容一覧照会
				sedA002VO.setAnkCanUseMousikomisy("0");
			} else {
				// login user所属ストアの利用区分
				//String secondRkbnByLogin = request.getSession().getAttribute("SecondRKbn").toString();
				String secondRkbnByLogin = body.getSecondRKbn();
				if ("1".equals(secondRkbnByLogin)) {
					sedA002VO.setAnkCanUseWebmousikom("0");
				// SECOND利用区分　”２”又は”３”、４、５、６　・・・・　SECONDの利用は可　（WEB申込みのリンクあり）　WEB申込み可
				} else if (SystemConstant.ANKSECONDRKBN_2.equals(secondRkbnByLogin) 
						|| SystemConstant.ANKSECONDRKBN_3.equals(secondRkbnByLogin)
						|| SystemConstant.ANKSECONDRKBN_4.equals(secondRkbnByLogin)
						|| SystemConstant.ANKSECONDRKBN_5.equals(secondRkbnByLogin)
						|| SystemConstant.ANKSECONDRKBN_6.equals(secondRkbnByLogin)) {
					if ("0".equals(sedA002VO.getAnkCanUseWebmousikom())) {
						sedA002VO.setAnkCanUseWebmousikom("2");
					} else {
						sedA002VO.setAnkCanUseWebmousikom(sedA002VO.getAnkCanUseWebmousikom());
					}
					//営業支援のDashBoard表示用設定
					if (SystemConstant.ANKSECONDRKBN_3.equals(secondRkbnByLogin) 
							|| SystemConstant.ANKSECONDRKBN_5.equals(secondRkbnByLogin)) {
						//満了のみ
						sedA002VO.setDashboardOutputFlag("1");
					} else if (SystemConstant.ANKSECONDRKBN_2.equals(secondRkbnByLogin)
							|| SystemConstant.ANKSECONDRKBN_4.equals(secondRkbnByLogin)
							|| SystemConstant.ANKSECONDRKBN_6.equals(secondRkbnByLogin)) {
						//すべて
						sedA002VO.setDashboardOutputFlag("2");
					}
				}
			}
			this.setLoginResponseDtoRole(sedA002VO);
			body.setMode("");
			//String stoFlag = request.getParameter("stoFlg");

			//本店集計の権限フラグ
			String displayFlg = request.getParameter("displayFlg");
			//request.getSession().setAttribute("displayFlg", displayFlg);
			loginResponseDto.setDisplayFlg(displayFlg);
			//logCommandService.updateLog("C003", "ストア選択", "ストアコード", request);
			comment = "C003" + "ストア選択" + "ストアコード";
			logger.info(secondBizMonitor.loadSecondBizAppInfo(
					null, 
					loggerUserInfo == null ? null : loggerUserInfo.accountId(), 
					loggerUserInfo == null ? null : loggerUserInfo.id(),
					comment));

			// second+
			// GUP form display flag
			// login user所属ストアの利用区分
			//String rkbn = request.getSession().getAttribute("SecondRKbn").toString();
			String rkbn = body.getSecondRKbn();
			// 満了予定契約Serviceの宣言
			//EOTGridListService eotGridListService = (EOTGridListService) getService("EOTGRIDLIST_SERVICE", request);
			//logger.info("------GUP dispplay-------");
			//logger.info("store code: " + sedA002StoreVO.getAnkStrCd());
			//logger.info("store GUP FLAG: " + sedA002StoreVO.getGupStoreFlg());
			//logger.info("second KBN IN 3-6: " + rkbn);
			
			comment = "------GUP dispplay-------";
			logger.info(secondBizMonitor.loadSecondBizAppInfo(null, loggerUserInfo == null ? null : loggerUserInfo.accountId(), loggerUserInfo == null ? null : loggerUserInfo.id(),comment));
			comment = "store code: " + sedA002StoreVO.getAnkStrCd();
			logger.info(secondBizMonitor.loadSecondBizAppInfo(null, loggerUserInfo == null ? null : loggerUserInfo.accountId(), loggerUserInfo == null ? null : loggerUserInfo.id(),comment));
			comment = "store GUP FLAG: " + sedA002StoreVO.getGupStoreFlg();
			logger.info(secondBizMonitor.loadSecondBizAppInfo(null, loggerUserInfo == null ? null : loggerUserInfo.accountId(), loggerUserInfo == null ? null : loggerUserInfo.id(),comment));
			comment = "second KBN IN 3-6: " + rkbn;
			logger.info(secondBizMonitor.loadSecondBizAppInfo(null, loggerUserInfo == null ? null : loggerUserInfo.accountId(), loggerUserInfo == null ? null : loggerUserInfo.id(),comment));
			if ("1".equals(sedA002StoreVO.getGupStoreFlg())) {
				List<EOTGridKeiyakuListDto> eotGridList = eotGridListService.getEotGridList(
						sedA002StoreVO.getAnksplhonhancd(), sedA002StoreVO.getAnksplbuegycd(), "GUP");
				//logger.info("data count: " +( eotGridList == null ? 0 : eotGridList.size()));
				comment = "data count: " +( eotGridList == null ? 0 : eotGridList.size());
				logger.info(secondBizMonitor.loadSecondBizAppInfo(null, loggerUserInfo == null ? null : loggerUserInfo.accountId(), loggerUserInfo == null ? null : loggerUserInfo.id(),comment));
				if ((SystemConstant.ANKSECONDRKBN_2.equals(rkbn) 
						|| SystemConstant.ANKSECONDRKBN_3.equals(rkbn)
						|| SystemConstant.ANKSECONDRKBN_4.equals(rkbn) 
						|| SystemConstant.ANKSECONDRKBN_5.equals(rkbn)
						|| SystemConstant.ANKSECONDRKBN_6.equals(rkbn))
						&& (eotGridList != null && eotGridList.size() > 0)) {
					//request.getSession().setAttribute("GUPData", eotGridList);
					//request.getSession().setAttribute("ManryoLinkDisplayFlg", "1");
					loginResponseDto.setGupData(eotGridList);
					loginResponseDto.setManryoLinkDisplayFlg("1");
				} else {
					//request.getSession().removeAttribute("GUPData");
					//request.getSession().setAttribute("ManryoLinkDisplayFlg", "0");
					loginResponseDto.setGupData(null);
					loginResponseDto.setManryoLinkDisplayFlg("0");
				}
			} else {
				//request.getSession().removeAttribute("GUPData");
				//request.getSession().setAttribute("ManryoLinkDisplayFlg", "0");
				loginResponseDto.setGupData(null);
				loginResponseDto.setManryoLinkDisplayFlg("0");
			}
			//request.getSession().setAttribute("gupDisplayFlg", "0");
			loginResponseDto.setGupDisplayFlg("0");
			if (fxOrderChk(request, ankSplHonhanCdInSess, sedA002VO.getAnkOrderFlag())) {
				//return mapping.findForward("fxScMenu"); 
				// 注文書処理
				return Result.success(new LoginResponseInfo("A035", null, loginResponseDto));
			}
			//if("1".equals(request.getSession().getAttribute("login_is_email"))){
			if("1".equals(body.getLoginIsEmail())) {
				//支店count取得
				String cnt = a002Service.getStoreCntByHontenCd(sedA002VO);
				if(Integer.parseInt(cnt)>0){
					//request.getSession().setAttribute("canBusyoUpdate", "1");
					loginResponseDto.setCanBusyoUpdate("1");
				} else {
					//request.getSession().setAttribute("canBusyoUpdate", "0");
					loginResponseDto.setCanBusyoUpdate("0");
				}
			} else {
				//request.getSession().setAttribute("canBusyoUpdate", "0");
				loginResponseDto.setCanBusyoUpdate("0");
			}
			if(StringUtil.isBlank(body.getAplNo())) {
				//return mapping.findForward("Top_page_store"); 
				// ホーム
				return Result.success(new LoginResponseInfo("Top_page_store", null, loginResponseDto));
			} else {
				body.setAplNo("");
				return getForward("Top_page_store", body, loggerUserInfo); 
			}
		}

		// 以下は社外初期処理
		//request.setAttribute("ALERT",alert);
		//loginResponseDto.setAlert(alert);
		
// A001Controller.login()で設定済みなので、Skip
		// テーブル名前のリスト
//		List<String> tableNameList = new ArrayList<String>();
//		tableNameList.add(SystemConstant.TB_STOREMASTER);
//		int tableFlag = secondService.IsDBEnale(tableNameList);		
//		if (tableFlag == 0){
//			// テーブル利用不可能能の場合
//			return mapping.findForward("dbUnable");
//		}
		
		A002Dto a002VONew = new A002Dto();
		a002VONew.setAnkAccountId(ankAccountId);
		a002VONew = a002Service.getSearchA002VO(a002VONew);
		String ankOrderFlag = a002VONew.getAnkOrderFlag();
		
		// ストアコードを取得する
		List<A002Dto> sedA002StoreVOList = null;

		// 自店選択可能フラグを取得
		String selfChooseFlg = "0";
		//if(!StringUtil.isBlank(request.getSession().getAttribute("selfChooseFlg"))){
		if(!StringUtil.isBlank(body.getSelfChooseFlg())) {
			//selfChooseFlg = (String) request.getSession().getAttribute("selfChooseFlg");
			selfChooseFlg = body.getSelfChooseFlg();
		}
		
		// アカウント異動フラグを取得
		String loginFromA022 = "0";
		//if(!StringUtil.isBlank(request.getSession().getAttribute("loginFromA022"))){
		if(!StringUtil.isBlank(body.getLoginFromA022())) {
			//loginFromA022 = (String) request.getSession().getAttribute("loginFromA022");
			loginFromA022 = body.getLoginFromA022();
		}
		// S+ストアのフラグは取得する。
		String ankAcars = "0";
		//if(!StringUtil.isBlank(request.getSession().getAttribute("ankAcars"))){
		if(!StringUtil.isBlank(body.getAnkAcars())) {
			//ankAcars = (String) request.getSession().getAttribute("ankAcars");
			ankAcars = body.getAnkAcars();
		}
		// 参照範囲区分は「00：グループ内全て」の場合
		if (StringUtil.equals(ankRange, SystemConstant.ANKRANGE_GROUP)) {
			sedA002StoreVOList = c003Service.selDispInfoByGroup(a002VONew);
			// 取得したグループ情報1件以上が存在する場合、
			//   1 取扱店選択画面を表示する。
			//   2 「グループ集計へ」ボタンを表示する。
			//   3 MOBILE環境のCSVダウンロード可否設定
			// 以外の場合、
			//   1 storeFlg　<-　　0
			//   2 isRELOGIN＝TRUEの場合、ホーム画面へ遷移する。(ユーザID=11桁のケースがありませんため、isRELOGIN=TRUEできない)
			//   3 FX注文書チェック処理を行う。
			//   4 ホーム画面へ遷移する
			if (sedA002StoreVOList != null && sedA002StoreVOList.size() > 1) {
				if (c003Service.isCsvValidOnMobileByGroup(ankAccountId)) {
					//request.setAttribute("isMobileCsvEnable", "yes");
					loginResponseDto.setIsMobileCsvEnable("yes");
				}
				if (StringUtil.containsIgnoreCase(userAgent, "ipad")) {
					if (StringUtil.equals(mobileCsvDl, "0")) {
						//request.getSession().setAttribute("groupBtnShow", "0");
						loginResponseDto.setGroupBtnShow("0");
					} else {
						if (StringUtil.equals(mousikomiCsv, "1")
								|| StringUtil.equals(keiyakuCsv, "1")
								|| StringUtil.equals(paymentCsv, "1")) {
							//request.getSession().setAttribute("groupBtnShow", "yes");
							loginResponseDto.setGroupBtnShow("yes");
						} else {
							//request.getSession().setAttribute("groupBtnShow", "0"); // 既存JSPに0は非表示
							loginResponseDto.setGroupBtnShow("0");
						}
					}	
				} else {
					if (StringUtil.equals(mousikomiCsv, "1")
							|| StringUtil.equals(keiyakuCsv, "1")
							|| StringUtil.equals(paymentCsv, "1")) {
						//request.getSession().setAttribute("groupBtnShow", "yes");
						loginResponseDto.setGroupBtnShow("yes");
					} else {
						//request.getSession().setAttribute("groupBtnShow", "0"); // 既存JSPに0は非表示
						loginResponseDto.setGroupBtnShow("0");
					}
				}
			} else {
				//request.getSession().setAttribute("storeFlg", "0");
				loginResponseDto.setStoreFlg("0");
				if (fxOrderChk(request, ankSplHonhanCdInSess, ankOrderFlag)) {
					//return mapping.findForward("fxScMenu"); 
					// 注文書処理
					return Result.success(new LoginResponseInfo("A035", null, loginResponseDto));
					
				} else {
					if(StringUtil.isBlank(body.getAplNo())) {
						//return mapping.findForward("Top_page_store"); 
						// ホーム
						return Result.success(new LoginResponseInfo("Top_page_store", null, loginResponseDto));
					} else {
						body.setAplNo("");
						return getForward("Top_page_store", body, loggerUserInfo); 
					}
				}
			}

		// 参照範囲区分は「01：本社範囲内全て」の場合
		} else if (StringUtil.equals(ankRange, SystemConstant.ANKRANGE_HONSYA)) {
			sedA002StoreVOList = c003Service.getSerachList(a002VONew);
			// 取得したグループ情報1件以上が存在する場合、
			//   1 取扱店選択画面を表示する。
			//   2 「グループ集計へ」ボタンを表示する。
			// 以外の場合、
			//   1 storeFlg　<-　　0
			//   2 isRELOGIN＝TRUEの場合、ホーム画面へ遷移する。(ユーザID=11桁のケースがありませんため、isRELOGIN=TRUEできない)
			//   3 FX注文書チェック処理を行う。
			//   4 ホーム画面へ遷移する
			if (sedA002StoreVOList != null && sedA002StoreVOList.size() > 1) {
				if (StringUtil.containsIgnoreCase(userAgent, "ipad")) {
					if (StringUtil.equals(mobileCsvDl, "0")) {
						//request.getSession().setAttribute("hontenBtnShow", "0");
						loginResponseDto.setHontenBtnShow("0");
					} else {
						if (StringUtil.equals(mousikomiCsv, "1")
								|| StringUtil.equals(keiyakuCsv, "1")
								|| StringUtil.equals(paymentCsv, "1")) {
							//request.getSession().setAttribute("hontenBtnShow", "yes");
							loginResponseDto.setHontenBtnShow("yes");
						} else {
							//request.getSession().setAttribute("hontenBtnShow", "0"); // 既存JSPに0は非表示
							loginResponseDto.setHontenBtnShow("0");
						}
					}	
				} else {
					if (StringUtil.equals(mousikomiCsv, "1")
							|| StringUtil.equals(keiyakuCsv, "1")
							|| StringUtil.equals(paymentCsv, "1")) {
						//request.getSession().setAttribute("hontenBtnShow", "yes");
						loginResponseDto.setHontenBtnShow("yes");
					} else {
						//request.getSession().setAttribute("hontenBtnShow", "0"); // 既存JSPに0は非表示
						loginResponseDto.setHontenBtnShow("0");
					}
				}
			} else {
				//request.getSession().setAttribute("storeFlg", "0");
				loginResponseDto.setStoreFlg("0");
				if (fxOrderChk(request, ankSplHonhanCdInSess, ankOrderFlag)) {
					//return mapping.findForward("fxScMenu"); 
					// 注文書処理
					return Result.success(new LoginResponseInfo("A035", null, loginResponseDto));
				} else {
					if(StringUtil.isBlank(body.getAplNo())) {
						//return mapping.findForward("Top_page_store"); 
						// ホーム
						return Result.success(new LoginResponseInfo("Top_page_store", null, loginResponseDto));
					} else {
						body.setAplNo("");
						return getForward("Top_page_store", body, loggerUserInfo); 
					}
				}
			}

		// 上記範囲以外場合は「02：営業所範囲内全て」にとする
		} else {
			// S+ストアのフラグ＝’1’の場合（※メールアカウント）
			// S+ストア & 子取扱店参照権限が有り & (ログイン可能の管轄中ストアは有り or (自店は選択可能 & 非アカウント異動) )
			//  1 取扱店情報を取得する
			//    1.1 取得した子店情報1件以上が存在するの場合、
			//      セッション.自店選択フラグ　　<-　　1
			//      取扱店選択画面を表示する。
			//    1.2 以外の場合、
			//      1 storeFlg　<-　　0
			//      2 isRELOGIN＝TRUEの場合、ホーム画面へ遷移する。(ユーザID=11桁のケースがありませんため、isRELOGIN=TRUEできない)
			//      3 FX注文書チェック処理を行う。
			//      4 自店選択フラグ　＝　1　かつ　アカウント異動フラグ　＝　0の場合は取扱店選択画面を表示する、以外はホーム画面へ遷移する。
			// S+ストアのフラグ！＝’1’の場合
			//   1 storeFlg　<-　　0
			//   2 isRELOGIN＝TRUEの場合、ホーム画面へ遷移する。(ユーザID=11桁のケースがありませんため、isRELOGIN=TRUEできない)
			//   3 FX注文書チェック処理を行う。
			//   4 ホーム画面へ遷移する
			if (StringUtil.equals(ankAcars, "1") && "1".equals(canUseToriaduKkai)) {
				sedA002StoreVO.setAnkAccountId(ankAccountId);
				sedA002StoreVOList = c003Service.getSerachListFromUn1m062(sedA002StoreVO); // reqeustから
				if ((sedA002StoreVOList != null && sedA002StoreVOList.size() > 1)
						|| ("1".equals(selfChooseFlg) && "0".equals(loginFromA022))) {
					//request.getSession().setAttribute("selfChooseFlg", "1");
					loginResponseDto.setSelfChooseFlg("1");
				} else {
					//request.getSession().setAttribute("storeFlg", "0");
					loginResponseDto.setStoreFlg("0");
					if (fxOrderChk(request, ankSplHonhanCdInSess, ankOrderFlag)) {
						//return mapping.findForward("fxScMenu"); 
						// 注文書処理
						return Result.success(new LoginResponseInfo("A035", null, loginResponseDto));
					} else {
						if(StringUtil.isBlank(body.getAplNo())) {
							//return mapping.findForward("Top_page_store"); // ホーム
							return Result.success(new LoginResponseInfo("Top_page_store", null, loginResponseDto));
						} else {
							body.setAplNo("");
							return getForward("Top_page_store", body, loggerUserInfo); 
						}
					}
				}
			} else {
				//request.getSession().setAttribute("storeFlg", "0");
				loginResponseDto.setStoreFlg("0");
				if (fxOrderChk(request, ankSplHonhanCdInSess, ankOrderFlag)) {
					//return mapping.findForward("fxScMenu"); 
					// 注文書処理
					return Result.success(new LoginResponseInfo("A035", null, loginResponseDto));
				} else {
					if(StringUtil.isBlank(body.getAplNo())) {
						//return mapping.findForward("Top_page_store"); 
						// ホーム
						return Result.success(new LoginResponseInfo("Top_page_store", null, loginResponseDto));
					} else {
						body.setAplNo("");
						return getForward("Top_page_store", body, loggerUserInfo); 
					}
				}
			}
		}
		// 画面の表示データを再設定
		for (int i = 0; i < sedA002StoreVOList.size(); i++) {
			A002Dto perVo = (A002Dto) sedA002StoreVOList.get(i);
			String dispCd = perVo.getAnksplhonhancd() + "-" + perVo.getAnksplbuegycd();
			if (!StringUtil.isEmpty(perVo.getAnkStrCd())) {
				dispCd += " (" + perVo.getAnkStrCd() + ")"; 
			}
			perVo.setDispsplcode(dispCd);
		}
		if("NUM".equals(body.getMode())||"NEX".equals(body.getMode())||"PRE".equals(body.getMode())) {
			body.setPageCountNum(request.getParameter("pageCountNum"));
			EnvPropertyUtil env = EnvPropertyUtil.getInstance();
			body.setPageSize(String.valueOf(env.getPropertyInt("500_PAGE_MAX_ROW")));
		} else {
			PagedListHolder<A002Dto> itemList = new PagedListHolder<A002Dto>(sedA002StoreVOList);
			body.setPageList(itemList);
			EnvPropertyUtil env = EnvPropertyUtil.getInstance();
			if (body.getMaxRows() == 0) {
				body.setMaxRows(env.getPropertyInt("500_PAGE_MAX_ROW"));
			}
			body.setPageSize(String.valueOf(env.getPropertyInt("500_PAGE_MAX_ROW")));
			body.setMinPageNum("1");
			body.setPageCountNum("1");
			if (sedA002StoreVOList.size() % env.getPropertyInt("500_PAGE_MAX_ROW") == 0) {
				body.setMaxPageCount(String.valueOf(sedA002StoreVOList.size() / env.getPropertyInt("500_PAGE_MAX_ROW")));
			} else {
				body.setMaxPageCount(String.valueOf(sedA002StoreVOList.size() / env.getPropertyInt("500_PAGE_MAX_ROW") + 1));
			}
			if (Integer.valueOf(body.getPagesCount()) <=5) {
				body.setMaxPageNum(String.valueOf(Integer.valueOf(body.getPagesCount()) + 1));
			} else {
				body.setMaxPageNum("6");
			}
		}
		//request.getSession().setAttribute("storeFlg", "1");
		loginResponseDto.setStoreFlg("1");
		// 自店を選択される場合、画面右上の「取扱店選択」ボタンは不表示（storeFlg=0）に設定
		if(sedA002StoreVOList != null && sedA002StoreVOList.size() == 1 && "1".equals(selfChooseFlg)){
			//request.getSession().setAttribute("storeFlg", "0");
			loginResponseDto.setStoreFlg("0");
			//request.getSession().removeAttribute("selfChooseFlg");
			loginResponseDto.setSelfChooseFlg(null);
		}
		
		// reloginのパータンがなくなった
		//if (isRELOGIN == true) {
		//	return mapping.findForward("relogin");
		//}
		
		//FROMの整理番号!=NULLとストアリスト内の整理番号に対応するストアがあり場合、自動遷移。上記以外の場合、既存のロジック。
		if (!StringUtil.isBlank(body.getAplNo())) {
			//Map<String, String> aplParam =(Map<String, String>)request.getSession().getAttribute("digitalContractUpdateParam");
			Map<String, String> aplParam = body.getDigitalContractUpdateParam();
			if(sedA002StoreVOList != null && sedA002StoreVOList.size() > 1 ) {
				for (Object object : sedA002StoreVOList) {
					A002Dto sedA002 = (A002Dto)object;
					if(sedA002 != null) {
						if (!StringUtil.isBlank(aplParam.get("aplNo"))) {
							if (StringUtil.equals(sedA002.getAnksplhonhancd(),aplParam.get("ANKSPLHONHANCD")) && 
									StringUtil.equals(sedA002.getAnksplbuegycd(),aplParam.get("ANKSPLBUEGYCD"))) {
								//return new ActionForward("store.do?mode=REF&anksplhonhancd="+sedA002.getAnksplhonhancd()+"&anksplbuegycd="+sedA002.getAnksplbuegycd());
								body.setMode("REF");
								// TODO 検証が必要
								// store.do?mode=REF&anksplhonhancd=サプライヤ本社コード&anksplbuegycd=サプライヤ営業所コード
								this.loginStoreXref(body, request, response, loggerUserInfo);
							}
						}
					}
				}
			}
		}

		//return mapping.findForward("store");
		return Result.success(new LoginResponseInfo("C003", null, loginResponseDto));
		
	}
	
	
	/**
	 * アカウントロック通知メールを送信する。
	 * 
	 * @param userInfoVo
	 * @param sendpasswordresetservice
	 * @param logService
	 * @throws Exception
	 */
	private void pwdFirstLockedSendmail(A002Dto userInfoVo, SendPasswordResetService sendpasswordresetservice,
			HttpServletRequest request, LoggerUserInfo loggerUserInfo) throws Exception {
		String comment = null;
		String pageurl = SystemConstantPropertyUtil.getInstance().getPropertyString(SystemConstant.SECOND_LOGIN_URL);

		SimpleDateFormat sysdate = new SimpleDateFormat("yyyyMMddHHmmss");
		String SystemTime = sysdate.format(new Date());

		String PasswordReseURL = "";
		PasswordReseURL += userInfoVo.getAnkAccountId();
		PasswordReseURL += SystemTime;
		//this.logger.debug("A002 PasswordReseURL暗号化前＞＞＞＞" + PasswordReseURL + "＞＞＞＞");
		comment = "A002 PasswordReseURL暗号化前＞＞＞＞" + PasswordReseURL + "＞＞＞＞";
		logger.debug(secondBizMonitor.loadSecondBizAppInfo(null, loggerUserInfo == null ? null : loggerUserInfo.accountId(), loggerUserInfo == null ? null : loggerUserInfo.id(),comment));
		PasswordReseURL = PwdUtil
				.ConvertToHash(userInfoVo.getAnkAccountId(), PasswordReseURL, SystemConstant.ALG_SHA256).trim();
		// URLの "+/="に"123"置換します
		if (PasswordReseURL.indexOf("+") != -1) {
			PasswordReseURL = PasswordReseURL.replace("+", "1");
		}
		if (PasswordReseURL.indexOf("/") != -1) {
			PasswordReseURL = PasswordReseURL.replace("/", "2");
		}
		if (PasswordReseURL.indexOf("=") != -1) {
			PasswordReseURL = PasswordReseURL.replace("=", "3");
		}
		//this.logger.debug("A002 PasswordReseURL暗号化後＞＞＞＞" + PasswordReseURL.trim() + "＞＞＞＞");
		comment = "A002 PasswordReseURL暗号化後＞＞＞＞" + PasswordReseURL.trim() + "＞＞＞＞";
		logger.debug(secondBizMonitor.loadSecondBizAppInfo(null, loggerUserInfo == null ? null : loggerUserInfo.accountId(), loggerUserInfo == null ? null : loggerUserInfo.id(),comment));
		String para_id = PwdUtil.encryptB64(PasswordReseURL.trim() + userInfoVo.getAnkAccountId());

		String para_m = "0";
		// Emailユーザーの場合
		if ("1".equals(userInfoVo.getAnkAcars())) {
			para_m = userInfoVo.getAnkEmail();
		}
		//logger.debug("A002 m=" + para_m);
		para_m = PwdUtil.encryptB64(para_m);
		//logger.debug("A002暗号化id=" + para_id);
		//logger.debug("A002暗号化m=" + para_m);
		para_id = PwdUtil.getEncoded(para_id);
		para_m = PwdUtil.getEncoded(para_m);
		//logger.debug("A002encoded id=" + para_id);
		//logger.debug("A002encoded m=" + para_m);
		comment = "A002 m=" + para_m;
		logger.debug(secondBizMonitor.loadSecondBizAppInfo(null, loggerUserInfo == null ? null : loggerUserInfo.accountId(), loggerUserInfo == null ? null : loggerUserInfo.id(),comment));
		comment = "A002暗号化id=" + para_id;
		logger.debug(secondBizMonitor.loadSecondBizAppInfo(null, loggerUserInfo == null ? null : loggerUserInfo.accountId(), loggerUserInfo == null ? null : loggerUserInfo.id(),comment));
		comment = "A002暗号化m=" + para_m;
		logger.debug(secondBizMonitor.loadSecondBizAppInfo(null, loggerUserInfo == null ? null : loggerUserInfo.accountId(), loggerUserInfo == null ? null : loggerUserInfo.id(),comment));
		comment = "A002encoded id=" + para_id;
		logger.debug(secondBizMonitor.loadSecondBizAppInfo(null, loggerUserInfo == null ? null : loggerUserInfo.accountId(), loggerUserInfo == null ? null : loggerUserInfo.id(),comment));
		comment = "A002encoded m=" + para_m;
		logger.debug(secondBizMonitor.loadSecondBizAppInfo(null, loggerUserInfo == null ? null : loggerUserInfo.accountId(), loggerUserInfo == null ? null : loggerUserInfo.id(),comment));
		Map<String, String> map = new HashMap<String, String>();
		map.put("pwdurl", pageurl + "PasswordReset.do?id=" + para_id + "&m=" + para_m);
		map.put("reseturl", pageurl + "SendPasswordResetL.do");

		// メールを送信成功、DBに送信日時を更新する。
		if (sendMail(userInfoVo.getAnkEmail(), MessageConstant.ML000021, map, "pwdFirstLocked.ftl")) {
			SendPasswordResetDto sendpasswordresetDto = new SendPasswordResetDto();
			sendpasswordresetDto.setSendEmailtime(SystemTime);
			sendpasswordresetDto.setAnkeMail(userInfoVo.getAnkEmail());
			sendpasswordresetDto.setAnkAccountId(userInfoVo.getAnkAccountId());
			// パスワード再設定依頼メール送信日時を更新
			sendpasswordresetservice.updateSendEmailTime(sendpasswordresetDto);
			// メールの送信履歴を登録する。
			this.pwdFirstLockedSendmailLog(userInfoVo, "A002", "PWD初めてロック", "メール宛先：" + userInfoVo.getAnkEmail(), request, "1");
		} else {
			// メールの送信履歴を登録する。
			this.pwdFirstLockedSendmailLog(userInfoVo, "A002", "PWD初めてロック",
					"メール宛先：" + userInfoVo.getAnkEmail() + ",送信失敗", request, "0");
		}
	}

	/**
	 * 送信ログをログファイルに出力。
	 * 
	 * @param userInfoVo   ユーザーの情報
	 * @param ankAppId     利用業務ＩＤ
	 * @param knjAppName   利用業務名称
	 * @param ankReserved1 コメント他
	 * @param logService
	 */
	private void pwdFirstLockedSendmailLog(
			A002Dto userInfoVo, String ankAppId, String knjAppName, String ankReserved1, HttpServletRequest request, String infoLogFlag) {
		LoggerUserInfo loggerUserInfo = loggerUserInfoProvider.getLoggerUserInfo();
		//String ipAddress = getIpAddress(request);
		//secondBizMonitor.loadSecondBizAccessInfo(
		//		ipAddress, null, loggerUserInfo == null ? null : loggerUserInfo.accountId(), loggerUserInfo == null ? null : loggerUserInfo.id(), null, 
		//		ankAppId, knjAppName, ankReserved1);
		if ("1".equals(infoLogFlag)) {
			logger.info(secondBizMonitor.loadSecondBizAppInfo(
					null, 
					loggerUserInfo == null ? null : loggerUserInfo.accountId(), 
							loggerUserInfo == null ? null : loggerUserInfo.id(),
									ankAppId + " " + knjAppName + " " + ankReserved1));
		} else {
			logger.error(secondBizMonitor.loadSecondBizAppInfo(
					null, 
					loggerUserInfo == null ? null : loggerUserInfo.accountId(), 
							loggerUserInfo == null ? null : loggerUserInfo.id(),
									ankAppId + " " + knjAppName + " " + ankReserved1));
		}
		
	}
	
	/**
	 * メニュー　サービス
	 */
	private void setLoginResponseDto(
			A002Dto sedA002VO, 
			A002Dto sedA002StoreVO,
			LoggerUserInfo loggerUserInfo) {
		
		//電子契約書利用区分
		//request.getSession().setAttribute("DIGITALCONTRACTFLAG", sedA002StoreVO.getDigitalContractFlag());
		loginResponseDto.setDigitalContractFlag(sedA002StoreVO.getDigitalContractFlag());
		//電子注文書利用区分
		//A006Service a006Service = (A006Service)getService("A006_SERVICE", request);
		List<String> secomSplcdList = a006Service.getSecomOrderSplCode("SECOM_ORDER");
		//itoシステムにのセコムサプライヤ場合：電子注文利用可
		if (secomSplcdList.contains((sedA002StoreVO.getAnksplhonhancd()))) {
			//request.getSession().setAttribute("DIGITALORDERFLAG", "01");
			loginResponseDto.setDigitalOrderFlag("01");
		}else {
			//request.getSession().setAttribute("DIGITALORDERFLAG", sedA002StoreVO.getDigitalOrderFlag());
			loginResponseDto.setDigitalOrderFlag(sedA002StoreVO.getDigitalOrderFlag());
		}
		//request.getSession().setAttribute("userId", userId);
		//loginResponseDto.setUserId(sedA002VO.getAnkUserId());
		
		// ユーザ名
		if (sedA002VO.getKnjUserName() == null) {
			sedA002VO.setKnjUserName("");
		}
		//request.getSession().setAttribute("UserName", StringUtil.trimAll(sedA002VO.getKnjUserName()));
		loginResponseDto.setUserName(StringUtil.trimAll(sedA002VO.getKnjUserName()));
		// ストアコード
		if (sedA002VO.getAnkStrCd() == null) {
			sedA002VO.setAnkStrCd("");
		}
		//request.getSession().setAttribute("StoreCode", sedA002StoreVO.getAnkStrCd());
		loginResponseDto.setStoreCode(sedA002StoreVO.getAnkStrCd());
		
		//ユーザ ストアコード
		//request.getSession().setAttribute("userStoreCode", sedA002StoreVO.getAnkStrCd());
		loginResponseDto.setUserStoreCode(sedA002StoreVO.getAnkStrCd());
		
		// ストア名称
		//request.getSession().setAttribute("StoreName", sedA002StoreVO.getKnjStrNamN());
		loginResponseDto.setStoreName(sedA002StoreVO.getKnjStrNamN());
		
		// メールアドレス
		if (sedA002VO.getAnkEmail() == null) {
			sedA002VO.setAnkEmail("");
		}		
		//request.getSession().setAttribute("UserEmail", sedA002VO.getAnkEmail());
		loginResponseDto.setUserEmail(sedA002VO.getAnkEmail());
		// メールアドレス２
		if (sedA002VO.getAnkEmailExtrA() == null) {
			sedA002VO.setAnkEmailExtrA("");
		}
		//request.getSession().setAttribute("UserEmail2", sedA002VO.getAnkEmailExtrA());
		loginResponseDto.setUserEmail2(sedA002VO.getAnkEmailExtrA());
		
		// ストア利用区分
		if (sedA002StoreVO.getAnkSecondRkbn() == null) {
			sedA002StoreVO.setAnkSecondRkbn("");
		}
		//request.getSession().setAttribute("SecondRKbn", sedA002StoreVO.getAnkSecondRkbn());
		loginResponseDto.setSecondrkbn(sedA002StoreVO.getAnkSecondRkbn());
		// 支払予定実績照会
		if (sedA002VO.getAnkCanUsePaymentPlan() == null) {
			sedA002VO.setAnkCanUsePaymentPlan("");
		}
		//request.getSession().setAttribute("CanUsePay", sedA002VO.getAnkCanUsePaymentPlan());
		loginResponseDto.setCanUsePay(sedA002VO.getAnkCanUsePaymentPlan());
		// 担当者一括メンテナンス
		if (sedA002VO.getAnkCanUseInchargeModify() == null) {
			sedA002VO.setAnkCanUseInchargeModify("");
		}
		//request.getSession().setAttribute("CanUseMdfy", sedA002VO.getAnkCanUseInchargeModify());
		loginResponseDto.setCanUseMdfy(sedA002VO.getAnkCanUseInchargeModify());
		// 契約内容照会
		if (sedA002VO.getAnkCanUseShiharaisyo() == null) {
			sedA002VO.setAnkCanUseShiharaisyo("");
		}
		//request.getSession().setAttribute("CanUseShiharai", sedA002VO.getAnkCanUseShiharaisyo());
		loginResponseDto.setCanUseShiharai(sedA002VO.getAnkCanUseShiharaisyo());
		// 申込内容一覧照会
		if (sedA002VO.getAnkCanUseMousikomisy() == null) {
			sedA002VO.setAnkCanUseMousikomisy("");
		}
		//request.getSession().setAttribute("CanUseMousikomi", sedA002VO.getAnkCanUseMousikomisy());
		loginResponseDto.setCanUseMousikomi(sedA002VO.getAnkCanUseMousikomisy());
		// ＷＥＢ申込利用
		if (sedA002VO.getAnkCanUseWebmousikom() == null) {
			sedA002VO.setAnkCanUseWebmousikom("");
		}
		//request.getSession().setAttribute("CanUseWebMousikomi", sedA002VO.getAnkCanUseWebmousikom());
		loginResponseDto.setCanUseWebmousikomi(sedA002VO.getAnkCanUseWebmousikom());
		// 起動メニュー制御（SanyoAgent)
		//request.getSession().setAttribute("SanyoAgent", "0");
		loginResponseDto.setSanyoAgent("0");
		// ストアレコード区分 初期情報画面で000ユーザは担当者名編集不可です。
		if (sedA002VO.getAnkStoreFlag() == null) {
			sedA002VO.setAnkStoreFlag("");
		}
		//request.getSession().setAttribute("ankStoreFlag", sedA002VO.getAnkStoreFlag());
		loginResponseDto.setAnkStoreFlag(sedA002VO.getAnkStoreFlag());
		// ストア区分
		if ("1".equals(sedA002VO.getAnkCanUseToriadukai())){
			//request.getSession().setAttribute("canUseToriaduKkai", "1");
			loginResponseDto.setCanUseToriadukkai("1");
		}else{
			//request.getSession().setAttribute("canUseToriaduKkai", "0");
			loginResponseDto.setCanUseToriadukkai("0");
		}
		// 特殊なユーザIDの判断
		//request.getSession().setAttribute("isSpecialUser", "0");
		loginResponseDto.setIsSpecialUser("0");
		// 社員判断		
		//request.getSession().setAttribute("isUser", "0");
		loginResponseDto.setIsUser("0");
		
		// 本店区分
		if (sedA002StoreVO.getAnkHontenCd() == null) {
			sedA002StoreVO.setAnkHontenCd("");
		}
		//本店コード
		if (sedA002StoreVO.getAnkHontenCd() == null || "".equals(sedA002StoreVO.getAnkHontenCd())) {
			//request.getSession().setAttribute("ankHontenCd", sedA002StoreVO.getAnkStrCd());
			loginResponseDto.setAnkhontencd(sedA002StoreVO.getAnkStrCd());
		} else {
			//request.getSession().setAttribute("ankHontenCd", sedA002StoreVO.getAnkHontenCd());
			loginResponseDto.setAnkhontencd(sedA002StoreVO.getAnkHontenCd());
		}
		if (StringUtil.equals(sedA002VO.getAnkmstrflg(), "1") && StringUtil.equals(sedA002VO.getAnkStoreFlag(), "1")) {
			//request.getSession().setAttribute("isHontenAgent", "1");
			loginResponseDto.setIsHontenagent("1");
		} else {
			//request.getSession().setAttribute("isHontenAgent", "0");
			loginResponseDto.setIsHontenagent("0");
		}
		//ログインの場合、データを取得した、CACHEへ保存する
		//SecondService secondService = (SecondService)getService("SECOND_SERVICE", request);
		secondService.getCacheDataFromDB(
				sedA002StoreVO.getAnksplhonhancd(), 
				sedA002StoreVO.getAnksplbuegycd(), 
				//String.valueOf(request.getSession().getAttribute("userId")));
				sedA002VO.getAnkUserId());
		// 法人格情報を取得した、CACHEへ保存する
		secondService.getCropCacheDataFromDB(
				sedA002StoreVO.getAnksplhonhancd(), 
				sedA002StoreVO.getAnksplbuegycd(), 
				//String.valueOf(request.getSession().getAttribute("userId")));
				sedA002VO.getAnkUserId());
		
		//ログインの場合、AJAXチェック用のtokenを取得する
		// 利用無しとなる
		String tokenId = AjaxTokenCheck.getTokenId(sedA002VO.getAnkUserId());
		loginResponseDto.setAjaxTokenId(tokenId);
		
		//取得したtokenをsessionにセットする
		//request.getSession().setAttribute(SystemConstant.AJAX_TOKEN_ID, tokenId);
		
		//日本GEからの案内情報を取得する
		GuideInfoDto guideInfoVO = secondService.getGuideInfo(
				sedA002StoreVO.getAnksplhonhancd(), 
				sedA002StoreVO.getAnksplbuegycd());
		
		//画面の案内情報をセットする
		//request.getSession().setAttribute(SystemConstant.GUIDE_INFO_MESSAGE, guideInfoVO.getFormatMessage());
		//request.getSession().setAttribute(SystemConstant.GUIDE_INFO_PHOTO, guideInfoVO.getPhotoFilePath());
		//request.getSession().setAttribute(SystemConstant.GUIDE_INFO_HYOUJIFLG, guideInfoVO.getHyujiFlg());
		loginResponseDto.setGuideInfoMessage(guideInfoVO.getFormatMessage());
		loginResponseDto.setGuideInfoPhoto(guideInfoVO.getPhotoFilePath());
		loginResponseDto.setGuideInfoHyoujiflg(guideInfoVO.getHyujiFlg());
		
		//取引区分
		//request.getSession().setAttribute("ankHikiuke", sedA002StoreVO.getAnkHikiuke());
		loginResponseDto.setAnkHikiuke(sedA002StoreVO.getAnkHikiuke());
		//SECONDサービスが稼働状態
		//request.getSession().setAttribute("ankStatusSecondStarted", sedA002VO.getAnkStatusSecondStarted());
		loginResponseDto.setAnkStatussecondstarted(sedA002VO.getAnkStatusSecondStarted());
		//営業支援のDashBoard表示
		//request.getSession().setAttribute("dashboardOutputFlag", sedA002VO.getDashboardOutputFlag());
		loginResponseDto.setDashboardOutputFlag(sedA002VO.getDashboardOutputFlag());
		//SECOND+フラグ
		//request.getSession().setAttribute("ankAcars", sedA002VO.getAnkAcars());
		loginResponseDto.setAnkAcars(sedA002VO.getAnkAcars());
		//ログインフラグ
		String mailPwd = "";
		try {
			// パスワード暗号化区分の通り、暗号化を行う
			// 1：既存暗号化ルール(userid + pwd)
			// 2:新暗号化ルール(accountid + pwd)
			if (StringUtil.equals(sedA002VO.getAnkPwdFlg(), "1")) {
				mailPwd = PwdUtil.ConvertToHash(sedA002VO.getAnkUserId(), sedA002VO.getAnkEmail(), SystemConstant.ALG_SHA256).trim();
			} else {
				mailPwd = PwdUtil.ConvertToHash(sedA002VO.getAnkAccountId(), sedA002VO.getAnkEmail(), SystemConstant.ALG_SHA256).trim();
			}
		} catch (UnsupportedEncodingException e) {
			e.printStackTrace();
		}
		if("1".equals(sedA002VO.getAnkAcars()) && mailPwd.equals(sedA002VO.getAnkUserPwd())){
			//request.getSession().setAttribute("ankUserPwdInitFlg", "1");
			loginResponseDto.setAnkUserPwdInitFlg("1");
		} else {
			//request.getSession().setAttribute("ankUserPwdInitFlg", "0");
			loginResponseDto.setAnkUserPwdInitFlg("0");
		}
		//request.getSession().setAttribute("ankAdminFlg", sedA002VO.getAnkAdminFlg());
		loginResponseDto.setAnkAdminflg(sedA002VO.getAnkAdminFlg());
		// GUP form display flag
		String rkbn = sedA002StoreVO.getAnkSecondRkbn() == null ? ""
				: sedA002StoreVO.getAnkSecondRkbn().trim();
		// 満了予定契約Serviceの宣言
		//EOTGridListService eotGridListService = (EOTGridListService) getService("EOTGRIDLIST_SERVICE", request);
		//logger.info("------GUP dispplay-------");
		//logger.info("store code: " + sedA002StoreVO.getAnkStrCd());
		//logger.info("user id: " + sedA002VO.getAnkUserId());
		//logger.info("store GUP FLAG: " + sedA002StoreVO.getGupStoreFlg());
		//logger.info("user GUP FLAG: " + sedA002VO.getAnkUserGupFlg());
		//logger.info("second KBN IN 3-6: " + rkbn);
		//logger.info("user AnkCanUseShiharaisyo FLAG: " + sedA002VO.getAnkCanUseShiharaisyo());
		String comment = null;
		comment = "------GUP dispplay-------";
		logger.info(secondBizMonitor.loadSecondBizAppInfo(null, loggerUserInfo == null ? null : loggerUserInfo.accountId(), loggerUserInfo == null ? null : loggerUserInfo.id(),comment));
		comment = "store code: " + sedA002StoreVO.getAnkStrCd();
		logger.info(secondBizMonitor.loadSecondBizAppInfo(null, loggerUserInfo == null ? null : loggerUserInfo.accountId(), loggerUserInfo == null ? null : loggerUserInfo.id(),comment));
		comment = "user id: " + sedA002VO.getAnkUserId();
		logger.info(secondBizMonitor.loadSecondBizAppInfo(null, loggerUserInfo == null ? null : loggerUserInfo.accountId(), loggerUserInfo == null ? null : loggerUserInfo.id(),comment));
		comment = "store GUP FLAG: " + sedA002StoreVO.getGupStoreFlg();
		logger.info(secondBizMonitor.loadSecondBizAppInfo(null, loggerUserInfo == null ? null : loggerUserInfo.accountId(), loggerUserInfo == null ? null : loggerUserInfo.id(),comment));
		comment = "user GUP FLAG: " + sedA002VO.getAnkUserGupFlg();
		logger.info(secondBizMonitor.loadSecondBizAppInfo(null, loggerUserInfo == null ? null : loggerUserInfo.accountId(), loggerUserInfo == null ? null : loggerUserInfo.id(),comment));
		comment = "second KBN IN 3-6: " + rkbn;
		logger.info(secondBizMonitor.loadSecondBizAppInfo(null, loggerUserInfo == null ? null : loggerUserInfo.accountId(), loggerUserInfo == null ? null : loggerUserInfo.id(),comment));
		comment = "user AnkCanUseShiharaisyo FLAG: " + sedA002VO.getAnkCanUseShiharaisyo();
		logger.info(secondBizMonitor.loadSecondBizAppInfo(null, loggerUserInfo == null ? null : loggerUserInfo.accountId(), loggerUserInfo == null ? null : loggerUserInfo.id(),comment));
		if ("1".equals(sedA002StoreVO.getGupStoreFlg())) {
			List<EOTGridKeiyakuListDto> eotGridList = eotGridListService.getEotGridList(
					sedA002StoreVO.getAnksplhonhancd(), 
					sedA002StoreVO.getAnksplbuegycd(), 
					"GUP");
			//logger.info("data count: " +( eotGridList == null ? 0 : eotGridList.size()));
			comment = "data count: " +( eotGridList == null ? 0 : eotGridList.size());
			logger.info(secondBizMonitor.loadSecondBizAppInfo(null, loggerUserInfo == null ? null : loggerUserInfo.accountId(), loggerUserInfo == null ? null : loggerUserInfo.id(),comment));
			if ((SystemConstant.ANKSECONDRKBN_2.equals(rkbn) 
					|| SystemConstant.ANKSECONDRKBN_3.equals(rkbn)
					|| SystemConstant.ANKSECONDRKBN_4.equals(rkbn) 
					|| SystemConstant.ANKSECONDRKBN_5.equals(rkbn)
					|| SystemConstant.ANKSECONDRKBN_6.equals(rkbn)) 
					&& "1".equals(sedA002VO.getAnkCanUseShiharaisyo())
					&& (eotGridList != null && eotGridList.size() > 0)) {
				//request.getSession().setAttribute("ManryoLinkDisplayFlg", "1");
				loginResponseDto.setManryoLinkDisplayFlg("1");
				if ("1".equals(sedA002VO.getAnkUserGupFlg())) {
					//request.getSession().setAttribute("GUPData", eotGridList);
					//request.getSession().setAttribute("gupDisplayFlg", "1");
					loginResponseDto.setGupData(eotGridList);
					loginResponseDto.setGupDisplayFlg("1");
				} else {
					//request.getSession().setAttribute("GUPData", eotGridList);
					//request.getSession().setAttribute("gupDisplayFlg", "0");
					loginResponseDto.setGupData(eotGridList);
					loginResponseDto.setGupDisplayFlg("0");
				}
			} else {
				//request.getSession().removeAttribute("GUPData");
				//request.getSession().setAttribute("gupDisplayFlg", "0");
				loginResponseDto.setGupData(null);
				loginResponseDto.setGupDisplayFlg("0");
			}
		} else {
			//request.getSession().removeAttribute("GUPData");
			//request.getSession().setAttribute("gupDisplayFlg", "0");
			loginResponseDto.setGupData(null);
			loginResponseDto.setGupDisplayFlg("0");
		}
		// セッション管理
		// 1 以降項目を削除
		//String[] delKeys = new String[]{
		//		"userId" // ユーザID
		//		,"StoreCode" // ストアコード
		//		,"userStoreCode" // ユーザ ストアコード
		//		,"StoreName" // ストア名称
		//};
		//for (String per : delKeys) {
		//	request.getSession().removeAttribute(per);
		//}
		//loginResponseDto.setUserId(null);
		loginResponseDto.setStoreCode(null);
		loginResponseDto.setUserStoreCode(null);
		loginResponseDto.setStoreName(null);
		// 2 以降項目を修正
		// アカウントIDの番号
		//request.getSession().setAttribute("UseridNum", sedA002VO.getAnkAccountId().substring(sedA002VO.getAnkAccountId().length()-3));
		loginResponseDto.setUserIdNum(sedA002VO.getAnkAccountId().substring(sedA002VO.getAnkAccountId().length()-3));
		// 3 以降項目を追加
		// アカウントID
		//request.getSession().setAttribute("ANKACCOUNTID", sedA002VO.getAnkAccountId());
		loginResponseDto.setAnkAccountId(sedA002VO.getAnkAccountId());
		// サプライヤグループコード（ログイン時）（C003選択時）
		//request.getSession().setAttribute("ANKSPLGRPCD", sedA002VO.getAnksplgrpcd());
		loginResponseDto.setAnkSplgrpcd(sedA002VO.getAnksplgrpcd());
		// ダイキングループコード設定
		//SystemInfoService systemInfoService = (SystemInfoService)getService("SYS_INFO_SERVICE", request);
		CTSDto[] tmpCtsVos = systemInfoService.getALLElements("DKG01");
		if (tmpCtsVos != null && tmpCtsVos.length > 1) {
			//request.getSession().setAttribute("CONST_DAIKIN_GROUPCD", tmpCtsVos[1].getElementID());
			loginResponseDto.setConstDaikinGroupcd(tmpCtsVos[1].getElementID());
		} else {
			//request.getSession().setAttribute("CONST_DAIKIN_GROUPCD", "");
			loginResponseDto.setConstDaikinGroupcd("");
		}
		// 付属情報ダイキングループコード設定
		CTSDto[] fuzokuCtsVos = systemInfoService.getALLElements("DKG02");
		if (fuzokuCtsVos != null && fuzokuCtsVos.length > 1) {
			//request.getSession().setAttribute("CONST_DAIKIN_FUZOKU_GROUPCD", fuzokuCtsVos[1].getElementID());
			loginResponseDto.setConstDaikinFuzokuGroupcd(fuzokuCtsVos[1].getElementID());
		} else {
			//request.getSession().setAttribute("CONST_DAIKIN_FUZOKU_GROUPCD", "-1");
			loginResponseDto.setConstDaikinFuzokuGroupcd("-1");
		}
		// サプライヤグループコード （ログイン時）
		//request.getSession().setAttribute("USER_ANKSPLGRPCD", sedA002VO.getAnksplgrpcd());
		loginResponseDto.setUserAnksplgrpcd(sedA002VO.getAnksplgrpcd());
		// サプライヤグループ名（ログイン時）（C003選択時）
		//request.getSession().setAttribute("ANKSPLGRPNM", sedA002VO.getAnksplgrpnm());
		loginResponseDto.setAnkSplgrpnm(sedA002VO.getAnksplgrpnm());
		// サプライヤグループ名（ログイン時）
		//request.getSession().setAttribute("USER_ANKSPLGRPNM", sedA002VO.getAnksplgrpnm());
		loginResponseDto.setUserAnksplgrpnm(sedA002VO.getAnksplgrpnm());
		// サプライヤ本社コード（ログイン時）（C003選択時）
		//request.getSession().setAttribute("ANKSPLHONHANCD", sedA002VO.getAnksplhonhancd());
		loginResponseDto.setAnkSplhonhancd(sedA002VO.getAnksplhonhancd());
		// サプライヤ本社コード （ログイン時）
		//request.getSession().setAttribute("USER_ANKSPLHONHANCD", sedA002VO.getAnksplhonhancd());
		loginResponseDto.setUserAnksplhonhancd(sedA002VO.getAnksplhonhancd());
		// サプライヤコード（ログイン時）（C003選択時）
		//request.getSession().setAttribute("ANKSPLCD", sedA002VO.getAnksplhonhancd() + sedA002VO.getAnksplbuegycd());
		loginResponseDto.setAnkSplcd(sedA002VO.getAnksplhonhancd() + sedA002VO.getAnksplbuegycd());
		// サプライヤコード （ログイン時）
		//request.getSession().setAttribute("USER_ANKSPLCD", sedA002VO.getAnksplhonhancd() + sedA002VO.getAnksplbuegycd());
		loginResponseDto.setUserAnksplcd(sedA002VO.getAnksplhonhancd() + sedA002VO.getAnksplbuegycd());
		// サプライヤ営業所コード （ログイン時）（C003選択時）
		//request.getSession().setAttribute("ANKSPLBUEGYCD", sedA002VO.getAnksplbuegycd());
		loginResponseDto.setAnkSplbuegycd(sedA002VO.getAnksplbuegycd());
		// サプライヤ営業所コード （ログイン時）
		//request.getSession().setAttribute("USER_ANKSPLBUEGYCD", sedA002VO.getAnksplbuegycd());
		loginResponseDto.setUserAnksplbuegycd(sedA002VO.getAnksplbuegycd());
		// サプライヤ漢字名 （ログイン時）（C003選択時）
		//request.getSession().setAttribute("KNJSTRNAMN", sedA002VO.getKnjStrNamN());
		loginResponseDto.setKnjstrnamn(sedA002VO.getKnjStrNamN());
		// サプライヤ漢字名 （ログイン時）
		//request.getSession().setAttribute("USER_KNJSTRNAMN", sedA002VO.getKnjStrNamN());
		loginResponseDto.setUserKnjstrnamn(sedA002VO.getKnjStrNamN());
		// 本店フラグ
		//request.getSession().setAttribute("ANKMSTRFLG", sedA002VO.getAnkmstrflg());
		loginResponseDto.setAnkMstrflg(sedA002VO.getAnkmstrflg());
		// 申込情報CSVダウンロード
		//request.getSession().setAttribute("ANKCANDLCSVMOUSIKOMISY", sedA002VO.getAnkcandlcsvmousikomisy());
		loginResponseDto.setAnkCanDlCsvMousikomisy(sedA002VO.getAnkcandlcsvmousikomisy());
		// 契約情報CSVダウンロード
		//request.getSession().setAttribute("ANKCANDLCSVSHIHARAISYO", sedA002VO.getAnkcandlcsvshiharaisyo());
		loginResponseDto.setAnkCanDlCsvsHiharaisyo(sedA002VO.getAnkcandlcsvshiharaisyo());
		// 支払情報CSVダウンロード
		//request.getSession().setAttribute("ANKCANDLCSVPAYMENTPLAN", sedA002VO.getAnkcandlcsvpaymentplan());
		loginResponseDto.setAnkCanDlCsvPaymentplan(sedA002VO.getAnkcandlcsvpaymentplan());
		// CSVダウンロードモバイル利用区分
		//request.getSession().setAttribute("ANKMOBILECSVDL", sedA002VO.getAnkmobilecsvdl());
		loginResponseDto.setAnkMobileCsvdl(sedA002VO.getAnkmobilecsvdl());
		// 参照範囲区分
		//request.getSession().setAttribute("ANKRANGE", sedA002VO.getAnkrange());
		loginResponseDto.setAnkRange(sedA002VO.getAnkrange());
	}
	
	/**
	 * 様式フラグを設定する
	 * @param ankSplhonhanCd サプライヤ本社コード
	 * @param ankSplbuegyCd サプライヤ営業所コード
	 * @param request 
	 * @return 様式フラグ
	 */
	private String checkYoshiki(String ankSplhonhanCd, String ankSplbuegyCd, HttpServletRequest request) {
		
		String yoshinoFlag = StringUtil.EMPTY;
		
		//A026Service a026Service = (A026Service)getService("A026_SERVICE", request);
		A026Dto01 a026Dto01 = new A026Dto01();
		
		a026Dto01.setAnkSplhonhanCd(ankSplhonhanCd);
		a026Dto01.setAnkSplbuegyCd(ankSplbuegyCd);
		
		a026Dto01 = a026Service.checkRadio(a026Dto01);
		
		if(StringUtil.isNotBlank(a026Dto01.getYouSikiLeaseFlag())) {
			yoshinoFlag += a026Dto01.getYouSikiLeaseFlag();
		}
		
		if(StringUtil.isNotBlank(a026Dto01.getYouSikiDepayFlag())) {
			yoshinoFlag += a026Dto01.getYouSikiDepayFlag();
		}
		
		if(StringUtil.isNotBlank(a026Dto01.getYouSikiSpotFlag())) {
			yoshinoFlag += a026Dto01.getYouSikiSpotFlag();
		}
		
		if(StringUtil.isNotBlank(a026Dto01.getYouSikiAllFlag())) {
			yoshinoFlag += a026Dto01.getYouSikiAllFlag();
		}
		return yoshinoFlag;
	}
	
	/*
	 * FX本社を判断
	 */
	private boolean fxOrderChk(HttpServletRequest request, String anksplhonhancd, String ankOrderFlag){
		//request.getSession().setAttribute("AnkOrderFlag", ankOrderFlag);
		loginResponseDto.setAnkOrderFlag(ankOrderFlag);
		return c003Service.isHonsyaFx(anksplhonhancd);
	}
	
	/*
	 * 画面用業務権限を設定
	 * 　　
	 */
	private void setLoginResponseDtoRole(A002Dto sedA002VO) {
		// 支払予定実績照会
		if (sedA002VO.getAnkCanUsePaymentPlan() == null) {
			sedA002VO.setAnkCanUsePaymentPlan("");
		}
		//request.getSession().setAttribute("CanUsePay", sedA002VO.getAnkCanUsePaymentPlan());
		loginResponseDto.setCanUsePay(sedA002VO.getAnkCanUsePaymentPlan());
		// 契約内容照会
		if (sedA002VO.getAnkCanUseShiharaisyo() == null) {
			sedA002VO.setAnkCanUseShiharaisyo("");
		}
		//request.getSession().setAttribute("CanUseShiharai", sedA002VO.getAnkCanUseShiharaisyo());
		loginResponseDto.setCanUseShiharai(sedA002VO.getAnkCanUseShiharaisyo());
		// 申込内容一覧照会
		if (sedA002VO.getAnkCanUseMousikomisy() == null) {
			sedA002VO.setAnkCanUseMousikomisy("");
		}
		//request.getSession().setAttribute("CanUseMousikomi", sedA002VO.getAnkCanUseMousikomisy());
		loginResponseDto.setCanUseMousikomi(sedA002VO.getAnkCanUseMousikomisy());
		// ＷＥＢ申込利用
		if (sedA002VO.getAnkCanUseWebmousikom() == null) {
			sedA002VO.setAnkCanUseWebmousikom("");
		}
		//request.getSession().setAttribute("CanUseWebMousikomi", sedA002VO.getAnkCanUseWebmousikom());
		loginResponseDto.setCanUseWebmousikomi(sedA002VO.getAnkCanUseWebmousikom());
		//営業支援のDashBoard表示
		//request.getSession().setAttribute("dashboardOutputFlag", sedA002VO.getDashboardOutputFlag());
		loginResponseDto.setDashboardOutputFlag(sedA002VO.getDashboardOutputFlag());
	}
	
	/**
	 * 申込画面へ遷移の処理
	 * @param target
	 * @param request
	 * @param mapping
	 * @return
	 */
	private Result<LoginResponseInfo> getForward(
			String target, LoginRequestDto body, LoggerUserInfo loggerUserInfo) {
		String comment = null;
		// AplInfoFromDCAction.java、AplUpdFromDCAction.javaで設定される
		//Map<String, String> param =(Map<String, String>)request.getSession().getAttribute("digitalContractUpdateParam");
		Map<String, String> param = body.getDigitalContractUpdateParam();
		//request.getSession().removeAttribute("digitalContractUpdateParam");
		//request.getSession().removeAttribute("digitalContractUpdateAplno");
		loginResponseDto.setDigitalContractUpdateParam(null);
		loginResponseDto.setDigitalContractUpdateAplno(null);
		if(StringUtil.equals(param.get("mode"), "REF")) {
			if (StringUtil.isBlank(param.get("aplNo"))) {
				String message = MessagePropertyUtil.getInstance().getEncodeProperty(MessageConstant.ERR564);
				//request.setAttribute("ALERT2", message);
				loginResponseDto.setAlert2(message);
				//logger.debug("---- AplInfoFromDC　----> " + message);
				//logger.debug("---- AplInfoFromDC　---->doExecute      End!");
				comment = "---- AplInfoFromDC　----> " + message;
				logger.debug(secondBizMonitor.loadSecondBizAppInfo(null, loggerUserInfo == null ? null : loggerUserInfo.accountId(), loggerUserInfo == null ? null : loggerUserInfo.id(),comment));
				comment = "---- AplInfoFromDC　---->doExecute      End!";
				logger.debug(secondBizMonitor.loadSecondBizAppInfo(null, loggerUserInfo == null ? null : loggerUserInfo.accountId(), loggerUserInfo == null ? null : loggerUserInfo.id(),comment));
				//return mapping.findForward(target);
				return Result.success(new LoginResponseInfo(target, null, loginResponseDto));
			}
			//String ANKSPLHONHANCD = (String)request.getSession().getAttribute("ANKSPLHONHANCD");
			//String ANKSPLBUEGYCD = (String)request.getSession().getAttribute("ANKSPLBUEGYCD");
			String ANKSPLHONHANCD = body.getAnkSplhonhancd();
			String ANKSPLBUEGYCD = body.getAnkSplbuegycd();
			if (!StringUtil.equals(ANKSPLHONHANCD,param.get("ANKSPLHONHANCD")) 
					|| !StringUtil.equals(ANKSPLBUEGYCD,param.get("ANKSPLBUEGYCD"))) {
				String message =  MessagePropertyUtil.getInstance().getEncodeProperty(MessageConstant.ERR565);
				//request.setAttribute("ALERT2", message);
				loginResponseDto.setAlert2(message);
				//logger.debug("---- AplInfoFromDC　---->Loginのサプライヤ本社コード  ： " + ANKSPLHONHANCD);
				//logger.debug("---- AplInfoFromDC　---->Loginのサプライヤ営業所コード  ： " + ANKSPLBUEGYCD);
				//logger.debug("---- AplInfoFromDC　----> " +message);
				//logger.debug("---- AplInfoFromDC　---->doExecute      End!");
				comment = "---- AplInfoFromDC　---->Loginのサプライヤ本社コード  ： " + ANKSPLHONHANCD;
				logger.debug(secondBizMonitor.loadSecondBizAppInfo(null, loggerUserInfo == null ? null : loggerUserInfo.accountId(), loggerUserInfo == null ? null : loggerUserInfo.id(),comment));
				comment = "---- AplInfoFromDC　---->Loginのサプライヤ営業所コード  ： " + ANKSPLBUEGYCD;
				logger.debug(secondBizMonitor.loadSecondBizAppInfo(null, loggerUserInfo == null ? null : loggerUserInfo.accountId(), loggerUserInfo == null ? null : loggerUserInfo.id(),comment));
				comment = "---- AplInfoFromDC　----> " +message;
				logger.debug(secondBizMonitor.loadSecondBizAppInfo(null, loggerUserInfo == null ? null : loggerUserInfo.accountId(), loggerUserInfo == null ? null : loggerUserInfo.id(),comment));
				comment = "---- AplInfoFromDC　---->doExecute      End!";
				logger.debug(secondBizMonitor.loadSecondBizAppInfo(null, loggerUserInfo == null ? null : loggerUserInfo.accountId(), loggerUserInfo == null ? null : loggerUserInfo.id(),comment));
				
				//return mapping.findForward(target);
				return Result.success(new LoginResponseInfo(target, null, loginResponseDto));
			}
			//String secondRKbn = (String)request.getSession().getAttribute("SecondRKbn");
			//String canUseMousikomi = (String)request.getSession().getAttribute("CanUseMousikomi");
			String secondRKbn = body.getSecondRKbn();
			String canUseMousikomi = body.getCanUseMousikomi();
			//SECOND利用区分2-6以外の場合、メニュー画面へ遷移。
			if (!((StringUtil.equals(secondRKbn, "2") 
					|| StringUtil.equals(secondRKbn, SystemConstant.ANKSECONDRKBN_3)  || StringUtil.equals(secondRKbn, SystemConstant.ANKSECONDRKBN_4)
					|| StringUtil.equals(secondRKbn, SystemConstant.ANKSECONDRKBN_5)  || StringUtil.equals(secondRKbn, SystemConstant.ANKSECONDRKBN_6)))
					) {
				String message =  MessagePropertyUtil.getInstance().getEncodeProperty(MessageConstant.ERR566);
				//request.setAttribute("ALERT2",  message);
				loginResponseDto.setAlert2(message);
				//logger.debug("---- AplInfoFromDC　---->LoginのＳＥＣＯＮＤ利用区分  ： " + secondRKbn);
				//logger.debug("---- AplInfoFromDC　---->Loginの申込照会区分  ： " + canUseMousikomi);
				//logger.debug("---- AplInfoFromDC　----> " + message);
				//logger.debug("---- AplInfoFromDC　---->doExecute      End!");
				comment = "---- AplInfoFromDC　---->LoginのＳＥＣＯＮＤ利用区分  ： " + secondRKbn;
				logger.debug(secondBizMonitor.loadSecondBizAppInfo(null, loggerUserInfo == null ? null : loggerUserInfo.accountId(), loggerUserInfo == null ? null : loggerUserInfo.id(),comment));
				comment = "---- AplInfoFromDC　---->Loginの申込照会区分  ： " + canUseMousikomi;
				logger.debug(secondBizMonitor.loadSecondBizAppInfo(null, loggerUserInfo == null ? null : loggerUserInfo.accountId(), loggerUserInfo == null ? null : loggerUserInfo.id(),comment));
				comment = "---- AplInfoFromDC　----> " + message;
				logger.debug(secondBizMonitor.loadSecondBizAppInfo(null, loggerUserInfo == null ? null : loggerUserInfo.accountId(), loggerUserInfo == null ? null : loggerUserInfo.id(),comment));
				comment = "---- AplInfoFromDC　---->doExecute      End!";
				logger.debug(secondBizMonitor.loadSecondBizAppInfo(null, loggerUserInfo == null ? null : loggerUserInfo.accountId(), loggerUserInfo == null ? null : loggerUserInfo.id(),comment));
				
				//return mapping.findForward(target);
				return Result.success(new LoginResponseInfo(target, null, loginResponseDto));
			}
			//照会権限がございません、メニュー画面へ遷移。
			if(!StringUtil.equals(canUseMousikomi,"1")){
				String message =  MessagePropertyUtil.getInstance().getEncodeProperty(MessageConstant.ERR567);
				//request.setAttribute("ALERT2",  message);
				loginResponseDto.setAlert2(message);
				//logger.debug("---- AplInfoFromDC　---->LoginのＳＥＣＯＮＤ利用区分  ： " + secondRKbn);
				//logger.debug("---- AplInfoFromDC　---->Loginの申込照会区分  ： " + canUseMousikomi);
				//logger.debug("---- AplInfoFromDC　---->" + message);
				//logger.debug("---- AplInfoFromDC　---->doExecute      End!");
				comment = "---- AplInfoFromDC　---->LoginのＳＥＣＯＮＤ利用区分  ： " + secondRKbn;
				logger.debug(secondBizMonitor.loadSecondBizAppInfo(null, loggerUserInfo == null ? null : loggerUserInfo.accountId(), loggerUserInfo == null ? null : loggerUserInfo.id(),comment));
				comment = "---- AplInfoFromDC　---->Loginの申込照会区分  ： " + canUseMousikomi;
				logger.debug(secondBizMonitor.loadSecondBizAppInfo(null, loggerUserInfo == null ? null : loggerUserInfo.accountId(), loggerUserInfo == null ? null : loggerUserInfo.id(),comment));
				comment = "---- AplInfoFromDC　---->" + message;
				logger.debug(secondBizMonitor.loadSecondBizAppInfo(null, loggerUserInfo == null ? null : loggerUserInfo.accountId(), loggerUserInfo == null ? null : loggerUserInfo.id(),comment));
				comment = "---- AplInfoFromDC　---->doExecute      End!";
				logger.debug(secondBizMonitor.loadSecondBizAppInfo(null, loggerUserInfo == null ? null : loggerUserInfo.accountId(), loggerUserInfo == null ? null : loggerUserInfo.id(),comment));
				
				//return mapping.findForward(target);
				return Result.success(new LoginResponseInfo(target, null, loginResponseDto));
			}
			//契約書可否フラグが1以外場合、メニュー画面へ遷移。
			if ( !StringUtil.equals("1", param.get("KEIYAKUFILEFLAG"))) {
				String message =  MessagePropertyUtil.getInstance().getEncodeProperty(MessageConstant.ERR568);
				//request.setAttribute("ALERT2", message);
				loginResponseDto.setAlert2(message);
				//logger.debug("---- AplInfoFromDC　---->契約書可否フラグ  ： " + param.get("KEIYAKUFILEFLAG"));
				//logger.debug("---- AplInfoFromDC　----> " + message);
				//logger.debug("---- AplInfoFromDC　---->doExecute      End!");
				comment = "---- AplInfoFromDC　---->契約書可否フラグ  ： " + param.get("KEIYAKUFILEFLAG");
				logger.debug(secondBizMonitor.loadSecondBizAppInfo(null, loggerUserInfo == null ? null : loggerUserInfo.accountId(), loggerUserInfo == null ? null : loggerUserInfo.id(),comment));
				comment = "---- AplInfoFromDC　----> " + message;
				logger.debug(secondBizMonitor.loadSecondBizAppInfo(null, loggerUserInfo == null ? null : loggerUserInfo.accountId(), loggerUserInfo == null ? null : loggerUserInfo.id(),comment));
				comment = "---- AplInfoFromDC　---->doExecute      End!";
				logger.debug(secondBizMonitor.loadSecondBizAppInfo(null, loggerUserInfo == null ? null : loggerUserInfo.accountId(), loggerUserInfo == null ? null : loggerUserInfo.id(),comment));
				
				//return mapping.findForward(target);
				return Result.success(new LoginResponseInfo(target, null, loginResponseDto));
			}
			//logger.debug("---- AplInfoFromDC　---->申込内容詳細画面へ遷移!");
			//logger.debug("---- AplInfoFromDC　---->doExecute      End!");
			comment = "---- AplInfoFromDC　---->申込内容詳細画面へ遷移!";
			logger.debug(secondBizMonitor.loadSecondBizAppInfo(null, loggerUserInfo == null ? null : loggerUserInfo.accountId(), loggerUserInfo == null ? null : loggerUserInfo.id(),comment));
			comment = "---- AplInfoFromDC　---->doExecute      End!";
			logger.debug(secondBizMonitor.loadSecondBizAppInfo(null, loggerUserInfo == null ? null : loggerUserInfo.accountId(), loggerUserInfo == null ? null : loggerUserInfo.id(),comment));
			
			//return new ActionForward("/A031.do?mode=REF&aplNo=" +param.get("aplNo"));
			loginResponseDto.setAplNo(param.get("aplNo"));
			loginResponseDto.setMode("REF");
			return Result.success(new LoginResponseInfo(
					"a031", //"/A031.do?mode=REF&aplNo=" +param.get("aplNo") 
					null, 
					loginResponseDto));
		} else {
			//String sanyoAgent = (String)request.getSession().getAttribute("SanyoAgent");
			String sanyoAgent = body.getSanyoAgent();
			if (StringUtil.isBlank(param.get("aplNo"))) {
				//request.setAttribute("ALERT2",MessagePropertyUtil.getInstance().getEncodeProperty(MessageConstant.ERR551));
				loginResponseDto.setAlert2(MessagePropertyUtil.getInstance().getEncodeProperty(MessageConstant.ERR551));
				//logger.debug("---- AplUpdFromDC　---->整理番号は存在しない、申込内容が変更できません。");
				//logger.debug("---- AplUpdFromDC　---->doExecute      End!");
				comment = "---- AplUpdFromDC　---->整理番号は存在しない、申込内容が変更できません。";
				logger.debug(secondBizMonitor.loadSecondBizAppInfo(null, loggerUserInfo == null ? null : loggerUserInfo.accountId(), loggerUserInfo == null ? null : loggerUserInfo.id(),comment));
				comment = "---- AplUpdFromDC　---->doExecute      End!";
				logger.debug(secondBizMonitor.loadSecondBizAppInfo(null, loggerUserInfo == null ? null : loggerUserInfo.accountId(), loggerUserInfo == null ? null : loggerUserInfo.id(),comment));
				
				//return mapping.findForward(target);
				return Result.success(new LoginResponseInfo(target, null, loginResponseDto));
			}
			//String ANKSPLHONHANCD = (String)request.getSession().getAttribute("ANKSPLHONHANCD");
			//String ANKSPLBUEGYCD = (String)request.getSession().getAttribute("ANKSPLBUEGYCD");
			String ANKSPLHONHANCD = body.getAnkSplhonhancd();
			String ANKSPLBUEGYCD = body.getAnkSplbuegycd();
			if (!StringUtil.equals(ANKSPLHONHANCD,param.get("ANKSPLHONHANCD")) || !StringUtil.equals(ANKSPLBUEGYCD,param.get("ANKSPLBUEGYCD"))) {
				//request.setAttribute("ALERT2", MessagePropertyUtil.getInstance().getEncodeProperty(MessageConstant.ERR552));
				loginResponseDto.setAlert2(MessagePropertyUtil.getInstance().getEncodeProperty(MessageConstant.ERR552));
				//logger.debug("---- AplUpdFromDC　---->Loginのサプライヤ本社コード  ： " + ANKSPLHONHANCD);
				//logger.debug("---- AplUpdFromDC　---->Loginのサプライヤ営業所コード  ： " + ANKSPLBUEGYCD);
				//logger.debug("---- AplUpdFromDC　---->Loginした取扱店と申込内容の取扱店は一致しない、申込内容が変更できません。");
				//logger.debug("---- AplUpdFromDC　---->doExecute      End!");
				comment = "---- AplUpdFromDC　---->Loginのサプライヤ本社コード  ： " + ANKSPLHONHANCD;
				logger.debug(secondBizMonitor.loadSecondBizAppInfo(null, loggerUserInfo == null ? null : loggerUserInfo.accountId(), loggerUserInfo == null ? null : loggerUserInfo.id(),comment));
				comment = "---- AplUpdFromDC　---->Loginのサプライヤ営業所コード  ： " + ANKSPLBUEGYCD;
				logger.debug(secondBizMonitor.loadSecondBizAppInfo(null, loggerUserInfo == null ? null : loggerUserInfo.accountId(), loggerUserInfo == null ? null : loggerUserInfo.id(),comment));
				comment = "---- AplUpdFromDC　---->Loginした取扱店と申込内容の取扱店は一致しない、申込内容が変更できません。";
				logger.debug(secondBizMonitor.loadSecondBizAppInfo(null, loggerUserInfo == null ? null : loggerUserInfo.accountId(), loggerUserInfo == null ? null : loggerUserInfo.id(),comment));
				comment = "---- AplUpdFromDC　---->doExecute      End!";
				logger.debug(secondBizMonitor.loadSecondBizAppInfo(null, loggerUserInfo == null ? null : loggerUserInfo.accountId(), loggerUserInfo == null ? null : loggerUserInfo.id(),comment));
				
				//return mapping.findForward(target);
				return Result.success(new LoginResponseInfo(target, null, loginResponseDto));
			}
			//String secondRKbn = (String)request.getSession().getAttribute("SecondRKbn");
			//String canUseMousikomi = (String)request.getSession().getAttribute("CanUseMousikomi");
			String secondRKbn = body.getSecondRKbn();
			String canUseMousikomi = body.getCanUseMousikomi();
			if (!StringUtil.equals("1", sanyoAgent)) {
				if (!(StringUtil.equals(canUseMousikomi,"1") && (StringUtil.equals(secondRKbn, "2") 
						|| StringUtil.equals(secondRKbn, SystemConstant.ANKSECONDRKBN_3)  || StringUtil.equals(secondRKbn, SystemConstant.ANKSECONDRKBN_4)
						|| StringUtil.equals(secondRKbn, SystemConstant.ANKSECONDRKBN_5)  || StringUtil.equals(secondRKbn, SystemConstant.ANKSECONDRKBN_6)))
						) {
					//request.setAttribute("ALERT2",  MessagePropertyUtil.getInstance().getEncodeProperty(MessageConstant.ERR553));
					loginResponseDto.setAlert2(MessagePropertyUtil.getInstance().getEncodeProperty(MessageConstant.ERR553));
					//logger.debug("---- AplUpdFromDC　---->LoginのＳＥＣＯＮＤ利用区分  ： " + secondRKbn);
					//logger.debug("---- AplUpdFromDC　---->Loginの申込照会区分  ： " + canUseMousikomi);
					//logger.debug("---- AplUpdFromDC　---->現在のユーザーには権限がありません、申込内容が変更できません。");
					//logger.debug("---- AplUpdFromDC　---->doExecute      End!");
					comment = "---- AplUpdFromDC　---->LoginのＳＥＣＯＮＤ利用区分  ： " + secondRKbn;
					logger.debug(secondBizMonitor.loadSecondBizAppInfo(null, loggerUserInfo == null ? null : loggerUserInfo.accountId(), loggerUserInfo == null ? null : loggerUserInfo.id(),comment));
					comment = "---- AplUpdFromDC　---->Loginの申込照会区分  ： " + canUseMousikomi;
					logger.debug(secondBizMonitor.loadSecondBizAppInfo(null, loggerUserInfo == null ? null : loggerUserInfo.accountId(), loggerUserInfo == null ? null : loggerUserInfo.id(),comment));
					comment = "---- AplUpdFromDC　---->現在のユーザーには権限がありません、申込内容が変更できません。";
					logger.debug(secondBizMonitor.loadSecondBizAppInfo(null, loggerUserInfo == null ? null : loggerUserInfo.accountId(), loggerUserInfo == null ? null : loggerUserInfo.id(),comment));
					comment = "---- AplUpdFromDC　---->doExecute      End!";
					logger.debug(secondBizMonitor.loadSecondBizAppInfo(null, loggerUserInfo == null ? null : loggerUserInfo.accountId(), loggerUserInfo == null ? null : loggerUserInfo.id(),comment));
					
					//return mapping.findForward(target);
					return Result.success(new LoginResponseInfo(target, null, loginResponseDto));
				}
			}
			if ( !StringUtil.equals("1", param.get("ENABLEUPDATE"))) {
				//request.setAttribute("ALERT2", MessagePropertyUtil.getInstance().getEncodeProperty(MessageConstant.ERR553));
				loginResponseDto.setAlert2(MessagePropertyUtil.getInstance().getEncodeProperty(MessageConstant.ERR553));
				//logger.debug("---- AplUpdFromDC　---->申込変更区分  ： " + param.get("ENABLEUPDATE"));
				//logger.debug("---- AplUpdFromDC　---->申込内容が変更できません。");
				//logger.debug("---- AplUpdFromDC　---->doExecute      End!");
				comment = "---- AplUpdFromDC　---->申込変更区分  ： " + param.get("ENABLEUPDATE");
				logger.debug(secondBizMonitor.loadSecondBizAppInfo(null, loggerUserInfo == null ? null : loggerUserInfo.accountId(), loggerUserInfo == null ? null : loggerUserInfo.id(),comment));
				comment = "---- AplUpdFromDC　---->申込内容が変更できません。";
				logger.debug(secondBizMonitor.loadSecondBizAppInfo(null, loggerUserInfo == null ? null : loggerUserInfo.accountId(), loggerUserInfo == null ? null : loggerUserInfo.id(),comment));
				comment = "---- AplUpdFromDC　---->doExecute      End!";
				logger.debug(secondBizMonitor.loadSecondBizAppInfo(null, loggerUserInfo == null ? null : loggerUserInfo.accountId(), loggerUserInfo == null ? null : loggerUserInfo.id(),comment));
				
				//return mapping.findForward(target);
				return Result.success(new LoginResponseInfo(target, null, loginResponseDto));
			}
			//logger.debug("---- AplInfoFromDC　---->申込内容変更画面へ遷移!");
			//logger.debug("---- AplInfoFromDC　---->doExecute      End!");
			comment = "---- AplInfoFromDC　---->申込内容変更画面へ遷移!";
			logger.debug(secondBizMonitor.loadSecondBizAppInfo(null, loggerUserInfo == null ? null : loggerUserInfo.accountId(), loggerUserInfo == null ? null : loggerUserInfo.id(),comment));
			comment = "---- AplInfoFromDC　---->doExecute      End!";
			logger.debug(secondBizMonitor.loadSecondBizAppInfo(null, loggerUserInfo == null ? null : loggerUserInfo.accountId(), loggerUserInfo == null ? null : loggerUserInfo.id(),comment));
			
			//return new ActionForward("/A031.do?mode=SEL&aplNo=" +param.get("aplNo"));
			loginResponseDto.setAplNo(param.get("aplNo"));
			loginResponseDto.setMode("SEL");
			return Result.success(new LoginResponseInfo(
					"a031", //"/A031.do?mode=SEL&aplNo=" +param.get("aplNo") 
					null, 
					loginResponseDto));
		}
	}
}
