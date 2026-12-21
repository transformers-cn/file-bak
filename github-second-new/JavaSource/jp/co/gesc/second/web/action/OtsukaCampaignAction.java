package jp.co.gesc.second.web.action;


import java.io.File;
import java.io.FileInputStream;
import java.io.OutputStream;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import jp.co.gesc.base.web.action.BaseAction;
import jp.co.gesc.second.service.OtsukaCampaignService;

import org.apache.commons.lang.StringUtils;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;


/**
*
* File Name: OtsukaCampaignAction.java (開封履歴作成アクション) 　　　　 
* 
* Created: 2015/11/02
* Original Author: taihui
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date: 2015/11/02 22:42:29 $
* Last Modify $Modtime: $
* $Workfile: $
* $Revision: 1.0 $
* $Author: dhconadmin $
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2015/11/02		   taihui		新規作成
**/
public class OtsukaCampaignAction extends BaseAction {

	@Override
	protected ActionForward doExecute(ActionMapping mapping, ActionForm form,
			HttpServletRequest request, HttpServletResponse response)
			throws Exception {
		
		OtsukaCampaignService service = (OtsukaCampaignService)getService("OTSUKACAMPAIGN_SERVICE", request);
		
//		String searchKey = request.getParameter("SearchKey");
		// URL取得
		String mailOpenURL = getUrl(request);
		// パラメータ取得
		String mailOpenPra1 = request.getParameter("SearchKey");
		String mailOpenPra2 = request.getParameter("Forward");
		// IPアドレス取得
		String clientIPAddress = getIpAddr(request);
		
		service.init();
		service.insertUn1m051(mailOpenURL, mailOpenPra1, mailOpenPra2, clientIPAddress);
			
		String imagePath01 = request.getServletContext().getRealPath("/") + 
				File.separator + "images" + File.separator + "campaign_03.png";
		
		FileInputStream fis = new FileInputStream(imagePath01);
		int size =fis.available(); 
		byte data[]=new byte[size]; 
		fis.read(data);  
		fis.close(); 
		
		response.setContentType("image/png"); 
		
        OutputStream os = response.getOutputStream();
        os.write(data);
        os.flush();
        os.close(); 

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
	    if(ip == null || ip.length() == 0 || "unknown".equalsIgnoreCase(ip)) {  
	        ip = request.getHeader("Proxy-Client-IP");  
	    }  
	    if(ip == null || ip.length() == 0 || "unknown".equalsIgnoreCase(ip)) {  
	        ip = request.getHeader("WL-Proxy-Client-IP");  
	    }  
	    if(ip == null || ip.length() == 0 || "unknown".equalsIgnoreCase(ip)) {  
	        ip = request.getRemoteAddr();  
	    }  
	    return ip;  
	}   


}
