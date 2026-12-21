package jp.co.gesc.second.web.form;

import jp.co.gesc.base.valueobject.BaseCTSVO;
import jp.co.gesc.base.web.form.BaseSearchActionForm;
import jp.co.gesc.second.valueobject.UN1M053VO;

/**
*
* File Name: UN1M056Form.java （リース計算履歴）
*　　　　 
* Created: 2016/6/16
* Original Author: TangMing
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2016/6/16		TangMing		新規作成
**/
public class UN1M056Form extends BaseSearchActionForm{

	private String accessurl;//アクセスURL		
	private String accesspra1;//アクセスパラメータ１		
	private String accesspra2;//アクセスパラメータ２		
	private String accessday;//アクセス日		
	private String accesstime;//アクセス時間		
	private String calculateitem;//"計算したいもの（①月額リース料、②物件価格、③リース料率）
	private String monthleaseamt;//月額		
	private String propertyprice;//物件価格		
	private String leaserate;//料率		
	private String leasetimes;//期間	
	/**
	 * アクセスURL
	 * @return
	 */
	public String getAccessurl() {
		return accessurl;
	}
	/**
	 * アクセスURL
	 * @param accessurl
	 */
	public void setAccessurl(String accessurl) {
		this.accessurl = accessurl;
	}
	/**
	 * アクセスパラメータ１
	 * @return
	 */
	public String getAccesspra1() {
		return accesspra1;
	}
	/**
	 * アクセスパラメータ１
	 * @param accesspra1
	 */
	public void setAccesspra1(String accesspra1) {
		this.accesspra1 = accesspra1;
	}
	/**
	 * アクセスパラメータ２
	 * @return
	 */
	public String getAccesspra2() {
		return accesspra2;
	}
	/**
	 * アクセスパラメータ２
	 * @param accesspra2
	 */
	public void setAccesspra2(String accesspra2) {
		this.accesspra2 = accesspra2;
	}
	/**
	 * アクセス日
	 * @return
	 */
	public String getAccessday() {
		return accessday;
	}
	/**
	 * アクセス日
	 * @param accessday
	 */
	public void setAccessday(String accessday) {
		this.accessday = accessday;
	}
	/**
	 * アクセス時間
	 * @return
	 */
	public String getAccesstime() {
		return accesstime;
	}
	/**
	 * アクセス時間
	 * @param accesstime
	 */
	public void setAccesstime(String accesstime) {
		this.accesstime = accesstime;
	}
	/**
	 * 計算したいもの（①月額リース料、②物件価格、③リース料率）
	 * @return
	 */
	public String getCalculateitem() {
		return calculateitem;
	}
	/**
	 * 計算したいもの（①月額リース料、②物件価格、③リース料率）
	 * @param calculateitem
	 */
	public void setCalculateitem(String calculateitem) {
		this.calculateitem = calculateitem;
	}
	/**
	 * 月額
	 * @return
	 */
	public String getMonthleaseamt() {
		return monthleaseamt;
	}
	/**
	 * 月額
	 * @param monthleaseamt
	 */
	public void setMonthleaseamt(String monthleaseamt) {
		this.monthleaseamt = monthleaseamt;
	}
	/**
	 * 物件価格
	 * @return
	 */
	public String getPropertyprice() {
		return propertyprice;
	}
	/**
	 * 物件価格
	 * @param propertyprice
	 */
	public void setPropertyprice(String propertyprice) {
		this.propertyprice = propertyprice;
	}
	/**
	 * 料率
	 * @return
	 */
	public String getLeaserate() {
		return leaserate;
	}
	/**
	 * 料率
	 * @param leaserate
	 */
	public void setLeaserate(String leaserate) {
		this.leaserate = leaserate;
	}
	/**
	 * 期間
	 * @return
	 */
	public String getLeasetimes() {
		return leasetimes;
	}
	/**
	 * 期間
	 * @param leasetimes
	 */
	public void setLeasetimes(String leasetimes) {
		this.leasetimes = leasetimes;
	}

	
}
