package jp.co.gesc.second.web.action;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import jp.co.gesc.base.constant.SystemConstant;
import jp.co.gesc.base.util.DateUtil;
import jp.co.gesc.base.util.MailInfo;
import jp.co.gesc.base.util.MailPropertyUtil;
import jp.co.gesc.base.util.SendMail;
import jp.co.gesc.base.util.StringUtil;
import jp.co.gesc.base.web.action.BaseAction;
import jp.co.gesc.second.service.CampaignService;
import jp.co.gesc.second.valueobject.UN1M053VO;
import jp.co.gesc.second.valueobject.UN1M054VO;
import jp.co.gesc.second.valueobject.UN1M055VO;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

/**
*
* File Name: CampaignA16Action.java
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2016/10/24		shanyi		新規作成
**/

public class CampaignA16Action extends BaseAction {

	@Override
	protected ActionForward doExecute(ActionMapping mapping, ActionForm form,
			HttpServletRequest request, HttpServletResponse response)
			throws Exception {
			CampaignService campaignService = (CampaignService) getService("CAMPAIGN_SERVICE", request);
			UN1M053VO un1m053VO = new UN1M053VO();
			
			String forward = request.getParameter("Forward");
			un1m053VO.setAplPra(request.getParameter("SearchKey"));//申込パラメータ
			un1m053VO.setAplPra2(forward);//申込パラメータ2
			String nowDateTime = DateUtil.getDateString(String.valueOf(DateUtil.getNowDate()), "yyyy/MM/dd HH:mm:ss");
			String dayStr = nowDateTime.substring(0,10);
			String timeStr = nowDateTime.substring(11);
			un1m053VO.setAplDay(dayStr.replace("/", ""));
			un1m053VO.setAplTime(timeStr.replace(":", ""));
			campaignService.insertIntoUn1m053(un1m053VO);
			
			String subjectStr = ""; //メールのSubject
			List<UN1M055VO> getHtmlBody = null;
			if("A16".equals(forward)){
				subjectStr = "SECOND PLUSキャンペーンエントリーがありました";
			} else if("A17".equals(forward)){
				subjectStr = "SECOND PLUS導入キャンペーンエントリーがありました";
			}
			
			//メールの宛先
			String emailStr = "";
			UN1M054VO un1m054vo = new UN1M054VO();
			un1m054vo.setMailType("02");
			//「Marketing連絡先」テーブルからメールアドレ スを取得する。
			List<UN1M054VO> getEmailList = campaignService.getEmailByMailType(un1m054vo);
			if(null != getEmailList){
				if(getEmailList.size() == 1){
					emailStr = getEmailList.get(0).getMailAddress();
				}else if(getEmailList.size() > 1){
					for(int i = 0; i < getEmailList.size()-1; i++){
						emailStr = emailStr + getEmailList.get(i).getMailAddress() + ",";
					}
					emailStr = emailStr + getEmailList.get(getEmailList.size()-1).getMailAddress();
				}
			}
			
			if(!"".equals(emailStr)){
				sendMail(emailStr, subjectStr, dayStr, timeStr, un1m053VO.getAplPra());
			}
			if(!StringUtil.isBlank(getHtmlBody) && getHtmlBody.size() > 0){
				request.setAttribute("htmlBody", getHtmlBody.get(0).getHtmlBody());
			}
			request.setAttribute("SearchKey", un1m053VO.getAplPra());
			return mapping.findForward(forward);
	}
	
	private void sendMail(String mailTo, String subjectStr, String dayStr, String timeStr, String searchKey){
		//メール情報
		MailInfo mailInfo = new MailInfo();
		
		//メールのHOSTを設定
		mailInfo.setHost(MailPropertyUtil.getInstance().getPropertyString(SystemConstant.MAIL_HOST));
		
		//メールのFROMを設定
		mailInfo.setFrom(MailPropertyUtil.getInstance().getPropertyString(SystemConstant.MARTING_MAIL_FROM1));
		
		//メールのSubjectを設定
		mailInfo.setSubject(subjectStr);
		
		//メールのContenを設定
		StringBuffer ret = new StringBuffer();
		ret.append("キャンペーン申請日時：" + dayStr + "\r\n");
		ret.append("キャンペーン申請時間：" + timeStr + "\r\n");
		ret.append("キャンペーン申請パラメーター：" + searchKey + "\r\n");
		mailInfo.setContent(ret.toString());

		//メールのToを設定
		mailInfo.setTo(mailTo);
		
		this.logger.info("＞＞＞＞メールのTO＞＞＞＞ "+mailInfo.getTo());
		
		try {
			SendMail.sendMail(mailInfo, "MAサポート");
		} catch (Exception e) {
			this.logger.info(e);
		}
	}
}
