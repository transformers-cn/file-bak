package jp.co.gesc.second.web.action;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import jp.co.gesc.base.service.LogCommandService;
import jp.co.gesc.base.util.NumberUtil;
import jp.co.gesc.base.web.action.BaseAction;
import jp.co.gesc.second.service.ShiharaiMeisaiPdfOutputService;
import jp.co.gesc.second.valueobject.A009VO;
import jp.co.gesc.second.web.form.A009Form;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

/**
 * 
 * File Name: ShiharaiSakiPdfAction.java (PDFで明細を一括出力)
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
*　2.0		2013/07/04		SunJiaYang    　S0130002 本店集計	
**/
public class ShiharaiMeisaiMultiPdfAction extends BaseAction {

	public ActionForward doExecute(ActionMapping mapping, ActionForm form,
			HttpServletRequest request, HttpServletResponse response)
			throws Exception {

		//フォームを取得する
		A009Form a009Form = (A009Form) form;
		
		
		logger.debug("begin:PdfOutputService ");
		// サッビスを取得する
		ShiharaiMeisaiPdfOutputService pdfOutputService = (ShiharaiMeisaiPdfOutputService) getService(
				"SHIHARAIMEISAI_PDF_SERVICE", request);
		
		//logServiceの宣言
		LogCommandService logService = (LogCommandService)getService("LOGCOMMAND_SERVICE", request);

		// 支払予定実績照会(取扱店別)】画面から、header情報を取得する
		List shiharaiHeader = a009Form.getListItems2();
		A009VO argShiharaiHeader = null;
		if (shiharaiHeader != null && shiharaiHeader.size() > 0)
			argShiharaiHeader = (A009VO) shiharaiHeader.get(0);
		// A009VOに支払日は西暦,YYYYMMDDのformatを設定
		argShiharaiHeader.setAnkShihaymd((String) request.getSession()
				.getAttribute("ankShihaymdTime"));

		// 支払予定実績照会(取扱店別)】画面から、明細情報を取得する
		List shiharaiList = a009Form.getListItems();
		
		// 選択したの明細リスト
		String inputPrintCheck[] = a009Form.getInputPrintCheck();
		List selectedList = new ArrayList();
		for (int i = 0; i < inputPrintCheck.length; i++) {
			selectedList.add(shiharaiList.get(NumberUtil
					.toInt(inputPrintCheck[i])));
		}

		//UserIDを取得する,PDFファイルの作成名用
		String userID = (String) request.getSession().getAttribute("userId");
		
		// add by sunjiayang S0130002 本店集計　2013/07/04 start
		// 本店集計フラグ
		String hontenFlag = "";
		if(request.getParameter("hontenFlag")!=null && !"".equals(request.getParameter("hontenFlag"))){
			hontenFlag = request.getParameter("hontenFlag");
		}
		argShiharaiHeader.setHotenFlag(hontenFlag);
		// add by sunjiayang S0130002 本店集計　2013/07/04 end
		
		//PDFのURLパスを取得する
		String pdfPath = pdfOutputService.createMultiMeisaiPdfFile(this
				.getServlet().getServletContext().getRealPath("/"), userID,
				argShiharaiHeader, selectedList);
		
		logger.debug("end:PdfOutputService ");
		
		//支払予定実績の明細情報がありませんの場合(pdfOutputFailureFlag=1)、【支払予定実績照会(取扱店別)】画面を戻る
		if ("".equals(pdfPath)) {
			logService.insertLog("A009", "支払予定実績照会(取扱店別)", "PDFで明細を一括出力", request);
			
			String dateTime = a009Form.getDateTime();
			return new ActionForward("/A009.do?dateTime=" + dateTime
					+ "&pdfOutputFailureFlag=1");
		} else {
			logService.insertLog("A009", "支払予定実績照会(取扱店別)", "PDFで明細を一括出力", request);
			
			return new ActionForward(pdfPath);
		}
	}
}
