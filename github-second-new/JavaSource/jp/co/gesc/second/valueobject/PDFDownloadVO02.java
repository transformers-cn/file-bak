package jp.co.gesc.second.valueobject;

import java.io.Serializable;

/**
* 
* File Name: PDFDownloadVO.java (契約書PDFダウンロード)
*-----------------------------------------------------------
* When        CHG.NUM  		Who            Why
*-----------------------------------------------------------
*　1.0		2017/05/19		du   　                     新規作成
**/
public class PDFDownloadVO02 implements Serializable {

    private static final long serialVersionUID = 1L;
	
	/** パスコード */
	private String passCode;
	
	/** ダウンロード用UUID */
	private String downUuid;

	public static long getSerialVersionUID() {
		return serialVersionUID;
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
}
