package jp.co.gesc.second.service;

import java.util.List;

import jp.co.gesc.second.valueobject.A037VO;

/**
*
* File Name: A037Service.java 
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
public interface A037Service {
	/**
	 * IPチェツクログ
	 */
	public void exeInsertCheckLog(List<A037VO> list);
	
	/**
	 * IPチェツク
	 */
	public boolean ipCheck(String ipStr);
	
	/**
	 * SEQ取得
	 */
	public String getSeqNum();
}
