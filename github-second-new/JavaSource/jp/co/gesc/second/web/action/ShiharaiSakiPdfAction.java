package jp.co.gesc.second.web.action;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import jp.co.gesc.base.service.LogCommandService;
import jp.co.gesc.base.util.DateUtil;
import jp.co.gesc.base.web.action.BaseAction;
import jp.co.gesc.second.service.ShiharaiSakiPdfOutputService;
import jp.co.gesc.second.valueobject.A008VO;
import jp.co.gesc.second.valueobject.A009VO;
import jp.co.gesc.second.web.form.A009Form;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

/**
 * 
 * File Name: ShiharaiSakiPdfAction.java (PDFで取扱店別集計を出力)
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
*　2.0		2013/07/04		SunJiaYang		S0130002本店集計
**/
public class ShiharaiSakiPdfAction extends BaseAction {

	public ActionForward doExecute(ActionMapping mapping, ActionForm form,
			HttpServletRequest request, HttpServletResponse response)
			throws Exception {

		// sessionからフォームを取得する
		A009Form a009Form = (A009Form) request.getSession().getAttribute(
				"A009Form");

		logger.debug("begin:PdfOutputService ");
		// サッビスを取得する
		ShiharaiSakiPdfOutputService pdfOutputService = (ShiharaiSakiPdfOutputService) getService(
				"SHIHARAISAKI_PDF_SERVICE", request);
		
		//logServiceの宣言
		LogCommandService logService = (LogCommandService)getService("LOGCOMMAND_SERVICE", request);
		
		// PDFのヘーダ情報を取得する
		List shiharaiHeader = a009Form.getListItems2();
		A009VO argShiharaiHeader = (A009VO) shiharaiHeader.get(0);
		// A009VOに支払日は西暦,YYYYMMDDのformatを設定
		argShiharaiHeader.setAnkShihaymd((String) request.getSession()
				.getAttribute("ankShihaymdTime"));

		// PDFのレコード情報を取得する
		List argShiharaiList = a009Form.getListItems();

		// UserIDを取得する,PDFファイルの作成名用
		String userID = (String) request.getSession().getAttribute("userId");
		
		// // サーバ更新日付
		String ankSvKsnymd = (String)request.getSession().getAttribute("strAnkSvKsnymd");
		// add by sunjiayang S0130002 本店集計　2013/07/04 start
		// 本店集計フラグ
		if(request.getParameter("hontenFlag")!=null && !"".equals(request.getParameter("hontenFlag")) && "1".equals(request.getParameter("hontenFlag"))){
			List shiharaiHeadershiten = a009Form.getHontenDatalistItems();
			A008VO argShiharaiHeaderShiten = (A008VO) shiharaiHeadershiten.get(0);
			argShiharaiHeader.setHotenFlag(request.getParameter("hontenFlag"));
			A009VO argShiharaiHeadeShiten2 = (A009VO)argShiharaiList.get(0);
			// 支払日
			argShiharaiHeader.setAnkShihaymd(argShiharaiHeadeShiten2.getAnkShihaymd());
			
			argShiharaiHeader.setNumFurikomi(argShiharaiHeaderShiten.getNumFurikomi());
			argShiharaiHeader.setNumFuteryo(argShiharaiHeaderShiten.getNumFuteryo());
			argShiharaiHeader.setNumTtlkin(argShiharaiHeaderShiten.getNumTtlkin());
			argShiharaiHeader.setNumHShihagak(argShiharaiHeaderShiten.getNumHShihagak());
		}
		// add by sunjiayang S0130002 本店集計　2013/07/04 end
		// PDFのURLパスを取得する
		String pdfPath = pdfOutputService.createPdfFile(this.getServlet()
				.getServletContext().getRealPath("/"), userID,
				argShiharaiHeader, argShiharaiList, ankSvKsnymd);
		logger.debug("end:PdfOutputService ");

		logService.insertLog("A009", "支払予定実績照会(取扱店別)", "PDFで取扱店別集計を出力", request);
		
		return new ActionForward(pdfPath);
	}
}
