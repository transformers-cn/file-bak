package jp.co.gesc.second.web.action;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import jp.co.gesc.base.constant.MessageConstant;
import jp.co.gesc.base.constant.SystemConstant;
import jp.co.gesc.base.service.LogCommandService;
import jp.co.gesc.base.util.MailInfo;
import jp.co.gesc.base.util.MailPropertyUtil;
import jp.co.gesc.base.util.PwdUtil;
import jp.co.gesc.base.util.SendMail;
import jp.co.gesc.base.util.StringUtil;
import jp.co.gesc.base.web.action.BaseAction;
import jp.co.gesc.second.service.A002Service;
import jp.co.gesc.second.service.A023Service;
import jp.co.gesc.second.service.C002Service;
import jp.co.gesc.second.service.SendPasswordResetService;
import jp.co.gesc.second.valueobject.A002VO;
import jp.co.gesc.second.valueobject.A016VO;
import jp.co.gesc.second.valueobject.A016WinFormVO;
import jp.co.gesc.second.valueobject.A023VO;
import jp.co.gesc.second.valueobject.C002VO;
import jp.co.gesc.second.valueobject.SendPasswordResetVO;
import jp.co.gesc.second.web.form.SendPasswordResetForm;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

/** 
*
* File Name: SendPasswordResetAction.java (パスワード再設定依頼作成)
*　　　　 
* Created: 2013/4/23
* Original Author: SunJiaYang(DHC)
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date: 2013/04/23 03:26:01 $
* Last Modify $Modtime: $
* $Workfile: $
* $Revision: 1.2 $
* $Author: dhconadmin $
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2013/4/23		SunJiaYang		新規作成
*	2.0		2014/5/23		SunJiaYang		当社社名表記の訂正
**/

public class SendPasswordResetAction extends BaseAction{
	
	public ActionForward doExecute(ActionMapping mapping, ActionForm form,HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		
		// フォームを取得する
		SendPasswordResetForm sendpasswordresetform = (SendPasswordResetForm) form;

		// サッビスを取得する
		SendPasswordResetService sendpasswordresetservice = (SendPasswordResetService) getService("SENDPASSWORDRESET_SERVICE",
				request);
		
		A023Service a023Service = (A023Service)getService("A023_SERVICE", request);

		//遷移先
		String forward = "";
		
		List<A023VO> sameMailList = new ArrayList<A023VO>();
		Boolean isMailInput = false;
		Boolean checkInput = true;
		Boolean sendError = false;
		
		//second+
		//mail
		// 20160715 second plusのuserid チェック修正 start
//		if (isMail(sendpasswordresetform.getReseUser())){
		if (sendpasswordresetform.getReseUser().contains("@")){
		// 20160715 second plusのuserid チェック修正 end
			isMailInput = true;
			A023VO a023voCon = new A023VO();
			a023voCon.setAnkEmail(sendpasswordresetform.getReseUser());
			sameMailList = a023Service.getSerachListA(a023voCon);
			if (sameMailList == null || sameMailList.size() == 0) {
				checkInput = false;
				sendpasswordresetservice.FailedMail();
			}
		//ID
		} else {
			SendPasswordResetVO sendpasswordresetvo =new SendPasswordResetVO();
			
			sendpasswordresetvo.setAnkUserid(sendpasswordresetform.getReseUser());
			
			sendpasswordresetvo = sendpasswordresetservice.getSerachList(sendpasswordresetvo);

			//必須チェック
			Boolean ErrorFlag = sendpasswordresetservice.checkError(sendpasswordresetvo,sendpasswordresetform);
			if (!ErrorFlag) {
				forward = "failure";
				return mapping.findForward(forward);
			}
			
			if (sendpasswordresetvo == null) {
				checkInput = false;
				sendpasswordresetservice.FailedId();
			// 20170411 Add by ShanYi for 従来SECOND初期パスワード送信対応 Start
			} else if(StringUtil.isBlank(sendpasswordresetvo.getAnkUserPwd())) {
				// パスワード＝ブランク：パスワード再設定利用不可
				request.setAttribute("ankUserPwd", "0");
				// パスワード再設定依頼作成画面を返る。
				return mapping.findForward("failure");
			// 20170411 Add by ShanYi for 従来SECOND初期パスワード送信対応 End
			} else {
				A023VO a023VO = new A023VO();
				a023VO.setAnkEmail(sendpasswordresetvo.getAnkeMail());
				a023VO.setAnkuserId(sendpasswordresetvo.getAnkUserid());
				sameMailList.add(a023VO);
			}

		}

		
		SimpleDateFormat sysdate = new SimpleDateFormat("yyyyMMddHHmmss");
		SendPasswordResetVO sendpasswordresetvo = new SendPasswordResetVO();
		String SystemTime = sysdate.format(new Date());
		String url = request.getRequestURL().toString();
		String pageurl = url.substring(0,request.getRequestURL().toString().indexOf("S"));
		
		
		if(checkInput){
			//Mod by SunJiaYang For Jittの修正 2015/02/23 Start

			//send mail
			for (A023VO a023VO : sameMailList) {
				if (StringUtil.isEmpty(a023VO.getAnkEmail())) continue;
				
				sendpasswordresetvo.setSendEmailtime(SystemTime);
				sendpasswordresetvo.setAnkeMail(a023VO.getAnkEmail());;
				sendpasswordresetvo.setAnkUserid(a023VO.getAnkuserId());
				
				//メールの内容を設定
				StringBuffer ret = new StringBuffer();
				String ReseUser = sendpasswordresetvo.getAnkUserid();
				String PasswordReseURL = "";
				PasswordReseURL	+= ReseUser;
				PasswordReseURL += SystemTime;
				this.logger.info("＞＞＞＞PasswordReseURLを暗号化前＞＞＞＞"+ PasswordReseURL +"＞＞＞＞");
				PasswordReseURL = PwdUtil.ConvertToHash(sendpasswordresetvo.getAnkUserid(),PasswordReseURL,SystemConstant.ALG_SHA256).trim();
				//URLの "+/="に"123"置換します
				if(PasswordReseURL.indexOf("+")!=-1){
					PasswordReseURL = PasswordReseURL.replace("+", "1");
				}
				if(PasswordReseURL.indexOf("/")!=-1){
					PasswordReseURL = PasswordReseURL.replace("/", "2");
				}
				if(PasswordReseURL.indexOf("=")!=-1){
					PasswordReseURL = PasswordReseURL.replace("=", "3");
				}
				this.logger.info("＞＞＞＞PasswordReseURLを暗号化後＞＞＞＞"+ PasswordReseURL.trim() +"＞＞＞＞");
				
		
				
				this.logger.info("＞＞＞＞画面URL＞＞＞＞"+ pageurl +"＞＞＞＞");
				//Mod by SunJiaYang For Jittの修正 2015/02/23 End
				
				//send reset mail
			    Map map = new HashMap();
			    map.put("pwdurl", pageurl+"PasswordReset.do?id="+PasswordReseURL.trim() + ReseUser + "&m=" + (isMailInput ? a023VO.getAnkEmail() : ""));
			    map.put("reseturl", pageurl+"SendPasswordResetL.do");
			    
			    //send
			    this.logger.info("＞＞＞＞メールのTO＞＞＞＞"+ a023VO.getAnkEmail() +"＞＞＞＞");
			    
				if (sendMail(a023VO.getAnkEmail(), MessageConstant.ML000002, map, "resetPwd.ftl")) {
					//パスワード再設定依頼メール送信日時を更新
					sendpasswordresetservice.updateSendEmailTime(sendpasswordresetvo);
					forward = "success";
				} else {
					sendError = true;
				}
				
				break;
			}
			
			if (sendError) {
				sendpasswordresetservice.FailedToSend();
				forward = "failure";
			}
			
		} else {
			forward = "failure";
		}
		
		// 画面遷移
		return mapping.findForward(forward);
	}
	private Boolean isMail(String userInput){
		Boolean type = false;
		Pattern p = Pattern.compile("^([a-z0-9A-Z]+[-|_|\\.]?)+[a-z0-9A-Z]@([a-z0-9A-Z-]+(-[a-z0-9A-Z]+)?\\.)+[a-zA-Z]{2,}$");
		if(userInput!=null && !"".equals(userInput)){
			if(p.matcher(userInput).matches()){
				type = true;
			} else {
				type = false;
			}
		}
		return type;
	
	}
}
