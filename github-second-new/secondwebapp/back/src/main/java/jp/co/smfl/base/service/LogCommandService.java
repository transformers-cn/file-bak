package jp.co.smfl.base.service;

import jakarta.servlet.http.HttpServletRequest;
import jp.co.smfl.base.dto.LogCommandDto;

/**
 * 概要： LogCommandService.java (logインタフェーズ)
 * 作成者： wd807033
 * 作成日: 2026/09/18
 * 変更履歴： 
 *   2026/09/18 wd807033 新規作成
 * 
 */
public interface LogCommandService {
	
	
	/**
	 * 開始宣言をＤＢに登録する
	 */ 
	public void insertLog(String appID, String appName, String reserved1, HttpServletRequest request);
	
	/**
	 * 終了宣言を行う
	 */
	public void updateLog(String appID, String appName, String reserved1, HttpServletRequest request);
	
	public void logAppInfoBeforeExecute(HttpServletRequest request);
	
	public void logAppInfoAfterExecute(HttpServletRequest request);
	
	public void insertLogToDB(String[] appInfo ,HttpServletRequest request);
	
	/**
	 * LOGをＤＢに登録する。
	 * @param appID
	 * @param appName
	 * @param reserved1
	 * @param request
	 * @author ShanYi 2016/09/26
	 */
	public void insertLogIntoDB(String appID, String appName, String reserved1, HttpServletRequest request);
	
	/**
	 * DBのun1m005にアクセス履歴を追加する。
	 * @param logCommandDto
	 */
	public void insertAccessLog(LogCommandDto logCommandDto);
	
}
