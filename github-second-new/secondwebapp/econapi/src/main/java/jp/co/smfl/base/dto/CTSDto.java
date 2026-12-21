package jp.co.smfl.base.dto;

import java.io.Serializable;

/**
 * 概要： CTSDTO.java (CTSのDTOクラス)
 * 作成者： wd807033
 * 作成日: 2026/09/17
 * 変更履歴： 
 *   2026/09/17 wd807033 新規作成
 * 
 */
public class CTSDto extends BaseCTSDto implements Serializable {

	private static final long serialVersionUID = 1L;

	/** 項目ID */
	private String elementID = "";

	/** 項目名前 */
	private String elementName = "";

	private String elementCode = "";

	public String getElementID() {
		return elementID;
	}

	public void setElementID(String elementID) {
		this.elementID = elementID;
	}

	public String getElementName() {
		return elementName;
	}

	public void setElementName(String elementName) {
		this.elementName = elementName;
	}

	public String getElementCode() {
		return elementCode;
	}

	public void setElementCode(String elementCode) {
		this.elementCode = elementCode;
	}

}
