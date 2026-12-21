package jp.co.gesc.second.web.action;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import jp.co.gesc.base.constant.MessageConstant;
import jp.co.gesc.base.constant.SystemConstant;
import jp.co.gesc.base.service.LogCommandService;
import jp.co.gesc.base.service.SystemInfoService;
import jp.co.gesc.base.util.DateUtil;
import jp.co.gesc.base.util.EnvPropertyUtil;
import jp.co.gesc.base.util.MailInfo;
import jp.co.gesc.base.util.MailPropertyUtil;
import jp.co.gesc.base.util.MessagePropertyUtil;
import jp.co.gesc.base.util.NumberUtil;
import jp.co.gesc.base.util.SendMail;
import jp.co.gesc.base.util.StringUtil;
import jp.co.gesc.base.valueobject.BaseCTSVO;
import jp.co.gesc.base.web.action.BaseAction;
import jp.co.gesc.second.service.A036Service;
import jp.co.gesc.second.service.SecondService;
import jp.co.gesc.second.valueobject.A036VO;
import jp.co.gesc.second.web.form.A036Form;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.springframework.beans.support.PagedListHolder;



/**
*
* File Name: A036Action.java (SC一覧画面)
*　　　　 
* Created: 2016/09/26
* Original Author: YinDedong
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2016/09/26		YinDedong	FX注文書対応新規作成
**/

public class A036Action extends BaseAction {
	
	public ActionForward doExecute(ActionMapping mapping, ActionForm form,HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		
		A036Service sedA036Service = (A036Service)getService("A036_SERVICE", request);
		
		LogCommandService logService = (LogCommandService)getService("LOGCOMMAND_SERVICE", request);		
		
		A036Form acctForm = (A036Form) form;
		
		// 現在利用しているセッションID
		String sessionId = request.getSession().getId();
		String sanyoAgent = (String)request.getSession().getAttribute("SanyoAgent");
	  	if ("MENU".equals(acctForm.getMode())) {
	  		return mapping.findForward("menu");
	  	}
	  	if ("SEL".equals(acctForm.getMode())) {
			SecondService secondService = (SecondService)getService("SECOND_SERVICE", request);
			EnvPropertyUtil env = EnvPropertyUtil.getInstance();
			/**テーブルフラグ変数
			 * tableFlag = 1	テーブル利用可能
			 * tableFlag = 0	テーブル利用不可能
			 */
			int tableFlag;							
			
			//テーブル名前のリスト
			List tableNameList = new ArrayList();
			List<A036VO> outDetail = new ArrayList<A036VO>();
			tableNameList.add(SystemConstant.TB_WEBMAOWUSHIKOMITAIYAOU);
			
			tableFlag = secondService.IsDBEnale(tableNameList);
			
			//テーブル利用不可能能の場合
			if (tableFlag == 0){
				return mapping.findForward("dbUnable");
			}
			
			try {
				// 検索ボタンを押し
				
				logger.debug("送信データの作成	start <<<<<<");
				A036VO sedA036VO = acctForm.getSedA036VO();
				
				sedA036VO.setPayDate01(sedA036VO.getPayDate01().replace("/", ""));
				sedA036VO.setPayDate02(sedA036VO.getPayDate02().replace("/", ""));
				sedA036VO.setRequestDate01(sedA036VO.getRequestDate01().replace("/", ""));
				sedA036VO.setRequestDate02(sedA036VO.getRequestDate02().replace("/", ""));
				sedA036VO.setSyouninDate01(sedA036VO.getSyouninDate01().replace("/", ""));
				sedA036VO.setSyouninDate02(sedA036VO.getSyouninDate02().replace("/", ""));
				
				// 社内ログインするとき、注文書NOを入力した場合、過去1年分（受付日ベース）までの制限がなくします。
//				if ("1".equals(sanyoAgent) && !StringUtil.isBlank(sedA036VO.getAplNo())) {
//					String dateOfAgo = DateUtil.addMonth(sedA036VO.getRequestDate02(), -12);
//					if (DateUtil.toDate(sedA036VO.getRequestDate01()).before(DateUtil.toDate(dateOfAgo))) {
//						sedA036VO.setRequestDate01(dateOfAgo);
//					}
//				}
				
	            logger.debug("契約NO >>>>>> "+sedA036VO.getAplNo());
	            logger.debug("販社名 >>>>>> "+sedA036VO.getStoreNm());
	            logger.debug("お客様名 >>>>>> "+sedA036VO.getApplicantKanjiNm());
	            logger.debug("注文書状況 >>>>>> "+sedA036VO.getFxOrderFileStatus());
	            logger.debug("担当者 >>>>>> "+sedA036VO.getStoreContactNm());
	            logger.debug("受付日From >>>>>> "+sedA036VO.getRequestDate01());
	            logger.debug("受付日To >>>>>> "+sedA036VO.getRequestDate02());
	            logger.debug("支払日From >>>>>> "+sedA036VO.getPayDate01());
	            logger.debug("支払日To >>>>>> "+sedA036VO.getPayDate02());
	            logger.debug("承認日From >>>>>> "+sedA036VO.getSyouninDate01());
	            logger.debug("承認日To >>>>>> "+sedA036VO.getSyouninDate02());
	            logger.debug("社内Flg >>>>>> "+sanyoAgent);
	            
				logger.debug("送信データの作成	end <<<<<<");
				
				logger.debug("受信データ処理　start <<<<<<");
				
				outDetail= sedA036Service.getFxStoreOrder(sedA036VO);
				// 実行結果はヌル以外
				if (outDetail != null && outDetail.size() > 0) {
					for (A036VO outObj:outDetail) {
						if (!StringUtil.isBlank(outObj.getApprovedDt())) {
							outObj.setApprovedDt(DateUtil.getDateString(outObj.getApprovedDt()));
						}
						if (!StringUtil.isBlank(outObj.getRcptDt())) {
							outObj.setRcptDt(DateUtil.getDateString(outObj.getRcptDt()));
						}
						if (!StringUtil.isBlank(outObj.getPayScheduleDt())) {
							outObj.setPayScheduleDt(DateUtil.getDateString(outObj.getPayScheduleDt()));
						}
						outObj.setPropertyAmt(NumberUtil.formatNumber(outObj.getPropertyAmt(),"###,###"));
						// 
						String applicantKanjiNm = "";
						String fxMailSendName = "";
						String applicantCls = outObj.getApplicantCls();
						
						// 個人法人区分が”3：法人”の場合
						if("3".equals(applicantCls)) {
							
							applicantKanjiNm = this.getApplicantNm(outObj.getApplicantKanjiNm(),outObj.getClsNm1(),outObj.getCorporatedesignationbaCls());
							
						} else if("2".equals(applicantCls)){
							//個人事業者の場合
							//「商号・代表者氏名」＝申込者情報．勤務先部署名漢字＝ブランクの場合、申込者情報．申込者氏名漢字
							//上記以外、申込者情報．勤務先部署名漢字＋全角スペース＋申込者情報．申込者氏名漢字
							//1段目：屋号--20151026変更
							if(StringUtil.isBlank(outObj.getWorkdeptkanjiNm())){
								applicantKanjiNm = getMosikomiSimeiSei(outObj.getApplicantKanjiNm()) + "　様";
							}else{
								applicantKanjiNm = outObj.getWorkdeptkanjiNm();
							}
						}
						else {
							applicantKanjiNm = getMosikomiSimeiSei(outObj.getApplicantKanjiNm()) + "　様";
						}
						
						if("3".equals(applicantCls)) { 
							fxMailSendName = this.getApplicantNm(getMaskName(outObj.getApplicantKanjiNm()), outObj.getClsNm1(),outObj.getCorporatedesignationbaCls());
						}								
						else if("2".equals(applicantCls)){
							if(StringUtil.isBlank(outObj.getWorkdeptkanjiNm())){
								fxMailSendName = getMaskName(getMosikomiSimeiSei(outObj.getApplicantKanjiNm())) + "　様";
							}else{
								fxMailSendName = getMaskName(outObj.getWorkdeptkanjiNm());
							}
						}else {
							fxMailSendName = getMaskName(getMosikomiSimeiSei(outObj.getApplicantKanjiNm())) + "　様";
						}
						
						outObj.setApplicantKanjiNm(applicantKanjiNm);
						outObj.setFxMailSendName(fxMailSendName);
						// 与信状態が「確認中」「確認済」「P申請中｝の場合
						if(outObj.getCreditState().equals("05") || outObj.getCreditState().equals("06") || outObj.getCreditState().equals("07")){
							outObj.setCreditState("true");
						}
						// 画面表示Length制限
						outObj.setStoreNmLimit(maxLengthCutter(outObj.getStoreNm(),28));
						outObj.setStorelocationNmLimit(maxLengthCutter(outObj.getStorelocationNm(),28));
						outObj.setApplicantKanjiNmLimit(maxLengthCutter(outObj.getApplicantKanjiNm(),28));
						
						logger.debug("販社名= " + outObj.getStoreNm());
						logger.debug("事業所名= " + outObj.getStorelocationNm());
						logger.debug("お客様名= " + outObj.getApplicantKanjiNm());
						logger.debug("注文書NO= " + outObj.getAplNo());
						logger.debug("担当者= " + outObj.getStoreContactNm());
						logger.debug("受付日= " + outObj.getRcptDt());
						logger.debug("支払日= " + outObj.getPayScheduleDt());
						logger.debug("物件代金= " + outObj.getPropertyAmt());
						logger.debug("注文書状況= " + outObj.getFxOrderFileStatus());
						logger.debug("与信状態= " + outObj.getCreditState());
						logger.debug("承認日= " + outObj.getApprovedDt());
						logger.debug("");
						
					}
				}

				logger.debug("受信データ処理　end <<<<<<");
			  	if (outDetail == null || outDetail.size() < 1 ) {
			  		
			  		sedA036Service.setMessage(MessageConstant.ERR119);
			  		
			  	} 
				sedA036VO.setPayDate01(sedA036VO.getPayDate01().equals("")?"":DateUtil.getDateString(sedA036VO.getPayDate01()));
				sedA036VO.setPayDate02(sedA036VO.getPayDate02().equals("")?"":DateUtil.getDateString(sedA036VO.getPayDate02()));
				sedA036VO.setRequestDate01(sedA036VO.getRequestDate01().equals("")?"":DateUtil.getDateString(sedA036VO.getRequestDate01()));
				sedA036VO.setRequestDate02(sedA036VO.getRequestDate02().equals("")?"":DateUtil.getDateString(sedA036VO.getRequestDate02()));
				sedA036VO.setSyouninDate01(sedA036VO.getSyouninDate01().equals("")?"":DateUtil.getDateString(sedA036VO.getSyouninDate01()));
				sedA036VO.setSyouninDate02(sedA036VO.getSyouninDate02().equals("")?"":DateUtil.getDateString(sedA036VO.getSyouninDate02()));

				} catch (Exception e) {				
					e.printStackTrace();
					logger.debug("Webサービス異常 >> "+e);
					return mapping.findForward("dbUnable");
				}			
				
				PagedListHolder itemList = new PagedListHolder(outDetail);
				
				//画面一覧対象の設定
				acctForm.setPageList(itemList);
				
				if(acctForm.getMaxRows()==null){
					acctForm.setPageSize("20");
				}else{
					acctForm.setPageSize(acctForm.getMaxRows());
				}
				acctForm.setMinPageNum("1");
				acctForm.setPageCountNum("1");
				if("0".equals(acctForm.getMaxRows()) || acctForm.getMaxRows() == null){
					if(outDetail.size()%env.getPropertyInt("20_PAGE_MAX_ROW")==0){
						acctForm.setMaxPageCount(String.valueOf(outDetail.size()/env.getPropertyInt("20_PAGE_MAX_ROW")));
					}else{
						acctForm.setMaxPageCount(String.valueOf(outDetail.size()/env.getPropertyInt("20_PAGE_MAX_ROW")+1));
					}
				}else{
					if(outDetail.size()%Integer.valueOf(acctForm.getMaxRows())==0){
						acctForm.setMaxPageCount(String.valueOf(outDetail.size()/Integer.valueOf(acctForm.getMaxRows())));
					}else{
						acctForm.setMaxPageCount(String.valueOf(outDetail.size()/Integer.valueOf(acctForm.getMaxRows())+1));
					}
				}
				if (Integer.valueOf(acctForm.getPagesCount()) <=5) {
					acctForm.setMaxPageNum(String.valueOf(Integer.valueOf(acctForm.getPagesCount()) + 1));
				} else {
					acctForm.setMaxPageNum("6");
				}
				
		} 
	  	
	  	String aplNo = request.getParameter("aplNo");
	  	String storeContactNm = request.getParameter("storeContactNm");
	  	String fxMailSendName = request.getParameter("fxMailSendName");
	  	String to = request.getParameter("storeContactEmail");
	  	String salecontactPcmail = request.getParameter("salecontactPcmail") ;
	  	String isrcontactPcmail = request.getParameter("isrcontactPcmail");
	  	// FX注文書承認&取消
	  	if ("SYN".equals(acctForm.getMode())) {
	  		//漢字Decode
	  		storeContactNm = java.net.URLDecoder.decode(storeContactNm, "utf-8");
	  		fxMailSendName = java.net.URLDecoder.decode(fxMailSendName, "utf-8");
	  		A036VO paramVo = new A036VO();
	  		paramVo.setFxOrderFileStatus("4");
	  		paramVo.setApprovedDt(DateUtil.format(new Date(), "YYYYMMDD"));
	  		//Mail用Map
	  		Map<String, String> map = new HashMap<String,String>();
	  		String bcc="";
	  		if(aplNo.indexOf(",")>0){
	  			// 一括注文承認
	  			String[] aplNos = strSub(aplNo);
	  			String[] storeContactNms = strSub(storeContactNm);
	  			String[] fxMailSendNames = strSub(fxMailSendName);
	  			String[] tos = strSub(to);
	  			String[] salecontactPcmails = strSub(salecontactPcmail);
	  			String[] isrcontactPcmails = strSub(isrcontactPcmail);
	  			
	  			for(int i = 0;i<aplNos.length;i++){
	  				bcc="";
	  				map.put("aplNo", aplNos[i]);
	  				map.put("storeContactNm", storeContactNms[i]==""?"":this.getMosikomiSimeiSei(storeContactNms[i]) + "　様");
	  				map.put("fxMailSendName", fxMailSendNames[i]);
	  				
	  				paramVo.setAplNo(aplNos[i]);
	  				int updResult = sedA036Service.updateOrderctrl(paramVo);
	  				
	  				if(!StringUtil.isBlank(salecontactPcmails[i])){
	  					bcc+=salecontactPcmails[i] + ",";
	  				}
	  				if(!StringUtil.isBlank(isrcontactPcmails[i])){
	  					bcc+=isrcontactPcmails[i];
	  				}
	  				if(!StringUtil.isBlank(updResult) && updResult > 0){
		  				this.sendMail(map,tos[i],bcc);
		  				logService.insertLogIntoDB("A036", "FX一括注文承認", aplNos[i], request);
	  				}
	  			}
	  		}else{
	  			// 承認
  				map.put("aplNo", aplNo);
  				map.put("storeContactNm", storeContactNm==""?"":this.getMosikomiSimeiSei(storeContactNm) + "　様");
  				map.put("fxMailSendName", fxMailSendName);
	  			
	  			paramVo.setAplNo(aplNo);
	  			int updResult = sedA036Service.updateOrderctrl(paramVo);
	  			
  				if(!StringUtil.isBlank(salecontactPcmail)){
  					bcc+=salecontactPcmail + ",";
  				}
  				if(!StringUtil.isBlank(isrcontactPcmail)){
  					bcc+=isrcontactPcmail;
  				}
  				if(!StringUtil.isBlank(updResult) && updResult > 0){
	  				this.sendMail(map,to,bcc);
	  				logService.insertLogIntoDB("A036", "FX注文書承認", aplNo, request);
  				}
	  		}
	  		
	  		return null;
	  	}
	  	
	  	// 承認取消
	  	if ("SYNCAL".equals(acctForm.getMode())) {
	  		A036VO paramVo = new A036VO();
	  		paramVo.setFxOrderFileStatus("3");
	  		paramVo.setAplNo(aplNo);
	  		paramVo.setApprovedDt("");
	  		
	  		sedA036Service.updateOrderctrl(paramVo);
	  		logService.insertLogIntoDB("A036", "FX注文書承認取消", aplNo, request);
	  		return null;
	  	}
		// Selecttextの処理
		this.selectFormat(acctForm, request);
		
		if (request.getSession().getAttribute("loginFrom") == null || "".equals(request.getSession().getAttribute("loginFrom"))) {
			
			// ログインから
			request.getSession().setAttribute("loginFrom", "0");
			
		}
		
		return mapping.findForward("success");
		
	}

	private String getApplicantNm(String applicantKanjiNm,String clsNm,String corporatedesignationbaCls) {
		if("1".equals(corporatedesignationbaCls)){
			applicantKanjiNm = StringUtil.nullToBlank(clsNm) + "　" + applicantKanjiNm;
		}else{
			applicantKanjiNm = applicantKanjiNm + "　" + StringUtil.nullToBlank(clsNm);
		}
		return applicantKanjiNm;
	}

	private void sendMail(Map<String, String> map,String to,String bcc) throws Exception {
		//メール情報
		MailInfo mailInfo = new MailInfo();
		//メールのHOSTを設定
		mailInfo.setHost(MailPropertyUtil.getInstance().getPropertyString(SystemConstant.MAIL_HOST));

		//メールのFROMを設定
		mailInfo.setFrom(MailPropertyUtil.getInstance().getPropertyString(SystemConstant.FX_MAIL_FROM));

		//メールのSubjectを設定
		mailInfo.setSubject(MessagePropertyUtil.getInstance().getEncodeProperty(MessageConstant.ML000005));
		
		mailInfo.setContent(getMailContent(map, "chumonsyoSyounin.ftl"));
		mailInfo.setTo(to);
		mailInfo.setBcc(bcc);
		SendMail.sendMail(mailInfo);
	}

	private String[] strSub(String str) {
		str = str.substring(0,str.length()-1);
		return str.split(",",20);
	}
	
	private void selectFormat(A036Form acctForm, HttpServletRequest request) {
		
		BaseCTSVO[] baseCTSVO = ((SystemInfoService)getService("SYS_INFO_SERVICE", request)).getALLElements("C14");
		
		BaseCTSVO[] baseCTSVO2 = new  BaseCTSVO[baseCTSVO.length - 1];
		
		for (int i = 0; i < baseCTSVO2.length; i++) {
			
			baseCTSVO2[i] = baseCTSVO[i + 1];
			
		}
		
		acctForm.setAnkStatusCollectionSelect(baseCTSVO2);
		
	}
	
	private String getMaskName(String name) {
		if (StringUtil.isBlank(name))return name;
		if (name.length() == 1)	return name;
		String newName = "";
		for (int i = 0; i < name.length(); i++) {
			if (i % 2 == 0) {
				newName = newName + name.charAt(i);
			} else {
				newName = newName + "■";
			}
		}
		return newName;
	}
	
	/**
     * 申込者氏名漢字を取得する
     *
     * @param  String 申込者氏名漢字
     * @return String 申込者の姓
     */
	private String getMosikomiSimeiSei(String mosikomiSimei) {
		String rtnStr = "";
		int index;
		//int strLength;

		// 「申込者氏名漢字」の前後スペースは、削除する。
		mosikomiSimei = mosikomiSimei.replace("　", " ").trim();
		index = mosikomiSimei.indexOf(" ");
		//strLength = mosikomiSimei.length();

		// スペースある場合
		if (index > 0) {
			// スペース（全角、半角）の前まで取得し、 申込者の姓を編集
			rtnStr = mosikomiSimei.substring(0, index);
		} else {
			// 先頭から文字数が偶数の場合 先頭から文字数÷２の文字数を取得し、申込者の姓を編集
			//			if (strLength % 2 == 0) {
			//				rtnStr = mosikomiSimei.substring(0, strLength / 2);
			//			} // 先頭から文字数が奇数の場合 文字数÷２の小数点１位を繰上げるの文字数を取得し、申込者の姓を編集
			//			else {
			//				rtnStr = mosikomiSimei.substring(0, strLength / 2 + 1);
			//			}
			rtnStr = mosikomiSimei;
		}
		// rtnStr = rtnStr + "　様";
		return rtnStr;
	}
	
	private String maxLengthCutter(String str,int maxLength){
		String temp = null;
		if(str != null){
			int length = str.length();
			if(length > maxLength){
				temp = str.substring(0,maxLength);
			}else{
				temp = str;
			}
			return temp;  
		}else{
			return null;  
		}
 }

	
}
