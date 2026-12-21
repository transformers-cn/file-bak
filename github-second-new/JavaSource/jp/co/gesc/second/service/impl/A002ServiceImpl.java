package jp.co.gesc.second.service.impl;

import java.util.List;

import jp.co.gesc.base.constant.MessageConstant;
import jp.co.gesc.base.constant.SystemConstant;
import jp.co.gesc.base.service.impl.BaseBusinessServiceImpl;
import jp.co.gesc.second.dao.A002Dao;
import jp.co.gesc.second.dao.Un1m058Dao;
import jp.co.gesc.second.service.A002Service;
import jp.co.gesc.second.valueobject.A002VO;
import jp.co.gesc.second.valueobject.UN1M058VO;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

/**
*
* File Name: A002ServiceImpl.java (ログイン)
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
*	2.0		2010/3/4		JiangYun			ITO対応(ユーザーIDの桁数判定)
*	3.0		2010/09/20		HUDONG				ITO対応(SECONDの利用停止理由区分)
*	4.0		2011/08/01		HUDONG				SBK[0008200016]SECOND 　パスワードセキュリティー指摘事項対応
*	5.0		2014/11/10		SunJiaYang			アカウント管理の簡素化
*   6.0	    2015/05/07		Ritouha			    Second+
*   7.0	    2015/06/10		Jiangmq			    Second+ ユーザー毎の「今月表示しない」ボタン追加
*   8.0	    2016/08/29		YinDedong			FX注文書対応 追加
*   9.0     2018/10/11		WangYaoguo			大和冷機権限追加
**/

public class A002ServiceImpl extends BaseBusinessServiceImpl implements A002Service {
	
	/** Log4jの定義 */
	private final Log logger = LogFactory.getLog(getClass());
	
	private A002Dao sedA002dao;
	// 20160829 Add by YinDedong for FX注文書対応 Start
	private Un1m058Dao un1m058Dao;

	/**
	 * @return the un1m058Dao
	 */
	public Un1m058Dao getUn1m058Dao() {
		return un1m058Dao;
	}


	/**
	 * @param un1m058Dao the un1m058Dao to set
	 */
	public void setUn1m058Dao(Un1m058Dao un1m058Dao) {
		this.un1m058Dao = un1m058Dao;
	}
	// 20160829 Add by YinDedong for FX注文書対応 End


	public A002Dao getSedA002dao() {
		return sedA002dao;
	}


	public void setSedA002dao(A002Dao sedA002dao) {
		this.sedA002dao = sedA002dao;
	}

	/**
	 * ユーザIDの確認
	 */ 
	public boolean isHaveUser(A002VO sedA002VO,int flag) {
		// MOD BY JIANGYUN FOR ユーザーID存在判定 20100302 START
		//String count =  sedA002dao.isHaveUser(sedA002VO);
		String count = new String() ;
		
		if (flag == 1) { //userIdの桁数:11
			count =  sedA002dao.isHaveUser(sedA002VO,1);
		}
		
		if (flag == 2) { //userIdの桁数:8
			count =  sedA002dao.isHaveUser(sedA002VO,2);
		}
		// MOD BY JIANGYUN FOR ユーザーID存在判定 20100302 END	
		
		if ("0".equals(count)) {
			
			addBusinessMessage(MessageConstant.ERR006);
			
			return false;
			
		} else {
			
			return true;
			
		}
		
		
	}
	
	/**
	 * ストアコードの確認
	 */
	public boolean isHaveStore(A002VO sedA002VO) {
		
		String count = sedA002dao.isHaveStore(sedA002VO);
		
		
		if ("0".equals(count)) {
			
			addBusinessMessage(MessageConstant.ERR006);
			
			return false;
			
		} else {
			
			return true;
			
		}
		
		
	}
	
	/**
	 * ユーザ情報
	 */ 
	public A002VO getSearchA002VO(A002VO sedA002VO) {
		
		sedA002VO = sedA002dao.getSerachA002VO(sedA002VO);
		
		return sedA002VO;
		
	}
	
	/**
	 * ストア情報
	 */ 
	public A002VO getSearchStoreA002VO(A002VO sedA002VO) {
		
		sedA002VO = sedA002dao.getSearchStoreA002VO(sedA002VO);
		
		return sedA002VO;
		
	}
	
	/**
	 * 旧ユーザIDで、登録する場合、ストア情報を取得する
	 */ 
	public A002VO getSearchStore2A002VO(A002VO sedA002VO) {
		
		sedA002VO = sedA002dao.getSearchStore2A002VO(sedA002VO);
		
		return sedA002VO;
		
	}	
	
	// ADD BY HUDONG FOR ITO対応(SECONDの利用停止理由区分) 20100920 START
	/**
	 * 取引区分（引受書有無）設定
	 */	
	public A002VO getHikiukeA002VO(A002VO a002VO,A002VO sedA002StoreVO) {
		A002VO tmpA002VO = new A002VO();
		// ｺｰﾄﾞ１
		tmpA002VO.setAnkCode1(SystemConstant.CODE1_HIKIUKE);
		// ｺｰﾄﾞ２(取消理由ｺｰﾄﾞ)
		tmpA002VO.setAnkCode2(sedA002StoreVO.getAnkTksrycd());
		
		tmpA002VO = sedA002dao.getHikiukeA002VO(tmpA002VO);
		
		if (tmpA002VO != null) {
			// ﾌﾗｸﾞ
			a002VO.setAnkFlg0(tmpA002VO.getAnkFlg0());
		}
		
		return a002VO;
	}
	// ADD BY HUDONG FOR ITO対応(SECONDの利用停止理由区分) 20100920 END
	
	// ADD BY HUDONG FOR SBK[0008200016] START
	/**
	 * パスワード入力失敗回数の更新
	 */	
	public int updatePwdFailedCNT(A002VO a002vo) {
		int upCount = sedA002dao.updatePwdFailedCNT(a002vo);
		return upCount;	
	}
	// ADD BY HUDONG FOR SBK[0008200016] END
	
	/**
	 * セットメセッジ
	 */ 
	public void setMessage(String err) {
		
		addBusinessMessage(err);

	}
	
	// second+ added by ritouha 2015/05/07 Start
	/**
	 * ユーザ情報 by email
	 */ 
	public List getAccountListByEmail(A002VO sedA002VO) {
		List list = sedA002dao.getAccountListByEmail(sedA002VO);
		return list;
	}
	/**
	 * ユーザcount by email
	 */ 
	public String getAccountCountByMail(A002VO sedA002VO) {
		String count =  sedA002dao.getAccountCountByMail(sedA002VO);
		return count;
	}
	/**
	 * ストアcount by email
	 */ 
	public String getStoreCountByMail(A002VO sedA002VO) {
		String count =  sedA002dao.getStoreCountByMail(sedA002VO);
		return count;
	}
	// second+ added by ritouha 2015/05/07 end
	// add 2015/06/10 jiangmq for Second+ ユーザー毎の「今月表示しない」ボタン追加 Start
	public void updateGupFlg(A002VO a002vo) {
		sedA002dao.updateGupFlg(a002vo);
	}
	// add 2015/06/10 jiangmq for Second+ ユーザー毎の「今月表示しない」ボタン追加 End

	// 20160829 Add by YinDedong for FX注文書対応 Start
	/**
	 * ログインIPチェツク
	 */ 
	public boolean isIPCheck(String ipAddr) {
		String count = un1m058Dao.getIpDetail(ipAddr);
		if (Long.valueOf(count) > 0) {
			return true;
		} else {
			return false;
		}
	}
	// 20160829 Add by YinDedong for FX注文書対応 End
	
	// 20171012 Add by ShanYi for IPチェック対応 Start
	@Override
	public boolean isIPCheckByStoreKbn(UN1M058VO un1m058vo) {
		String count = un1m058Dao.getIpCnt(un1m058vo);
		if (Long.valueOf(count) > 0) {
			return true;
		} else {
			return false;
		}
	}
	// 20171012 Add by ShanYi for IPチェック対応 End
	
	// 20170117 add by ShanYi for SECOND PLUSユーザ異動対応 start
	@Override
	public int updateAnkUserAESPwd(A002VO a002vo) {
		int upCount = sedA002dao.updateAnkUserAESPwd(a002vo);
		return upCount;	
	}
	@Override
	public String getStoreCntByHontenCd(A002VO a002vo) {
		return sedA002dao.getStoreCntByHontenCd(a002vo);
	}
	// 20170117 add by ShanYi for SECOND PLUSユーザ異動対応 end
	// 20181011 add by WangYaoguo　for　大和冷機権限追加　start
	public String getSecondPlusKbn(String userId) {
		return sedA002dao.getSecondPlusKbn(userId);
	}
	// 20181011 add by WangYaoguo　for　大和冷機権限追加　end
}
