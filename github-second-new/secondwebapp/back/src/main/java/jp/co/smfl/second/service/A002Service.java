package jp.co.smfl.second.service;

import java.util.List;

import jp.co.smfl.second.dto.A002Dto;
import jp.co.smfl.second.dto.UN1M058Dto;

public interface A002Service {
	
	/**
	 * ユーザIDの確認
	 */ 
	public boolean isHaveUser(A002Dto sedA002VO,int flag);
	
	/**
	 * ストアコードの確認
	 */ 
	public boolean isHaveStore(A002Dto sedA002VO);
	
	/**
	 * ユーザ情報
	 */ 
	public A002Dto getSearchA002VO(A002Dto sedA002VO);
	
	/**
	 * ストア情報
	 */ 
	public A002Dto getSearchStoreA002VO(A002Dto sedA002VO);
	
	/**
	 * ストア情報
	 */ 
	public A002Dto getSearchStore2A002VO(A002Dto sedA002VO);

	/**
	 * 取引区分（引受書有無）設定
	 */	
	public A002Dto getHikiukeA002VO(A002Dto sedA002VO,A002Dto sedA002StoreVO);

	/**
	 * パスワード入力失敗回数の更新
	 */	
	public int updatePwdFailedCNT(A002Dto a002vo);

	/**
	 * セットメセッジ
	 */ 
	public void setMessage(String err);	

	/**
	 * 
	 * ユーザ情報 by email
	 */ 
	public List<A002Dto> getAccountListByEmail(A002Dto sedA002VO);
	
	/**
	 * second+
	 * ユーザcount by email
	 */ 
	public String getAccountCountByMail(A002Dto sedA002VO);

	/**
	 * second+
	 * ストアcount by email
	 */ 
	public String getStoreCountByMail(A002Dto sedA002VO);

	public void updateGupFlg(A002Dto a002vo);

	/**
	 * ログインIPチェツク
	 */ 
	public boolean isIPCheck(List<String> ipAddr);

	public boolean isIPCheckByStoreKbn(UN1M058Dto un1m058vo);

	/**
	 * ankUserAESPwdを取得する。
	 * @param a002vo
	 * @return
	 */
	public int updateAnkUserAESPwd(A002Dto a002vo);

	/**
	 * 支店count取得
	 * @param a002vo
	 * @return
	 */
	public String getStoreCntByHontenCd(A002Dto a002vo);

	public String getSecondPlusKbn(String anksplhonhancd, String anksplbuegycd);
	
    /**
	 * 登録画面で入力したメールアドレスに対するグループがダイキンの判断
	 * @param ankEmail
	 * @return true:ダイキン／false：以外
	 */
	public boolean isDaikinGroupByMail(String ankEmail);
	
	/**
	 * ログインユーザ情報を取得
	 */	
	public A002Dto getUserInfo(A002Dto a002VO);

	/**
	 * ユーザ情報の中にサプライヤ本社CD＋サプライヤ営業所CDが無効データ数量を取得
	 */	
	public int getNoSplCount(String instr);

	/**
	 * SECOND最終ログイン日（UN1M001.ANKSCDLASTLOGINDATE）を更新
	 * 
	 * @param ankAccountId
	 * @return
	 */
	public int updAnkSCDLastLoginDate(String ankAccountId);

}
