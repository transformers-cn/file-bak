package jp.co.smfl.base.dto;

import jp.co.smfl.base.constant.SystemConstant;
import jp.co.smfl.base.util.SystemConstantPropertyUtil;

/**
 * 概要： BaseCTSDTO.java (BaseCodeTableElementクラスは全てのコードテーブルサービスの要素となるクラスが継承する親クラス。)
 * 作成者： wd807033
 * 作成日: 2026/09/17
 * 変更履歴： 
 *   2026/09/17 wd807033 新規作成
 * 
 */
public abstract class BaseCTSDto {

	/** 適用開始日 */
	private String applyStart;
	/** 適用開始日 */
	private String applyEnd;
	/**
	 * ITO_DB_LINK
	 */
	private String ITO_DB_LINK;

	public String getApplyEnd() {
		return applyEnd;
	}

	public void setApplyEnd(String applyEnd) {
		this.applyEnd = applyEnd;
	}

	public String getApplyStart() {
		return applyStart;
	}

	public void setApplyStart(String applyStart) {
		this.applyStart = applyStart;
	}

	/**
	 * @return iTO_DB_LINK
	 */
	public String getITO_DB_LINK() {
		return SystemConstantPropertyUtil.getInstance().getPropertyString(SystemConstant.ITO_DB_LINK);
	}

	/**
	 * @param ito_db_link 設定する iTO_DB_LINK
	 */
	public void setITO_DB_LINK(String ito_db_link) {
		ITO_DB_LINK = ito_db_link;
	}

}
