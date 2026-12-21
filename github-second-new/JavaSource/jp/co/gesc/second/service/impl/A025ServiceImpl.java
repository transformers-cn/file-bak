package jp.co.gesc.second.service.impl;

import jp.co.gesc.base.service.impl.BaseBusinessServiceImpl;
import jp.co.gesc.second.dao.A025Dao;
import jp.co.gesc.second.service.A025Service;
import jp.co.gesc.second.valueobject.A025VO;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

/**
*
* File Name: A025ServiceImpl.java (お問い合わせ窓口)
*　　　　 
* Created: 2008/7/15
* Original Author: WangJiaQiang(DHC)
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
*	1.0		2008/7/15		WangJiaQiang		新規作成
**/

public class A025ServiceImpl extends BaseBusinessServiceImpl implements A025Service {
	

	/** Log4jの定義 */
	private final Log logger = LogFactory.getLog(getClass());
	
	private A025Dao sedA025dao;
	
	public A025Dao getSedA025dao() {
		return sedA025dao;
	}

	public void setSedA025dao(A025Dao sedA025dao) {
		this.sedA025dao = sedA025dao;
	}

	/**
	 * 問い合せ窓口テーブルに挿入処理
	 */
	public void insertA025(A025VO sedA025VO) {
		
		sedA025dao.insertA025(sedA025VO);
		
	}
	
	/**
	 * セットメセッジ
	 */ 
	public void setMessage(String err) {
		
		addBusinessMessage(err);

	}
	
}