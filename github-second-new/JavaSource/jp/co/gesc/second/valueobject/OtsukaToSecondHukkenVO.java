package jp.co.gesc.second.valueobject;

import java.io.Serializable;

/**
*
* File Name: OtsukaToSecondHukkenVO.java (大塚側へ受信結果を返信する)
*　　　　 
* Created: 2013/03/14
* Original Author: Pang DeYong(DHC)
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date: 2009/11/03 22:46:38 $
* Last Modify $Modtime: $
* $Workfile: $
* $Revision: 1.2 $
* $Author: dhconadmin $
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2013/03/14		Pang DeYong		新規作成
**/
public class OtsukaToSecondHukkenVO implements Serializable {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/** SEQ番号 */
	private String seqno;

	/** 大塚側物件コード */
	private String otsukabushucd;

	/** 大塚側物件カナ名 */
	private String otsukabushuknnm;

	/** 大塚側物件漢字名 */
	private String otsukabushukjnm;

	/** SECOND側品番 */
	private String secondankcode2;

	/** SECOND側商品名 */
	private String secondknjcodename;

	/** 有効区分 */
	private String deleteflg;

	/** 新規日付 */
	private String createdate;

	/** 更新日付 */
	private String deletedate;

	public String getCreatedate() {
		return createdate;
	}

	public void setCreatedate(String createdate) {
		this.createdate = createdate;
	}

	public String getDeletedate() {
		return deletedate;
	}

	public void setDeletedate(String deletedate) {
		this.deletedate = deletedate;
	}

	public String getDeleteflg() {
		return deleteflg;
	}

	public void setDeleteflg(String deleteflg) {
		this.deleteflg = deleteflg;
	}

	public String getOtsukabushucd() {
		return otsukabushucd;
	}

	public void setOtsukabushucd(String otsukabushucd) {
		this.otsukabushucd = otsukabushucd;
	}

	public String getOtsukabushukjnm() {
		return otsukabushukjnm;
	}

	public void setOtsukabushukjnm(String otsukabushukjnm) {
		this.otsukabushukjnm = otsukabushukjnm;
	}

	public String getOtsukabushuknnm() {
		return otsukabushuknnm;
	}

	public void setOtsukabushuknnm(String otsukabushuknnm) {
		this.otsukabushuknnm = otsukabushuknnm;
	}

	public String getSecondankcode2() {
		return secondankcode2;
	}

	public void setSecondankcode2(String secondankcode2) {
		this.secondankcode2 = secondankcode2;
	}

	public String getSecondknjcodename() {
		return secondknjcodename;
	}

	public void setSecondknjcodename(String secondknjcodename) {
		this.secondknjcodename = secondknjcodename;
	}

	public String getSeqno() {
		return seqno;
	}

	public void setSeqno(String seqno) {
		this.seqno = seqno;
	}
}
