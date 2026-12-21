package jp.co.smfl.second.dto;

import java.io.Serializable;

/**
 * 概要： CropListDTO.java (法人格情報)
 * 作成者： wd807033
 * 作成日: 2026/09/16
 * 変更履歴： 
 *   2026/09/16 wd807033 新規作成
 * 
 */
public class CropListDto implements Serializable {

	private static final long serialVersionUID = 1L;

	/**
	 * 契約者名
	 */
	private String knjKeinam;

	/**
	 * 契約者区分
	 */
	private String knjKeiId;

	/**
	 * @return knjKeiId
	 */
	public String getKnjKeiId() {
		return knjKeiId;
	}

	/**
	 * @param knjKeiId 設定する knjKeiId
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
	 * @param knjKeinam 設定する knjKeinam
	 */
	public void setKnjKeinam(String knjKeinam) {
		this.knjKeinam = knjKeinam;
	}

}
