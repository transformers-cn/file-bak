package jp.co.gesc.second.dao;

import java.util.List;

import jp.co.gesc.second.valueobject.A037VO;

/**
*
* File Name: A037Dao.java 
*　　　　 
* Created: 2016/09/06
* Original Author: YinDedong
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2016/09/06		YinDedong		FX注文書対応_IPチェツク新規作成
**/
public interface A037Dao {
	
	/**
	 * IPチェツクログ追加
	 */
	public void insertUn1m059(List<A037VO> list);
	
	/**
	 * Un1m058の情報を取得する
	 */
	public String getUn1m058(String ipStr);
	
	/**
	 * SEQ取得
	 */
	public String getIpCheckLogId();
	
}
