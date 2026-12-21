package jp.co.gesc.second.valueobject;

import java.io.Serializable;

/**
*
* File Name: EOTGridListVO.java (–@lŠiî•ñ)
*
*-----------------------------------------------------------
*@Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2014/04/22		Sunjiayang		V‹Kì¬
**/
public class CropListVO implements Serializable {

	/**
	 * Œ_–ñÒ–¼
	 */
	private String knjKeinam;

	/**
	 * Œ_–ñÒ‹æ•ª
	 */
	private String knjKeiId;
	
	/**
	 * @return knjKeiId
	 */
	public String getKnjKeiId() {
		return knjKeiId;
	}

	/**
	 * @param knjKeiId İ’è‚·‚é knjKeiId
	 */
	public void setKnjKeiId(String knjKeiId) {
		this.knjKeiId = knjKeiId;
	}

	/**
	 * @return knjKeinam
	 */
	public String getKnjKeinam() {
		return knjKeinam;
	}

	/**
	 * @param knjKeinam İ’è‚·‚é knjKeinam
	 */
	public void setKnjKeinam(String knjKeinam) {
		this.knjKeinam = knjKeinam;
	}

	

}
