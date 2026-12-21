package jp.co.gesc.second.service.impl;

import jp.co.gesc.base.service.impl.BaseBusinessServiceImpl;
import jp.co.gesc.second.dao.PDFDownloadDao;
import jp.co.gesc.second.service.PDFDownloadService;
import jp.co.gesc.second.valueobject.PDFDownloadVO01;
import jp.co.gesc.second.valueobject.PDFDownloadVO02;
import jp.co.gesc.second.web.form.PDFDownloadForm;

public class PDFDownloadServiceImpl extends BaseBusinessServiceImpl implements PDFDownloadService {


	private PDFDownloadDao pdfDownloadDao;
	
	public PDFDownloadDao getPdfDownloadDao() {
		return pdfDownloadDao;
	}

	public void setPdfDownloadDao(PDFDownloadDao pdfDownloadDao) {
		this.pdfDownloadDao = pdfDownloadDao;
	}

	/**
	 * UUIDのチェック
	 */
	public boolean getUUIDCheck(String uuid){
		int count = pdfDownloadDao.getUUIDCheck(uuid).intValue();
		if (count == 0){
			return false;
		}else{
			return true;
		}
	};
	
	/**
	 * PassCodeのチェック
	 */
	public PDFDownloadVO01 getPassCodeCheck(PDFDownloadForm pdfDownloadForm){
		PDFDownloadVO02 pdfDownloadVO02 = new PDFDownloadVO02();
		pdfDownloadVO02.setDownUuid(pdfDownloadForm.getDownUuid());
		pdfDownloadVO02.setPassCode(pdfDownloadForm.getPassCode());	
		return pdfDownloadDao.getPassCodeCheck(pdfDownloadVO02);
	};

	/**
	 * ダウンロード回数更新
	 */
	public void updateDownloadCnt(PDFDownloadForm pdfDownloadForm){
		PDFDownloadVO02 pdfDownloadVO02 = new PDFDownloadVO02();
		pdfDownloadVO02.setDownUuid(pdfDownloadForm.getDownUuid());
		pdfDownloadVO02.setPassCode(pdfDownloadForm.getPassCode());
		pdfDownloadDao.updateDownloadCnt(pdfDownloadVO02);
	};
	
}
