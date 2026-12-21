package jp.co.gesc.second.valueobject;

import java.io.Serializable;
import java.util.Date;

/**
* 
* File Name: PDFDownloadVO01.java (契約書PDFダウンロード)
*-----------------------------------------------------------
* When        CHG.NUM  		Who            Why
*-----------------------------------------------------------
*　1.0		2017/05/19		du   　                     新規作成
**/
public class PDFDownloadVO01 implements Serializable {

    private static final long serialVersionUID = 1L;
	
	/** PDFファイル名 */
	private String pdfFileNm;
	
	/** PDFファイルパス */
	private String pdfFilePath;
	
	/** パスコード */
	private String passCode;
	
	/** ダウンロード用UUID */
	private String downUuid;
	
	/** 有効期間 */
	private Date validityDate;
	
	/** ダウンロード回数 */
	private int downloadCnt;
	
	/** 登録ユーザ */
	private String createUserId;
	
	/** 登録ユーザ */
	private String createDate;

	public static long getSerialVersionUID() {
		return serialVersionUID;
	}

	public String getCreateDate() {
		return createDate;
	}

	public void setCreateDate(String createDate) {
		this.createDate = createDate;
	}

	public String getCreateUserId() {
		return createUserId;
	}

	public void setCreateUserId(String createUserId) {
		this.createUserId = createUserId;
	}

	public int getDownloadCnt() {
		return downloadCnt;
	}

	public void setDownloadCnt(int downloadCnt) {
		this.downloadCnt = downloadCnt;
	}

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

	public String getPdfFileNm() {
		return pdfFileNm;
	}

	public void setPdfFileNm(String pdfFileNm) {
		this.pdfFileNm = pdfFileNm;
	}

	public String getPdfFilePath() {
		return pdfFilePath;
	}

	public void setPdfFilePath(String pdfFilePath) {
		this.pdfFilePath = pdfFilePath;
	}

	public Date getValidityDate() {
		return validityDate;
	}

	public void setValidityDate(Date validityDate) {
		this.validityDate = validityDate;
	}


}
