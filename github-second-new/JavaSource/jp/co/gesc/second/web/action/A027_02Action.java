//Classification: GE Confidential
package jp.co.gesc.second.web.action;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import jp.co.gesc.base.constant.MessageConstant;
import jp.co.gesc.base.service.SystemInfoService;
import jp.co.gesc.base.util.EnvPropertyUtil;
import jp.co.gesc.base.valueobject.CTSVO;
import jp.co.gesc.base.web.action.BaseAction;
import jp.co.gesc.second.service.A02702Service;
import jp.co.gesc.second.service.A027Service;
import jp.co.gesc.second.valueobject.A027VO01;
import jp.co.gesc.second.valueobject.A027VO02;
import jp.co.gesc.second.web.form.A027_02Form;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import org.springframework.beans.support.PagedListHolder;

/**
 * 
 * File Name: A027_02Action.java (ＷＥＢ申込(企業情報入力)フォーム)
 * 
 * Created: 2008/7/14 Original Author: TengXiaoJun(DHC)
 * 
 * Classification: GE Confidential
 * 
 * ----------------------------------------------------------- [VSS HISTORY]
 * Last Check In $Date: 2009/02/24 07:45:06 $ Last Modify $Modtime: $ $Workfile: $
 * $Revision: 1.1 $ $Author: dhconadmin $
 * ----------------------------------------------------------- Version When Who
 * Why ----------------------------------------------------------- 1.0 2008/7/14
 * TengXiaoJun 新規作成 2.0 2010/04/13 HUDONG ITO対応（WEB申込－企業情報入力）
 */
public class A027_02Action extends BaseAction {

	public ActionForward doExecute(ActionMapping mapping, ActionForm form,
			HttpServletRequest request, HttpServletResponse response)
			throws Exception {

		A027_02Form actForm = (A027_02Form) form;

		String mode = (String) request.getParameter("mode");

		String ankZip1 = (String) request.getParameter("ankZip1");
		String ankZip2 = (String) request.getParameter("ankZip2");
		
		// パラメータから郵便番号を取得する
		A027VO01 a027vo01 = new A027VO01();

		ActionForward forward = new ActionForward();

		String className = getClass().getName();

		A02702Service a02702Service = (A02702Service) getService(
				"A02702_SERVICE", request);

		// メニューからのリンク
		if ("SELINI".equals(mode)) {
			logger.debug(className + " going into " + actForm.getMode());

			a027vo01.setZipNo1(ankZip1);
			a027vo01.setZipNo2(ankZip2);
			actForm.setA027vo01(a027vo01);
			// セッションから住所情報の検索結果を取得する
			if (!((ankZip1 == null || "".equals(ankZip1)) && (ankZip2 == null || "".equals(ankZip2)))) {
				
				List item = a02702Service.getAddrList(a027vo01);
				
				if(item != null && item.size() > 0){
					int countFlg = item.size();
					
					for (int i = 0; i<item.size();i++) {
						A027VO02 a0 = (A027VO02)item.get(i);
						a0.setZipNo1(a0.getAnkZip().substring(0,3));
						a0.setZipNo2(a0.getAnkZip().substring(3));
					}
					
					a027vo01.setAddrList(item);
					request.getSession().removeAttribute("A027AddrList");
	
					PagedListHolder itemList = new PagedListHolder(a027vo01.getAddrList());
					EnvPropertyUtil env = EnvPropertyUtil.getInstance();
					// 画面一覧対象の設定
					actForm.setPageList(itemList);
					
					actForm.setPageSize(String.valueOf(env.getPropertyInt("DEFAULT_PAGE_MAX_ROW")));
					actForm.setMinPageNum("1");
					actForm.setPageCountNum("1");
					// 20170427 add by ShanYi for 住所検索のデフォルト表示件数を修正 Start
					if (actForm.getMaxRows() == 0) {
						actForm.setMaxRows(env.getPropertyInt("DEFAULT_PAGE_MAX_ROW"));
					}
					// 20170427 add by ShanYi for 住所検索のデフォルト表示件数を修正 End
					if(item.size()%env.getPropertyInt("DEFAULT_PAGE_MAX_ROW")==0){
						actForm.setMaxPageCount(String.valueOf(item.size()/env.getPropertyInt("DEFAULT_PAGE_MAX_ROW")));
					}else{
						actForm.setMaxPageCount(String.valueOf(item.size()/env.getPropertyInt("DEFAULT_PAGE_MAX_ROW")+1));
					}
					if (Integer.valueOf(actForm.getPagesCount()) <=5) {
						actForm.setMaxPageNum(String.valueOf(Integer.valueOf(actForm.getPagesCount()) + 1));
					} else {
						actForm.setMaxPageNum("6");
					}
	
					// 住所子検索画面の初期化処理
					a027vo01.operateAddr();
					// 住所
					request.setAttribute("addr1", a027vo01.getKnjAddr1());
					request.setAttribute("addr2", a027vo01.getKnjAddr2());
					// 住所(フリカナ)
					request.setAttribute("addrAn1", a027vo01.getAnkAddr1());
					request.setAttribute("addrAn2", a027vo01.getAnkAddr2());
					// 市区コード
					request.setAttribute("shikucd", a027vo01.getAnkShikucd());
					//郵便番号
					request.setAttribute("resultzipNo1", a027vo01.getResultZipNo1());
					request.setAttribute("resultzipNo2", a027vo01.getResultZipNo2());
					//検索結果の件数
					request.setAttribute("countFlg", String.valueOf(countFlg));
					if (countFlg == 1) {
						String userAgent = (String)request.getSession().getAttribute("userAgent");
						//iPadの場合
						if ("ipad".equals(userAgent)) {
							request.setAttribute("ONLOAD", "javascript:window.parent.setSearchAddr(" + a027vo01.getResultZipNo1() + "," + a027vo01.getResultZipNo2() + "," + a027vo01.getKnjAddr1() + "," + a027vo01.getKnjAddr2() + "," + a027vo01.getAnkAddr1() + "," + a027vo01.getAnkAddr2() + "," + a027vo01.getAnkShikucd() + ");window.parent.resetJushoArea();");
						} else {
							//iPad以外の場合
							request.setAttribute("ONLOAD", "javascript:window.opener.setSearchAddr(" + a027vo01.getResultZipNo1() + "," + a027vo01.getResultZipNo2() + "," + a027vo01.getKnjAddr1() + "," + a027vo01.getKnjAddr2() + "," + a027vo01.getAnkAddr1() + "," + a027vo01.getAnkAddr2() + "," + a027vo01.getAnkShikucd() + ");window.close();");
						}
					} else {
						request.removeAttribute("ONLOAD");
					}
				} else {
					actForm.setMinPageNum("1");
					actForm.setPageCountNum("1");
					actForm.setMaxPageNum("1");
					actForm.setPageList(null);
					
					request.removeAttribute("ONLOAD");
					a02702Service.setMessage(MessageConstant.ERR065);
				}
			} else {
				actForm.setMinPageNum("1");
				actForm.setPageCountNum("1");
				actForm.setMaxPageNum("1");
				actForm.setPageList(null);
				
				request.removeAttribute("ONLOAD");
			}

		} else if ("SEL".equals(mode)) {

			List items = null;

			a027vo01 = actForm.getA027vo01();
	
			items = a02702Service.getAddrList(a027vo01);
			
			a027vo01.setAddrList(items);
			
			// 住所子検索画面の初期化処理
			a027vo01.operateAddr();


			if (items != null && items.size() > 0) {
				int countFlg = items.size();
				PagedListHolder itemList = new PagedListHolder(items);
				// 画面一覧対象の設定
				actForm.setPageList(itemList);
				
				
				actForm.setPageSize(String.valueOf(actForm.getMaxRows()));
				actForm.setMaxRows(actForm.getMaxRows());
				actForm.setMinPageNum("1");
				actForm.setPageCountNum("1");
				if (actForm.getMaxRows() == 0) {
					actForm.setMaxRows(10);
				}
				if(items.size()%actForm.getMaxRows()==0){
					actForm.setMaxPageCount(String.valueOf(items.size()/actForm.getMaxRows()));
				}else{
					actForm.setMaxPageCount(String.valueOf(items.size()/actForm.getMaxRows()+1));
				}
				if (Integer.valueOf(actForm.getPagesCount()) <=5) {
					actForm.setMaxPageNum(String.valueOf(Integer.valueOf(actForm.getPagesCount()) + 1));
				} else {
					actForm.setMaxPageNum("6");
				}

				// 住所
				request.setAttribute("addr1", a027vo01.getKnjAddr1());
				request.setAttribute("addr2", a027vo01.getKnjAddr2());
				// 住所(フリカナ)
				request.setAttribute("addrAn1", a027vo01.getAnkAddr1());
				request.setAttribute("addrAn2", a027vo01.getAnkAddr2());
				// 市区コード
				request.setAttribute("shikucd", a027vo01.getAnkShikucd());
				//郵便番号
				request.setAttribute("resultzipNo1", a027vo01.getResultZipNo1());
				request.setAttribute("resultzipNo2", a027vo01.getResultZipNo2());
				//検索結果の件数
				request.setAttribute("countFlg", String.valueOf(countFlg));
				
			} else {
				actForm.setPageList(null);
				a02702Service.setMessage(MessageConstant.ERR065);// 該当のデータが見当たりません。検索条件を変更して、再検索してください。 
			}
		}else if("NUM".equals(actForm.getMode())||"NEX".equals(actForm.getMode())||"PRE".equals(actForm.getMode())) {
			
			a027vo01 = actForm.getA027vo01();
			actForm.setPageCountNum(request.getParameter("pageCountNum"));
			
			//住所子検索画面の初期化処理
			a027vo01.operateAddr();
			//住所
			request.setAttribute("addr1", a027vo01.getKnjAddr1());
			request.setAttribute("addr2", a027vo01.getKnjAddr2());
			// 住所(フリカナ)
			request.setAttribute("addrAn1", a027vo01.getAnkAddr1());
			request.setAttribute("addrAn2", a027vo01.getAnkAddr2());
			// 市区コード
			request.setAttribute("shikucd", a027vo01.getAnkShikucd());
			//郵便番号
			request.setAttribute("resultzipNo1", a027vo01.getResultZipNo1());
			request.setAttribute("resultzipNo2", a027vo01.getResultZipNo2());

			
			actForm.setPageSize(String.valueOf(actForm.getMaxRows()));
			request.setAttribute("maxRows", actForm.getMaxRows());
		}
		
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
		return forward;
	}
}