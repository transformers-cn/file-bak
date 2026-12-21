package jp.co.gesc.second.service.impl;
import java.util.List;

import jp.co.gesc.base.service.impl.BaseBusinessServiceImpl;
import jp.co.gesc.second.dao.A018Dao;
import jp.co.gesc.second.service.A018Service;
import jp.co.gesc.second.valueobject.A018VO;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

/**
* Classification: GE Confidential
* File Name: A018Action.java (SECOND PLUSユーザ アカウント削除サービス実装)
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2017/02/13		  ShanYi		新規作成
**/
public class A018ServiceImpl extends BaseBusinessServiceImpl implements A018Service {

	/** Log4jの定義 */
	private final Log logger = LogFactory.getLog(getClass());
	
	private A018Dao a018dao;
	
	public A018Dao getA018dao() {
		return a018dao;
	}
	public void setA018dao(A018Dao a018dao) {
		this.a018dao = a018dao;
	}
	
	@Override
	public List getAccountByEmailOrNameList(A018VO a018vo) {
		return a018dao.getAccountByEmailOrNameList(a018vo);
	}
	
}