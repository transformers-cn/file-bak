package jp.co.gesc.second.dao.impl;

import java.util.List;

import org.springframework.orm.ibatis.support.SqlMapClientDaoSupport;

import jp.co.gesc.second.dao.AccountCheckDao;
import jp.co.gesc.second.valueobject.A016WinFormVO;

public class AccountCheckDaoImpl extends SqlMapClientDaoSupport implements AccountCheckDao {
	public List getSerachList(A016WinFormVO a016WinFormVO)
	{
		List list = getSqlMapClientTemplate().queryForList("AccountCheck", a016WinFormVO);
		return list;
	}
}
