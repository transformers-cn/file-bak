package jp.co.smfl.second.service;

import jakarta.servlet.http.HttpServletRequest;
import jp.co.smfl.second.dto.C001ResponseDto;
import jp.co.smfl.second.dto.LoginResponseDto;
import jp.co.smfl.second.dto.LoginResponseInfo;

/**
 * 概要： C001Service.java (SSO検索インタフェース)
 * 作成者： wd807033
 * 作成日: 2026/09/24
 * 変更履歴： 
 *   2026/09/24 wd807033 新規作成
 * 
 */
public interface C001Service {

	/**
	 * SSOID、ユーザーIDの情報を取得する
	 */
	public C001ResponseDto getSerachSsoidVO(C001ResponseDto sedC001SsoidDto);
	
	/**
	 * 社員ログイン
	 * @param request
	 * @param loginResponseDto
	 * @return
	 */
	public LoginResponseInfo c001Login(HttpServletRequest request, LoginResponseDto loginResponseDto) throws Exception;

}
