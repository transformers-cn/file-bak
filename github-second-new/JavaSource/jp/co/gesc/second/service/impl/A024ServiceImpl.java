package jp.co.gesc.second.service.impl;
import java.util.List;
import jp.co.gesc.base.constant.MessageConstant;
import jp.co.gesc.base.service.impl.BaseBusinessServiceImpl;
import jp.co.gesc.second.dao.A024Dao;
import jp.co.gesc.second.service.A024Service;
import jp.co.gesc.second.valueobject.A014VO;
import jp.co.gesc.second.valueobject.A024VO;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

/**
* Classification: GE Confidential
* File Name: A024ServiceImpl.java (メールアドレス変更サービス実装)
*　　　　 
* Created: 2008/7/18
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
*	1.0		2008/7/18		Sun Yao		新規作成
**/
public class A024ServiceImpl extends BaseBusinessServiceImpl implements A024Service {

	/** Log4jの定義 */
	private final Log logger = LogFactory.getLog(getClass());
	
	private A024Dao a024dao;
	
	//担当者情報照会 
	public List getSerachList(A024VO a024vo) {
		
		return a024dao.getSerachList(a024vo);
	}
	
	//メールアドレス変更
	public int update(A024VO a024vo) {
		
		return a024dao.update(a024vo);
	}
	public A024Dao getA024dao() {
		return a024dao;
	}
	public void setA024dao(A024Dao a024dao) {
		this.a024dao = a024dao;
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