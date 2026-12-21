package jp.co.gesc.base.service;

import javax.servlet.http.HttpServletRequest;

import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

import jp.co.gesc.base.valueobject.LogCommandVO;

/**
*
* File Name: LogCommandService.java (log)
*@@@@ 
* Created: 2008/7/15
* Original Author: WangJiaQiang(DHC)
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date: 2009/02/24 07:50:50 $
* Last Modify $Modtime: $
* $Workfile: $
* $Revision: 1.1 $
* $Author: dhconadmin $
*-----------------------------------------------------------
*@Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2008/7/15		WangJiaQiang		V‹Kì¬
**/

public interface LogCommandService {
	
	/**
	 * ŠJnéŒ¾‚ğ‚c‚a‚É“o˜^‚·‚é
	 */ 
	public void insertLog(String appID, String appName, String reserved1, HttpServletRequest request);
	
	/**
	 * I—¹éŒ¾‚ğs‚¤
	 */
	public void updateLog(String appID, String appName, String reserved1, HttpServletRequest request);
	
	public void logAppInfoBeforeExecute(ActionMapping mapping, HttpServletRequest request);
	
	public void logAppInfoAfterExecute(ActionMapping mapping, ActionForward forward, HttpServletRequest request);
	
	public void insertLogToDB(String[] appInfo ,HttpServletRequest request);
	
	/**
	 * LOG‚ğ‚c‚a‚É“o˜^‚·‚éB
	 * @param appID
	 * @param appName
	 * @param reserved1
	 * @param request
	 * @author ShanYi 2016/09/26
	 */
	public void insertLogIntoDB(String appID, String appName, String reserved1, HttpServletRequest request);
}
