package jp.co.gesc.second.service.impl;
import java.io.UnsupportedEncodingException;
import java.util.List;

import jp.co.gesc.base.constant.SystemConstant;
import jp.co.gesc.base.service.impl.BaseBusinessServiceImpl;
import jp.co.gesc.base.util.PwdUtil;
import jp.co.gesc.base.util.StringUtil;
import jp.co.gesc.second.dao.A016Dao;
import jp.co.gesc.second.service.A016Service;
import jp.co.gesc.second.valueobject.A016VO;
import jp.co.gesc.second.valueobject.C002VO;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

/**
* Classification: GE Confidential
* File Name: A016ServiceImpl.java (担当者変更詳細サービス実装)
*　　　　 
* Created: 2008/7/14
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
*	1.0		2008/7/814		Sun Yao		新規作成
*	2.0		2011/08/02		HUDONG		SBK[0008200016]SECOND 　パスワードセキュリティー指摘事項対応
*	3.0	    2015/05/07		Ritouha		Second+
**/
public class A016ServiceImpl extends BaseBusinessServiceImpl implements A016Service {

	/** Log4jの定義 */
	private final Log logger = LogFactory.getLog(getClass());
	
	private A016Dao a016dao;
	
	//担当者照会
	public List getSerachList(A016VO a016vo) {
		
		return a016dao.getSerachList(a016vo);
	}
	
	//担当者変更
	public int update(A016VO a016vo) {
		return a016dao.update(a016vo);
	}

	//パスワード初期化
	public int initialPwd(A016VO a016vo) {
		// ADD BY HUDONG FOR SBK[0008200016] START
		// パスワード履歴情報を取得する。
		a016vo = a016dao.getPWDHistories(a016vo);
		
		boolean haveNull = false;
		
		A016VO[] arr_pwdHisInfo = new A016VO[10];

		// パスワード履歴と履歴の設定日付を配列に格納
		arr_pwdHisInfo[0] = new A016VO(a016vo.getAnkpwdhistory1(),a016vo.getAnkpwdhissetdate1());
		arr_pwdHisInfo[1] = new A016VO(a016vo.getAnkpwdhistory2(),a016vo.getAnkpwdhissetdate2());
		arr_pwdHisInfo[2] = new A016VO(a016vo.getAnkpwdhistory3(),a016vo.getAnkpwdhissetdate3());
		arr_pwdHisInfo[3] = new A016VO(a016vo.getAnkpwdhistory4(),a016vo.getAnkpwdhissetdate4());
		arr_pwdHisInfo[4] = new A016VO(a016vo.getAnkpwdhistory5(),a016vo.getAnkpwdhissetdate5());
		arr_pwdHisInfo[5] = new A016VO(a016vo.getAnkpwdhistory6(),a016vo.getAnkpwdhissetdate6());
		arr_pwdHisInfo[6] = new A016VO(a016vo.getAnkpwdhistory7(),a016vo.getAnkpwdhissetdate7());
		arr_pwdHisInfo[7] = new A016VO(a016vo.getAnkpwdhistory8(),a016vo.getAnkpwdhissetdate8());
		arr_pwdHisInfo[8] = new A016VO(a016vo.getAnkpwdhistory9(),a016vo.getAnkpwdhissetdate9());
		arr_pwdHisInfo[9] = new A016VO(a016vo.getAnkpwdhistory10(),a016vo.getAnkpwdhissetdate10());
		
		// パスワード履歴にヌルが存在したら、パスワードを該当履歴に格納
		for (int i = 0; i < arr_pwdHisInfo.length; i++) {
			if (StringUtil.isBlank(arr_pwdHisInfo[i].getAnkpwdhis())) {
				arr_pwdHisInfo[i].setAnkpwdhis(a016vo.getAnkuserPwd());
				arr_pwdHisInfo[i].setAnkpwdhissetdate(a016vo.getAnkPwdSetDate());
				haveNull = true;
				break;
			}
		}
		
		// パスワード履歴にヌルが存在しなかったら、履歴を配列の頭に移動し、旧パスワードを履歴10に格納する。
		if (!haveNull) {			
			arr_pwdHisInfo[0] = new A016VO(arr_pwdHisInfo[1]);
			arr_pwdHisInfo[1] = new A016VO(arr_pwdHisInfo[2]);
			arr_pwdHisInfo[2] = new A016VO(arr_pwdHisInfo[3]);
			arr_pwdHisInfo[3] = new A016VO(arr_pwdHisInfo[4]);
			arr_pwdHisInfo[4] = new A016VO(arr_pwdHisInfo[5]);
			arr_pwdHisInfo[5] = new A016VO(arr_pwdHisInfo[6]);
			arr_pwdHisInfo[6] = new A016VO(arr_pwdHisInfo[7]);
			arr_pwdHisInfo[7] = new A016VO(arr_pwdHisInfo[8]);
			arr_pwdHisInfo[8] = new A016VO(arr_pwdHisInfo[9]);
			arr_pwdHisInfo[9] = new A016VO(a016vo.getAnkuserPwd(),a016vo.getAnkPwdSetDate());
		}
		
		// 配列の値で、パスワード履歴を更新
		a016vo.setAnkpwdhistory1(arr_pwdHisInfo[0].getAnkpwdhis());
		a016vo.setAnkpwdhissetdate1(arr_pwdHisInfo[0].getAnkpwdhissetdate());
		
		a016vo.setAnkpwdhistory2(arr_pwdHisInfo[1].getAnkpwdhis());
		a016vo.setAnkpwdhissetdate2(arr_pwdHisInfo[1].getAnkpwdhissetdate());
		
		a016vo.setAnkpwdhistory3(arr_pwdHisInfo[2].getAnkpwdhis());
		a016vo.setAnkpwdhissetdate3(arr_pwdHisInfo[2].getAnkpwdhissetdate());
		
		a016vo.setAnkpwdhistory4(arr_pwdHisInfo[3].getAnkpwdhis());
		a016vo.setAnkpwdhissetdate4(arr_pwdHisInfo[3].getAnkpwdhissetdate());
		
		a016vo.setAnkpwdhistory5(arr_pwdHisInfo[4].getAnkpwdhis());
		a016vo.setAnkpwdhissetdate5(arr_pwdHisInfo[4].getAnkpwdhissetdate());
		
		a016vo.setAnkpwdhistory6(arr_pwdHisInfo[5].getAnkpwdhis());
		a016vo.setAnkpwdhissetdate6(arr_pwdHisInfo[5].getAnkpwdhissetdate());
		
		a016vo.setAnkpwdhistory7(arr_pwdHisInfo[6].getAnkpwdhis());
		a016vo.setAnkpwdhissetdate7(arr_pwdHisInfo[6].getAnkpwdhissetdate());
		
		a016vo.setAnkpwdhistory8(arr_pwdHisInfo[7].getAnkpwdhis());
		a016vo.setAnkpwdhissetdate8(arr_pwdHisInfo[7].getAnkpwdhissetdate());
		
		a016vo.setAnkpwdhistory9(arr_pwdHisInfo[8].getAnkpwdhis());
		a016vo.setAnkpwdhissetdate9(arr_pwdHisInfo[8].getAnkpwdhissetdate());
		
		a016vo.setAnkpwdhistory10(arr_pwdHisInfo[9].getAnkpwdhis());
		a016vo.setAnkpwdhissetdate10(arr_pwdHisInfo[9].getAnkpwdhissetdate());
		
		// ADD BY HUDONG FOR SBK[0008200016] END
		// add 2015/05/22 By Jiangmq for second+ パスワード初期化 Start
		String mailPwd = "";
		// Add By Zhang jingnan for パスワードをユーザー情報DBに保存する 2016/07/29 Start
		String ankUserAESPwd = "";
		// Add By Zhang jingnan for パスワードをユーザー情報DBに保存する 2016/07/29 End
		try {
			mailPwd = PwdUtil.ConvertToHash(a016vo.getAnkuserId(),a016vo.getAnkEmail(),SystemConstant.ALG_SHA256).trim();
			// Add By Zhang jingnan for パスワードをユーザー情報DBに保存する 2016/07/29 Start
			ankUserAESPwd = PwdUtil.encryptB64(a016vo.getAnkEmail()).trim();
			// Add By Zhang jingnan for パスワードをユーザー情報DBに保存する 2016/07/29 End
		} catch (UnsupportedEncodingException e) {
			e.printStackTrace();
		}catch (Exception e){
			e.printStackTrace();
		}
		if("1".equals(a016vo.getAnkAcars()) && a016vo.getAnkEmail() != null && !"".equals(a016vo.getAnkEmail())){
			a016vo.setAnkuserPwd(mailPwd);
			a016vo.setAnkUserAESPwd(ankUserAESPwd);
		} else {
			a016vo.setAnkuserPwd(null);
			a016vo.setAnkUserAESPwd(null);
		}
		// add 2015/05/22 By Jiangmq for second+ パスワード初期化 End
		
		return a016dao.initialPwd(a016vo);
	}
	
	//担当者削除
	public int delete(A016VO a016vo) {
		
		return a016dao.delete(a016vo);
	}
	//担当者削除
	public int deletePhysical(A016VO a016vo) {
		
		return a016dao.deletePhysical(a016vo);
	}
	
	//担当者追加
	public Object insert(A016VO a016vo) {
		
		return a016dao.insert(a016vo);
	}
	
	public A016Dao getA016dao() {
		return a016dao;
	}
	public void setA016dao(A016Dao a016dao) {
		this.a016dao = a016dao;
	}

	public void setMessage(String err, String[] str) {
		addBusinessMessage(err, str);
		
	}
//	DELETE BY JIMINGLU FOR S0130007 2013/01/29
//	public List getuserIdA016(A016VO a016vo1) {
//		// TODO 自動生成されたメソッド・スタブ
//		return a016dao.getuserIdA016(a016vo1);
//	}
	// second+ added by ritouha 2015/05/07 Start
	//メール送信フラグ更新
	public int updateMailSendFlg(A016VO a016vo) {
		return a016dao.updateMailSendFlg(a016vo);
	}
	//clear fail count when send mail
	public int updateClearFailCnt(A016VO a016vo) {
		return a016dao.updateClearFailCnt(a016vo);
	}
	// second+ added by ritouha 2015/05/07 end

	// 20160217 mod by shanyi for second+ メール再送信したときに、パスワード設定日を当日に設定 start
	@Override
	public int updateAnkPwdSetDate(A016VO a016vo) {
		return a016dao.updateAnkPwdSetDate(a016vo);
	}
	// 20160217 mod by shanyi for second+ メール再送信したときに、パスワード設定日を当日に設定 end

	// 2018/05 案内メール統合 add start
	// スマセコのＤＬメール送信日時を更新
	@Override
	public int updateDLMailSendFlg(A016VO a016vo) {
		return a016dao.updateDLMailSendFlg(a016vo);
	}

	// 該当ユーザIDのパスワード失敗回数を0に設定する。
	@Override
	public int updateClearFailCntByAnkUserId(A016VO a016vo) {
		return a016dao.updateClearFailCntByAnkUserId(a016vo);
	}
	// 2018/05 案内メール統合 add end
	// add by wangwm 2018.12.24 Web Smart Second対応 Start
	//WEBスマセコメール送信フラグ更新
	public int updateWEBMailSendFlg(A016VO a016vo) {
		return a016dao.updateWEBMailSendFlg(a016vo);
	}
	// add by wangwm 2018.12.24 Web Smart Second対応 End
}