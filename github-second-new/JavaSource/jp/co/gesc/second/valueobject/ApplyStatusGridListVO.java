package jp.co.gesc.second.valueobject;

import java.io.Serializable;

import jp.co.gesc.base.util.StringUtil;
import jp.co.gesc.base.valueobject.BaseCTSVO;

/**
*
* File Name: ApplyStatusGridList.java (申込案件ステータス)
*
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2013/11/20		   CuiHao		  新規作成
**/
public class ApplyStatusGridListVO extends BaseCTSVO implements Serializable {

	/**
	 * ストアコード
	 */
	private String storeid;
	
	/**
	 * 番号
	 */
	private String no;

	/**
	 * 申込ステータス
	 */
	private String  knjhantei;

	/**
	 * 件数
	 */
	private String  ankmousikomicnt;
	
	/**
	 * 可決 件数
	 */
	private String  CNT_AGREE;
	/**
	 * 審査中件数
	 */
	private String  CNT_INVEST; 
	/**
	 * 再申込依頼件数
	 */
	private String  CNT_APL_AGAIN; 
	/**
	 * 契約確認中件数
	 */
	private String  CNT_CONFIRMING; 
	/**
	 * 契約確認済件数
	 */
	private String  CNT_CONFIRMED;
	
	/**
	 * @return storeid
	 */
	public String getStoreid() {
		return storeid;
	}

	/**
	 * @param storeid 設定する storeid
	 */
	public void setStoreid(String storeid) {
		this.storeid = storeid;
	}

	/**
	 * @return ankmousikomicnt
	 */
	public String getAnkmousikomicnt() {
		return ankmousikomicnt;
	}
	
	/**
	 * @param ankmousikomicnt 設定する ankmousikomicnt
	 */
	public void setAnkmousikomicnt(String ankmousikomicnt) {
		this.ankmousikomicnt = ankmousikomicnt;
	}

	/**
	 * @return cNT_AGREE
	 */
	public String getCNT_AGREE() {
		return CNT_AGREE;
	}

	/**
	 * @param cnt_agree 設定する cNT_AGREE
	 */
	public void setCNT_AGREE(String cnt_agree) {
		CNT_AGREE = cnt_agree;
	}

	/**
	 * @return cNT_APL_AGAIN
	 */
	public String getCNT_APL_AGAIN() {
		return CNT_APL_AGAIN;
	}

	/**
	 * @param cnt_apl_again 設定する cNT_APL_AGAIN
	 */
	public void setCNT_APL_AGAIN(String cnt_apl_again) {
		CNT_APL_AGAIN = cnt_apl_again;
	}

	/**
	 * @return cNT_CONFIRMED
	 */
	public String getCNT_CONFIRMED() {
		return CNT_CONFIRMED;
	}

	/**
	 * @param cnt_confirmed 設定する cNT_CONFIRMED
	 */
	public void setCNT_CONFIRMED(String cnt_confirmed) {
		CNT_CONFIRMED = cnt_confirmed;
	}

	/**
	 * @return cNT_CONFIRMING
	 */
	public String getCNT_CONFIRMING() {
		return CNT_CONFIRMING;
	}

	/**
	 * @param cnt_confirming 設定する cNT_CONFIRMING
	 */
	public void setCNT_CONFIRMING(String cnt_confirming) {
		CNT_CONFIRMING = cnt_confirming;
	}

	/**
	 * @return cNT_INVEST
	 */
	public String getCNT_INVEST() {
		return CNT_INVEST;
	}

	/**
	 * @param cnt_invest 設定する cNT_INVEST
	 */
	public void setCNT_INVEST(String cnt_invest) {
		CNT_INVEST = cnt_invest;
	}

	/**
	 * @return knjhantei
	 */
	public String getKnjhantei() {
		return knjhantei;
	}

	/**
	 * @param knjhantei 設定する knjhantei
	 */
	public void setKnjhantei(String knjhantei) {
		this.knjhantei = knjhantei;
	}

	/**
	 * @return no
	 */
	public String getNo() {
		return no;
	}

	/**
	 * @param no 設定する no
	 */
	public void setNo(String no) {
		this.no = no;
	}

}
