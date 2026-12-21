package jp.co.smfl.second.service;

import java.util.List;

import jakarta.servlet.http.HttpServletRequest;
import jp.co.smfl.second.dto.A002Dto;
import jp.co.smfl.second.dto.LoginResponseDto;
import jp.co.smfl.second.dto.LoginResponseInfo;

public interface C003Service {

	/**
	 * ストアの情報を取得する
	 */
	public List<A002Dto> getSerachList(A002Dto sedA002VO);

	/**
	 * ストアの情報を取得する
	 */
	public A002Dto getSerachStoreVO(A002Dto sedA002VO);

	/**
	 * 管轄中ストア数を取得する。
	 */
	public String getCountKankatuStore(A002Dto sedA002VO);

	/**
	 * 管轄中ストアのリストを取得する
	 */
	public List<A002Dto> getSerachListFromUn1m062(A002Dto sedA002VO);

	/**
	 * 参照範囲区分がGROUPの場合、画面表示情報取得
	 * 
	 * @param sedA002VO
	 * @return
	 */
	public List<A002Dto> selDispInfoByGroup(A002Dto sedA002VO);

	/**
	 * FX本社を判断
	 * 
	 * @param anksplhonhancd
	 * @return
	 */
	public boolean isHonsyaFx(String anksplhonhancd);

	/**
	 * モバイル環境でグループ集計のCSVダウンロード可否を判断
	 * 
	 * @param ankAccountId
	 * @return
	 */
	public boolean isCsvValidOnMobileByGroup(String ankAccountId);
	
	/**
	 * C003共通方法
	 * 
	 * @param mode
	 * @param loginResponseDto
	 * @return
	 * @throws Exception
	 */
	public LoginResponseInfo c003StoreDo(String mode, LoginResponseDto loginResponseDto) throws Exception;
	
	
}
