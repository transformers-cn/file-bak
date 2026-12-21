package jp.co.gesc.second.service.impl;

import java.util.List;

import jp.co.gesc.base.service.impl.BaseBusinessServiceImpl;
import jp.co.gesc.second.dao.C005Dao;
import jp.co.gesc.second.service.C005Service;
import jp.co.gesc.second.valueobject.C005VO;

/**
*
* File Name: C005Dao.java (アカウント情報確認画面用)
* 
* -----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2018/05/25		  ShanYi		新規作成（社内SECONDへSAMの項目表示の件）
*
************************************************************/
public class C005ServiceImpl extends BaseBusinessServiceImpl implements C005Service {

	private C005Dao c005dao;

	
	public C005Dao getC005dao() {
		return c005dao;
	}

	public void setC005dao(C005Dao c005dao) {
		this.c005dao = c005dao;
	}

	@Override
	public List getSerachAccountInfoList(C005VO c005vo) {
		return c005dao.getSerachAccountInfoList(c005vo);
	}

}