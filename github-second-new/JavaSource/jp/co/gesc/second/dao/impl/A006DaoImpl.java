package jp.co.gesc.second.dao.impl;

import java.util.List;
import jp.co.gesc.second.dao.A006Dao;
import jp.co.gesc.second.valueobject.A006VO;
import org.springframework.orm.ibatis.support.SqlMapClientDaoSupport;

/**
*
* File Name: A006DaoImpl.java (契約内容照会Dao実装)
*　　　　 
* Created: 2008/7/8
* Original Author: AiHui(DHC)
*
* Classification: GE Confidential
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
*	1.0		2008/7/8		AiHui		新規作成
*	2.0		2013/06/06		SunJiayang	S0130002 本店集計
*	3.0		2013/11/25		JiangHaoRan	 GU_OPTION
**/
public class A006DaoImpl  extends SqlMapClientDaoSupport implements A006Dao {
	/**
	 * <p>検索条件により、一覧検索</p>
	 * 
	 * @param a006VO
	 * @return List
	 */
	public List getSerachList(A006VO a006VO) {
		// MOD BY SUNJIAYANG FOR S0130002 本店集計　2013/06/06 START
		List list = null;
		if("1".equals(a006VO.getHotenFlag())){
			list = getSqlMapClientTemplate().queryForList("getSerachListShiten", a006VO);
		}  else {
			if ("1".equals(a006VO.getFlag())) {
				list = getSqlMapClientTemplate().queryForList("getSerachListA027", a006VO);
			} else {
				list = getSqlMapClientTemplate().queryForList("getSerachListA006", a006VO);
			}
		}
		return list;
		// MOD BY SUNJIAYANG FOR S0130002 本店集計　2013/06/06 END
	}	
	
		// ADD BY SUNJIAYANG FOR S0130002 本店集計　START
		/**
		 * <p>（本店集計）検索条件により、一覧検索</p>
		 * 
		 * @param a006VO
		 * @return List
		 */
		public List getSearchShiten(A006VO a006VO){
			List list = null;
			list = getSqlMapClientTemplate().queryForList("getSearchShiten", a006VO);
			return list;
		}
		// ADD BY SUNJIAYANG FOR S0130002 本店集計　END
		// add by jianghaoran for GU_OPTION 2013/11/25 start
		/**
		 * 解約したい契約を取得する
		 * 
		 * @param a006VO
		 * @return List
		 */
		public List getKaiyaku(A006VO a006VO) {
			List list = null;
			list = getSqlMapClientTemplate().queryForList("getKaiyaku", a006VO);
			return list;
		}
		
		// add by jianghaoran for GU_OPTION 2013/11/25 end
}
