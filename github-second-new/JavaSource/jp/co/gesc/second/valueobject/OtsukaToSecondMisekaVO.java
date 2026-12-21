package jp.co.gesc.second.valueobject;

import java.io.Serializable;
import java.util.Date;

/**
*
* File Name: OtsukaToSecondMisekaVO.java (大塚側へ受信結果を返信する)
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
public class OtsukaToSecondMisekaVO implements Serializable {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
	 *  SEQ番号
	 */
	private String seqno;

	/**
	 *  大塚側店課コード
	 */
	private String otsukamisekacd;

	/**
	 * 大塚側店課名
	 */
	private String otsukamisekanm;

	/**
	 * SECOND側ストアコード
	 */
	private String secondankstrcd;

	/**
	 * SECOND側ストア名（カナ）
	 */
	private String secondknjstrnam;

	/**
	 * SECOND側ストア名（漢字）
	 */
	private String secondknjstrnamn;

	/**
	 * SECOND側本店コード
	 */
	private String secondankhontencd;

	/**
	 * 有効区分
	 */
	private String deleteflg;

	/**
	 * 新規日付
	 */
	private Date createdate;

	/**
	 * 更新日付
	 */
	private Date deletedate;

	public Date getCreatedate() {
		return createdate;
	}

	public void setCreatedate(Date createdate) {
		this.createdate = createdate;
	}

	public Date getDeletedate() {
		return deletedate;
	}

	public void setDeletedate(Date deletedate) {
		this.deletedate = deletedate;
	}

	public String getDeleteflg() {
		return deleteflg;
	}

	public void setDeleteflg(String deleteflg) {
		this.deleteflg = deleteflg;
	}

	public String getOtsukamisekacd() {
		return otsukamisekacd;
	}

	public void setOtsukamisekacd(String otsukamisekacd) {
		this.otsukamisekacd = otsukamisekacd;
	}

	public String getOtsukamisekanm() {
		return otsukamisekanm;
	}

	public void setOtsukamisekanm(String otsukamisekanm) {
		this.otsukamisekanm = otsukamisekanm;
	}

	public String getSecondankhontencd() {
		return secondankhontencd;
	}

	public void setSecondankhontencd(String secondankhontencd) {
		this.secondankhontencd = secondankhontencd;
	}

	public String getSecondankstrcd() {
		return secondankstrcd;
	}

	public void setSecondankstrcd(String secondankstrcd) {
		this.secondankstrcd = secondankstrcd;
	}

	public String getSecondknjstrnam() {
		return secondknjstrnam;
	}

	public void setSecondknjstrnam(String secondknjstrnam) {
		this.secondknjstrnam = secondknjstrnam;
	}

	public String getSecondknjstrnamn() {
		return secondknjstrnamn;
	}

	public void setSecondknjstrnamn(String secondknjstrnamn) {
		this.secondknjstrnamn = secondknjstrnamn;
	}

	public String getSeqno() {
		return seqno;
	}

	public void setSeqno(String seqno) {
		this.seqno = seqno;
	}
}
