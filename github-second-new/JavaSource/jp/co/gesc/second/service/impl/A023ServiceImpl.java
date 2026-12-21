package jp.co.gesc.second.service.impl;
import java.util.List;
import jp.co.gesc.base.constant.MessageConstant;
import jp.co.gesc.base.constant.SystemConstant;
import jp.co.gesc.base.service.impl.BaseBusinessServiceImpl;
import jp.co.gesc.second.dao.A023Dao;
import jp.co.gesc.second.service.A023Service;
import jp.co.gesc.second.valueobject.A023VO;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

/**
* Classification: GE Confidential
* File Name: A023ServiceImpl.java (パスワード変更サービス実装)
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
*	2.0		2013/05/15		SunJiaYang	ユーザＩＤ,PASSを忘れた場合にメール通知
*	3.0		2015/05/22		Jiangmq		Second+ ユーザーIDより、パスワード取得
**/
public class A023ServiceImpl extends BaseBusinessServiceImpl implements A023Service {

	/** Log4jの定義 */
	private final Log logger = LogFactory.getLog(getClass());
	
	private A023Dao a023dao;

	//担当者照会
	public List getSerachList(A023VO a023vo) {
		
		return a023dao.getSerachList(a023vo);
	}
	
	//パスワード変更
	public int update(A023VO a023vo) {
		
		return a023dao.update(a023vo);
	}
	
	public List getSerachListA(A023VO a023vo) {
		
		return a023dao.getSerachListA(a023vo);
	}
	
	public A023Dao getA023dao() {
		return a023dao;
	}
	public void setA023dao(A023Dao a023dao) {
		this.a023dao = a023dao;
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
	
	//ADD BY SUNJIAYANG FOR ユーザＩＤ,PASSを忘れた場合にメール通知 START
	/**
	 * エラーメッセージ
	 */ 
	public void setErrorMessage(String ErrorFlag){
		//	新パスワードは旧パスワードと同じ場合
		if(MessageConstant.ERR035.equals(ErrorFlag)){
			addBusinessMessage(MessageConstant.ERR035, SystemConstant.Error_NewPassword);
		}
		// 旧パスワードの内容が正しくありません場合
		if(MessageConstant.ERR047.equals(ErrorFlag)){
			addBusinessMessage(MessageConstant.ERR047, SystemConstant.Error_OldPassword);
		}
		// 新パスワードは以前設定したパスワードと同じ場合
		if(MessageConstant.ERR003.equals(ErrorFlag)){
			addBusinessMessage(MessageConstant.ERR003, SystemConstant.Error_NewPassword);
		}
	}
	//ADD BY SUNJIAYANG FOR ユーザＩＤ,PASSを忘れた場合にメール通知 END

	// Add 2015/05/22 by Jiangmq for Second+ ユーザーIDより、パスワード取得 Start
	public String getInitPwdByUserId(String userId) throws Exception {
		if (userId == null || userId.length() != 9) {
			throw new Exception("userIdの値が違いです！");
		}
		
		String initPwdKey = a023dao.getInitPwdKeyByUserId(userId);
		if (initPwdKey == null) {
			initPwdKey = "";
		}
		
		String storeCd = userId.substring(0, 6);
		String initKey = "";
		if (!"".equals(initPwdKey) && initPwdKey.length() >= 6) {
			initKey = initPwdKey.substring(0, initPwdKey.length() - 6);
		}
		String randomNum = String.valueOf((int) ((Math.random()*9+1)*100000));
		
		A023VO a023vo = new A023VO();
		a023vo.setUserId(userId);
		a023vo.setAnkInitPwdKey(initKey + randomNum);
		a023dao.updateInitPwdKeyByUserId(a023vo);
		
		return storeCd + initKey + randomNum;
	}
	// Add 2015/05/22 by Jiangmq for Second+ ユーザーIDより、パスワード取得 End
}