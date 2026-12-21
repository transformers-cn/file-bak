package jp.co.gesc.second.web.action;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import jp.co.gesc.base.constant.SystemConstant;
import jp.co.gesc.base.constant.SystemConstantMessage;
import jp.co.gesc.base.service.SystemInfoService;
import jp.co.gesc.base.util.SystemConstantPropertyUtil;
import jp.co.gesc.base.web.action.BaseAction;
import jp.co.gesc.second.service.CampaignService;
import jp.co.gesc.second.valueobject.UN1M053VO;
import jp.co.gesc.second.valueobject.UN1M055VO;
import jp.co.gesc.second.web.form.UN1M053Form;

import org.apache.commons.lang.StringUtils;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

/**
 *
 * File Name: CampaignAction.java (アクセス履歴作成＆特別キャンペーンのご案内画面アクション) 　　　　
 * 
 * Created: 2015/11/02 Original Author: taihui
 *
 * Classification: GE Confidential
 * 
 * ----------------------------------------------------------- [VSS HISTORY]
 * Last Check In $Date: 2015/11/02 22:42:29 $ Last Modify $Modtime: $ $Workfile:
 * $ $Revision: 1.0 $ $Author: dhconadmin $
 * ----------------------------------------------------------- 　Version When Who
 * Why ----------------------------------------------------------- 1.0
 * 2015/11/02 taikei 新規作成
 **/
public class CampaignAction extends BaseAction {

	@Override
	protected ActionForward doExecute(ActionMapping mapping, ActionForm form,
			HttpServletRequest request, HttpServletResponse response)
			throws Exception {

		CampaignService service = (CampaignService) getService(
				"CAMPAIGN_SERVICE", request);
		String second_login_url = SystemConstantPropertyUtil.getInstance().getPropertyString(SystemConstant.SECOND_LOGIN_URL);
		
		// アクセスパラメータ
		String accessPra1 = request.getParameter("SearchKey");
		String accessPra2 = request.getParameter("Forward");
		logger.debug("SearchKey ************************** >>>>>> "+accessPra1);
		logger.debug("Forward ************************** >>>>>> "+accessPra2);
		
		// アクセスURL取得
		String accessUrl = "";
		if (null == request.getParameter("linkFlg")
				|| "MApdf3".equals(request.getParameter("pdfFlg"))
				|| "MApdf4".equals(request.getParameter("pdfFlg"))) {
			accessUrl = getUrl(request);
		} else if("secondLoginLink".equals(request.getParameter("linkFlg"))){
			accessUrl = second_login_url;
			request.setAttribute("second_login_url", accessUrl);
		} else if("openPdfLink".equals(request.getParameter("linkFlg"))){
			if("MApdf2".equals(request.getParameter("pdfFlg"))){
				accessUrl = "SECOND PLUSデジタルプリント契約書.pdf";
			} else if("MApdf1".equals(request.getParameter("pdfFlg"))){
				accessUrl = "SECOND PLUS審査申込.pdf";
			} else if("pdf201".equals(request.getParameter("pdfFlg"))){
				accessUrl = "審査結果確認、申込内容修正、契約書出力機能マニュアル.pdf";
			} else if("MApdf5".equals(request.getParameter("pdfFlg"))){
				accessUrl = "SECOND PLUS注文書Web出力マニュアル";
			}
		} else {
			accessUrl = request.getParameter("accessUrl");
		}
		logger.debug("accessUrl ************************** >>>>>> "+accessUrl);
				
		// IPアドレス取得
		String clientIPAddress = getIpAddr(request);

		//ブラウザを取得する
		String clientBrowser = request.getHeader("user-agent");
		if(clientBrowser.length() > 200){
			clientBrowser = clientBrowser.substring(0, 200);
		}
		logger.debug("clientBrowser ************************** >>>>>> "+clientBrowser);
		
		service.init();
			
		service.insertUn1m052(accessUrl, accessPra1, accessPra2, clientIPAddress, clientBrowser);
		
		//open pdf
		if(null != request.getParameter("linkFlg") && "openPdfLink".equals(request.getParameter("linkFlg"))){
			String fileDir = SystemConstantMessage.getPropertyString("SECOND_DOC");
			String fileName = "";
			if("MApdf2".equals(request.getParameter("pdfFlg"))){
				fileName = SystemConstantMessage.getPropertyString("FILE_SECOND_MARTING_NOTEBOOK");
			} else if("MApdf1".equals(request.getParameter("pdfFlg"))){
				accessUrl = "SECOND PLUS審査申込.pdf";
				fileName = SystemConstantMessage.getPropertyString("FILE_SECOND_MARTING_WEBMOSIKOMI");
			} else if("pdf201".equals(request.getParameter("pdfFlg"))){
				accessUrl = "審査結果確認、申込内容修正、契約書出力機能マニュアル.pdf";
				fileName = SystemConstantMessage.getPropertyString("FILE_SECOND_MARTING_MANUAL3");
			} else if("MApdf3".equals(request.getParameter("pdfFlg"))){
				fileName = SystemConstantMessage.getPropertyString("FILE_SECOND_MARTING_MANUAL4");
			} else if("MApdf5".equals(request.getParameter("pdfFlg"))){
				fileName = SystemConstantMessage.getPropertyString("FILE_SECOND_MARTING_MANUAL5");
			} else if("MApdf4".equals(request.getParameter("pdfFlg"))){
				fileName = SystemConstantMessage.getPropertyString("FILE_SECOND_MARTING_MANUAL6");
			}
			return new ActionForward("/CampaignPdfOutPut.do?fileDir=" + fileDir + "&fileName=" + fileName);
		}
		
		if(null == request.getParameter("linkFlg")){
			List<UN1M055VO> getHtmlBody = null;
			request.setAttribute("SearchKey", accessPra1);
			request.setAttribute("Forward", accessPra2);
			request.setAttribute("second_login_url", second_login_url);
			
			if ("001".equals(accessPra2)) {
				return mapping.findForward("001");
				
			} else if ("002".equals(accessPra2)) {
				UN1M053Form un1m053Form = new UN1M053Form();
				//ステータス
				un1m053Form.setTalkStateCollectionSelect(((SystemInfoService)getService("SYS_INFO_SERVICE", request)).getTalkStateListForCampaign("05"));
				return mapping.findForward("002");
				
			} else if ("003".equals(accessPra2)) {
				return mapping.findForward("003");
				
			} else if ("004".equals(accessPra2)) {
				getHtmlBody = service.getHtmlBody("004");
				if(null != getHtmlBody && getHtmlBody.size() > 0){
					request.setAttribute("htmlBody", getHtmlBody.get(0).getHtmlBody());
				}
				return mapping.findForward("004");
				
			} else if ("005".equals(accessPra2)) {
				UN1M053Form un1m053Form = new UN1M053Form();
				//ステータス
				un1m053Form.setTalkStateCollectionSelect(((SystemInfoService)getService("SYS_INFO_SERVICE", request)).getTalkStateListForCampaign("05"));
				return mapping.findForward("005");
				
			} else if ("006".equals(accessPra2)) {
				getHtmlBody = service.getHtmlBody("006");
				if(null != getHtmlBody && getHtmlBody.size() > 0){
					request.setAttribute("htmlBody", getHtmlBody.get(0).getHtmlBody());
				}
				return mapping.findForward("006");
				
			} else if ("007".equals(accessPra2)) {
				getHtmlBody = service.getHtmlBody("007");
				if(null != getHtmlBody && getHtmlBody.size() > 0){
					request.setAttribute("htmlBody", getHtmlBody.get(0).getHtmlBody());
				}
				return mapping.findForward("007");
				
			} else if ("008".equals(accessPra2)) {
				getHtmlBody = service.getHtmlBody("008");
				if(null != getHtmlBody && getHtmlBody.size() > 0){
					request.setAttribute("htmlBody", getHtmlBody.get(0).getHtmlBody());
				}
				return mapping.findForward("008");
				
			} else if ("009".equals(accessPra2)) {
				UN1M053Form un1m053Form = new UN1M053Form();
				//ステータス
				un1m053Form.setTalkStateCollectionSelect(((SystemInfoService)getService("SYS_INFO_SERVICE", request)).getTalkStateListForCampaign(""));
				return mapping.findForward("009");
				
			} else if ("010".equals(accessPra2)) {
				getHtmlBody = service.getHtmlBody("010");
				if(null != getHtmlBody && getHtmlBody.size() > 0){
					request.setAttribute("htmlBody", getHtmlBody.get(0).getHtmlBody());
				}
				return mapping.findForward("010");
				
			} else if ("011".equals(accessPra2)) {
				getHtmlBody = service.getHtmlBody("011");
				if(null != getHtmlBody && getHtmlBody.size() > 0){
					request.setAttribute("htmlBody", getHtmlBody.get(0).getHtmlBody());
				}
				return mapping.findForward("011");
				
			} else if ("012".equals(accessPra2)) {
				return mapping.findForward("012");
				
			} else if ("A01".equals(accessPra2)) {
				getHtmlBody = service.getHtmlBody("A01");
				if(null != getHtmlBody && getHtmlBody.size() > 0){
					request.setAttribute("htmlBody", getHtmlBody.get(0).getHtmlBody());
				}
				return mapping.findForward("A01");
				
			} else if ("A02".equals(accessPra2)) {
				getHtmlBody = service.getHtmlBody("A02");
				if(null != getHtmlBody && getHtmlBody.size() > 0){
					request.setAttribute("htmlBody", getHtmlBody.get(0).getHtmlBody());
				}
				return mapping.findForward("A02");
				
			} 
			//add by tang ming 20160722 start
//			else if ("301".equals(accessPra2)) {
//				getHtmlBody = service.getHtmlBody("301");
//				if(null != getHtmlBody && getHtmlBody.size() > 0){
//					request.setAttribute("htmlBody", getHtmlBody.get(0).getHtmlBody());
//				}
//				return mapping.findForward("301");
//				
//			} 
			//add by tang ming 20160722 end
			else if ("101".equals(accessPra2)) {
				getHtmlBody = service.getHtmlBody("101");
				if(null != getHtmlBody && getHtmlBody.size() > 0){
					request.setAttribute("htmlBody", getHtmlBody.get(0).getHtmlBody());
				}
				return mapping.findForward("101");
			} else if ("201".equals(accessPra2)) {
				getHtmlBody = service.getHtmlBody("201");
				if(null != getHtmlBody && getHtmlBody.size() > 0){
					request.setAttribute("htmlBody", getHtmlBody.get(0).getHtmlBody());
				}
				return mapping.findForward("201");
			} else if ("302".equals(accessPra2)) {
				getHtmlBody = service.getHtmlBody("302");
				if(null != getHtmlBody && getHtmlBody.size() > 0){
					request.setAttribute("htmlBody", getHtmlBody.get(0).getHtmlBody());
				}
				return mapping.findForward("302");
			} else if ("601".equals(accessPra2)) {
				getHtmlBody = service.getHtmlBody("601");
				if(null != getHtmlBody && getHtmlBody.size() > 0){
					request.setAttribute("htmlBody", getHtmlBody.get(0).getHtmlBody());
				}
				return mapping.findForward("601");
			} else if ("501".equals(accessPra2)) {
				getHtmlBody = service.getHtmlBody("501");
				if(null != getHtmlBody && getHtmlBody.size() > 0){
					request.setAttribute("htmlBody", getHtmlBody.get(0).getHtmlBody());
				}
				return mapping.findForward("501");
			} else if ("303".equals(accessPra2)) {
				getHtmlBody = service.getHtmlBody("303");
				if(null != getHtmlBody && getHtmlBody.size() > 0){
					request.setAttribute("htmlBody", getHtmlBody.get(0).getHtmlBody());
				}
				return mapping.findForward("303");
			} else if ("502".equals(accessPra2)) {
				getHtmlBody = service.getHtmlBody("502");
				if(null != getHtmlBody && getHtmlBody.size() > 0){
					request.setAttribute("htmlBody", getHtmlBody.get(0).getHtmlBody());
				}
				return mapping.findForward("502");
			}
			//add by tang ming 20160613 start
			else if ("A03".equals(accessPra2)) {
				getHtmlBody = service.getHtmlBody("A03");
				if (null != getHtmlBody && getHtmlBody.size() > 0) {
					request.setAttribute("htmlBody", getHtmlBody.get(0)
							.getHtmlBody());
				}
				return mapping.findForward("A03");
			} else if ("A04".equals(accessPra2)) {
				getHtmlBody = service.getHtmlBody("A04");
				if (null != getHtmlBody && getHtmlBody.size() > 0) {
					request.setAttribute("htmlBody", getHtmlBody.get(0)
							.getHtmlBody());
				}
				return mapping.findForward("A04");
			} else if ("A05".equals(accessPra2)) {
				return mapping.findForward("A05");
			} else if ("202".equals(accessPra2)) {
				getHtmlBody = service.getHtmlBody("202");
				if (null != getHtmlBody && getHtmlBody.size() > 0) {
					request.setAttribute("htmlBody", getHtmlBody.get(0)
							.getHtmlBody());
				}
				return mapping.findForward("202");
			}
			//add by tang ming 20160613 end
			//add by tang ming 20160722 start
			else if ("A06".equals(accessPra2)) {
				getHtmlBody = service.getHtmlBody("A06");
				if (null != getHtmlBody && getHtmlBody.size() > 0) {
					request.setAttribute("htmlBody", getHtmlBody.get(0)
							.getHtmlBody());
				}
				return mapping.findForward("A06");
			} else if ("A07".equals(accessPra2)) {
				getHtmlBody = service.getHtmlBody("A07");
				if (null != getHtmlBody && getHtmlBody.size() > 0) {
					request.setAttribute("htmlBody", getHtmlBody.get(0)
							.getHtmlBody());
				}
				return mapping.findForward("A07");
			}
			//add by tang ming 20160722 end
			//9月度のLP　start
			else if ("A08".equals(accessPra2)) {
				getHtmlBody = service.getHtmlBody("A08");
				if (null != getHtmlBody && getHtmlBody.size() > 0) {
					request.setAttribute("htmlBody", getHtmlBody.get(0)
							.getHtmlBody());
				}
				return mapping.findForward("A08");
			} else if ("A09".equals(accessPra2)) {
				getHtmlBody = service.getHtmlBody("A09");
				if (null != getHtmlBody && getHtmlBody.size() > 0) {
					request.setAttribute("htmlBody", getHtmlBody.get(0)
							.getHtmlBody());
				}
				return mapping.findForward("A09");
			} else if ("A10".equals(accessPra2)) {
				getHtmlBody = service.getHtmlBody("A10");
				if (null != getHtmlBody && getHtmlBody.size() > 0) {
					request.setAttribute("htmlBody", getHtmlBody.get(0)
							.getHtmlBody());
				}
				return mapping.findForward("A10");
			} else if ("102".equals(accessPra2)) {
				getHtmlBody = service.getHtmlBody("102");
				if (null != getHtmlBody && getHtmlBody.size() > 0) {
					request.setAttribute("htmlBody", getHtmlBody.get(0)
							.getHtmlBody());
				}
				return mapping.findForward("102");
			}
			//9月度のLP　end
			//10月度のLP　start
			else if ("A11".equals(accessPra2)) {
				getHtmlBody = service.getHtmlBody("A11");
				if (null != getHtmlBody && getHtmlBody.size() > 0) {
					request.setAttribute("htmlBody", getHtmlBody.get(0)
							.getHtmlBody());
				}
				return mapping.findForward("A11");
			} else if ("A12".equals(accessPra2)) {
				getHtmlBody = service.getHtmlBody("A12");
				if (null != getHtmlBody && getHtmlBody.size() > 0) {
					request.setAttribute("htmlBody", getHtmlBody.get(0)
							.getHtmlBody());
				}
				return mapping.findForward("A12");
			}
			//10月度のLP　end
			//11月度のLP　start
			else if ("103".equals(accessPra2)) {
				getHtmlBody = service.getHtmlBody("103");
				if (null != getHtmlBody && getHtmlBody.size() > 0) {
					request.setAttribute("htmlBody", getHtmlBody.get(0)
							.getHtmlBody());
				}
				return mapping.findForward("103");
			} else if ("203".equals(accessPra2)) {
				getHtmlBody = service.getHtmlBody("203");
				if (null != getHtmlBody && getHtmlBody.size() > 0) {
					request.setAttribute("htmlBody", getHtmlBody.get(0)
							.getHtmlBody());
				}
				return mapping.findForward("203");
			} else if ("A13".equals(accessPra2)) {
				getHtmlBody = service.getHtmlBody("A13");
				if (null != getHtmlBody && getHtmlBody.size() > 0) {
					request.setAttribute("htmlBody", getHtmlBody.get(0)
							.getHtmlBody());
				}
				return mapping.findForward("A13");
			} else if ("A14".equals(accessPra2)) {
				getHtmlBody = service.getHtmlBody("A14");
				if (null != getHtmlBody && getHtmlBody.size() > 0) {
					request.setAttribute("htmlBody", getHtmlBody.get(0)
							.getHtmlBody());
				}
				return mapping.findForward("A14");
			} else if ("A15".equals(accessPra2)) {
				getHtmlBody = service.getHtmlBody("A15");
				if (null != getHtmlBody && getHtmlBody.size() > 0) {
					request.setAttribute("htmlBody", getHtmlBody.get(0)
							.getHtmlBody());
				}
				return mapping.findForward("A15");
			} else if ("A16".equals(accessPra2) || "A17".equals(accessPra2)) {
				getHtmlBody = service.getHtmlBody(accessPra2);
				if (null != getHtmlBody && getHtmlBody.size() > 0) {
					request.setAttribute("htmlBody", getHtmlBody.get(0).getHtmlBody());
				}
				UN1M053VO un1m053VO = new UN1M053VO();
				un1m053VO.setAplPra(accessPra1);
				un1m053VO.setAplPra2(accessPra2);
				String btnShowFlg = service.getUn1m053(un1m053VO);
				request.setAttribute("btnShowFlg", btnShowFlg);
				return mapping.findForward(accessPra2);
			}
			//11月度のLP　end
			//12月度のLP　start
			else if ("A19".equals(accessPra2)) {
				getHtmlBody = service.getHtmlBody("A19");
				if (null != getHtmlBody && getHtmlBody.size() > 0) {
					request.setAttribute("htmlBody", getHtmlBody.get(0).getHtmlBody());
				}
				return mapping.findForward("A19");
			} else if ("A20".equals(accessPra2)) {
				getHtmlBody = service.getHtmlBody("A20");
				if (null != getHtmlBody && getHtmlBody.size() > 0) {
					request.setAttribute("htmlBody", getHtmlBody.get(0).getHtmlBody());
				}
				return mapping.findForward("A20");
			} else if ("204".equals(accessPra2)) {
				getHtmlBody = service.getHtmlBody("204");
				if (null != getHtmlBody && getHtmlBody.size() > 0) {
					request.setAttribute("htmlBody", getHtmlBody.get(0).getHtmlBody());
				}
				return mapping.findForward("204");
			}
			//12月度のLP　end
			//2017年1月度のLP　start
			else if ("A21".equals(accessPra2)) {
				getHtmlBody = service.getHtmlBody("A21");
				if (null != getHtmlBody && getHtmlBody.size() > 0) {
					request.setAttribute("htmlBody", getHtmlBody.get(0).getHtmlBody());
				}
				return mapping.findForward("A21");
			}
			//2017年1月度のLP　end
			//2017年02月度のLP　start
			else if ("A23".equals(accessPra2)) {
				getHtmlBody = service.getHtmlBody("A23");
				if (null != getHtmlBody && getHtmlBody.size() > 0) {
					request.setAttribute("htmlBody", getHtmlBody.get(0)
							.getHtmlBody());
				}
				return mapping.findForward("A23");
			} else if ("A24".equals(accessPra2)) {
				getHtmlBody = service.getHtmlBody("A24");
				if (null != getHtmlBody && getHtmlBody.size() > 0) {
					request.setAttribute("htmlBody", getHtmlBody.get(0)
							.getHtmlBody());
				}
				return mapping.findForward("A24");
			}
			//2017年02月度のLP　end
			// ADD by yangenl 2017/02/14 start
			else if ("L01".equals(accessPra2)) {
				getHtmlBody = service.getHtmlBody("L01");
				if (null != getHtmlBody && getHtmlBody.size() > 0) {
					request.setAttribute("htmlBody", getHtmlBody.get(0)
							.getHtmlBody());
				}
				return mapping.findForward("L01");
			} else if ("L02".equals(accessPra2)) {
				getHtmlBody = service.getHtmlBody("L02");
				if (null != getHtmlBody && getHtmlBody.size() > 0) {
					request.setAttribute("htmlBody", getHtmlBody.get(0)
							.getHtmlBody());
				}
				return mapping.findForward("L02");
			} else if ("A25".equals(accessPra2)) {
				getHtmlBody = service.getHtmlBody("A25");
				if (null != getHtmlBody && getHtmlBody.size() > 0) {
					request.setAttribute("htmlBody", getHtmlBody.get(0)
							.getHtmlBody());
				}
				return mapping.findForward("A25");
			} else if ("A26".equals(accessPra2)) {
				getHtmlBody = service.getHtmlBody("A26");
				if (null != getHtmlBody && getHtmlBody.size() > 0) {
					request.setAttribute("htmlBody", getHtmlBody.get(0)
							.getHtmlBody());
				}
				return mapping.findForward("A26");
			} else if ("205".equals(accessPra2)) {
                getHtmlBody = service.getHtmlBody("205");
                if (null != getHtmlBody && getHtmlBody.size() > 0) {
                        request.setAttribute("htmlBody", getHtmlBody.get(0)
                                        .getHtmlBody());
                }
                return mapping.findForward("205");
			}else if ("A27".equals(accessPra2)) {
                getHtmlBody = service.getHtmlBody("A27");
                if (null != getHtmlBody && getHtmlBody.size() > 0) {
                        request.setAttribute("htmlBody", getHtmlBody.get(0)
                                        .getHtmlBody());
                }
                return mapping.findForward("A27");
			}else if ("L03".equals(accessPra2)) {
                getHtmlBody = service.getHtmlBody("L03");
                if (null != getHtmlBody && getHtmlBody.size() > 0) {
                        request.setAttribute("htmlBody", getHtmlBody.get(0)
                                        .getHtmlBody());
                }
                return mapping.findForward("L03");
			}else if ("L04".equals(accessPra2)) {
                getHtmlBody = service.getHtmlBody("L04");
                if (null != getHtmlBody && getHtmlBody.size() > 0) {
                        request.setAttribute("htmlBody", getHtmlBody.get(0)
                                        .getHtmlBody());
                }
                return mapping.findForward("L04");
			}else if ("A28".equals(accessPra2)) {
                getHtmlBody = service.getHtmlBody("A28");
                if (null != getHtmlBody && getHtmlBody.size() > 0) {
                        request.setAttribute("htmlBody", getHtmlBody.get(0)
                                        .getHtmlBody());
                }
                return mapping.findForward("A28");
			}else if ("L05".equals(accessPra2)) {
                getHtmlBody = service.getHtmlBody("L05");
                if (null != getHtmlBody && getHtmlBody.size() > 0) {
                        request.setAttribute("htmlBody", getHtmlBody.get(0)
                                        .getHtmlBody());
                }
                return mapping.findForward("L05");
			}else if ("L06".equals(accessPra2)) {
                getHtmlBody = service.getHtmlBody("L06");
                if (null != getHtmlBody && getHtmlBody.size() > 0) {
                        request.setAttribute("htmlBody", getHtmlBody.get(0)
                                        .getHtmlBody());
                }
                return mapping.findForward("L06");
			}
			// ADD by yangenl 2017/02/14 end
			//2017年06月度のLP　start
			else if ("L07".equals(accessPra2)) {
				getHtmlBody = service.getHtmlBody("L07");
				if (null != getHtmlBody && getHtmlBody.size() > 0) {
					request.setAttribute("htmlBody", getHtmlBody.get(0)
							.getHtmlBody());
				}
				return mapping.findForward("L07");
			} else if ("L08".equals(accessPra2)) {
				getHtmlBody = service.getHtmlBody("L08");
				if (null != getHtmlBody && getHtmlBody.size() > 0) {
					request.setAttribute("htmlBody", getHtmlBody.get(0)
							.getHtmlBody());
				}
				return mapping.findForward("L08");
			} else if ("A29".equals(accessPra2)) {
				getHtmlBody = service.getHtmlBody("A29");
				if (null != getHtmlBody && getHtmlBody.size() > 0) {
					request.setAttribute("htmlBody", getHtmlBody.get(0)
							.getHtmlBody());
				}
				return mapping.findForward("A29");
			} else if ("A30".equals(accessPra2)) {
				getHtmlBody = service.getHtmlBody("A30");
				if (null != getHtmlBody && getHtmlBody.size() > 0) {
					request.setAttribute("htmlBody", getHtmlBody.get(0)
							.getHtmlBody());
				}
				return mapping.findForward("A30");
			}//2017年06月度のLP　end
			//2017年07月度のLP　start
			else if ("A31".equals(accessPra2)) {
				getHtmlBody = service.getHtmlBody("A31");
				if (null != getHtmlBody && getHtmlBody.size() > 0) {
					request.setAttribute("htmlBody", getHtmlBody.get(0)
							.getHtmlBody());
				}
				return mapping.findForward("A31");
			}else if ("A32".equals(accessPra2)) {
				getHtmlBody = service.getHtmlBody("A32");
				if (null != getHtmlBody && getHtmlBody.size() > 0) {
					request.setAttribute("htmlBody", getHtmlBody.get(0)
							.getHtmlBody());
				}
				return mapping.findForward("A32");
			}else if ("A33".equals(accessPra2)) {
				getHtmlBody = service.getHtmlBody("A33");
				if (null != getHtmlBody && getHtmlBody.size() > 0) {
					request.setAttribute("htmlBody", getHtmlBody.get(0)
							.getHtmlBody());
				}
				return mapping.findForward("A33");
			}else if ("A34".equals(accessPra2)) {
				getHtmlBody = service.getHtmlBody("A34");
				if (null != getHtmlBody && getHtmlBody.size() > 0) {
					request.setAttribute("htmlBody", getHtmlBody.get(0)
							.getHtmlBody());
				}
				return mapping.findForward("A34");
			}else if ("L09".equals(accessPra2)) {
				getHtmlBody = service.getHtmlBody("L09");
				if (null != getHtmlBody && getHtmlBody.size() > 0) {
					request.setAttribute("htmlBody", getHtmlBody.get(0)
							.getHtmlBody());
				}
				return mapping.findForward("L09");
			}else if ("L10".equals(accessPra2)) {
				getHtmlBody = service.getHtmlBody("L10");
				if (null != getHtmlBody && getHtmlBody.size() > 0) {
					request.setAttribute("htmlBody", getHtmlBody.get(0)
							.getHtmlBody());
				}
				return mapping.findForward("L10");
			}else if ("A35".equals(accessPra2)) {
				getHtmlBody = service.getHtmlBody("A35");
				if (null != getHtmlBody && getHtmlBody.size() > 0) {
					request.setAttribute("htmlBody", getHtmlBody.get(0)
							.getHtmlBody());
				}
				return mapping.findForward("A35");
			}else if ("A36".equals(accessPra2)) {
				getHtmlBody = service.getHtmlBody("A36");
				if (null != getHtmlBody && getHtmlBody.size() > 0) {
					request.setAttribute("htmlBody", getHtmlBody.get(0)
							.getHtmlBody());
				}
				return mapping.findForward("A36");
			}else if ("A37".equals(accessPra2)) {
				getHtmlBody = service.getHtmlBody("A37");
				if (null != getHtmlBody && getHtmlBody.size() > 0) {
					request.setAttribute("htmlBody", getHtmlBody.get(0)
							.getHtmlBody());
				}
				return mapping.findForward("A37");
			}else if ("A38".equals(accessPra2)) {
				getHtmlBody = service.getHtmlBody("A38");
				if (null != getHtmlBody && getHtmlBody.size() > 0) {
					request.setAttribute("htmlBody", getHtmlBody.get(0)
							.getHtmlBody());
				}
				return mapping.findForward("A38");
			}			
			//2017年07月度のLP　end
			//2017年08月度のLP　START
			else if ("L11".equals(accessPra2)) {
				getHtmlBody = service.getHtmlBody("L11");
				if (null != getHtmlBody && getHtmlBody.size() > 0) {
					request.setAttribute("htmlBody", getHtmlBody.get(0)
							.getHtmlBody());
				}
				return mapping.findForward("L11");
			}else if ("L12".equals(accessPra2)) {
				getHtmlBody = service.getHtmlBody("L12");
				if (null != getHtmlBody && getHtmlBody.size() > 0) {
					request.setAttribute("htmlBody", getHtmlBody.get(0)
							.getHtmlBody());
				}
				return mapping.findForward("L12");
			}
			//2017年08月度のLP　END
			// 2017/08/31 add by pactera for smart Second Api start
			 else if ("B01".equals(accessPra2)) {
				//動産総合保険のご案内
				return mapping.findForward("B01");
			}
			 else if ("B02".equals(accessPra2)) {
				 String fileDir = SystemConstantMessage.getPropertyString("SECOND_DOC");
				 String fileName = SystemConstantMessage.getPropertyString("FILE_SMARTSECOND_AGREEMENT");
				 return new ActionForward("/CampaignPdfOutPut.do?fileDir=" + fileDir + "&fileName=" + fileName);
			 }
			// 2017/08/31 add by pactera for smart Second Api end
		}
		return null;
	}

	
	private String getUrl(HttpServletRequest request){
		
		StringBuffer url  = new StringBuffer();	
		if (!StringUtils.isEmpty(request.getQueryString())) {
			url.append(request.getRequestURL());
			url.append("?");  
			url.append(request.getQueryString()); 
		} 
		return url.toString();
	}

	private String getIpAddr(HttpServletRequest request) {
		String ip = request.getHeader("x-forwarded-for");
		if (ip == null || ip.length() == 0 || "unknown".equalsIgnoreCase(ip)) {
			ip = request.getHeader("Proxy-Client-IP");
		}
		if (ip == null || ip.length() == 0 || "unknown".equalsIgnoreCase(ip)) {
			ip = request.getHeader("WL-Proxy-Client-IP");
		}
		if (ip == null || ip.length() == 0 || "unknown".equalsIgnoreCase(ip)) {
			ip = request.getRemoteAddr();
		}
		return ip;
	}
}
