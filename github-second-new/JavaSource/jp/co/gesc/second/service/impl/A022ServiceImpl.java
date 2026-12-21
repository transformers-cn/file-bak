package jp.co.gesc.second.service.impl;

import java.util.ArrayList;
import java.util.List;

import jp.co.gesc.base.service.impl.BaseBusinessServiceImpl;
import jp.co.gesc.base.valueobject.CTSVO;
import jp.co.gesc.second.dao.A022Dao;
import jp.co.gesc.second.service.A022Service;
import jp.co.gesc.second.valueobject.A022VO;

/**
* Classification: GE Confidential
* File Name: A022ServiceImpl.java (部署変更サービス実装)
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2017/01/17	      ShanYi		新規作成
**/
public class A022ServiceImpl extends BaseBusinessServiceImpl implements A022Service {

	private A022Dao a022dao;

	public A022Dao getA022dao() {
		return a022dao;
	}
	public void setA022dao(A022Dao a022dao) {
		this.a022dao = a022dao;
	}
	
	@Override
	public String getKnjjiGyosyonamnByStoreCd(A022VO a022vo) {
		return a022dao.getKnjjiGyosyonamnByStoreCd(a022vo);
	}
	
	/**
	 *getCTSCommonTable()メソッドをコールして、取ったCollectionを配列に変換する。
	 *
	 *@param collectionID 共通マスタの区分ID
	 */
	private CTSVO[] getALLElements(ArrayList list, String collectionID) {
		CTSVO[] element = new CTSVO[list.size()+1];
		element[0] = new CTSVO();
		element[0].setElementID("");
		element[0].setElementName("");
		for (int i=1; i<list.size()+1; i++) {
			element[i] = (CTSVO)list.get(i-1);
		}
		return element;
	}


	@Override
	public CTSVO[] getBusyoCollectionSelect(A022VO a022vo) {
		ArrayList ret = (ArrayList)a022dao.getBusyoCollectionSelect(a022vo);
		CTSVO[] arryBusyoName = getALLElements(ret,"");
		return arryBusyoName;
	}

	@Override
	public String getAnkUserAESPwdByUserId(A022VO a022vo) {
		return a022dao.getAnkUserAESPwdByUserId(a022vo);
	}
	
	@Override
	public void insertCopyUserid(A022VO a022vo) {
		a022dao.insertCopyUserid(a022vo);
	}
	
	@Override
	public List getUserIdByNewStoreCd(A022VO a022vo) {
		return a022dao.getUserIdByNewStoreCd(a022vo);
	}
	
	@Override
	public void insertBusyoChangeLog(A022VO a022vo) {
		a022dao.insertBusyoChangeLog(a022vo);
	}
}
