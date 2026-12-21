//Classification: GE Confidential
package jp.co.gesc.second.web.action;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import jp.co.gesc.base.constant.SystemConstant;
import jp.co.gesc.base.util.StringUtil;
import jp.co.gesc.base.web.action.BaseAction;
import jp.co.gesc.second.service.A02702Service;
import jp.co.gesc.second.service.A027Service;
import jp.co.gesc.second.service.SecondService;
import jp.co.gesc.second.valueobject.A027VO01;
import jp.co.gesc.second.valueobject.A027VO02;
import jp.co.gesc.second.web.form.A027_04Form;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

/**
 * 
 * File Name: A027_04Action.java (法人情報検索)
 * 
 * Created: 2016/12/23 Original Author: DongZhenGang
 * 
 * Classification: GE Confidential
 * 
 */
public class A027_04Action extends BaseAction {

	public ActionForward doExecute(ActionMapping mapping, ActionForm form,
			HttpServletRequest request, HttpServletResponse response)
			throws Exception {
		SecondService secondService = (SecondService)getService("SECOND_SERVICE", request);
		ActionForward forward = new ActionForward();
		/**テーブルフラグ変数
		 * tableFlag = 1	テーブル利用可能
		 * tableFlag = 0	テーブル利用不可能
		 */
		int tableFlag;							
		//テーブル名前のリスト
		List tableNameList = new ArrayList();
		tableNameList.add(SystemConstant.TB_YUBINNOMASTER);
		tableFlag = secondService.IsDBEnale(tableNameList);	
			
		A02702Service a02702Service = (A02702Service) getService(
				"A02702_SERVICE", request);
		String addressStr ="";
		//テーブル利用可能の場合
		if (tableFlag == 1){
			if(!StringUtil.isBlank(request.getParameter("mode")) && "SELINI".equals(request.getParameter("mode"))){
				A027_04Form actForm = (A027_04Form) form;
				A027VO01 a027vo01 = new A027VO01();
				
				String search_hojinName = java.net.URLDecoder.decode((String) request.getParameter("search_hojinName"), "UTF-8"); ;
				String search_knjtkk1 = (String) request.getParameter("search_knjtkk1");
				String search_denwa1 = (String) request.getParameter("search_denwa1");
				String search_denwa2 = (String) request.getParameter("search_denwa2");
				String search_denwa3 = (String) request.getParameter("search_denwa3");
				
				a027vo01.setHojinName(search_hojinName);
				a027vo01.setDenwa1(search_denwa1);
				a027vo01.setDenwa2(search_denwa2);
				a027vo01.setDenwa3(search_denwa3);
				a027vo01.setKnjtkk1(search_knjtkk1);


				HttpSession session = request.getSession();
				
				//都道府県を検索する。
				List listKnjtkk = (List) session.getAttribute("a02702Knjtkk");
				if (listKnjtkk != null) {
					a027vo01.setKnjtkk(listKnjtkk);
				}
				
				//市区町村を検索する。
				List listKnjskk = (List) session.getAttribute("a02702Knjskk");
				if (listKnjskk != null) {
					a027vo01.setKnjskk(listKnjskk );
				}

				// 処理を初期化します
				a027vo01 = a02702Service.init(a027vo01);
				request.getSession().setAttribute("a02702Knjtkk", a027vo01.getKnjtkk());
				request.getSession().setAttribute("a02702Knjskk", a027vo01.getKnjskk());
				actForm.setA027vo01(a027vo01);
				forward = mapping.findForward("success");
			} else if(!StringUtil.isBlank(request.getParameter("mode")) && "selAddress".equals(request.getParameter("mode"))){
				A027Service a027Service = (A027Service)getService("A027_SERVICE", request);
				A027VO02 a027vo02 = new A027VO02();
				a027vo02.setAnkZip(request.getParameter("zipNo"));
				a027vo02.setAnkShikucd(request.getParameter("shikucd"));
				List<A027VO02> list = a02702Service.getAddressByShikucdAndZipno(a027vo02);
//				if(!StringUtil.isBlank(list) && list.size()>0){
//					addressStr = list.get(0).getKnjTdkanji() + list.get(0).getKnjSkkanji();
//				} 
				WriteJsonString(response,list.get(0));
				return null;
			}
		} //テーブル利用不可能能の場合
		else if (tableFlag == 0){
			return mapping.findForward("dbUnable");
		}
		return forward;
	}
}