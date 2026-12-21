package jp.co.gesc.second.web.action;

import java.beans.PropertyDescriptor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;
import jp.co.gesc.base.constant.MessageConstant;
import jp.co.gesc.base.service.LogCommandService;
import jp.co.gesc.base.util.StringUtil;
import jp.co.gesc.base.util.UrlUtil;
import jp.co.gesc.base.web.action.BaseAction;
import jp.co.gesc.second.service.MSDetailsService;
import jp.co.gesc.second.valueobject.MSReferenceVO;
import jp.co.gesc.second.web.form.MSDetailsForm;
import java.beans.PropertyDescriptor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import jp.co.gesc.second.valueobject.MSReferenceVO;

/**
*
* File Name: MSDetailsAction.java (詳細画面アクション)
*　　　　 
* Created: 2008/8/7
* Original Author: Zhang Nianwen(DHC)
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date: 2009/07/29 03:25:54 $
* Last Modify $Modtime: $
* $Workfile: $
* $Revision: 1.2 $
* $Author: dhconadmin $
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2008/8/7		Zhang Nianwen	新規作成
*	1.1		2008/9/10		Zheng Chengkun	追加
*	1.2     2012/9/11       Yang  Guang     GEA_SECOND改善
**/

public class MSDetailsAction extends BaseAction {
	
	/** SEMコメントレベル区分02（警告）*/
	private static final String ANKSEMCOMMT_02 = "02";

	/** SEMコメントレベル区分03（否決）*/
	private static final String ANKSEMCOMMT_03 = "03";
	
	/** SEMコメントレベル区分04（指示）*/
	private static final String ANKSEMCOMMT_04 = "04";

	/** SEMコメント対象区分A（案）*/
	private static final String ANKSEMCOMMTOBJN_A = "A";

	/** SEMコメント対象区分0（本）*/
	private static final String ANKSEMCOMMTOBJN_0 = "0";
	
	/** SEMコメント対象区分1（保１）*/
	private static final String ANKSEMCOMMTOBJN_1 = "1";

	/** SEMコメント対象区分2（保２）*/
	private static final String ANKSEMCOMMTOBJN_2 = "2";
	
	/** SEMコメント対象区分3（保３）*/
	private static final String ANKSEMCOMMTOBJN_3 = "3";
	
	/** 対象区分A（案）*/
	private static final String OBJN_A = "0";

	/** 対象区分0（本）*/
	private static final String OBJN_0 = "1";
	
	/** 対象区分1（保１）*/
	private static final String OBJN_1 = "2";

	/** 対象区分2（保２）*/
	private static final String OBJN_2 = "3";
	
	/** 対象区分3（保３）*/
	private static final String OBJN_3 = "4";

	/**
	 * doExecuteメソッド
	 */
	protected ActionForward doExecute(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
		// logServiceの宣言
		LogCommandService logService = (LogCommandService)getService("LOGCOMMAND_SERVICE", request);
		//フォームを取得する
		MSDetailsForm detailsForm = (MSDetailsForm) form;
		//サービス取得する
		MSDetailsService detailsService = (MSDetailsService) getService(
				"DETAILS_SERVICE", request);
		MSReferenceVO referenceVO = new MSReferenceVO();
		//メール送信URLより
		if ("MDETA".equals(detailsForm.getMode())) {
			String seirino = null;
			String mosymd = null;
			try {
				//整理番号が復号を行います
				seirino = UrlUtil.decryptB64((String) request
						.getAttribute("Seirino"));
				mosymd = UrlUtil.decryptB64((String) request
						.getAttribute("Mosymd"));

			} catch (Exception e) {
				seirino = (String) request.getAttribute("Seirino") + "failure";
				mosymd = (String) request.getAttribute("Mosymd") + "failure";
			}
			referenceVO.setAnkSeirino(seirino);
			referenceVO.setAnkMosymd(mosymd);
		} else {
			referenceVO.setAnkSeirino(detailsForm.getSeirino());
			referenceVO.setAnkMosymd(detailsForm.getMosymd());
		}
		
		List detailsList = detailsService.getMSDetailsInfo(referenceVO);
		//検索条件と一致なデータがある場合
		if ((detailsList != null) && (detailsList.size() > 0)) {
			((MSReferenceVO)detailsList.get(0)).setAnkStrtelno(StringUtil.trimAll(((MSReferenceVO)detailsList.get(0)).getAnkStrtelno()));
			
			//SEMコメント
			getSortCommt(detailsList);
			request.setAttribute("detailsList", detailsList);
			
			// ログ出力
			MSReferenceVO refeVO = (MSReferenceVO)detailsList.get(0);
			String userId = "0" + refeVO.getAnkShimeicd();
			String reserved = "整理番号：" + refeVO.getAnkSeirino();
			request.getSession().setAttribute("userId", userId);
			request.getSession().setAttribute("SanyoAgent", "0");
			request.getSession().setAttribute("StoreCode", refeVO.getAnkStrcd());
			request.getSession().setAttribute("StoreName", refeVO.getKnjStrnm());
			request.getSession().setAttribute("UserName", refeVO.getKnjStrtannm());
			logService.insertLog("MSDetails", "詳細内容", reserved, request);
			
			return mapping.findForward("success");
		}else{
			// 「整理番号は存在しません。」
			addBusinessMessage(request, MessageConstant.M000009E);
			// 「照会日選択画面より選択してください。」
			addBusinessMessage(request, MessageConstant.M000010E);
			return mapping.findForward("failure");
		}
		
	}
	
	
	public  void getSortCommt(List detailsList)throws Exception {
		logger.debug("getSortCommt 開始");
		ArrayList<String[]> msList = new ArrayList<String[]>();
		Class clazz = Class.forName("jp.co.gesc.second.valueobject.MSReferenceVO");
		
		MSReferenceVO msvo = (MSReferenceVO)detailsList.get(0);
		Object obj = msvo;
		
		class DumyComparator implements Comparator {
			public int compare(Object o1, Object o2) {
				
				String[] arrStr1 = (String[]) o1;
				String[] arrStr2 = (String[]) o2;
				
				if (arrStr1[0].compareTo(arrStr2[0]) > 0) {	
					return 1;
				} else {
					return -1;
				}
			}
		}
	
		for (int i = 0; i < 15; i ++) {
			String[] arryStr = new String[2];
			PropertyDescriptor pd = new PropertyDescriptor("ankSemCommtId" + (i + 1), clazz);
			Method rM = pd.getReadMethod();
			
			pd = new PropertyDescriptor("ankSemCommtObjn" + (i + 1), clazz);
			rM = pd.getReadMethod();
			String objn = (String)rM.invoke(obj);
			
			pd = new PropertyDescriptor("ankSemCommtLvn" + (i + 1), clazz);
			rM = pd.getReadMethod();
			String lvn = (String)rM.invoke(obj);
			
			pd = new PropertyDescriptor("ankSemCommt" + (i + 1), clazz);
			rM = pd.getReadMethod();
			String commt = (String)rM.invoke(obj);
			
			if ((!ANKSEMCOMMTOBJN_A.equals(objn) && !ANKSEMCOMMTOBJN_0.equals(objn) && !ANKSEMCOMMTOBJN_1.equals(objn) && !ANKSEMCOMMTOBJN_2.equals(objn) && !ANKSEMCOMMTOBJN_3.equals(objn)) || (!ANKSEMCOMMT_02.equals(lvn) && !ANKSEMCOMMT_03.equals(lvn) && !ANKSEMCOMMT_04.equals(lvn))) {
				continue;
			}
			
			if (ANKSEMCOMMTOBJN_A.equals(objn)) {
				objn = OBJN_A;
			} else if (ANKSEMCOMMTOBJN_0.equals(objn)) {
				objn = OBJN_0;
			} else if (ANKSEMCOMMTOBJN_1.equals(objn)) {
				objn = OBJN_1;
			} else if (ANKSEMCOMMTOBJN_2.equals(objn)) {
				objn = OBJN_2;
			} else if (ANKSEMCOMMTOBJN_3.equals(objn)) {
				objn = OBJN_3;
			}
			
			arryStr[0] = objn + lvn;
			
			if(ANKSEMCOMMT_02.equals(lvn)){
				lvn = "（警告）";
			}else if(ANKSEMCOMMT_03.equals(lvn)){
				lvn = "（否決）";
			}else if(ANKSEMCOMMT_04.equals(lvn)){
				lvn = "（指示）";
			}

			if(OBJN_A.equals(objn)){
				objn = "案：";	
			}else if(OBJN_0.equals(objn)){			
				objn = "本：";
			}else if(OBJN_1.equals(objn)){
				objn = "保１：";	
			}else if(OBJN_2.equals(objn)){
				objn = "保2：";	
			}else if(OBJN_3.equals(objn)){
				objn = "保3：";	
			}
			
			if(lvn == null || lvn == " " || objn == null || objn == " " || commt == null || commt == " "){
				arryStr[1] = " ";
				
			} else {
			arryStr[1] =  lvn.trim() + objn.trim() +  commt.trim();			
			msList.add(arryStr);
			}
			
		}
		
		DumyComparator dc = new DumyComparator();
		Collections.sort(msList,dc);

		for (int i = 0; i < msList.size(); i ++) {
			PropertyDescriptor pd = new PropertyDescriptor("ankSemCommtACD" + (i + 1), clazz);
			Method rM = pd.getWriteMethod();
			String[] arrStr = msList.get(i);
			rM.invoke(msvo,arrStr[1]);
		}
	
	}
}
