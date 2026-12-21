package jp.co.smfl.second.service;

import java.util.List;

import jp.co.smfl.second.dto.A026Dto01;

/**
 * 概要： A026Service.java (ＷＥＢ申込(ご担当者情報確認)サービスインタフェース)
 * 作成者： wd807033
 * 作成日: 2026/10/15
 * 変更履歴： 
 *   2026/10/15 wd807033 新規作成
 * 
 */
public interface A026Service {

	/**
	 * <p>「ユーザーID」によって「ユーザーの情報」を得ます</p>
	 * 
	 * @param USER_ID
	 * @return A026VO01
	 */
	public A026Dto01 getUserInfo(A026Dto01 a026Dto01);

	/**
	 * <p>担当者入力情報のチェック関数</p>
	 * 
	 * @param A026VO01
	 * @return A026VO01
	 */
	public A026Dto01 checkInput(A026Dto01 a026Dto01);	

	public List<A026Dto01> getAutoComList(A026Dto01 searchCondition);

	public List<A026Dto01> getAutoComListSales(A026Dto01 searchCondition);

	public A026Dto01 checkRadio(A026Dto01 a026Dto01);

}
