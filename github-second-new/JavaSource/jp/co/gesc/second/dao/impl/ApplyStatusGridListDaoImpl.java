package jp.co.gesc.second.dao.impl;


import java.util.List;
import java.util.Map;


import jp.co.gesc.second.dao.ApplyStatusGridListDao;
import jp.co.gesc.second.valueobject.ApplyStatusGridListVO;


import org.springframework.orm.ibatis.support.SqlMapClientDaoSupport;

/**
*
* File Name: ApplyStatusGridListDaoImpl.java (申込案件ステータス件数検索)
*
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2013/11/20		CuiHao		新規作成
**/
public class ApplyStatusGridListDaoImpl extends SqlMapClientDaoSupport implements
		ApplyStatusGridListDao {

	/**
	 *
	 * <P>検索条件により、申込案件ステータス件数検索</P>
	 * 
	 * @param ApplyStatusGridListVO applyStatusGridListVO
	 * 
	 * @return List<ApplyStatusGridListVO> returnlist
	 * 
	 * @throws なし
	 * 
	 */
	public List<ApplyStatusGridListVO> getApplyStatusGridList(
			ApplyStatusGridListVO applyStatusGridListVO) {
		 List<ApplyStatusGridListVO> returnlist = getSqlMapClientTemplate().queryForList("getApplyStatusGridList", applyStatusGridListVO);
		 return returnlist;
		
	}


}
