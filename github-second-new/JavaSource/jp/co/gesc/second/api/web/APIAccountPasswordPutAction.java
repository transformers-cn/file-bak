package jp.co.gesc.second.api.web;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import jp.co.gesc.second.api.base.APIAction;
import jp.co.gesc.second.api.base.APIResponse;
import jp.co.gesc.second.api.service.APIAccountService;

/**
*
* File Name: APIAccountPasswordPutAction.java (パスワード変更)
*
* Created: 2017/4/20
* Original Author: LD
*
*-----------------------------------------------------------
*     Version        When            Who            Why
*-----------------------------------------------------------
*    1.0            2017/4/20        LD            新規作成
**/
public class APIAccountPasswordPutAction extends APIAction {

    @Override
    protected ActionForward doExecute(ActionMapping mapping, ActionForm form, HttpServletRequest request,
            HttpServletResponse response)  throws Exception {
    	
        //メール/ユーザーID
        String loginUserId = request.getParameter("loginUserId");
        //入力されたパスワード(旧)
        String oldUserPwdNormal = request.getParameter("oldPassword");
        //入力されたパスワード(新)
        String newUserPwdNormal = request.getParameter("newPassword");

        APIAccountService api = (APIAccountService)getService("API_ACCOUNT_SERVICE", request);
        APIResponse apiRes = api.putAccountPassword(loginUserId, oldUserPwdNormal, newUserPwdNormal);
        WriteJsonString(response, apiRes);
        return null;

    }
}
