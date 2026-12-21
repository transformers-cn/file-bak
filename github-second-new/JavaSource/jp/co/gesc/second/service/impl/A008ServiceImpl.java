package jp.co.gesc.second.service.impl;

import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import jp.co.gesc.base.service.impl.BaseBusinessServiceImpl;
import jp.co.gesc.second.dao.A008Dao;
import jp.co.gesc.second.service.A008Service;
import jp.co.gesc.second.valueobject.A008VO;
/**
*
* File Name: A008ServiceImpl.java (支払予定実績照会(支払日別)サービス実装)
*　　　　 
* Created: 2008/7/15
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
*	1.0		2008/7/15		HeHaiQuan		新規作成
**/
public class A008ServiceImpl extends BaseBusinessServiceImpl implements
		A008Service {
	/** Log4jの定義 */
	private final Log logger = LogFactory.getLog(getClass());
	private A008Dao a008dao;
	/**
	 * <p>検索条件により、一覧検索</p>
	 * 
	 * @param a008vo
	 * @return List
	 */
	public List getShiharaiList(A008VO a008vo) {
		
		return a008dao.getShiharaiList(a008vo);
	}
	
	/**
	 * <p>入金日により、一覧検索</p>
	 * 
	 * @param a008vo
	 * @return List
	 */
	public List getAnkShihaymdList(A008VO a008vo) {
		return a008dao.getAnkShihaymdList(a008vo);
		
	}
	public A008Dao getA008dao() {
		return a008dao;
	}
	public void setA008dao(A008Dao a008dao) {
		this.a008dao = a008dao;
	}

}
