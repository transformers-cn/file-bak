package jp.co.gesc.second.service.impl;

import java.util.List;

import jp.co.gesc.base.service.impl.BaseBusinessServiceImpl;
import jp.co.gesc.second.dao.A036Dao;
import jp.co.gesc.second.service.A036Service;
import jp.co.gesc.second.valueobject.A036VO;

/**
*
* File Name: A036ServiceImpl.java (SC一覧画面)
*　　　　 
* Created: 2016/09/26
* Original Author: YinDedong
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2016/09/26		YinDedong	FX注文書対応新規作成
**/

public class A036ServiceImpl extends BaseBusinessServiceImpl implements A036Service {
	
	private A036Dao sedA036dao;

	public List<A036VO> getFxStoreOrder(A036VO sedA036VO) {
		return sedA036dao.getFxStoreOrder(sedA036VO);
	}

	public int updateOrderctrl(A036VO sedA036VO) {
		return sedA036dao.updateOrderctrl(sedA036VO);
	}

	/**
	 * セットメセッジ
	 */ 
	public void setMessage(String err) {
		
		addBusinessMessage(err);

	}
	
	/**
	 * @return the sedA036dao
	 */
	public A036Dao getSedA036dao() {
		return sedA036dao;
	}


	/**
	 * @param sedA036dao the sedA036dao to set
	 */
	public void setSedA036dao(A036Dao sedA036dao) {
		this.sedA036dao = sedA036dao;
	}

	
}
