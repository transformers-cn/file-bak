package jp.co.gesc.base.valueobject;

import java.io.Serializable;

/**
 * CTSÇÃVOÉNÉâÉX
 */
public class CTSVO extends BaseCTSVO implements Serializable {

	/** çÄñ⁄ID */
	private String elementID = "";

	/** çÄñ⁄ñºëO */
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
