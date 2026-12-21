package jp.co.smfl.second.service.impl;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import org.apache.commons.lang3.StringUtils;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jp.co.smfl.base.common.LoggerUserInfoProvider;
import jp.co.smfl.base.common.LoggerUserInfoProvider.LoggerUserInfo;
import jp.co.smfl.base.common.SecondBizMonitor;
import jp.co.smfl.base.constant.SystemConstant;
import jp.co.smfl.base.dto.ISinforDto;
import jp.co.smfl.base.security.config.JwtCookieSettings;
import jp.co.smfl.base.service.SystemInfoService;
import jp.co.smfl.base.util.JwtTokenUtil;
import jp.co.smfl.base.util.StringUtil;
import jp.co.smfl.base.util.StringUtility;
import jp.co.smfl.second.dto.LoginResponseDto;
import jp.co.smfl.second.dto.LoginResponseInfo;
import jp.co.smfl.second.service.C001Service;
import jp.co.smfl.second.service.LoginService;
import jp.co.smfl.second.service.SecondService;

@Service
public class LoginServiceImpl implements LoginService {
	
	protected final Log logger = LogFactory.getLog(getClass());
	@Autowired
	private SystemInfoService systemInfoService;
	@Autowired
	private C001Service c001Service;
	@Autowired
	private SecondService secondService;
	@Autowired
	private LoggerUserInfoProvider loggerUserInfoProvider;
	@Autowired
	private SecondBizMonitor secondBizMonitor;

	private LoginResponseDto loginResponseDto;
	
	private final JwtTokenUtil jwtUtil;
	private final JwtCookieSettings jwtCookieService;
	public LoginServiceImpl(JwtTokenUtil jwtUtil, JwtCookieSettings jwtCookieService) {
		this.jwtUtil = jwtUtil;
		this.jwtCookieService = jwtCookieService;
	}
	
	public LoginResponseInfo login(HttpServletRequest request, HttpServletResponse response) throws Exception {
		loginResponseDto = new LoginResponseDto();
		// OKTAから社員コードを取得する
		String ssoUserId = "";
		ssoUserId = StringUtil.nullToBlank(request.getHeader("SM_USER"));
		// SSO ⇒ 社員コードの対応
		if (ssoUserId.length() > 6) {
			// 先頭の"w"を削除する。
			ssoUserId = ssoUserId.substring(1);
		}
		
		// サプライヤ本社コード
		String itoSplHonhanCd = request.getParameter("splHonhanCd");
		// サプライヤ営業所コード
		String itoSplBuegyCd = request.getParameter("splBuegyCd");
		// 整理番号
		String ankseirino = request.getParameter("ankseirino");
		// モード
		String mode = request.getParameter("mode"); 
		
		Map<String, String> internalParams = new HashMap<String, String>();
		internalParams.put("mode", mode);
		internalParams.put("itoSplHonhanCd", itoSplHonhanCd);
		internalParams.put("itoSplBuegyCd", itoSplBuegyCd);
		internalParams.put("ankseirino", ankseirino);
		
		LoggerUserInfo loggerUserInfo = loggerUserInfoProvider.getLoggerUserInfo();
		String ipAddress = getIpAddress(request);
		secondBizMonitor.loadSecondBizAccessInfo(
				ipAddress, ssoUserId, null, loggerUserInfo == null ? null : loggerUserInfo.id(), ankseirino, 
				"VIEW", "ログイン", "社内のloginの開始");
		
		
		if (!"SAMEORIGIN".equals(response.getHeader("x-frame-options"))) {
			response.addHeader("x-frame-options", "SAMEORIGIN");
		}
		
		// お知らせ内容取得
		List<ISinforDto> infoList = systemInfoService.getSIInformationList();
		Iterator<ISinforDto> ito = infoList.iterator();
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

		// 社内ログイン
		if ("ITOclick".equals(mode)) {
			// サプライヤ本社コード
			loginResponseDto.setItoSplHonhanCd(itoSplHonhanCd);
			// サプライヤ営業所コード
			loginResponseDto.setItoSplBuegyCd(itoSplBuegyCd);
			// 整理番号
			loginResponseDto.setAnkseirino(ankseirino);
			// モード
			loginResponseDto.setMode("ITOclick");
		} else {
			loginResponseDto.setMode("INI");
		}

		LoginResponseInfo loginResponseInfo = new LoginResponseInfo();
		
		loginResponseInfo = c001Service.c001Login(request, loginResponseDto);
		
		if (loginResponseInfo.getBusinessMessages() == null) {
			// Jwt Tokenを作成
			this.setJwtCookie(ssoUserId, internalParams, response);
		}

		secondBizMonitor.loadSecondBizAccessInfo(
				ipAddress, ssoUserId, null, loggerUserInfo == null ? null : loggerUserInfo.id(), ankseirino, 
				"VIEW", "ログイン", "社内のloginの終了");
		
		return loginResponseInfo;
		
	}
	
	/*
	 * JWT Tokenを生成して、レスポンスにCookieを設定
	 */
	private void setJwtCookie(String ssoUserId, Map<String, String> internalParams, HttpServletResponse response) {
		String jti = UUID.randomUUID().toString();
		String csrf = UUID.randomUUID().toString();
		String token = jwtUtil.generateToken(null,ssoUserId, null, jti, csrf, internalParams);
		response.addHeader("Set-Cookie", jwtCookieService.create(token).toString());
		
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
