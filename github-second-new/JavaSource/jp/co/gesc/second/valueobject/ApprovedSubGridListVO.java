package jp.co.gesc.second.valueobject;

import java.io.Serializable;

import jp.co.gesc.base.valueobject.BaseCTSVO;

/**
*
* File Name: ApprovedSubGridListVO.java (サプ_可決申込一覧(SubGridに表示する為))
*
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2013/12/10		   CuiHao		  新規作成
**/


public class ApprovedSubGridListVO  extends BaseCTSVO implements Serializable

{
	
	/**
	 * リース料
	 */
	private String monlamt;
	/**
	 * 物件金額
	 */
	private String vendamt;
	
	/**
	 * 回数
	 */
	private String numkeicnt;
	
	/**
	 * 取組条件
	 */
	private String torikomizyouken;
	


	/***
	 * 取引種類
	 */
	private String ANKWEBTORSYU_DB;
	
	
	
	public String getMonlamt() {
		return monlamt;
	}

	public void setMonlamt(String monlamt) {
		this.monlamt = monlamt;
	}

	public String getVendamt() {
		return vendamt;
	}

	public void setVendamt(String vendamt) {
		this.vendamt = vendamt;
	}

	public String getNumkeicnt() {
		return numkeicnt;
	}

	public void setNumkeicnt(String numkeicnt) {
		this.numkeicnt = numkeicnt;
	}

	public String getTorikomizyouken() {
		return torikomizyouken;
	}

	public void setTorikomizyouken(String torikomizyouken) {
		this.torikomizyouken = torikomizyouken;
	}

	/**
	 * @return aNKWEBTORSYU_DB
	 */
	public String getANKWEBTORSYU_DB() {
		return ANKWEBTORSYU_DB;
	}

	/**
	 * @param ankwebtorsyu_db 設定する aNKWEBTORSYU_DB
	 */
	public void setANKWEBTORSYU_DB(String ankwebtorsyu_db) {
		ANKWEBTORSYU_DB = ankwebtorsyu_db;
	}
}
