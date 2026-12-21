package jp.co.smfl.second.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import jp.co.smfl.second.dto.A002Dto;

@Mapper
public interface A002Mapper {
	
	/**
	 * ユーザIDの確認flag == 1
	 */
	public String getCountA002VO(A002Dto sedA002VO);
	
	/**
	 * ユーザIDの確認flag == 2
	 */
	public String getCountUserA002VO(A002Dto sedA002VO);
	
	/**
	 * ストアコードの確認
	 */ 
	public String getCountStoreA002VO(A002Dto sedA002VO);
	
	/**
	 * ユーザ情報
	 */ 
	public A002Dto getSerachA002VO(A002Dto sedA002VO);
	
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
	public A002Dto getHikiukeA002VO(A002Dto sedA002VO);

	/**
	 * パスワード入力失敗回数の更新
	 */	
	public int updatePwdFailedCNT(A002Dto a002vo);

	/**
	 * ユーザ情報 by email
	 */ 
	public List<A002Dto> getAccountListByEmail(A002Dto sedA002VO);
	
	/**
	 * ユーザcount by email
	 */ 
	public String getAccountCountByMail(A002Dto sedA002VO);

	/**
	 * ストアcount by email
	 */ 
	public String getStoreCountByMail(A002Dto sedA002VO);

	public void updateGupFlg(A002Dto sedA002VO);
	
	public int updateAnkUserAESPwd(A002Dto a002vo);

	public String getStoreCntByHontenCd(A002Dto a002vo);

	public String getSecondPlusKbn(String anksplhonhancd, String anksplbuegycd);

	/**
	 * 登録画面で入力したメールアドレスに対するグループがダイキンの判断
	 * @param ankEmail
	 * @return true:ダイキン／false：以外
	 */
	public Integer isDaikinGroupByMail(String ankEmail);

	/**
	 * ログインユーザ情報を取得
	 */	
	public A002Dto getUserInfo(A002Dto sedA002VO);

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
