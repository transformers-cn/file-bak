package jp.co.gesc.second.valueobject;

import java.io.Serializable;
import java.util.Date;

/**
*
* File Name: OtsukaToSecondHoujinVO.java (大塚側へ受信結果を返信する)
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
public class OtsukaToSecondHoujinVO implements Serializable {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/** SEQ番号 */
	private String seqno;

	/** 大塚側法人格コード */
	private String otsukahojincd;

	/** 大塚側法人格カナ名 */
	private String otsukahojinknn;

	/** 大塚側法人格漢字名 */
	private String otsukahojinkjnm;

	/** SECOND側法人格コード */
	private String secondankcode2;

	/** SECOND側法人格漢字名 */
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

	public String getOtsukahojincd() {
		return otsukahojincd;
	}

	public void setOtsukahojincd(String otsukahojincd) {
		this.otsukahojincd = otsukahojincd;
	}

	public String getOtsukahojinkjnm() {
		return otsukahojinkjnm;
	}

	public void setOtsukahojinkjnm(String otsukahojinkjnm) {
		this.otsukahojinkjnm = otsukahojinkjnm;
	}

	public String getOtsukahojinknn() {
		return otsukahojinknn;
	}

	public void setOtsukahojinknn(String otsukahojinknn) {
		this.otsukahojinknn = otsukahojinknn;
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
