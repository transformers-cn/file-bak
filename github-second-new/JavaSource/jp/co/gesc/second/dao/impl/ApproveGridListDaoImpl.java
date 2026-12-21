package jp.co.gesc.second.dao.impl;

import java.util.List;


import jp.co.gesc.second.dao.ApproveGridListDao;
import jp.co.gesc.second.valueobject.ApproveGridListVO;


import org.springframework.orm.ibatis.support.SqlMapClientDaoSupport;

/**
*
* File Name: ApproveGridListDaoImpl.java (グリッド_可決申込一覧)
*
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2013/11/20		CuiHao		新規作成
**/
public class ApproveGridListDaoImpl extends SqlMapClientDaoSupport implements
		ApproveGridListDao {

	/**
	 * <P>グリッド_可決申込一覧取得</P>
	 * 
	 * @param ApproveGridListVO approveGridListVO  
	 * 
	 * @return List<ApproveGridListVO>  returnlist
	 * 
	 * @throws なし
	 * 
	 */
	public List<ApproveGridListVO> getApproveGridList(
			ApproveGridListVO approveGridListVO) {
		List<ApproveGridListVO> returnlist = getSqlMapClientTemplate().queryForList("getApproveGridList", approveGridListVO);
		return returnlist;
	}


}
