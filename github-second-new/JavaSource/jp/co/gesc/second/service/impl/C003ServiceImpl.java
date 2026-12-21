package jp.co.gesc.second.service.impl;

import java.util.List;

import jp.co.gesc.base.service.impl.BaseBusinessServiceImpl;
import jp.co.gesc.second.dao.C003Dao;
import jp.co.gesc.second.service.C003Service;
import jp.co.gesc.second.valueobject.A002VO;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

/**
*
* File Name: C003ServiceImpl.java (ストア選択)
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
public class C003ServiceImpl extends BaseBusinessServiceImpl implements C003Service {
	
	/** Log4jの定義 */
	private final Log logger = LogFactory.getLog(getClass());
	
	private C003Dao sedC003Dao;

	public C003Dao getSedC003Dao() {
		return sedC003Dao;
	}



	public void setSedC003Dao(C003Dao sedC003Dao) {
		this.sedC003Dao = sedC003Dao;
	}

	/**
	 * ストアの情報を取得する
	 */
	public A002VO getSerachStoreVO(A002VO sedA002VO) {
		
		sedA002VO = sedC003Dao.getSerachStoreVO(sedA002VO);
		
		return sedA002VO;
		
	}

	/**
	 * ストアの情報を取得する
	 */
	public List getSerachList(A002VO sedA002VO) {
		
		List list = sedC003Dao.getSerachList(sedA002VO);
		
		return list;
	}

	// 20180326 add by ShanYi for SECOND階層管理の件 Start
	/**
	 * 管轄中ストア数を取得する。
	 */
	@Override
	public String getCountKankatuStore(A002VO sedA002VO) {
		return sedC003Dao.getCountKankatuStore(sedA002VO);
	}
	
	/**
	 * 管轄中ストアのリストを取得する
	 */
	@Override
	public List getSerachListFromUn1m062(A002VO sedA002VO) {
		return sedC003Dao.getSerachListFromUn1m062(sedA002VO);
	}
	// 20180326 add by ShanYi for SECOND階層管理の件 End
	
}
