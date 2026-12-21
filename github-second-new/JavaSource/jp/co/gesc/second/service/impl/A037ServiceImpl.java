package jp.co.gesc.second.service.impl;

import java.util.List;

import jp.co.gesc.base.service.impl.BaseBusinessServiceImpl;
import jp.co.gesc.second.dao.A037Dao;
import jp.co.gesc.second.service.A037Service;
import jp.co.gesc.second.valueobject.A037VO;

/**
*
* File Name: A037ServiceImpl.java 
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
public class A037ServiceImpl extends BaseBusinessServiceImpl implements
		A037Service {

	private A037Dao a037Dao;

	public void exeInsertCheckLog(List<A037VO> list) {
		a037Dao.insertUn1m059(list);
	}

	public boolean ipCheck(String ipStr) {
		String count = a037Dao.getUn1m058(ipStr);

		if (count.equals("0")) {
			return false;
		}
		return true;
	}

	public String getSeqNum() {

		return a037Dao.getIpCheckLogId();
	}

	/**
	 * @return the a037Dao
	 */
	public A037Dao getA037Dao() {
		return a037Dao;
	}

	/**
	 * @param a037Dao the a037Dao to set
	 */
	public void setA037Dao(A037Dao a037Dao) {
		this.a037Dao = a037Dao;
	}

}
