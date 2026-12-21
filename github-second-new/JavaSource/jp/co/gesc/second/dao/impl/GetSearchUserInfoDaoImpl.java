package jp.co.gesc.second.dao.impl;

import java.util.List;
import org.springframework.orm.ibatis.support.SqlMapClientDaoSupport;
import jp.co.gesc.second.dao.GetSearchUserInfoDao;
import jp.co.gesc.second.valueobject.GetSearchUserInfoVO;

public class GetSearchUserInfoDaoImpl extends SqlMapClientDaoSupport implements GetSearchUserInfoDao   {
	
	public List getSerachList(GetSearchUserInfoVO getSearchUserInfoVO) {
		List list = getSqlMapClientTemplate().queryForList("getSearchUserInfo", getSearchUserInfoVO);
		return list;
	}
}
