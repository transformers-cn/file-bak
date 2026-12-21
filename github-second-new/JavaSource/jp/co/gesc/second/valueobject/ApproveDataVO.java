package jp.co.gesc.second.valueobject;

import java.io.Serializable;

/**
 * 
 * File Name: ApproveDataVO.java (申込件数・承認率)
*-----------------------------------------------------------
* When        CHG.NUM  		Who            Why
*-----------------------------------------------------------
*　1.0		2013/11/21		liq   　     新規作成
**/
public class ApproveDataVO implements Serializable {

	private static final long serialVersionUID = 1L;
	
	/** ストアコード */
	private String ankstrcd;
	
	/** 年月 */
	private String ankmonth;
	
	/** 申込件数 */
	private String ankmousikomicnt;
	
	/** 承認率 */
	private String anksionincnt;
	
	/** 作成日 */
	private String createdate;
	
	/** 作成時刻 */
	private String createtime;

	public String getAnkmonth() {
		return ankmonth;
	}

	public void setAnkmonth(String ankmonth) {
		this.ankmonth = ankmonth;
	}

	public String getAnkmousikomicnt() {
		return ankmousikomicnt;
	}

	public void setAnkmousikomicnt(String ankmousikomicnt) {
		this.ankmousikomicnt = ankmousikomicnt;
	}

	public String getAnksionincnt() {
		return anksionincnt;
	}

	public void setAnksionincnt(String anksionincnt) {
		this.anksionincnt = anksionincnt;
	}

	public String getAnkstrcd() {
		return ankstrcd;
	}

	public void setAnkstrcd(String ankstrcd) {
		this.ankstrcd = ankstrcd;
	}

	public String getCreatedate() {
		return createdate;
	}

	public void setCreatedate(String createdate) {
		this.createdate = createdate;
	}

	public String getCreatetime() {
		return createtime;
	}

	public void setCreatetime(String createtime) {
		this.createtime = createtime;
	}
}
