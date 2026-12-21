package jp.co.gesc.second.web.action;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import jp.co.gesc.base.service.LogCommandService;
import jp.co.gesc.base.util.StringUtil;
import jp.co.gesc.base.web.action.BaseAction;
import jp.co.gesc.second.service.A038Service;
import jp.co.gesc.second.valueobject.A038VO;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

/**
 * 
 * File Name: A038Action.java (FX注文書発行)
*-----------------------------------------------------------
* Version       When  		Who            Why
*-----------------------------------------------------------
*　1.0		2016/09/18	   shanyi       新規作成
**/
public class A038Action extends BaseAction {

	@Override
	protected ActionForward doExecute(ActionMapping mapping, ActionForm form,
			HttpServletRequest request, HttpServletResponse response)
			throws Exception {
			
			// logServiceの宣言
			LogCommandService logService = (LogCommandService) getService("LOGCOMMAND_SERVICE", request);
			
			// サッビスを取得する
			A038Service a038Service = (A038Service) getService("A038_SERVICE", request);
			
			//整理番号
			String aplNo = request.getParameter("aplNo");
			
			//ITO DBリンクからFX注文書発行用情報を取得する。
			A038VO a038VO = a038Service.getFxInfo(aplNo);

			String updFlg = request.getParameter("updFlg");
			if(!StringUtil.isEmpty(request.getParameter("mode")) && "FXPDF".equals(request.getParameter("mode"))){
				a038VO = a038Service.getFxInfo(aplNo);
				String pdfOutPutFlg = "1";
				if(StringUtil.isBlank(a038VO.getFxOrderFileStatus())){
					pdfOutPutFlg = "0";
				} else if (!StringUtil.isBlank(updFlg) && "1".equals(updFlg)){
					if(!"2".equals(a038VO.getFxOrderFileStatus()) && !"3".equals(a038VO.getFxOrderFileStatus()) && !"4".equals(a038VO.getFxOrderFileStatus())){
						pdfOutPutFlg = "0";
					}
				} else if(!"3".equals(a038VO.getFxOrderFileStatus()) && !"4".equals(a038VO.getFxOrderFileStatus())){	//from A036画面
					pdfOutPutFlg = "0";
				}
				if("1".equals(pdfOutPutFlg)){
					return new ActionForward("ChumonSyoPdfOutPut.do?mode=OutPut&aplNo=" + aplNo);
				} else {
					return mapping.findForward("A038");
				}
			} else {
				if(!StringUtil.isBlank(a038VO)){
					String actionFrom = "A036";
					//社外ログインの場合、ITO DBリンクの「注文書管理」情報の「FX注文書ステータス」を更新する。
					String SanyoAgent = (String)request.getSession().getAttribute("SanyoAgent");
					if (!StringUtil.isBlank(updFlg) && "1".equals(updFlg)) {
						// 申込照会
						actionFrom = "A007";
						if ("0".equals(SanyoAgent)) {
							// 「FX注文書ステータス」が「発行待」の場合、FX注文書ステータスを「請処理待」に更新する。
							logger.debug("FX注文書ステータス >>>>>> " + a038VO.getFxOrderFileStatus());
							if (!StringUtil.isBlank(a038VO.getFxOrderFileStatus()) && "2".equals(a038VO.getFxOrderFileStatus())) {
								a038VO.setFxOrderFileStatus("3");
								a038Service.updateFxOrderFileStatus(a038VO);
							}
						}
					}
					
					//UserIDを取得する,PDFファイルの作成名用
					String userID = (String) request.getSession().getAttribute("userId");
					
					String pdfPath = a038Service.createFxPdfFile(this.getServlet().getServletContext().getRealPath("/"), userID, a038VO);
					
					logService.insertLogIntoDB(actionFrom, "FX注文書発行", aplNo, request);
					
					//画面遷移
					return new ActionForward(pdfPath);
				}
			}
		return null;
	}
}
