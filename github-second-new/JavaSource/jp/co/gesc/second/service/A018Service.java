package jp.co.gesc.second.service;
import java.util.List;

import jp.co.gesc.second.valueobject.A018VO;

/**
* Classification: GE Confidential
* File Name: A018Action.java (SECOND PLUSユーザ アカウント削除サービスインタフェース)
*-----------------------------------------------------------
*　Version      When            Who            Why
*-----------------------------------------------------------
*	1.0		2017/02/13		  ShanYi		新規作成
**/
public interface A018Service {

	//アカウント検索 
	public List getAccountByEmailOrNameList(A018VO a018vo);
	
}