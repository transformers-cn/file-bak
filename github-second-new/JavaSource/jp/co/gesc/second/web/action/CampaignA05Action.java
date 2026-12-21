package jp.co.gesc.second.web.action;



import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import jp.co.gesc.base.web.action.BaseAction;
import jp.co.gesc.second.service.CampaignService;
import jp.co.gesc.second.valueobject.UN1M056VO;
import jp.co.gesc.second.web.form.UN1M056Form;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

/**
*
* File Name: CampaignA05Action.java (リース計算履歴)
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2016/6/16		tangming		新規作成
**/

public class CampaignA05Action extends BaseAction {

	@Override
	protected ActionForward doExecute(ActionMapping mapping, ActionForm form,
			HttpServletRequest request, HttpServletResponse response)
			throws Exception {
			
			UN1M056VO un1m056vo = new UN1M056VO();
			CampaignService campaignService = (CampaignService) getService("CAMPAIGN_SERVICE", request);
			String A05FormSelect = request.getParameter("A05FormSelect");
			String monthlease = request.getParameter("monthlease");
			String propertyprice = request.getParameter("propertyprice");
			String rate = request.getParameter("rate");
			
			String accessPra1 = "";
			if(request.getParameter("SearchKey")==null || "".equals(request.getParameter("SearchKey")) || "null".equals(request.getParameter("SearchKey"))){
				accessPra1 = "";
			}else{
				accessPra1 = request.getParameter("SearchKey");
			}
			String accessPra2 = "";
			if(request.getParameter("Forward")==null || "".equals(request.getParameter("Forward")) || "null".equals(request.getParameter("Forward"))){
				accessPra2 = "";
			}else{
				accessPra2 = request.getParameter("Forward");
			}
			// アクセスURL取得
			String accessUrl = request.getRequestURL().toString();
			
			String forwardUrl = accessUrl.substring(0,accessUrl.lastIndexOf("/")) + "/Campaign.do?SearchKey="
					+ request.getParameter("SearchKey")
					+ "&Forward="
					+ request.getParameter("Forward");
			
			un1m056vo.setAccessurl(forwardUrl);//アクセスURL
			un1m056vo.setAccesspra1(accessPra1);//アクセスパラメータ１
			un1m056vo.setAccesspra2(accessPra2);//アクセスパラメータ２
			
			if("1".equals(A05FormSelect)){
				un1m056vo.setCalculateitem("①月額リース料");//"計算したいもの（①月額リース料、②物件価格、③リース料率）
			}else if("2".equals(A05FormSelect)){
				un1m056vo.setCalculateitem("②物件価格");//"計算したいもの（①月額リース料、②物件価格、③リース料率）
			}else if("3".equals(A05FormSelect)){
				un1m056vo.setCalculateitem("③リース料率");//"計算したいもの（①月額リース料、②物件価格、③リース料率）
			}
			if(monthlease==null || "".equals(monthlease)){
				un1m056vo.setMonthleaseamt("");//月額
			}else{
				un1m056vo.setMonthleaseamt(monthlease.replaceAll(",", ""));//月額
			}
			if(propertyprice==null || "".equals(propertyprice)){
				un1m056vo.setPropertyprice("");//物件価格
			}else{
				un1m056vo.setPropertyprice(propertyprice.replaceAll(",", ""));//物件価格
			}
			if(rate==null || "".equals(rate)){
				un1m056vo.setLeaserate("");//料率
			}else{
				un1m056vo.setLeaserate(rate.replaceAll(",", ""));//料率
			}

			un1m056vo.setLeasetimes("");//期間

			//insert data
			campaignService.insertUn1m056(un1m056vo);
			
			request.setAttribute("SearchKey", request.getParameter("SearchKey"));
			request.setAttribute("Forward", request.getParameter("Forward"));
			return null;
		}

}
