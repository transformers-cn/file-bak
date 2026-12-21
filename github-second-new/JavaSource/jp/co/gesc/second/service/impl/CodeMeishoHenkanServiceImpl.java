package jp.co.gesc.second.service.impl;

import java.util.List;

import jp.co.gesc.base.constant.SystemConstant;
import jp.co.gesc.base.service.impl.BaseBusinessServiceImpl;
import jp.co.gesc.second.dao.CodeMeishoHenkanDao;
import jp.co.gesc.second.service.CodeMeishoHenkanService;
import jp.co.gesc.second.valueobject.CodeMeishoHenkanVO;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

/**
*
* File Name: CodeMeishoHenkanServiceImpl.java (コード名称変換)
*　　　　 
* Created: 2008/08/10
* Original Author: Will(DHC)
*
* Classification: GE Confidential
* 
*-----------------------------------------------------------
* [VSS HISTORY]
* Last Check In $Date: 
* Last Modify $Modtime: 
* $Workfile:
* $Revision: 
* $Author: 
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*　    1.0       2008/08/10  		Will    　新規作成
*-----------------------------------------------------------
**/
public class CodeMeishoHenkanServiceImpl extends BaseBusinessServiceImpl
		implements CodeMeishoHenkanService {

	/** Log4jの定義 */
	private final Log logger = LogFactory.getLog(getClass());

	/** コード名称変換アクセス */
	private CodeMeishoHenkanDao codeMeishoHenkanDao;

	/**
	 * コード名称変換情報を取得する
	 */
	public List getCodeMeishoHenkanList(CodeMeishoHenkanVO codeMeishoHenkanVO) {
		return codeMeishoHenkanDao.getCodeMeishoHenkanList(codeMeishoHenkanVO);
	}

	/**
	 * コード名称の取得．
	 * 
	 * 指定されたコードをキーとしてコード名称変換を検索し、 対応するコード名称（漢字）を取得する。
	 * 
	 * @param code
	 *            主キーであるテーブル名
	 * @return String コード名称
	 */
	public String getShohinCodeName(String code) {
		String codeName = null;

		CodeMeishoHenkanVO codeMeishoHenkanVO = new CodeMeishoHenkanVO();
		// 主キーの値を設定 : コード種別：商品名用
		codeMeishoHenkanVO.setAnkId(SystemConstant.CODETYPE_SHOHIN);

		// コードを設定
		codeMeishoHenkanVO.setCode(code);
		List codeNameList = codeMeishoHenkanDao
				.getCodeMeishoHenkanList(codeMeishoHenkanVO);
		if (codeNameList != null && codeNameList.size() > 0) {
			codeMeishoHenkanVO = (CodeMeishoHenkanVO) codeNameList.get(0);
			codeName = codeMeishoHenkanVO.getKnjNamN();
		}

		return codeName;

	}

	/**
	 * @return the codeMeishoHenkanDao
	 */
	public CodeMeishoHenkanDao getCodeMeishoHenkanDao() {
		return codeMeishoHenkanDao;
	}

	/**
	 * @param codeMeishoHenkanDao
	 *            the codeMeishoHenkanDao to set
	 */
	public void setCodeMeishoHenkanDao(CodeMeishoHenkanDao codeMeishoHenkanDao) {
		this.codeMeishoHenkanDao = codeMeishoHenkanDao;
	}
}