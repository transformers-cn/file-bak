package jp.co.gesc.second.service;

import java.util.List;

import jp.co.gesc.base.valueobject.CTSVO;
import jp.co.gesc.second.valueobject.A022VO;

/**
* File Name: A022Service.java (部署変更サービスインタフェース)
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2017/01/17		  ShanYi		新規作成
**/
public interface A022Service {
	/**
	 * 事業所名を取得する。
	 * @param a022vo
	 * @return
	 */
	public String getKnjjiGyosyonamnByStoreCd(A022VO a022vo);
	
	/**
	 * 事業所リストを取得する。
	 * @param a022vo
	 * @return
	 */
	public CTSVO[] getBusyoCollectionSelect(A022VO a022vo);
	
	/**
	 * パスワードAESCODを取得する。
	 * @param a022vo
	 * @return
	 */
	public String getAnkUserAESPwdByUserId(A022VO a022vo);
	
	/**
	 * userid copy 作成
	 * @param a022vo
	 */
	public void insertCopyUserid(A022VO a022vo);
	
	/**
	 * userid check
	 * @param a022vo
	 * @return
	 */
	public List getUserIdByNewStoreCd(A022VO a022vo);
	
	/**
	 * 部署異動LOG insert
	 * @param a022vo
	 */
	public void insertBusyoChangeLog(A022VO a022vo);
}
