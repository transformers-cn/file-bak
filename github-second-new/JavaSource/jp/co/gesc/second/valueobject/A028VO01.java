//Classification: GE Confidential
package jp.co.gesc.second.valueobject;

import java.io.Serializable;

/**
*
* File Name: A028VO01.java (ＷＥＢ申込(物件情報・条件入力)VO)
*　　　　 
* Created: 2008/7/18
* Original Author: TengXiaoJun(DHC)
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date: 2009/02/24 07:45:37 $
* Last Modify $Modtime: $
* $Workfile: $
* $Revision: 1.1 $
* $Author: dhconadmin $
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2008/7/18		TengXiaoJun		新規作成
**/
public class A028VO01 implements Serializable {
	//表「UN1M010」の実体Beanに対応します
	/** コード１. */
	private String ankCode1     = "";
	/** コード１_1. */
	private String ankCode12     = "";
	/** コード２. */
	private String ankCode2     = "";
	/** コード３. */
	private String ankCode3     = "";
	/** コード２表示SEQ. */
	private int    numCode2Seq  = 0;
	/** コード２有効桁数. */
	private int    numCode2Keta = 0;
	/** コード３表示SEQ. */
	private int    numCode3Seq  = 0;
	/** コード３有効桁数. */
	private int    numCode3Keta = 0;
	/** 名称. */
	private String knjCodeName  = "";
	/** FLG0. */
	private String ankFlg0      = "";
	/** FLG1. */
	private String ankFlg1      = "";
	/** FLG2. */
	private String ankFlg2      = "";
	/** FLG3. */
	private String ankFlg3      = "";
	/** FLG4. */
	private String ankFlg4      = "";
	/** FLG5. */
	private String ankFlg5      = "";
	/** 取消区分.<br>1:取消 */
	private String ankToriKbn   = "";
	/** 取消日付. */
	private String ankToriYmd   = "";
	/** 更新日付. */
	private String ankUpdate    = "";
	/** 耐用年数. */
	private int numDurableYears = 0;
	/** 商品名. */
	private String knjhinnam1   = "";
//	YAOGUIBO 20120907 START

	/** ストアコード. */
	private String ankStrcd   = "";
//	ＦＡＸ連絡区分
	private String faxRenKbn = "";
	
	public String getAnkStrcd() {
		return ankStrcd;
	}
	public void setAnkStrcd(String ankStrcd) {
		this.ankStrcd = ankStrcd;
	}
	//YAOGUIBO 20120907 END
	
	public String getAnkCode1() {
		return ankCode1;
	}
	public void setAnkCode1(String ankCode1) {
		this.ankCode1 = ankCode1;
	}
	public String getAnkCode2() {
		return ankCode2;
	}
	public void setAnkCode2(String ankCode2) {
		this.ankCode2 = ankCode2;
	}
	public String getAnkCode3() {
		return ankCode3;
	}
	public void setAnkCode3(String ankCode3) {
		this.ankCode3 = ankCode3;
	}
	public String getAnkFlg0() {
		return ankFlg0;
	}
	public void setAnkFlg0(String ankFlg0) {
		this.ankFlg0 = ankFlg0;
	}
	public String getAnkFlg1() {
		return ankFlg1;
	}
	public void setAnkFlg1(String ankFlg1) {
		this.ankFlg1 = ankFlg1;
	}
	public String getAnkFlg2() {
		return ankFlg2;
	}
	public void setAnkFlg2(String ankFlg2) {
		this.ankFlg2 = ankFlg2;
	}
	public String getAnkFlg3() {
		return ankFlg3;
	}
	public void setAnkFlg3(String ankFlg3) {
		this.ankFlg3 = ankFlg3;
	}
	public String getAnkFlg4() {
		return ankFlg4;
	}
	public void setAnkFlg4(String ankFlg4) {
		this.ankFlg4 = ankFlg4;
	}
	public String getAnkFlg5() {
		return ankFlg5;
	}
	public void setAnkFlg5(String ankFlg5) {
		this.ankFlg5 = ankFlg5;
	}
	public String getAnkToriKbn() {
		return ankToriKbn;
	}
	public void setAnkToriKbn(String ankToriKbn) {
		this.ankToriKbn = ankToriKbn;
	}
	public String getAnkToriYmd() {
		return ankToriYmd;
	}
	public void setAnkToriYmd(String ankToriYmd) {
		this.ankToriYmd = ankToriYmd;
	}
	public String getAnkUpdate() {
		return ankUpdate;
	}
	public void setAnkUpdate(String ankUpdate) {
		this.ankUpdate = ankUpdate;
	}
	public String getKnjCodeName() {
		return knjCodeName;
	}
	public void setKnjCodeName(String knjCodeName) {
		this.knjCodeName = knjCodeName;
	}
	public int getNumCode2Keta() {
		return numCode2Keta;
	}
	public void setNumCode2Keta(int numCode2Keta) {
		this.numCode2Keta = numCode2Keta;
	}
	public int getNumCode2Seq() {
		return numCode2Seq;
	}
	public void setNumCode2Seq(int numCode2Seq) {
		this.numCode2Seq = numCode2Seq;
	}
	public int getNumCode3Keta() {
		return numCode3Keta;
	}
	public void setNumCode3Keta(int numCode3Keta) {
		this.numCode3Keta = numCode3Keta;
	}
	public int getNumCode3Seq() {
		return numCode3Seq;
	}
	public void setNumCode3Seq(int numCode3Seq) {
		this.numCode3Seq = numCode3Seq;
	}	
	public String getAnkCode12() {
		return ankCode12;
	}
	public void setAnkCode12(String ankCode12) {
		this.ankCode12 = ankCode12;
	}
	public int getNumDurableYears() {
		return numDurableYears;
	}
	public void setNumDurableYears(int numDurableYears) {
		this.numDurableYears = numDurableYears;
	}
	public String getFaxRenKbn() {
		return faxRenKbn;
	}
	public void setFaxRenKbn(String faxRenKbn) {
		this.faxRenKbn = faxRenKbn;
	}
	public String getKnjhinnam1() {
		return knjhinnam1;
	}
	public void setKnjhinnam1(String knjhinnam1) {
		this.knjhinnam1 = knjhinnam1;
	}
}