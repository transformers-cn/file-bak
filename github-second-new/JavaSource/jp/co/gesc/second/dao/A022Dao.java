package jp.co.gesc.second.dao;
import java.util.List;

import jp.co.gesc.second.valueobject.A022VO;

/**
* File Name: A022Dao.java (部署変更Daoインタフェース)
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2017/01/17		  ShanYi		新規作成
**/
public interface A022Dao {
	
	public String getKnjjiGyosyonamnByStoreCd(A022VO a022vo);
	
	public List getBusyoCollectionSelect(A022VO a022vo);
	
	public String getAnkUserAESPwdByUserId(A022VO a022vo);
	
	public void insertCopyUserid(A022VO a022vo);
	
	public List getUserIdByNewStoreCd(A022VO a022vo);
	
	public void insertBusyoChangeLog(A022VO a022vo);
}