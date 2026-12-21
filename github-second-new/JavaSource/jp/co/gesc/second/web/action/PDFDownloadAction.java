package jp.co.gesc.second.web.action;

import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.util.Date;

import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import jp.co.gesc.base.constant.MessageConstant;
import jp.co.gesc.base.web.action.BaseAction;
import jp.co.gesc.second.service.PDFDownloadService;
import jp.co.gesc.second.valueobject.PDFDownloadVO01;
import jp.co.gesc.second.web.form.PDFDownloadForm;

import org.apache.struts.action.ActionForm;
import org.apache.struts.action.ActionForward;
import org.apache.struts.action.ActionMapping;

/**
*
* File Name: PDFDownloadForm.java (契約書PDFダウンロード)
*　　　　 
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0			2017/05/19		duchengbin	新規作成
**/
public class PDFDownloadAction extends BaseAction {

	@Override
	public ActionForward doExecute(ActionMapping mapping, ActionForm form,HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		
		// ストアコードを取得
		String downloadId = (String) request.getParameter("downloadId");
		ActionForward nextPage = mapping.findForward("fail");	
		PDFDownloadForm pdfDownloadForm = (PDFDownloadForm) form;
		
		String mode = pdfDownloadForm.getMode();
		
		// PDFDownloadServiceの取得
		PDFDownloadService pdfDownloadService = (PDFDownloadService) getService("PDFDownload_SERVICE", request);

		if (("".equals(mode) || mode == null) && ("".equals(downloadId) || downloadId == null)){
			addBusinessMessage(request, MessageConstant.ERR132);
			pdfDownloadForm.setFlg("1");
		}else if(("".equals(mode) || mode == null) && (!"".equals(downloadId) && downloadId != null)){
			boolean uuidCheck = pdfDownloadService.getUUIDCheck(downloadId);
			if(!uuidCheck){
				addBusinessMessage(request, MessageConstant.ERR132);
				pdfDownloadForm.setFlg("1");
			}else{
				pdfDownloadForm.setDownUuid(downloadId);
				pdfDownloadForm.setMode("passcodeCheck");
				pdfDownloadForm.setFlg("0");
			}
		}else if("passcodeCheck".equals(mode)){
			if ("".equals(pdfDownloadForm.getPassCode())) {
				addBusinessMessage(request, MessageConstant.ERR137);
				pdfDownloadForm.setFlg("0");
			} else {
				PDFDownloadVO01 pdfDownloadVO01 = pdfDownloadService.getPassCodeCheck(pdfDownloadForm);
				if (pdfDownloadVO01 == null){
					addBusinessMessage(request, MessageConstant.ERR133);
					pdfDownloadForm.setFlg("0");
				}else{
					Date systemDate = new Date();
					Date validityDate = pdfDownloadVO01.getValidityDate();
					if(systemDate.getTime() < validityDate.getTime()){
						//PDFダウンロード
						String pdfPath = pdfDownloadVO01.getPdfFilePath();
						String pdfName = pdfDownloadVO01.getPdfFileNm();
						
					  	File downFile = new File(pdfPath + pdfName);
						String contentType= "application/pdf";
						try {
							response.setContentType(contentType);
							response.setHeader("Content-Disposition","attachment; filename=" +downFile.getName());
							response.addHeader("Cache-Control", "no-cache");
							InputStream blobStream = new FileInputStream(downFile);
							ServletOutputStream outStream = response.getOutputStream();
							byte[] buffer = new byte[10 * 1024];
							int nbytes = 0;
							while ( (nbytes = blobStream.read(buffer)) != -1) {
								outStream.write(buffer, 0, nbytes);
							}
							outStream.flush();
							outStream.close();
							blobStream.close();
							//件数更新
							pdfDownloadService.updateDownloadCnt(pdfDownloadForm);
							return null;
						}catch (Exception e) {
							addBusinessMessage(request, MessageConstant.ERR134);
							pdfDownloadForm.setFlg("0");
						}
					}else{
						addBusinessMessage(request, MessageConstant.ERR135);
						pdfDownloadForm.setFlg("0");
					}
				}
			}
		}
		saveToken(request);
		return nextPage;
	}

}
