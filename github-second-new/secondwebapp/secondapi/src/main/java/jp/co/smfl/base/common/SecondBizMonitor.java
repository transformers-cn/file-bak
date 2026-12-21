package jp.co.smfl.base.common;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import io.jsonwebtoken.Claims;
import jakarta.servlet.http.HttpServletRequest;
import jp.co.smfl.base.util.JwtTokenUtil;
import jp.co.smfl.base.util.StringUtil;

/**
 * 概要： SecondBizMonitor.java (ログ出力)
 * 作成者： wd807033
 * 作成日: 2026/10/13
 * 変更履歴： 
 *   2026/10/13 wd807033 新規作成
 * 
 */
@Component
public class SecondBizMonitor {
	
	private static final Logger accessLogger = LoggerFactory.getLogger("ACCESS_LOGGER");

	private SecondBizMonitor() {}
	
	/**
	 * 業務Accessログを出力
	 * 
	 */
	public void loadSecondBizAccessInfo(
			String ipAddress,
			String contactCode,
			String accountId, 
			String seqid,
			String aplNo, 
			String pageId, 
			String eventName, 
			String comment) {
		accessLogger.info("IP：" + ipAddress + 
				",担当者コード：" + contactCode + 
				",アカウントID：" + accountId + 
				",トークンSEQID：" + seqid +
				",整理番号：" + aplNo +
				",画面ID：" + pageId + 
				",イベント名:" + eventName + 
				",コメント：" + comment);
	}
	
	/**
	 * 業務Application/errorログ内容を作成
	 * 
	 */
	public String loadSecondBizAppInfo(
			String contactCode, 
			String accountId, 
			String seqid,
			String comment) {
		String msg = "担当者コード：" + contactCode + 
				",アカウントID：" + accountId + 
				",トークンSEQID：" + seqid +
				",コメント：" + comment;
		return msg;
	}
	
	
	
	// TODO ここから削除予定
	
	@Autowired
	JwtTokenUtil jwtTokenUtil;
	
	/**
	 * 業務Accessログを出力
	 * 
	 */
	public void loadSecondBizAccessInfo(
			String accountId, 
			String aplNo, 
			String pageId, 
			String eventName, 
			String comment) {
		Claims claims = jwtTokenUtil.getTokenClaims();
		accessLogger.info("IP：" + getIpAddr(getRequest()) + 
				",担当者コード：" + claims.getSubject() + 
				",アカウントID：" + accountId + 
				",トークンSEQID：" + claims.getId() +
				",整理番号：" + aplNo +
				",画面ID：" + pageId + 
				",イベント名:" + eventName + 
				",コメント：" + comment);
	}
	
	/**
	 * 業務Application/errorログを出力
	 * 
	 */
	public String loadSecondBizAppInfo(String accountId, String comment) {
		Claims claims = jwtTokenUtil.getTokenClaims();
		String msg = "担当者コード：" + claims.getSubject() + 
				",アカウントID：" + accountId + 
				",トークンSEQID：" + claims.getId() +
				",コメント：" + comment;
		return msg;
	}
	
	private HttpServletRequest getRequest() {
        HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest();
        return request;
    }

	/**
	 * IPアドレスを取得する。
	 * 
	 * @param request
	 * @return IPアドレス
	 */
	public String getIpAddr(HttpServletRequest request) {
		StringBuffer ipString = new StringBuffer();
		// IP Header
		String[] ipFrom = { "x-forwarded-for", "Proxy-Client-IP", "WL-Proxy-Client-IP", "Other" };
		String ipAddr = "";
		for (String ipkbn : ipFrom) {
			// IPアドレスの取得する。
			if (!ipkbn.equals("Other")) {
				ipAddr = request.getHeader(ipkbn);
			} else {
				ipAddr = request.getRemoteAddr();
			}
			//logger.info("ipFrom " + ipkbn + ":" + ipAddr);
			// SQL用IPアドレス
			if (!StringUtil.isBlank(ipAddr) && !"unknown".equalsIgnoreCase(ipAddr)) {
				String[] ips = ipAddr.split(",");
				for (String perId : ips) {
					if (perId == null) {
						continue;
					}
					ipString.append(perId.trim() + ",");
				}
			}
		}
		String ip = ipString.toString().substring(0, ipString.toString().length() - 1);
		//logger.info("Request IP Address:" + ip);
		return ip;
	}
	
}
