package jp.co.gesc.second.valueobject;

import java.io.Serializable;
/**
* File Name: MeisaiSummaryVO.java (PDF明細出力集計用)
*　　　　 
* Created: 2008/08/10
* Original Author: Will(DHC)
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
*	1.0		2008/08/10		Will		新規作成
**/
public class MeisaiSummaryVO implements Serializable {
	

    /** 集計情報キー */  	
	// EDIT BY JiangYun 債権外コードを外して、直接にDBの債権外名を使う 20100408 START  
	private String     summaryKey ;
	// EDIT BY JiangYun 債権外コードを外して、直接にDBの債権外名を使う 20100408 END  
    /** 集計情報名 */       
	private String  summaryName ;
	
    /** 合計金額 */         
	private long    goukeiKingaku ;
	
    /** 内訳 */             
	private long    uchiwake ;
	
    /** 消費税額 */         
	private long    shouhiZei ;
	
    /** 消費税加算有無 */	
	private boolean shouhiZeiKasan ;

    /** 明細名出力フラグ */ 
	private boolean titlePrint = false ;

	/**
	 * @return the goukeiKingaku
	 */
	public long getGoukeiKingaku() {
		return goukeiKingaku;
	}

	/**
	 * @param goukeiKingaku the goukeiKingaku to set
	 */
	public void setGoukeiKingaku(long goukeiKingaku) {
		this.goukeiKingaku = goukeiKingaku;
	}

	/**
	 * @return the shouhiZei
	 */
	public long getShouhiZei() {
		return shouhiZei;
	}

	/**
	 * @param shouhiZei the shouhiZei to set
	 */
	public void setShouhiZei(long shouhiZei) {
		this.shouhiZei = shouhiZei;
	}

	/**
	 * @return the shouhiZeiKasan
	 */
	public boolean isShouhiZeiKasan() {
		return shouhiZeiKasan;
	}

	/**
	 * @param shouhiZeiKasan the shouhiZeiKasan to set
	 */
	public void setShouhiZeiKasan(boolean shouhiZeiKasan) {
		this.shouhiZeiKasan = shouhiZeiKasan;
	}

	/**
	 * @return the summaryKey
	 */
	// EDIT BY JiangYun 債権外コードを外して、直接にDBの債権外名を使う 20100408 START 
	public String getSummaryKey() {
	// EDIT BY JiangYun 債権外コードを外して、直接にDBの債権外名を使う 20100408 END 
		return summaryKey;
	}

	/**
	 * @param summaryKey the summaryKey to set
	 */
	// EDIT BY JiangYun 債権外コードを外して、直接にDBの債権外名を使う 20100408 START
	public void setSummaryKey(String summaryKey) {
	// EDIT BY JiangYun 債権外コードを外して、直接にDBの債権外名を使う 20100408 START
		this.summaryKey = summaryKey;
	}

	/**
	 * @return the summaryName
	 */
	public String getSummaryName() {
		return summaryName;
	}

	/**
	 * @param summaryName the summaryName to set
	 */
	public void setSummaryName(String summaryName) {
		this.summaryName = summaryName;
	}

	/**
	 * @return the titlePrint
	 */
	public boolean isTitlePrint() {
		return titlePrint;
	}

	/**
	 * @param titlePrint the titlePrint to set
	 */
	public void setTitlePrint(boolean titlePrint) {
		this.titlePrint = titlePrint;
	}

	/**
	 * @return the uchiwake
	 */
	public long getUchiwake() {
		return uchiwake;
	}

	/**
	 * @param uchiwake the uchiwake to set
	 */
	public void setUchiwake(long uchiwake) {
		this.uchiwake = uchiwake;
	}


}