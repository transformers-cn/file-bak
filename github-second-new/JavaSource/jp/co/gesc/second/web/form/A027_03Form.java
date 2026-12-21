//Classification: GE Confidential
package jp.co.gesc.second.web.form;

import java.util.ArrayList;
import java.util.List;

import jp.co.gesc.base.web.form.BaseSearchActionForm;
import jp.co.gesc.second.valueobject.A007VO;
import jp.co.gesc.second.valueobject.A027VO01;

/**
*
* File Name: A027_03Form.java (審査申込/電話申込(企業情報入力)申込履歴引用フォーム)
*　　　　 
* Created: 2012/9/25
* Original Author: Jiangmq(DHC)
*
* Classification: GE Confidential
* 
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2012/9/25		Jiangmq		新規作成
**/
public class A027_03Form extends BaseSearchActionForm {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/* 実体bean「a027vo01」 */
	private A027VO01 a027vo01 = new A027VO01();
	
	private A007VO sedA007VO = new A007VO();

	private List mosikomiList = new ArrayList();
	
	private String search_hojin;
	
	private String search_denwa1;
	
	private String search_denwa2;
	
	private String search_denwa3;
	
	private String maxRows;

	public String getMaxRows() {
		return maxRows;
	}

	public void setMaxRows(String maxRows) {
		this.maxRows = maxRows;
	}

	public A007VO getSedA007VO() {
		return sedA007VO;
	}

	public void setSedA007VO(A007VO sedA007VO) {
		this.sedA007VO = sedA007VO;
	}

	public A027VO01 getA027vo01() {
		return a027vo01;
	}

	public void setA027vo01(A027VO01 a027vo01) {
		this.a027vo01 = a027vo01;
	}

	public List getMosikomiList() {
		return mosikomiList;
	}

	public void setMosikomiList(List mosikomiList) {
		this.mosikomiList = mosikomiList;
	}

	public String getSearch_denwa1() {
		return search_denwa1;
	}

	public void setSearch_denwa1(String search_denwa1) {
		this.search_denwa1 = search_denwa1;
	}

	public String getSearch_denwa2() {
		return search_denwa2;
	}

	public void setSearch_denwa2(String search_denwa2) {
		this.search_denwa2 = search_denwa2;
	}

	public String getSearch_denwa3() {
		return search_denwa3;
	}

	public void setSearch_denwa3(String search_denwa3) {
		this.search_denwa3 = search_denwa3;
	}

	public String getSearch_hojin() {
		return search_hojin;
	}

	public void setSearch_hojin(String search_hojin) {
		this.search_hojin = search_hojin;
	}
	
	
}
