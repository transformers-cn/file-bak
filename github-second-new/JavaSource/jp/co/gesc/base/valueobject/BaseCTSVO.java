package jp.co.gesc.base.valueobject;

import jp.co.gesc.base.constant.SystemConstant;
import jp.co.gesc.base.util.SystemConstantPropertyUtil;

/**
 *BaseCodeTableElementクラスは全てのコードテーブルサービスの
 *要素となるクラスが継承する親クラス。
 */
public abstract class BaseCTSVO {
	
	/** 適用開始日 */
	private String applyStart;
	/** 適用開始日 */
	private String applyEnd;
	//2013/11/28 cuihao GEA2 add start 
	/**
	 * ITO_DB_LINK
	 */
	private String  ITO_DB_LINK;
	
	//2013/11/28 cuihao GEA2 add start 
	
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
