package jp.co.gesc.second.web.action;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import jp.co.gesc.base.service.LogCommandService;
import jp.co.gesc.base.web.action.BaseAction;
import jp.co.gesc.second.service.ShiharaiMeisaiPdfOutputService;
import jp.co.gesc.second.valueobject.A009VO;
import jp.co.gesc.second.valueobject.A010VO;
import jp.co.gesc.second.web.form.A009Form;
import jp.co.gesc.second.web.form.A010Form;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

/**
 * 
 * File Name: ShiharaiSakiPdfAction.java (PDFで明細を出力)
 *　　　　 
* Created: 2008/08/01
* Original Author: Will(DHC)
*
* Classification: GE Confidential
*
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date:
* Last Modify $Modtime:
* $Workfile:
* $Revision:
* $Author:
*-----------------------------------------------------------
* When        CHG.NUM  		Who            Why
*-----------------------------------------------------------
*　1.0		2008/08/01		Will(DHC)    　新規作成
**/
public class ShiharaiMeisaiOnePdfAction extends BaseAction {

	public ActionForward doExecute(ActionMapping mapping, ActionForm form,
			HttpServletRequest request, HttpServletResponse response)
			throws Exception {

		// requestからフォームを取得する
		A010Form a010Form = (A010Form) form;
		
		//sessionからフォームを取得する
		A009Form a009Form = (A009Form) request.getSession().getAttribute(
				"A009Form");

		logger.debug("begin:PdfOutputService ");
		// サッビスを取得する
		ShiharaiMeisaiPdfOutputService pdfOutputService = (ShiharaiMeisaiPdfOutputService) getService(
				"SHIHARAIMEISAI_PDF_SERVICE", request);

		//logServiceの宣言
		LogCommandService logService = (LogCommandService)getService("LOGCOMMAND_SERVICE", request);
		
		// 【支払予定実績照会(取扱店別)】画面から、header情報を取得する(PDFファイルのヘーダ用)
		List a009ShiharaiHeaderList = a009Form.getListItems2();
		A009VO a009ShiharaiHeader = null;
		if (a009ShiharaiHeaderList != null && a009ShiharaiHeaderList.size() > 0)
			a009ShiharaiHeader = (A009VO) a009ShiharaiHeaderList.get(0);
		// A009VOに支払日は西暦,YYYYMMDDのformatを設定
		a009ShiharaiHeader.setAnkShihaymd((String) request.getSession()
				.getAttribute("ankShihaymdTime"));

		// 【支払予定実績照会(明細)】画面から、header情報を取得する(PDFファイルのヘーダ用)
		List a010ShiharaiHeaderList = a010Form.getListItems2();
		A010VO a010ShiharaiHeader = null;
		if (a010ShiharaiHeaderList != null && a010ShiharaiHeaderList.size() > 0)
			a010ShiharaiHeader = (A010VO) a010ShiharaiHeaderList.get(0);

		// 【支払予定実績照会(明細)】画面から、明細情報を取得する(PDFファイルのレコード用)
		List a010ShiharaiMeisaiList = a010Form.getListItems();
		
		//UserIDを取得する,PDFファイルの作成名用
		String userID = (String) request.getSession().getAttribute("userId");
		
		//PDFのURLパスを取得する
		String pdfPath = pdfOutputService.createOneMeisaiPdfFile(this
				.getServlet().getServletContext().getRealPath("/"), userID,
				a009ShiharaiHeader, a010ShiharaiHeader, a010ShiharaiMeisaiList);

		logger.debug("end:PdfOutputService ");
		
		
		// お取扱店の明細情報がありますの場合(pdfOutputFailureFlag=1)、【支払予定実績照会(取扱店別)】画面を戻る
		if ("".equals(pdfPath)) {
			logService.insertLog("A010", "支払予定実績照会(明細)", "PDFで明細を出力", request);
			
			String dateTime = a009Form.getDateTime();
			return new ActionForward("/A009.do?dateTime=" + dateTime
					+ "&pdfOutputFailureFlag=1");
		} else {
			logService.insertLog("A010", "支払予定実績照会(明細)", "PDFで明細を出力", request);
			
			return new ActionForward(pdfPath);
		}
	}
}
