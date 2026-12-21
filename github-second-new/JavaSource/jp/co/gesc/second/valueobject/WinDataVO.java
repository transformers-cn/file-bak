package jp.co.gesc.second.valueobject;

import java.io.Serializable;

/**
* 
* File Name: WinDataVO.java (成約件数、金額)
*-----------------------------------------------------------
* When        CHG.NUM  		Who            Why
*-----------------------------------------------------------
*　1.0		2013/11/22		liq   　     新規作成
**/
public class WinDataVO implements Serializable {

    private static final long serialVersionUID = 1L;
	
	/** ストアコード */
	private String ankstrcd;
	
	/** 年月 */
	private String ankmonth;
	
	/** 成約件数 */
	private String ankseiyakucnt;
	
	/** 成約金額 */
	private String ankseiyakukin;
	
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

	public String getAnkseiyakucnt() {
		return ankseiyakucnt;
	}

	public void setAnkseiyakucnt(String ankseiyakucnt) {
		this.ankseiyakucnt = ankseiyakucnt;
	}

	public String getAnkseiyakukin() {
		return ankseiyakukin;
	}

	public void setAnkseiyakukin(String ankseiyakukin) {
		this.ankseiyakukin = ankseiyakukin;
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
