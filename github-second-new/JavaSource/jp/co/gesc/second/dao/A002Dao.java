package jp.co.gesc.second.dao;

import java.util.List;

import jp.co.gesc.second.valueobject.A002VO;

/**
*
* File Name: A002Dao.java (ログイン)
*　　　　 
* Created: 2008/7/15
* Original Author: WangJiaQiang(DHC)
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date: 2009/02/24 07:46:57 $
* Last Modify $Modtime: $
* $Workfile: $
* $Revision: 1.1 $
* $Author: dhconadmin $
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2008/7/15		WangJiaQiang		新規作成
*	2.0		2010/3/4		JiangYun			ITO対応(ユーザーIDの桁数判定)
*	3.0		2010/09/20		HUDONG				ITO対応(SECONDの利用停止理由区分)
*	4.0		2011/08/01		HUDONG				SBK[0008200016]SECOND 　パスワードセキュリティー指摘事項対応
*	5.0		2014/11/10		SunJiaYang			アカウント管理の簡素化
*   6.0	    2015/05/07		Ritouha			    Second+
*   7.0		2015/06/10		Jiangmq				Second+ ユーザー毎の「今月表示しない」ボタン追加
**/

public interface A002Dao {
	
	/**
	 * ユーザIDの確認
	 */
	public String isHaveUser(A002VO sedA002VO,int flag);
	
	/**
	 * ストアコードの確認
	 */ 
	public String isHaveStore(A002VO sedA002VO);
	
	/**
	 * ユーザ情報
	 */ 
	public A002VO getSerachA002VO(A002VO sedA002VO);
	
	/**
	 * ストア情報
	 */
	public A002VO getSearchStoreA002VO(A002VO sedA002VO);
	
	/**
	 * ストア情報
	 */
	public A002VO getSearchStore2A002VO(A002VO sedA002VO);
	
	// ADD BY HUDONG FOR ITO対応(SECONDの利用停止理由区分) 20100920 START
	/**
	 * 取引区分（引受書有無）設定
	 */	
	public A002VO getHikiukeA002VO(A002VO sedA002VO);
	// ADD BY HUDONG FOR ITO対応(SECONDの利用停止理由区分) 20100920 END

	// ADD BY HUDONG FOR SBK[0008200016] START
	/**
	 * パスワード入力失敗回数の更新
	 */	
	public int updatePwdFailedCNT(A002VO a002vo);
	// ADD BY HUDONG FOR SBK[0008200016] END	
	
	// second+ added by ritouha 2015/05/07 Start
	/**
	 * ユーザ情報 by email
	 */ 
	public List getAccountListByEmail(A002VO sedA002VO);
	
	/**
	 * ユーザcount by email
	 */ 
	public String getAccountCountByMail(A002VO sedA002VO);
	/**
	 * ストアcount by email
	 */ 
	public String getStoreCountByMail(A002VO sedA002VO);
	// second+ added by ritouha 2015/05/07 end
	// add 2015/06/10 Jiangmq for Second+ ユーザー毎の「今月表示しない」ボタン追加
	public void updateGupFlg(A002VO sedA002VO);
	// 20170117 add by ShanYi for SECOND PLUSユーザ異動対応 start
	public int updateAnkUserAESPwd(A002VO a002vo);
	public String getStoreCntByHontenCd(A002VO a002vo);
	// 20170117 add by ShanYi for SECOND PLUSユーザ異動対応 end
	// 20181011 add by WangYaoguo　for　大和冷機権限追加　start
	public String getSecondPlusKbn(String userId);
	// 20181011 add by WangYaoguo　for　大和冷機権限追加　end
}
