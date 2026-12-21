package jp.co.gesc.second.web.action;

import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import jp.co.gesc.base.constant.MessageConstant;
import jp.co.gesc.base.constant.SystemConstant;
import jp.co.gesc.base.service.LogCommandService;
import jp.co.gesc.base.service.SystemInfoService;
import jp.co.gesc.base.util.DateUtil;
import jp.co.gesc.base.util.EnvPropertyUtil;
import jp.co.gesc.base.util.StringUtil;
import jp.co.gesc.base.web.action.BaseAction;
import jp.co.gesc.second.service.A006Service;
import jp.co.gesc.second.service.SecondService;
import jp.co.gesc.second.service.UpdateDateService;
import jp.co.gesc.second.valueobject.A006VO;
import jp.co.gesc.second.valueobject.SecondVO;
import jp.co.gesc.second.valueobject.UpdateDateVO;
import jp.co.gesc.second.web.form.ShitenForm;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.springframework.beans.support.PagedListHolder;
/**
*
* File Name: ShitenAction.java (支店検索アクション)
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0	2013/06/06		SunJiaYang			新規作成：S0130002 本店集計
**/
public class ShitenAction extends BaseAction{
	
	/**テーブルフラグ変数
	 * tableFlag = 1	テーブル利用可能
	 * tableFlag = 0	テーブル利用不可能
	 */
	int tableFlag;	

	public ActionForward doExecute(ActionMapping mapping, ActionForm form,HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		LogCommandService logService = (LogCommandService)getService("LOGCOMMAND_SERVICE", request);
		ShitenForm acctForm = (ShitenForm)form;
		A006Service a006Service = (A006Service)getService("A006_SERVICE", request);
		UpdateDateService updateDateservice = (UpdateDateService) getService("UpdateDate_SERVICE", request);
		String kanryoYM;
		String zipno;
		String keino;
		String tyumobango;
		
		//社員区分
		String kiyakuName;
		//
		SecondVO secondvo = new SecondVO();	
		SecondService secondService = (SecondService)getService("SECOND_SERVICE", request);
			
		//「検索」ボタンを押す
		if ("SEL".equals(acctForm.getMode())) {
			List shitenItem = null;
			A006VO a006VO = acctForm.getA006VO();
			//Mod by SunJiaYang For 本店集計の修正 2014/12/11 Start
			//a006VO.setAnkStrcd(request.getSession().getAttribute("userId").toString().substring(0,6));
			a006VO.setAnkStrcd("");
			a006VO.setAnkHontencd(request.getSession().getAttribute("userId").toString().substring(0,6));
			//Mod by SunJiaYang For 本店集計の修正 2014/12/11 End
			shitenItem = a006Service.getSearchShiten(a006VO);

			if (shitenItem != null && shitenItem.size() > 0) {
				int countFlg = shitenItem.size();
				PagedListHolder itemList = new PagedListHolder(shitenItem);
				// 画面一覧対象の設定
				acctForm.setPageList(itemList);
				acctForm.setPageSize(String.valueOf(acctForm.getMaxRows()));
				acctForm.setMaxRows(acctForm.getMaxRows());
				acctForm.setMinPageNum("1");
				acctForm.setPageCountNum("1");
				acctForm.setA006VO(a006VO);
				if (acctForm.getMaxRows() == 0) {
					acctForm.setMaxRows(10);
				}
				if(shitenItem.size()%acctForm.getMaxRows()==0){
					acctForm.setMaxPageCount(String.valueOf(shitenItem.size()/acctForm.getMaxRows()));
				}else{
					acctForm.setMaxPageCount(String.valueOf(shitenItem.size()/acctForm.getMaxRows()+1));
				}
				if (Integer.valueOf(acctForm.getPagesCount()) <=5) {
					acctForm.setMaxPageNum(String.valueOf(Integer.valueOf(acctForm.getPagesCount()) + 1));
				} else {
					acctForm.setMaxPageNum("6");
				}

				//検索結果の件数
				request.setAttribute("countFlg", String.valueOf(countFlg));
				
			} else {
				acctForm.setPageList(null);
				a006Service.setMessage(MessageConstant.ERR065);// 該当のデータが見当たりません。検索条件を変更して、再検索してください。 
			}
		
		} else if("NUM".equals(acctForm.getMode())||"NEX".equals(acctForm.getMode())||"PRE".equals(acctForm.getMode())) {
			acctForm.setPageCountNum(request.getParameter("pageCountNum"));
			
		} else if("SHITENINI".equals(acctForm.getMode())){
			request.getSession().setAttribute("PopWIn", 0);
			List shitenItem = null;
			A006VO a006VO = new A006VO();
			String searchShiten = java.net.URLDecoder.decode(request.getParameter("searchShiten"), "utf-8");
			a006VO.setSearchShiten(searchShiten);
			//Mod by SunJiaYang For 本店集計の修正 2014/12/11 Start
			//a006VO.setAnkStrcd(request.getSession().getAttribute("userId").toString().substring(0,6));
			String ankStrcd = java.net.URLDecoder.decode(request.getParameter("ankStrcd"), "utf-8");
			a006VO.setAnkStrcd(ankStrcd);
			a006VO.setAnkHontencd(request.getSession().getAttribute("userId").toString().substring(0,6));
			//Mod by SunJiaYang For 本店集計の修正 2014/12/11 End
			acctForm.setA006VO(a006VO);
			//「支店/営業所」を検索する
			shitenItem = a006Service.getSearchShiten(a006VO);
			
			a006VO.setSearchShiten(searchShiten);
			
			if(shitenItem!=null && shitenItem.size()>0){
				A006VO a006VO2 = (A006VO)shitenItem.get(0);
				//	検索結果が存在する。
				int countFlg = shitenItem.size();
				EnvPropertyUtil env = EnvPropertyUtil.getInstance();
				PagedListHolder itemList = new PagedListHolder(shitenItem);
				// 画面一覧対象の設定
				acctForm.setPageList(itemList);
				
				acctForm.setPageSize(String.valueOf(env.getPropertyInt("DEFAULT_PAGE_MAX_ROW")));
				acctForm.setMinPageNum("1");
				acctForm.setPageCountNum("1");
				if(shitenItem.size()%env.getPropertyInt("DEFAULT_PAGE_MAX_ROW")==0){
					acctForm.setMaxPageCount(String.valueOf(shitenItem.size()/env.getPropertyInt("DEFAULT_PAGE_MAX_ROW")));
				}else{
					acctForm.setMaxPageCount(String.valueOf(shitenItem.size()/env.getPropertyInt("DEFAULT_PAGE_MAX_ROW")+1));
				}
				if (Integer.valueOf(acctForm.getPagesCount()) <=5) {
					acctForm.setMaxPageNum(String.valueOf(Integer.valueOf(acctForm.getPagesCount()) + 1));
				} else {
					acctForm.setMaxPageNum("6");
				}
				//検索結果の件数
				request.setAttribute("countFlg", String.valueOf(countFlg));
//				if (countFlg == 1) {
//					String userAgent = (String)request.getSession().getAttribute("userAgent");
//					//iPadの場合
//					if ("ipad".equals(userAgent)) {
//						request.setAttribute("ONLOAD","javascript:window.opener.setSearchShitenAddr(\"" + a006VO2.getKnjjiGyosyonamn() + "\",\""  + a006VO2.getAnkStrcd() + "\");window.parent.resetJushoArea();");
//					} else {
//						//iPad以外の場合
//						request.setAttribute("ONLOAD","javascript:window.opener.setSearchShitenAddr(\"" + a006VO2.getKnjjiGyosyonamn() + "\",\""  + a006VO2.getAnkStrcd() + "\");window.close();");
//					}
//				} else {
					request.removeAttribute("ONLOAD");
//				}
			} else {
				//	検索結果が存在しない。
				acctForm.setMinPageNum("1");
				acctForm.setPageCountNum("1");
				acctForm.setMaxPageNum("1");
				acctForm.setPageList(null);
				
				request.removeAttribute("ONLOAD");
				a006Service.setMessage(MessageConstant.ERR065);
			}
		}
		
		return mapping.findForward("success");
	}
}
