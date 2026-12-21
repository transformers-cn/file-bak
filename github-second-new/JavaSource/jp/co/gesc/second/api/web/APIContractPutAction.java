package jp.co.gesc.second.api.web;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import jp.co.gesc.base.util.DateUtil;
import jp.co.gesc.base.util.StringUtil;
import jp.co.gesc.second.api.base.APIAction;
import jp.co.gesc.second.api.base.APIResponse;
import jp.co.gesc.second.api.model.ContractImage;
import jp.co.gesc.second.api.service.APIContractService;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.sun.org.apache.xml.internal.security.utils.Base64;

public class APIContractPutAction extends APIAction {

    @Override
    protected ActionForward doExecute(ActionMapping mapping, ActionForm form, HttpServletRequest request,
            HttpServletResponse response) throws Exception {

        String userId = request.getParameter("userId");

        ContractImage contractImage = new ContractImage();

        contractImage.setStoreCode(request.getParameter("storeCode"));
        contractImage.setStoreOperator(request.getParameter("username"));
        contractImage.setSSOID(request.getParameter("userId"));
        contractImage.setComment(request.getParameter("memo"));
        contractImage.setReason(request.getParameter("reason"));
        contractImage.setAplNo(request.getParameter("aplNo"));
        contractImage.setPreviousSendId(request.getParameter("sendId"));
        contractImage.setLoginId(request.getParameter("loginId"));
        contractImage.setDateTime(DateUtil.getNowTime());
        // ADD 2018/10/17 WangYaoguo 大和向けカスタマイズ  Start
        contractImage.setMailAddress(request.getParameter("mailAddress"));
        contractImage.setMailAddressName(request.getParameter("mailAddressName"));
        // ADD 2018/10/17 WangYaoguo 大和向けカスタマイズ  End
    	// add by LD 2019.02.25  #23670  画像送信のjsonにappversionを追加 Start
        contractImage.setAppVersion(request.getParameter("appVersion"));
		// add by LD 2019.02.25  #23670  画像送信のjsonにappversionを追加 End
        String strImages = request.getParameter("photos");
        if (!StringUtil.isEmpty(strImages)) {
            Gson gson = new Gson();
            List<String> images = gson.fromJson(strImages,
                    new TypeToken<List<String> >() {
                    }.getType());
            List<byte[]> sImageList = new ArrayList<byte[]>();
            
            for (int i = 0; i < images.size(); i++) {
            	sImageList.add(Base64.decode(images.get(i)));
            }
            
            contractImage.setImages(sImageList);
        }

        String cutFlag = request.getParameter("backgroundCutFlag");
        if (!StringUtil.isEmpty(cutFlag)) {
            List<String> cutFlagListTemp = new ArrayList<String>();
            String cutFlagTemp[] = cutFlag.split(",");
            for (int i = 0; i < cutFlagTemp.length; i++) {
            	cutFlagListTemp.add(cutFlagTemp[i]);
            }
            contractImage.setBackgroundCutFlag(cutFlagListTemp);
        }
	    APIContractService api = (APIContractService)getService("API_CONTRACT_SERVICE", request);
	    APIResponse apiRs =  api.putContractPaper(userId,contractImage,request.getServletContext());
	    WriteJsonString(response, apiRs);
        return null;
    }
}
    
