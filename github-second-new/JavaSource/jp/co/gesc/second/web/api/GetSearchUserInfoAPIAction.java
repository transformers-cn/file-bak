package jp.co.gesc.second.web.api;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import jp.co.gesc.base.constant.SystemConstant;
import jp.co.gesc.base.util.SystemConstantPropertyUtil;
import jp.co.gesc.base.web.action.APIBaseAction;
import jp.co.gesc.second.service.GetSearchUserInfoService;
import jp.co.gesc.second.valueobject.GetSearchUserInfoVO;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

/**
 * 
 * File Name: GetSearchUserInfoAPIAction.java (AccountAPI)
*-----------------------------------------------------------
* When        CHG.NUM  		Who            Why
*-----------------------------------------------------------
*　1.0		  2015/02/17	MengDehe		新規作成
* 2.0		  2018/05/25	ShanYi			案内メール統合
**/
public class GetSearchUserInfoAPIAction extends APIBaseAction {

	@Override
	protected ActionForward doExecute(ActionMapping mapping, ActionForm form,
			HttpServletRequest request, HttpServletResponse response)
			throws Exception {
		logger.debug("**** SAMのアカウントの検索　GetSearchUserInfoAPIAction---->doExecute    Start!");
		List tanTouSyaitems = new ArrayList();
		GetSearchUserInfoService  infoServic = (GetSearchUserInfoService)getService("GetSearchUserInfo_SERVICE", request);
		GetSearchUserInfoVO infovo = new  GetSearchUserInfoVO();
		//メールアドレスを取得
		String ankEmail = request.getParameter("ankEmail");
		//アカウント名を取得
		String knjuserName = request.getParameter("knjuserName");
		//ストアコードを取得
		String ankStrcd = request.getParameter("ankStrcd");
		
		logger.debug("検索キー：");
		logger.debug("ストアコード＞＞＞：" + ankStrcd);
		logger.debug("メールアドレス＞＞＞：" + ankEmail);
		logger.debug("アカウント名＞＞＞：" + knjuserName);
		
		//検索条件の設定
		infovo.setAnkEmail(ankEmail);
		infovo.setKnjuserName(knjuserName);
		infovo.setAnkStrcd(ankStrcd);
		
		infovo.setSmartSecondLoginLogUrl(SystemConstantPropertyUtil.getInstance().getPropertyString(SystemConstant.SMARTSECOND_LOGINLOG_URL));
		
		//担当者情報の照会を行なう
    	tanTouSyaitems = infoServic.getSerachList(infovo);
		
		WriteJsonString(response,tanTouSyaitems);
		
		logger.debug("**** SAMのアカウントの検索　GetSearchUserInfoAPIAction---->doExecute    End!");
		
		return null;
	}

}
