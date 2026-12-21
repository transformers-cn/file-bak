package jp.co.gesc.second.service.impl;

import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import jp.co.gesc.second.dao.A010Dao;
import jp.co.gesc.second.dao.A011Dao;
import jp.co.gesc.second.service.A011Service;
import jp.co.gesc.second.valueobject.A011VO;
/**
*
* File Name: A011ServiceImpl.java (支払予定実績照会(決済口座変更)サービス実装)
*　　　　 
* Created: 2008/7/31
* Original Author: HeHaiQuan(DHC)
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date: 2009/02/24 07:46:18 $
* Last Modify $Modtime: $
* $Workfile: $
* $Revision: 1.1 $
* $Author: dhconadmin $
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2008/7/31		HeHaiQuan		新規作成
**/
public class A011ServiceImpl implements A011Service{
	/** Log4jの定義 */
	private final Log logger = LogFactory.getLog(getClass());
	/** 支払予定実績照会(決済口座変更)Dao */
	private A011Dao a011dao;
	
	public A011Dao getA011dao() {
		return a011dao;
	}

	public void setA011dao(A011Dao a011dao) {
		this.a011dao = a011dao;
	}

	public List getShiharaiHenkouList(A011VO a011vo) {
		
		return a011dao.getShiharaiHenkouList(a011vo);
	}

	public List getShiharaiHenkouList2(A011VO a011vo) {
		return a011dao.getShiharaiHenkouList2(a011vo);
	}

}
