package jp.co.gesc.second.web.action;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import jp.co.gesc.base.constant.SystemConstant;
import jp.co.gesc.base.util.MailInfo;
import jp.co.gesc.base.util.MailPropertyUtil;
import jp.co.gesc.base.util.SendMail;
import jp.co.gesc.base.util.StringUtil;
import jp.co.gesc.base.web.action.BaseAction;
import jp.co.gesc.second.service.CampaignService;
import jp.co.gesc.second.valueobject.CampaignVO;
import jp.co.gesc.second.valueobject.UN1M053VO;
import jp.co.gesc.second.valueobject.UN1M054VO;
import jp.co.gesc.second.valueobject.UN1M055VO;
import jp.co.gesc.second.web.form.UN1M053Form;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

/**
*
* File Name: Campaign005Action.java (料率特別対応申込履歴)
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2016/01/13		shanyi		新規作成
**/

public class Campaign005Action extends BaseAction {

	@Override
	protected ActionForward doExecute(ActionMapping mapping, ActionForm form,
			HttpServletRequest request, HttpServletResponse response)
			throws Exception {
		//サービスのご利用期間チェック削除 start
//		Date sysdate = new Date();
//		logger.debug("sysdate>>>>>> "+sysdate);
//		String Dt = "20160401";
//		SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd");
//		boolean flag = sdf.parse(Dt).before(sysdate);
//		logger.debug("dt>>>>>> "+sdf.parse(Dt));
//		logger.debug("flag>>>>>> "+flag);
//		if(flag){
//			request.setAttribute("flag", "1");
//			return mapping.findForward("success2");
//		}else{
//			request.setAttribute("flag", "0");
		//サービスのご利用期間チェック削除 end
			UN1M053Form un1m053Form = (UN1M053Form) form;
			CampaignService campaignService = (CampaignService) getService("CAMPAIGN_SERVICE", request);
			UN1M053VO un1m053VO = new UN1M053VO();
			un1m053VO.setAplPra(un1m053Form.getAplPra());//申込パラメータ
			un1m053VO.setAplNo(un1m053Form.getAplNo());//受付No.
			un1m053VO.setTalkState(un1m053Form.getUn1m053vo().getTalkState());//ご相談案件の商談状況cd
			
			campaignService.insertUn1m053(un1m053VO);
			
			List list = campaignService.getStoreByAplNo(un1m053VO.getAplNo());
			
			//(ストア事業所名)支店
			String storeShitenNm = "";
			//ストア担当者名
			String storeContact1Nm = "";
			if(list.size() > 0){
				CampaignVO campaignVO = new CampaignVO();
				campaignVO = (CampaignVO)list.get(0);
				if(null != campaignVO.getStoreShitenNm() && !"".equals(campaignVO.getStoreShitenNm())){
					storeShitenNm = campaignVO.getStoreShitenNm();
					if(storeShitenNm.contains("支店")){
						storeShitenNm = " " + storeShitenNm;
					} else {
						storeShitenNm = " " + storeShitenNm + "支店";
					}
				}
				if(null != campaignVO.getStoreContact1Nm() && !"".equals(campaignVO.getStoreContact1Nm())){
					storeContact1Nm = " " + campaignVO.getStoreContact1Nm() + "様分";
				}
			}
			
			if(!"".equals(un1m053VO.getTalkState())){
				List<UN1M053VO> getTalkStateDispList = campaignService.getTalkStateDisp(un1m053VO);
				un1m053VO.setTalkStateDisp(getTalkStateDispList.get(0).getTalkStateDisp());
			}
			//メールのSubject
			String getSubjectStr = storeShitenNm + storeContact1Nm + " NO." + un1m053VO.getAplNo() + " " + un1m053VO.getTalkStateDisp() + " " + un1m053VO.getAplPra();
			
			//メールの宛先
			String emailStr = "";
			
			//画面で入力した「管理番号」よりITO DBからISR担当者と売上担当者のメールアドレスを取得する。
			List<UN1M054VO> getMailFromITOList = campaignService.getMailFromITO(un1m053VO.getAplNo());
			if(null != getMailFromITOList && getMailFromITOList.size() > 0 &&
					(!StringUtil.isBlank(getMailFromITOList.get(0).getSaleMail()) || !StringUtil.isBlank(getMailFromITOList.get(0).getIsrMail()))){
				String saleMail = getMailFromITOList.get(0).getSaleMail();
				String isrMail = getMailFromITOList.get(0).getIsrMail();
				if(!StringUtil.isBlank(saleMail) && !StringUtil.isBlank(isrMail)){
					emailStr = saleMail + "," + isrMail;
				} else if(!StringUtil.isBlank(saleMail) && StringUtil.isBlank(isrMail)){
					emailStr = saleMail;
				} else if(StringUtil.isBlank(saleMail) && !StringUtil.isBlank(isrMail)){
					emailStr = isrMail;
				}
			} else {
				//「Marketing連絡先」テーブルからメールアドレスを取得する。
				List<UN1M054VO> getEmailList = campaignService.getEmailFromUn1m054();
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
			}
			if(!"".equals(emailStr)){
				sendMail(emailStr, getSubjectStr);
			}
			request.setAttribute("SearchKey", un1m053VO.getAplPra());
			List<UN1M055VO> getHtmlBody = campaignService.getHtmlBody("105");
			if(null != getHtmlBody && getHtmlBody.size() > 0){
				request.setAttribute("htmlBody", getHtmlBody.get(0).getHtmlBody());
			}
			return mapping.findForward("success");
		}
	//サービスのご利用期間チェック削除 start
//	}
	//サービスのご利用期間チェック削除 end
	
	private void sendMail(String mailTo, String getSubjectStr){
		//メール情報
		MailInfo mailInfo = new MailInfo();
		
		//メールのHOSTを設定
		mailInfo.setHost(MailPropertyUtil.getInstance().getPropertyString(SystemConstant.MAIL_HOST));
		
		//メールのFROMを設定
		mailInfo.setFrom(MailPropertyUtil.getInstance().getPropertyString(SystemConstant.MARTING_MAIL_FROM1));
		
		//メールのSubjectを設定
		mailInfo.setSubject(getSubjectStr);
		
		//メールのContenを設定
//		StringBuffer ret = new StringBuffer();
		
//		ret.append("料率の特別対応をご希望の管理番号：" + un1m053VO.getAplNo() + "\r\n");
//		ret.append("次回商談予定日：" + dt + "\r\n");
//		ret.append("パラメータ番号：" + un1m053VO.getAplPra() + "\r\n");
		
//		mailInfo.setContent(ret.toString());
		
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
