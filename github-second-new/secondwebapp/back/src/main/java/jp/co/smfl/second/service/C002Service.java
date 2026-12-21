package jp.co.smfl.second.service;

import java.util.List;

import jakarta.servlet.http.HttpServletRequest;
import jp.co.smfl.second.dto.C002Dto;
import jp.co.smfl.second.dto.LoginResponseDto;
import jp.co.smfl.second.dto.LoginResponseInfo;

/**
 * 概要： C002Service.java (社員ログインインタフェース)
 * 作成者： wd807033
 * 作成日: 2026/10/15
 * 変更履歴： 
 *   2026/10/15 wd807033 新規作成
 * 
 */
public interface C002Service {

	/**
	 * <p>ストアマスタの情報を取得する</p>
	 * 
	 * @param C002Dto c002Dto
	 * INパラメーター:
	 * ANKSTRCD				ストアコード
	 * OUT:
	 * KNJSTRNAM			ストア名(カナ)
	 * KNJSTRNAMN			ストア名(漢字)
	 * ANKHIKIUKE			引受書有無
	 * ANKTKSYMD			取消日
	 * ANKHOKOKBN			法人呼称区分
	 * ANKHOKOZGKBN			法人呼称前後区分
	 */
	public List<C002Dto> getC002DTOList(C002Dto c002Dto);
	
	/**
	 * <p>ストアマスタの情報を検索する</p>
	 * 
	 * @param C002Dto c002Dto
	 * INパラメーター:
	 * ANKHONTENCD			本店コード
	 * KNJKENSTRNAM			ストア名（カナ）
	 * ANKKENTELNO			電話番号
	 * OUT:
	 * ANKSTRCD				ストアコード
	 * KNJSTRNAMN			ストア名(漢字)
	 */
	public List<C002Dto> getSearchList(C002Dto c002Dto);
	
	/**
	 * <p>ストアコード検索のチェック関数</p>
	 * 
	 * @param C002Dto c002Dto
	 * @return String
	 */
	public String checkInput(C002Dto c002Dto);

	/**
	 * <p>SAM用ストアマスタの情報を検索する</p>
	 */
	public List<C002Dto> getSearchListStoreForSAM(C002Dto c002Dto);
	
	/**
	 * ストアコード入力
	 * 
	 * @return
	 */
	public LoginResponseInfo c002InputStore(LoginResponseDto loginResponseDto, String mode, String ankSplHonhanCd, String ankSplBuegyCd, HttpServletRequest request) throws Exception;

}
