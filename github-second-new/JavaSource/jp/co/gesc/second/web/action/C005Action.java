package jp.co.gesc.second.web.action;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import jp.co.gesc.base.constant.SystemConstant;
import jp.co.gesc.base.service.LogCommandService;
import jp.co.gesc.base.util.StringUtil;
import jp.co.gesc.base.util.SystemConstantPropertyUtil;
import jp.co.gesc.base.web.action.BaseAction;
import jp.co.gesc.second.service.C005Service;
import jp.co.gesc.second.service.SecondService;
import jp.co.gesc.second.valueobject.C005VO;
import jp.co.gesc.second.web.form.C005Form;

/**
*
* File Name: C005Action.java (アカウント情報確認画面用アクション)
* 
* -----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2018/05/25		  ShanYi		新規作成（社内SECONDへSAMの項目表示の件）
*
************************************************************/
public class C005Action extends BaseAction{
	public ActionForward doExecute(ActionMapping mapping, ActionForm form,
			HttpServletRequest request, HttpServletResponse response)
			throws Exception {

		SecondService secondService = (SecondService)getService("SECOND_SERVICE", request);
		
		//un2m003テーブルの利用可否を取得
    	// テーブル名前のリスト
 		List<String> tableNameList = new ArrayList<String>();
 		tableNameList.add(SystemConstant.TB_STOREMASTER);
 		int tableFlag = secondService.IsDBEnale(tableNameList);		
 		if (tableFlag == 0){
 			// テーブル利用不可能能の場合
 			return mapping.findForward("dbUnable");
 		}
		
		// フォームを取得する		
		C005Form c005Form = (C005Form)form;
		//　アクションモード
		String mode = request.getParameter("mode");
		
		// 画面初期化表示
		if ("INI".equals(mode)) {
			// アカウント情報確認画面に遷移する。
			return mapping.findForward("success");
			
		// 検索
		} else if ("SEL".equals(mode)) {
			//logServiceの宣言
			LogCommandService logService = (LogCommandService)getService("LOGCOMMAND_SERVICE", request);

			// サッビスのオブジェックトを取得する
			C005Service c005Service = (C005Service) getService("C005_SERVICE",request);
			
			C005VO c005vo = c005Form.getC005vo();

			// 本店コード
			String ankHontencd = java.net.URLDecoder.decode(request.getParameter("ankHontencd"), "utf-8");
			
			// ストアコード
			String ankStrCd = java.net.URLDecoder.decode(request.getParameter("ankStrCd"), "utf-8");
			
			// ストア名
			String knjStrnamN = java.net.URLDecoder.decode(request.getParameter("knjStrnamN"), "utf-8");
			
			// ユーザ名
			String knjUserName = java.net.URLDecoder.decode(request.getParameter("knjUserName"), "utf-8");
			
			// メールアドレース
			String ankEmail = java.net.URLDecoder.decode(request.getParameter("ankEmail"), "utf-8");

			c005vo.setAnkHontencd(ankHontencd);
			c005vo.setAnkStrCd(ankStrCd);
			c005vo.setKnjStrnamN(knjStrnamN);
			c005vo.setKnjUserName(knjUserName);
			c005vo.setAnkEmail(ankEmail);
			c005vo.setSmartSecondLoginLogUrl(SystemConstantPropertyUtil.getInstance().getPropertyString(SystemConstant.SMARTSECOND_LOGINLOG_URL));
			
			// 指定された検索条件で、アカウント情報を検索する。
			List getSearchList = c005Service.getSerachAccountInfoList(c005vo);
			
			List tmpList = new ArrayList();
			if (!StringUtil.isBlank(getSearchList)){
				tmpList = getSearchList;
			}
			
			logService.insertLogIntoDB("C005", "アカウント情報確認", "検索", request);
			
			WriteJsonString(response,tmpList);
		}
		return null;
	}
}
