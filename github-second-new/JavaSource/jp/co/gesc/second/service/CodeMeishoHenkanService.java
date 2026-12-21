package jp.co.gesc.second.service;

import java.util.List;

import jp.co.gesc.second.valueobject.A009VO;
import jp.co.gesc.second.valueobject.CodeMeishoHenkanVO;
/**
*
* File Name: CodeMeishoHenkanService.java (コード名称変換)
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
public interface CodeMeishoHenkanService {

	/**
	 * コード名称変換情報を取得する
	 */
	public List getCodeMeishoHenkanList(CodeMeishoHenkanVO codeMeishoHenkanVO);
	
	/**
     * コード名称の取得．
     *
     * 指定されたコードをキーとしてコード名称変換を検索し、
     * 対応するコード名称（漢字）を取得する。
     *
	 * @param	code		主キーであるテーブル名
     * @return  String		コード名称
     */
	public String getShohinCodeName(String code);
}