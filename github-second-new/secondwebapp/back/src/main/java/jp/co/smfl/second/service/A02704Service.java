package jp.co.smfl.second.service;

import java.io.IOException;
import java.util.List;

import jp.co.smfl.second.dto.CorporateInfoResponseDto;
import jp.co.smfl.second.dto.CorporateInfoResquestDto;
import jp.co.smfl.second.dto.CorporateNumberResponseDto;
import jp.co.smfl.second.dto.TsrNumberResponseDto;
import jp.co.smfl.second.opera.OperaConnectionException;

/**
 * 概要： A02704Service.java (A02704タフェース)
 * 作成者： wd807033
 * 作成日: 2026/12/02
 * 変更履歴： 
 *   2026/12/02 wd807033 新規作成
 * 
 */
public interface A02704Service {
	
	/**
	 * OPERAから法人検索
	 * @throws OperaConnectionException 
	 * @throws IOException 
	 */
	List<CorporateInfoResponseDto> getExternalCorporate(CorporateInfoResquestDto corporateInfoResquestDto) throws IOException, OperaConnectionException;
	
	/**
	 * OPERAからTSR詳細情報取得
	 * @throws OperaConnectionException 
	 * @throws IOException 
	 */
	TsrNumberResponseDto getTSRInfoByNumber(String dunsNo) throws IOException, OperaConnectionException;
	
	/**
	 * OPERAから国税庁法人番号詳細情報取得
	 * @throws OperaConnectionException 
	 * @throws IOException 
	 */
	CorporateNumberResponseDto getCorporateDetailByCorporateNumber(String corporateNumber) throws IOException, OperaConnectionException;
	
	/**
	 * 法人情報Local取得
	 * @throws IOException 
	 * 
	 */
	List<CorporateInfoResponseDto> getExternalCorporateLocal(CorporateInfoResquestDto corporateInfoResquestDto) throws IOException;
	
	/**
	 * TSR詳細情報Local取得
	 * @throws IOException 
	 * 
	 */
	TsrNumberResponseDto getTSRInfoByNumberLocal(String dunsNo) throws IOException;
	
	/**
	 * 国税庁法人番号詳細情報Local取得
	 * @throws IOException 
	 * 
	 */
	CorporateNumberResponseDto getCorporateDetailByCorporateNumberLocal(String corporateNumber) throws IOException;

}
