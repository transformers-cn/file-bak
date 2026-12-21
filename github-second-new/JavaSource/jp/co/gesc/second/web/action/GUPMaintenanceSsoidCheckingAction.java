package jp.co.gesc.second.web.action;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import jp.co.gesc.base.service.SystemInfoService;
import jp.co.gesc.base.util.StringUtil;
import jp.co.gesc.base.valueobject.CommonMasterVO;
import jp.co.gesc.base.web.action.BaseAction;
import jp.co.gesc.second.web.form.C001Form;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
/**
*
* File Name: GUPMaintenanceSsoidCheckingAction.java (GUP管理画面SSOID認証)
*　　　　 
* Created: 2015/07/31
* Original Author: Tomy Chen
*
* Classification: GE Confidential
*
**/
public class GUPMaintenanceSsoidCheckingAction extends BaseAction {
	
	public ActionForward doExecute(ActionMapping mapping, ActionForm form,HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		
		//フォームを取得する
		C001Form c001Form = (C001Form) form;
		String ssoid = c001Form.getSsoId();
		boolean isValidSsoid = false;
		
		if (StringUtil.isNotBlank(ssoid)) {
			
			SystemInfoService systemInfoService = (SystemInfoService)getService("SYS_INFO_SERVICE", request);
			List<CommonMasterVO> ssoidList = systemInfoService.getCommonInfoFromCommonMaster("GUP_MAINTENANCE_SSOID");
			String ssoidString = "";
		    if (ssoidList != null && ssoidList.size() > 0) {
		    	ssoidString = ssoidList.get(0).getParamenter1();
		    } 
		    
		    String[] ssoidArray = ssoidString.split(",");
		    if (ssoidArray.length>0) {
		    	for (String ssoidObj : ssoidArray) {
		    		if (ssoidObj.equals(ssoid)) {
		    			isValidSsoid = true;
		    		}
		    	}
			}
			
			if (isValidSsoid) {
				return mapping.findForward("success");
			}
		}
		return mapping.findForward("ng");
	}

}
