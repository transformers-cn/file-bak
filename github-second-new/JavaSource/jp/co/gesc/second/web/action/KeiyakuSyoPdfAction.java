package jp.co.gesc.second.web.action;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import jp.co.gesc.base.constant.SystemConstant;
import jp.co.gesc.base.service.LogCommandService;
import jp.co.gesc.base.util.DateUtil;
import jp.co.gesc.base.util.StringUtil;
import jp.co.gesc.base.web.action.BaseAction;
import jp.co.gesc.base.web.form.BaseSearchActionForm;
import jp.co.gesc.second.service.KeiyakuSyoPdfService;
import jp.co.gesc.second.web.form.A031Form;
import jp.co.gesc.second.web.form.SampleRequestForm;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

/**
 * 
 * File Name: KeiyakuSyoPdfAction.java (PDFで契約書を出力)
*-----------------------------------------------------------
* When        CHG.NUM  		Who            Why
*-----------------------------------------------------------
*　1.0		2012/10/15		Jiangmq   　新規作成
*  2.0		2014/03/24		Jiangmq		GEA3-SECOND No.16:GU引き落とし月のプルダウンの更新を6日ではなく10日に
**/
public class KeiyakuSyoPdfAction extends BaseAction {

	public ActionForward doExecute(ActionMapping mapping, ActionForm form, HttpServletRequest request,
			HttpServletResponse response) throws Exception {

		// sessionからフォームを取得する
		A031Form a031Form = (A031Form) form;

		logger.debug("begin:PdfOutputService ");

		if ("PRT".equals(a031Form.getMode())){
			
			// 社内・社外判断
			a031Form.getMousikomi().setSanyoAgent((String) request.getSession().getAttribute("SanyoAgent"));

			// システム日付
			String nowDate = DateUtil.getNowDate();
			// システム日付（日）
			String nowDateDay = StringUtil.substring(nowDate, 6, 8);
			// 引落月
			String hikiOtoshimonth = null;
			//MOD 2014/03/24 Jiangmq For GEA3-SECOND No.16:GU引き落とし月のプルダウンの更新を6日ではなく10日に
			if (nowDateDay.compareTo(SystemConstant.GU_CHANGE_DAY) <= 0) {
				if ("0".equals(a031Form.getHikiOtoshimonth())) {
					hikiOtoshimonth = a031Form.getHikiOtoshimonth01();
				} else if ("1".equals(a031Form.getHikiOtoshimonth())) {
					hikiOtoshimonth = a031Form.getHikiOtoshimonth02();
				}
			} else {
				if ("1".equals(a031Form.getHikiOtoshimonth())) {
					hikiOtoshimonth = a031Form.getHikiOtoshimonth01();
				} else if ("2".equals(a031Form.getHikiOtoshimonth())) {
					hikiOtoshimonth = a031Form.getHikiOtoshimonth02();
				}
			}

			if (StringUtil.isNotEmpty(hikiOtoshimonth)) {
				// 年月編集
				hikiOtoshimonth = hikiOtoshimonth.replace("年", "").replace("月", "");
	
				// 解約予定日設定
				a031Form.getMousikomi().setGu_finaldate(hikiOtoshimonth);
				// 最終自動振替予定日設定
				a031Form.getMousikomi().setGu_finalmonth(hikiOtoshimonth);
				// 解約日設定
				a031Form.getMousikomi().setGu_finaldate(hikiOtoshimonth);
				// 解約によるリース料の最終支払日設定
				a031Form.getMousikomi().setGu_finalmonth(hikiOtoshimonth);
			}
	
			// 解約損害金（税抜）設定
			a031Form.getMousikomi().setGu_kaiyakukin(a031Form.getGu_kaiyakukin());
			// 清算金額合計設定
			a031Form.getMousikomi().setGu_allfees(a031Form.getGu_allfees());
			// 消費税設定
			a031Form.getMousikomi().setGu_kintax(a031Form.getGu_kintax());
			
			// サッビスを取得する
			KeiyakuSyoPdfService pdfOutputService = (KeiyakuSyoPdfService) getService("KEIYAKUSYO_PDF_SERVICE", request);
	
			// logServiceの宣言
			LogCommandService logService = (LogCommandService) getService("LOGCOMMAND_SERVICE", request);
	
			// UserIDを取得する,PDFファイルの作成名用
			String userID = (String) request.getSession().getAttribute("userId");
	
			// サーバ更新日付
			// DEL BY JIANGHAORAN FOR 無効ソース削除 2013/12/04 START
			// String ankSvKsnymd = (String)request.getSession().getAttribute("strAnkSvKsnymd");
			// DEL BY JIANGHAORAN FOR 無効ソース削除 2013/12/04 END
	
			// PDFのURLパスを取得する
			String pdfPath = pdfOutputService.createPdfFile(this.getServlet().getServletContext().getRealPath("/"), userID,
					a031Form.getMousikomi());
			logger.debug("end:PdfOutputService ");
	
			logService.insertLog("A031", "契約書出力", "PDFで契約書を出力", request);
			
			return new ActionForward(pdfPath);
	
		}
		return null;
	}
}
