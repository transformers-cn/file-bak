package jp.co.gesc.second.service.impl;
import java.util.List;
import jp.co.gesc.base.constant.MessageConstant;
import jp.co.gesc.base.service.impl.BaseBusinessServiceImpl;
import jp.co.gesc.second.dao.A017Dao;
import jp.co.gesc.second.service.A017Service;
import jp.co.gesc.second.valueobject.A017VO;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

/**
* Classification: GE Confidential
* File Name: A017ServiceImpl.java (担当者追加サービス実装)
*　　　　 
* Created: 2008/7/16
* Original Author: Sun Yao(DHC)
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
*	1.0		2008/7/16		Sun Yao		新規作成
**/
public class A017ServiceImpl extends BaseBusinessServiceImpl implements A017Service {

	/** Log4jの定義 */
	private final Log logger = LogFactory.getLog(getClass());
	
	private A017Dao a017dao;
	
	//担当者照会
	public List getSerachList(A017VO a017vo) {
		
		return a017dao.getSerachList(a017vo);
	}
	public A017Dao getA017dao() {
		return a017dao;
	}
	public void setA017dao(A017Dao a017dao) {
		this.a017dao = a017dao;
	}
	
	/**
	 * セットメセッジ
	 */ 
	public void setMessage(String err) {
		
		addBusinessMessage(err);

	}
	
	
}