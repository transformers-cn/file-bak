package jp.co.smfl.second.controller;

import java.io.IOException;
import java.io.StringWriter;
import java.util.List;
import java.util.Map;

import jp.co.smfl.base.constant.SystemConstant;
import jp.co.smfl.base.util.FreeMarkerPropertyUtil;
import jp.co.smfl.base.util.MailInfo;
import jp.co.smfl.base.util.MailPropertyUtil;
import jp.co.smfl.base.util.MessagePropertyUtil;
import jp.co.smfl.base.util.SendMail;
import jp.co.smfl.base.util.StringUtil;
import jp.co.smfl.second.dto.LoginResponseDto;
import jp.co.smfl.second.service.SecondService;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.apache.commons.lang3.StringUtils;

import com.google.gson.Gson;

import freemarker.template.Configuration;
import freemarker.template.Template;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class BaseController {

	/** Log4jの配置 */
	protected final Log logger = LogFactory.getLog(getClass());
	
	@Autowired
	private SecondService secondService;
	
	public record PageResult<T>(List<T> list, int total, int totalPages, int page, int size) {}

	public Boolean sendMail(String to, String titleKey, Map map, String templateName) {
		//send mail
		//SimpleDateFormat sysdate = new SimpleDateFormat("yyyyMMddHHmmss");
		//メール情報
		MailInfo mailInfo = new MailInfo();
		//メールのHOSTを設定
		mailInfo.setHost(MailPropertyUtil.getInstance().getPropertyString(
				SystemConstant.MAIL_HOST));

		//メールのFROMを設定
		mailInfo.setFrom(MailPropertyUtil.getInstance().getPropertyString(
				SystemConstant.MAIL_FROM));

		//メールのSubjectを設定
		mailInfo.setSubject(MessagePropertyUtil.getInstance().getEncodeProperty(titleKey));
		
//		mailInfo.setContent(getMailContent(map, templateName));
	    mailInfo.setTo(to);
	  
		try {
			//メールアドレスに送信する
			if (mailInfo.getTo() != null && !"".equals(mailInfo.getTo())) {
				System.out.print("メール送信検証：メールアドレスへの送信に成功しました。");
//				SendMail.sendMail(mailInfo);
				return true;
			}
			return false;
	
		} catch (Exception e) {
			this.logger.info(e);
			return false;
		}
	}
	
	public String getMailContent(Map map, String templateName) {
		StringWriter out = new StringWriter();
	    try {
		    Configuration cfg = new Configuration(); 

		    cfg.setSettings(FreeMarkerPropertyUtil.getInstance().getProperties()); 
		    // TODO cfg.setServletContextForTemplateLoading(getServlet().getServletContext(), "WEB-INF/templates");
		   
		    //cfg.setEncoding(Locale.JAPANESE,"UTF-8");
		    Template t = cfg.getTemplate(templateName);
		  
		    t.process(map, out);
		} catch (Exception e) {
			e.printStackTrace();
			this.logger.error(e);
		} 
	    return out.toString();
		
	}
	
	/**
	 * 業務メッセージ編集
	 * @param messageID メッセージID
	 * @param 具体な内容を追加
	 * @return 編集した後メッセージ
	 */ 
	public String addAppMessage(String messageID, String replaceValue[]) {		
		String ret = MessagePropertyUtil.getInstance().getEncodeProperty(messageID);
		for (int i=0; i<replaceValue.length; i++) {
			ret = ret.replaceAll("\\{"+i+"\\}", replaceValue[i]);
		}
		return ret;
	}
	
	public void WriteJsonString(HttpServletResponse response, Object object) throws IOException {
		Gson gson = new Gson();
		response.setContentType("text/json;charset=UTF-8");  
		response.setHeader("Cache-Control", "no-cache");  
		response.getWriter().println(gson.toJson(object));
	}
	
	/**
	 * ユーザー権限をチェック
	 * 
	 * @param request
	 * @param flg     チェック対象
	 * @return true：権限あり、false：権限なし
	 */
	protected Boolean permissionCheck(LoginResponseDto loginResponseDto, String flg) {

		// 社外と社内区分 1：社内、0：社外
		String SanyoAgent = loginResponseDto.getSanyoAgent();

		// 「審査申込」権限
		if ("mousikomi_INS".equals(flg)) {
			// 社外
			String CanUseWebMousikomi = loginResponseDto.getCanUseWebmousikomi();
			if ("0".equals(SanyoAgent) && "1".equals(CanUseWebMousikomi)) {
				return true;
			}

			// 社内
			String CanUseTELMousikomi = loginResponseDto.getCanUseTELMousikomi();
			if ("1".equals(SanyoAgent) && "1".equals(CanUseTELMousikomi)) {
				return true;
			}

			// 「申込照会・契約手続」権限
		} else if ("mousikomi_SEL".equals(flg)) {
			if ("1".equals(loginResponseDto.getCanUseMousikomi())) {
				return true;
			}

			// 「申込照会・契約手続」の申込変更権限
		} else if ("mousikomi_UPD".equals(flg)) {
			// 社外 & 「申込照会」権限あり & SECOND利用区分=2,3,4,5,6の場合、申込変更できる。
			String secondRKbn = loginResponseDto.getSecondrkbn();

			// 「申込照会」権限あり
			if (StringUtil.equals("1", loginResponseDto.getCanUseMousikomi())) {
				// 社内
				if (StringUtil.equals("1", SanyoAgent)) {
					return true;
					// 社外
				} else if (StringUtil.equals("0", SanyoAgent)) {
					// SECOND利用区分=2,3,4,5,6の場合、申込変更できる。
					if (SystemConstant.ANKSECONDRKBN_2.equals(secondRKbn)
							|| SystemConstant.ANKSECONDRKBN_3.equals(secondRKbn)
							|| SystemConstant.ANKSECONDRKBN_4.equals(secondRKbn)
							|| SystemConstant.ANKSECONDRKBN_5.equals(secondRKbn)
							|| SystemConstant.ANKSECONDRKBN_6.equals(secondRKbn)) {
						return true;
					}
				}
			}

			// 「契約照会」権限
		} else if ("keiyaku_SEL".equals(flg)) {
			if ("1".equals(loginResponseDto.getCanUseShiharai())) {
				return true;
			}

			// 「契約照会」CSV出力権限
		} else if ("keiyaku_CSV".equals(flg)) {
			// Sessionの契約照会権限がある 且つSessionの契約CSV権限がある
			if ("1".equals(loginResponseDto.getCanUseShiharai())
					&& "1".equals(loginResponseDto.getAnkCanDlCsvsHiharaisyo())) {
				return true;
			}
		}

		return false;
	}
	
	/*
	 * リクエストからIPアドレスを取得
	 */
	public String getIpAddress(HttpServletRequest request) {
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
		return ipString.substring(0, ipString.length() - 1);
	}
	
}
