package jp.co.gesc.base.web.action;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import jp.co.gesc.base.constant.SystemConstant;
import jp.co.gesc.base.util.CsvWriterUtil;
import jp.co.gesc.base.util.StringUtil;
import jp.co.gesc.base.util.SvfPropertyUtil;
import jp.co.gesc.base.util.SystemConstantPropertyUtil;
import jp.co.gesc.second.service.A014Service;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

/**
 * 何もしないで、そのまま次のページへ遷移
 */
public class DoNothingAction extends BaseAction {

  /* Public Methods */
  public ActionForward doExecute(ActionMapping mapping, ActionForm form, HttpServletRequest request, HttpServletResponse response) throws Exception {
	 
	  if (!"".equals(StringUtil.nullToBlank(request.getParameter("fileDir"))) && !"".equals(StringUtil.nullToBlank(request.getParameter("fileName")))) {

		  String srcFileFullName = request.getParameter("fileDir")
					+ request.getParameter("fileName");
		  
		  // add by MengDehe Excelをダウンロードする機能 2015/06/01 Start
	  	String type = StringUtil.nullToBlank(request.getParameter("fileName"));
	  	int i = 0;
	  	while (i != -1) {
	  		// 拡張子のマーク
			i = type.indexOf(".");
			/* ファイルの拡張子を取る　 */
			type = type.substring(i + 1);
		}
		// Excelのみ制限;
		if (!type.equals("xlsx") && !type.equals("xls")) {
			CsvWriterUtil.outPDF(response, srcFileFullName);
		} else 
		{
			// 20170303 Add by ShanYi for S+アカウント一覧EXCELの作成 start
			A014Service a014Service = (A014Service)getService("A014_SERVICE", request);
			String hontenCd = request.getSession().getAttribute("ankHontenCd").toString();
			a014Service.createExcel(hontenCd);
			String fileName = hontenCd + ".xlsx";
			srcFileFullName = request.getParameter("fileDir") + fileName;
			// 20170303 Add by ShanYi for S+アカウント一覧EXCELの作成 end
			CsvWriterUtil.outExcel(response, srcFileFullName,fileName);
		}
		// add by MengDehe Excelをダウンロードする機能 2015/06/01 end
	  }
	  
		// 20160913 Add by YinDedong for FX注文書対応 Start
		String userStoreCode = (String) request.getSession().getAttribute(
				"userStoreCode");
		if (SystemConstantPropertyUtil.getInstance()
				.getPropertyString(SystemConstant.FXSC_STORE_CODE)
				.equals(userStoreCode)) {
			return mapping.findForward("fxScMenu");
		}
		// 20160913 Add by YinDedong for FX注文書対応 End
	  
	  return mapping.findForward("success");
	  
  }
  
}
