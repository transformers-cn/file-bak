package jp.co.gesc.second.web.form;
import jp.co.gesc.base.web.form.BaseUploadActionForm;
/**
*
* File Name: PDFDownloadForm.java (契約書PDFダウンロード)
*　　　　 
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0			2017/05/19		duchengbin	新規作成
**/

public class PDFDownloadForm extends BaseUploadActionForm {
	
	/** パスコード */
	private String passCode;
	
	/** ダウンロード用UUID */
	private String downUuid;
	
	private String flg;

	public String getDownUuid() {
		return downUuid;
	}

	public void setDownUuid(String downUuid) {
		this.downUuid = downUuid;
	}

	public String getPassCode() {
		return passCode;
	}

	public void setPassCode(String passCode) {
		this.passCode = passCode;
	}

	public String getFlg() {
		return flg;
	}

	public void setFlg(String flg) {
		this.flg = flg;
	}
	
}
