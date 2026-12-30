package jp.co.smfl.second.dto;

import java.io.Serializable;

/**
 * 概要： PDFDownloadDto02.java (ファイルダウンロード画面DTO)
 * 作成者： wd802648
 * 作成日: 2026/12/17
 */
public class PDFDownloadDto02 implements Serializable {

    private static final long serialVersionUID = 1L;
	
	/** パスコード */
	private String passCode;
	
	/** ダウンロード用UUID */
	private String downUuid;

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
}
