package jp.co.gesc.second.web.form;

import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.apache.struts.action.ActionMapping;

import jp.co.gesc.base.web.form.BaseSearchActionForm;
import jp.co.gesc.second.valueobject.C002VO;

/**
*
* File Name: C004Form.java (ストアコード検索画面用フォーム)
*　　　　 
* Created: 2009/10/09
* Original Author:CHENXF(DHC)
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date: 
* Last Modify $Modtime: 
* $Workfile:
* $Revision:
* $Author:
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*
* 1.0        2009/10/09  	   CHENXF(DHC)　   新規作成
*
************************************************************/
public class C004Form extends BaseSearchActionForm {
	
	private C002VO c002VO = new C002VO();
	
	/** ストアコード*/
	private String ankStrcd;
	
	/** 本店コード*/
	private String ankHontencd;

	/** ストア名*/
	private String knjStrnam;
	
	/** 電話番号*/
	private String ankTelno;
	
	/** ソース順 */
	private String sort;
	
	/** 最大検索件数 */
	private String maxItems;	

	/** 最大検索件数 */
	private String maxRows;

	/** 照会結果 */
	private List rsList;
	
	/**
	 * フォーム初期化関数
	 */	
	public void init() {
		
	}
	
	public void reset(ActionMapping mapping,HttpServletRequest request) {		
		super.reset(mapping, request);
	}
	
	/**
	 * @param ankStrcd 設定する ankStrcd
	 */
	public void setAnkStrcd(String ankStrcd) {
		this.ankStrcd = ankStrcd;
	}

	/**
	 * @return ankStrcd
	 */
	public String getAnkStrcd() {
		return ankStrcd;
	}
	
	/**
	 * @return ankHontencd
	 */
	public String getAnkHontencd() {
		return ankHontencd;
	}

	/**
	 * @param ankHontencd 設定する ankHontencd
	 */
	public void setAnkHontencd(String ankHontencd) {
		this.ankHontencd = ankHontencd;
	}

	/**
	 * @return knjStrnam
	 */
	public String getKnjStrnam() {
		return knjStrnam;
	}

	/**
	 * @param knjStrnam 設定する knjStrnam
	 */
	public void setKnjStrnam(String knjStrnam) {
		this.knjStrnam = knjStrnam;
	}

	/**
	 * @return ankTelno
	 */
	public String getAnkTelno() {
		return ankTelno;
	}

	/**
	 * @param ankTelno 設定する ankTelno
	 */
	public void setAnkTelno(String ankTelno) {
		this.ankTelno = ankTelno;
	}

	/**
	 * @return setSort
	 */
	public String getSort() {
		return sort;
	}

	/**
	 * @param setSort 設定する setSort
	 */
	public void setSort(String sort) {
		this.sort = sort;
	}
	
	/**
	 * @return rsList
	 */
	public List getRsList() {
		return rsList;
	}

	/**
	 * @param rsList 設定する rsList
	 */
	public void setRsList(List rsList) {
		this.rsList = rsList;
	}	
	/**
	 * @return maxRows
	 */
	public String getMaxRows() {
		return maxRows;
	}

	/**
	 * @param maxRows 設定する maxRows
	 */
	public void setMaxRows(String maxRows) {
		this.maxRows = maxRows;
	}
	/**
	 * @param maxItems 設定する maxItems
	 */
	public void setMaxItems(String maxItems) {
		this.maxItems = maxItems;
	}

	/**
	 * @return maxItems
	 */
	public String getMaxItems() {
		return maxItems;
	}
	/**
	 * @return c002VO
	 */
	public C002VO getC002VO() {
		return c002VO;
	}
	
	/**
	 * @param c002VO 設定する c002VO
	 */
	public void setC002VO(C002VO c002VO) {
		this.c002VO = c002VO;
	}


}

