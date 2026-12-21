package jp.co.gesc.second.service.impl;

import java.util.List;

import jp.co.gesc.second.dao.A010Dao;
import jp.co.gesc.second.service.A010Service;
import jp.co.gesc.second.valueobject.A010VO;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
/**
*
* File Name: A010ServiceImpl.java (支払予定実績照会(明細)サービス実装)
*　　　　 
* Created: 2008/7/28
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
*	1.0		2008/7/28		HeHaiQuan		新規作成
**/
public class A010ServiceImpl implements A010Service{
	/** Log4jの定義 */
	private final Log logger = LogFactory.getLog(getClass());
	
	/** 支払予定実績照会(明細)Dao */
	private A010Dao a010dao;
	
	public A010Dao getA010dao() {
		return a010dao;
	}
	public void setA010dao(A010Dao a010dao) {
		this.a010dao = a010dao;
	}
	public List getShiharaiMeisaiList(A010VO a010vo) {
		return a010dao.getShiharaiMeisaiList(a010vo);
	}
	public List getShiharaiMeisaiList2(A010VO a010vo) {
		return a010dao.getShiharaiMeisaiList2(a010vo);
	}
}
