package jp.co.gesc.second.dao.impl;
import java.util.List;

import jp.co.gesc.second.dao.CodeMeishoHenkanDao;
import jp.co.gesc.second.valueobject.CodeMeishoHenkanVO;

import org.springframework.orm.ibatis.support.SqlMapClientDaoSupport;
/**
*
* File Name: CodeMeishoHenkanDao.java (コード名称変換)
*　　　　 
* Created: 2008/8/10
* Original Author: Will(DHC)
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
*	1.0		2008/8/10		Will(DHC)		新規作成
**/
public class CodeMeishoHenkanDaoImpl  extends SqlMapClientDaoSupport implements CodeMeishoHenkanDao {

	/**
	 * コード名称変換
	 * 
	 * @param codeMeishoHenkanVO	コード名称変換
	 * @return list 				コード名称変換リスト
	 */
	public List getCodeMeishoHenkanList(CodeMeishoHenkanVO codeMeishoHenkanVO) {
		List list = getSqlMapClientTemplate().queryForList("getCodeMeishoHenkanList", codeMeishoHenkanVO);
		return list;
	}
}