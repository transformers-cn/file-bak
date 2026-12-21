package jp.co.gesc.second.valueobject;

import java.io.Serializable;

/**
*
* File Name: A008VO.java (支払予定実績照会(支払日別)VO)
*　　　　 
* Created: 2008/7/15
* Original Author: HeHaiQuan(DHC)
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
*	1.0		2008/7/15		HeHaiQuan		新規作成
*	2.0		2013/6/19		SunJiaYang		S0130002 本店集計
**/
public class A008VO implements Serializable{
	/** 支払先コード */
	private String ankShihacd;
	/** 支払日 */
	private String ankShihaymd;
	/** サーバ更新日付 */
	private String ankSvKsnymd;
	/** 振込 */
	private String numFurikomi;
	// EDIT BY JiangYun 手形、支払券は画面で表示しないことになるので、外す 20100408 START  

	//	EDIT BY JiangYun 手形、支払券は画面で表示しないことになるので、外す 20100408 END
	/** 振込手数料 */
	private String numFuteryo;
	/** 合計金額 */
	private String numTtlkin;
	/** 本店等別支払 */
	private String numHShihagak;
	/** 銀行コード */
	private String ankGincd;
	/** 銀行支店コード */
	private String ankGinshicd;
	/** 預金種目コード */
	private String ankYoshu;
	/** 口座番号 */
	private String ankKozano;
	/** 口座名義人 */
	private String knjKozamnam;
	/** 銀行名（漢字） */
	private String knjGinnamN;
	/** 銀行支店名（漢字） */
	private String knjGinshinamN;
	/** "確定"を表示 */
	private String flag;
	/** 選択支払日 */
	private String selectAnkShihaymd;
	
	//add by sunjiayang for S0130002 本店集計　2013/06/19 start
	/** フラグ(1:本店集計)　*/
	private String hotenFlag;
	
	/**
	 * フラグの取得.
	 *
	 * @return String 事業所名
	 */	
	public String getHotenFlag() {
		return hotenFlag;
	}
	
	/**
	 * フラグの取得.
	 *
	 * @return 事業所名
	 */
	public void setHotenFlag(String hotenFlag) {
		this.hotenFlag = hotenFlag;
	}
	//add by sunjiayang for S0130002 本店集計　2013/06/19 end
	
	public String getFlag() {
		return flag;
	}

	public void setFlag(String flag) {
		this.flag = flag;
	}

	public String getAnkGincd() {
		return ankGincd;
	}

	public void setAnkGincd(String ankGincd) {
		this.ankGincd = ankGincd;
	}

	public String getAnkGinshicd() {
		return ankGinshicd;
	}

	public void setAnkGinshicd(String ankGinshicd) {
		this.ankGinshicd = ankGinshicd;
	}

	public String getAnkKozano() {
		return ankKozano;
	}

	public void setAnkKozano(String ankKozano) {
		this.ankKozano = ankKozano;
	}

	public String getAnkShihacd() {
		return ankShihacd;
	}

	public void setAnkShihacd(String ankShihacd) {
		this.ankShihacd = ankShihacd;
	}

	public String getAnkShihaymd() {
		return ankShihaymd;
	}

	public void setAnkShihaymd(String ankShihaymd) {
		this.ankShihaymd = ankShihaymd;
	}

	public String getAnkSvKsnymd() {
		return ankSvKsnymd;
	}

	public void setAnkSvKsnymd(String ankSvKsnymd) {
		this.ankSvKsnymd = ankSvKsnymd;
	}

	public String getAnkYoshu() {
		return ankYoshu;
	}

	public void setAnkYoshu(String ankYoshu) {
		this.ankYoshu = ankYoshu;
	}

	public String getKnjGinnamN() {
		return knjGinnamN;
	}

	public void setKnjGinnamN(String knjGinnamN) {
		this.knjGinnamN = knjGinnamN;
	}

	public String getKnjGinshinamN() {
		return knjGinshinamN;
	}

	public void setKnjGinshinamN(String knjGinshinamN) {
		this.knjGinshinamN = knjGinshinamN;
	}

	public String getKnjKozamnam() {
		return knjKozamnam;
	}

	public void setKnjKozamnam(String knjKozamnam) {
		this.knjKozamnam = knjKozamnam;
	}

	public String getNumFurikomi() {
		return numFurikomi;
	}

	public void setNumFurikomi(String numFurikomi) {
		this.numFurikomi = numFurikomi;
	}

	public String getNumFuteryo() {
		return numFuteryo;
	}

	public void setNumFuteryo(String numFuteryo) {
		this.numFuteryo = numFuteryo;
	}

	public String getNumHShihagak() {
		return numHShihagak;
	}

	public void setNumHShihagak(String numHShihagak) {
		this.numHShihagak = numHShihagak;
	}
	// EDIT BY JiangYun 手形、支払券は画面で表示しないことになるので、外す 20100408 START  

	// EDIT BY JiangYun 手形、支払券は画面で表示しないことになるので、外す 20100408 END  
	public String getNumTtlkin() {
		return numTtlkin;
	}

	public void setNumTtlkin(String numTtlkin) {
		this.numTtlkin = numTtlkin;
	}

	public String getSelectAnkShihaymd() {
		return selectAnkShihaymd;
	}

	public void setSelectAnkShihaymd(String selectAnkShihaymd) {
		this.selectAnkShihaymd = selectAnkShihaymd;
	}

}
