package jp.co.gesc.second.service.impl;

import java.util.List;

import jp.co.gesc.base.service.impl.BaseBusinessServiceImpl;
import jp.co.gesc.second.dao.A007Dao;
import jp.co.gesc.second.service.A007Service;
import jp.co.gesc.second.valueobject.A007VO;

/**
*
* File Name: A007ServiceImpl.java (申込内容一覧照会)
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
*	2.0		2010/06/22		HUDONG				ITO対応（WEBサービス－実装UNT003）
**/

public class A007ServiceImpl extends BaseBusinessServiceImpl implements A007Service {
	
	private A007Dao sedA007dao;

	
	public A007Dao getSedA007dao() {
		return sedA007dao;
	}

	public void setSedA007dao(A007Dao sedA007dao) {
		this.sedA007dao = sedA007dao;
	}

	/**
	 *  状態の処理
	 */
	public String getKnjStatusName(A007VO sedA007VO) {
		
		String knjStatusName = sedA007dao.getKnjStatusName(sedA007VO);
		
		return knjStatusName;
		
	}
	
	/**
	 * セットメセッジ
	 */ 
	public void setMessage(String err) {
		
		addBusinessMessage(err);

	}
	
	/**
	 * セットメセッジ
	 */ 	
	public void setMessage(String messageID, String replaceValue[]) {
		addBusinessMessage(messageID, replaceValue);
	}
}
