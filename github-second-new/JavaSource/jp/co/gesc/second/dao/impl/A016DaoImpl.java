package jp.co.gesc.second.dao.impl;
import java.util.List;
import jp.co.gesc.second.dao.A016Dao;
import jp.co.gesc.second.valueobject.A016VO;
import org.springframework.orm.ibatis.support.SqlMapClientDaoSupport;
/**
*Classification: GE Confidential
* File Name: A016DaoImpl.java (担当者変更詳細Dao実装)
*　　　　 
* Created: 2008/7/14
* Original Author: Sun Yao(DHC)
*
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date: 2009/02/24 07:47:12 $
* Last Modify $Modtime: $
* $Workfile: $
* $Revision: 1.1 $
* $Author: dhconadmin $
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2008/7/14		Sun Yao		新規作成
*	2.0		2011/08/02		HUDONG		SBK[0008200016]SECOND 　パスワードセキュリティー指摘事項対応
**	4.0	    2015/05/07		Ritouha			    Second+
**/
public class A016DaoImpl  extends SqlMapClientDaoSupport implements A016Dao {

	//担当者照会
	public List getSerachList(A016VO a016vo) {
		List list = getSqlMapClientTemplate().queryForList("getSerachListA016", a016vo);
		return list;	
	}
	
	//担当者変更
	public int update(A016VO a016vo) {
		int upCount = getSqlMapClientTemplate().update("updateA016", a016vo);
		return upCount;	
	}
	
	//パスワード初期化
	public int initialPwd(A016VO a016vo) {
		int iniPwdCount = getSqlMapClientTemplate().update("initialPwdA016", a016vo);
		return iniPwdCount;	
	}
	
	//担当者削除
	public int delete(A016VO a016vo) {
		int deCount = getSqlMapClientTemplate().update("updateA016DeleteFlg", a016vo);
		return deCount;	
	}
	
	//担当者削除
	public int deletePhysical(A016VO a016vo) {
		int deCount = getSqlMapClientTemplate().update("updateA016DeletePhy", a016vo);
		return deCount;	
	}
	
	
	//担当者追加
	public Object insert(A016VO a016vo) {
		Object deCount = getSqlMapClientTemplate().insert("insertA016", a016vo);
		return deCount;	
	}
	
	// ADD BY HUDONG FOR SBK[0008200016] START
	//パスワード履歴を取得
	public A016VO getPWDHistories(A016VO a016vo) {		
		a016vo = (A016VO)getSqlMapClientTemplate().queryForObject("getPWDHistoriesA016", a016vo);
		return a016vo;	
	}
	// ADD BY HUDONG FOR SBK[0008200016] END
//	DELETE BY JIMINGLU FOR S0130007 2013/01/29
//	public List getuserIdA016(A016VO a016vo1) {
//		// TODO 自動生成されたメソッド・スタブ
//		List list = getSqlMapClientTemplate().queryForList("getuserIdA016", a016vo1);
//		return list;
//	}
	// second+ added by ritouha 2015/05/07 Start
	//メール送信フラグ更新
	public int updateMailSendFlg(A016VO a016vo) {
		int upCount = getSqlMapClientTemplate().update("updateMailSendFlg", a016vo);
		return upCount;	
	}
	//clear fail count when send mail
	public int updateClearFailCnt(A016VO a016vo) {
		int upCount = getSqlMapClientTemplate().update("updateClearFailCnt", a016vo);
		return upCount;	
	}
	// second+ added by ritouha 2015/05/07 end

	// 20160217 mod by shanyi for second+ メール再送信したときに、パスワード設定日を当日に設定 start
	@Override
	public int updateAnkPwdSetDate(A016VO a016vo) {
		int upCount = getSqlMapClientTemplate().update("updateAnkPwdSetDate", a016vo);
		return upCount;
	}
	// 20160217 mod by shanyi for second+ メール再送信したときに、パスワード設定日を当日に設定 end

	// 2018/05 案内メール統合 add start
	// スマセコのＤＬメール送信日時を更新
	@Override
	public int updateDLMailSendFlg(A016VO a016vo) {
		return getSqlMapClientTemplate().update("updateDLMailSendFlg", a016vo);
	}

	// 該当ユーザIDのパスワード失敗回数を0に設定する。
	@Override
	public int updateClearFailCntByAnkUserId(A016VO a016vo) {
		return getSqlMapClientTemplate().update("updateClearFailCntByAnkUserId", a016vo);
	}
	// 2018/05 案内メール統合 add end
	// add by wangwm 2018.12.24 Web Smart Second対応 Start
	//WEBスマセコメール送信フラグ更新
	public int updateWEBMailSendFlg(A016VO a016vo) {
		int upCount = getSqlMapClientTemplate().update("updateWebMailSendFlg", a016vo);
		return upCount;	
	}
	// add by wangwm 2018.12.24 Web Smart Second対応 End
}