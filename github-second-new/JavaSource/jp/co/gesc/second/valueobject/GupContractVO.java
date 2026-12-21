package jp.co.gesc.second.valueobject;
/**
*
* File Name: GupContractVO.java (GUPŒ_–ñó‘Ô)
*-----------------------------------------------------------
*@Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2015/06/24		Jiangmq			V‹Kì¬
**/
public class GupContractVO {
	private String contractCd;
	
	private String status;

	/**
	 * ŒŠzƒŠ[ƒX—¿
	 */
	private String numgetgak;

	/**
	 * Œ_–ñ‰ñ”
	 */
	
	/**
	 * ƒ†[ƒU‚h‚c		
	 */
	private String  ankUserID;
	
	public String getAnkUserID() {
		return ankUserID;
	}

	public void setAnkUserID(String ankUserID) {
		this.ankUserID = ankUserID;
	}

	private String numkeicnt;
	
	public String getNumgetgak() {
		return numgetgak;
	}

	public void setNumgetgak(String numgetgak) {
		this.numgetgak = numgetgak;
	}

	public String getNumkeicnt() {
		return numkeicnt;
	}

	public void setNumkeicnt(String numkeicnt) {
		this.numkeicnt = numkeicnt;
	}

	public String getContractCd() {
		return contractCd;
	}

	public void setContractCd(String contractCd) {
		this.contractCd = contractCd;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}
}
