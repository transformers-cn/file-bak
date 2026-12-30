package jp.co.smfl.second.service.impl;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import jp.co.smfl.second.dto.CorporateInfoResponseDto;
import jp.co.smfl.second.dto.CorporateInfoResquestDto;
import jp.co.smfl.second.dto.CorporateNumberResponseDto;
import jp.co.smfl.second.dto.TsrNumberResponseDto;
import jp.co.smfl.second.opera.OperaConnectionException;
import jp.co.smfl.second.opera.OperaUtil;
import jp.co.smfl.second.service.A02704Service;

/**
 * 概要： A02704Service.java (A02704サービス)
 * 作成者： wd807033
 * 作成日: 2026/12/02
 * 変更履歴： 
 *   2026/12/02 wd807033 新規作成
 * 
 */
@Service
public class A02704ServiceImpl implements A02704Service {
	
	private final ObjectMapper objectMapper = new ObjectMapper();
	private static final String FILE_PATH_CORPORATE_EXTERNAL = "./Corporate/corporate-external.json";
	private static final String FILE_PATH_TSR_NUMBER = "./Corporate/tsr-number.json";
	private static final String FILE_PATH_CORPORATE_NUMBER = "./Corporate/corporate-number.json";
	
	/**
	 * OPERAから法人検索
	 * @throws OperaConnectionException 
	 * @throws IOException 
	 */
	public List<CorporateInfoResponseDto> getExternalCorporate(CorporateInfoResquestDto corporateInfoResquestDto)
			throws IOException, OperaConnectionException {

		List<CorporateInfoResponseDto> corporateInfoList = new ArrayList<CorporateInfoResponseDto>();

		corporateInfoList = OperaUtil.getCorporateExternals(corporateInfoResquestDto.getName(),
				corporateInfoResquestDto.getAddress(), corporateInfoResquestDto.getTelephone(),
				corporateInfoResquestDto.getPostCode(), corporateInfoResquestDto.getIndustry(),
				corporateInfoResquestDto.isBranch(), corporateInfoResquestDto.isClosed(),
				corporateInfoResquestDto.getSortOrder(), corporateInfoResquestDto.isPositiveOrder(),
				corporateInfoResquestDto.getPrefecture());

		return corporateInfoList;
	}
	
	/**
	 * OPERAからTSR詳細情報取得
	 * @throws OperaConnectionException 
	 * @throws IOException 
	 */
	public TsrNumberResponseDto getTSRInfoByNumber(String dunsNo) throws IOException, OperaConnectionException {
		
		TsrNumberResponseDto tsrNumberDto = new TsrNumberResponseDto();
		tsrNumberDto = OperaUtil.getCorporateTSR(dunsNo);
		return tsrNumberDto;
		
	}
	
	/**
	 * OPERAから国税庁法人番号詳細情報取得
	 * @throws OperaConnectionException 
	 * @throws IOException 
	 */
	public CorporateNumberResponseDto getCorporateDetailByCorporateNumber(String corporateNumber) throws IOException, OperaConnectionException {
		
		CorporateNumberResponseDto corporateNumberDto = new CorporateNumberResponseDto();
		corporateNumberDto = OperaUtil.getCorporateDB(corporateNumber);
		return corporateNumberDto;
		
	}
	
	/**
	 * 法人情報Local取得
	 * @throws IOException 
	 * 
	 */
	public List<CorporateInfoResponseDto> getExternalCorporateLocal(CorporateInfoResquestDto corporateInfoResquestDto) throws IOException {
		File file = new File(FILE_PATH_CORPORATE_EXTERNAL);
		if (!file.exists()) {
			return new ArrayList<CorporateInfoResponseDto>();
		}
		String jsonContent = new String(Files.readAllBytes(Paths.get(FILE_PATH_CORPORATE_EXTERNAL)));
		if (!jsonContent.isEmpty()) {
			return objectMapper.readValue(jsonContent, new TypeReference<List<CorporateInfoResponseDto>>() {
			});
		} else {
			return new ArrayList<CorporateInfoResponseDto>();
		}
	}
	
	/**
	 * TSR詳細情報Local取得
	 * @throws IOException 
	 * 
	 */
	public TsrNumberResponseDto getTSRInfoByNumberLocal(String dunsNo) throws IOException {
		File file = new File(FILE_PATH_TSR_NUMBER);
		if (!file.exists()) {
			return new TsrNumberResponseDto();
		}
		String jsonContent = new String(Files.readAllBytes(Paths.get(FILE_PATH_TSR_NUMBER)));
		if (!jsonContent.isEmpty()) {
			return objectMapper.readValue(jsonContent, new TypeReference<TsrNumberResponseDto>() {
			});
		} else {
			return new TsrNumberResponseDto();
		}
	}
	
	/**
	 * 国税庁法人番号詳細情報Local取得
	 * @throws IOException 
	 * 
	 */
	public CorporateNumberResponseDto getCorporateDetailByCorporateNumberLocal(String corporateNumber) throws IOException {
		File file = new File(FILE_PATH_CORPORATE_NUMBER);
		if (!file.exists()) {
			return new CorporateNumberResponseDto();
		}
		String jsonContent = new String(Files.readAllBytes(Paths.get(FILE_PATH_CORPORATE_NUMBER)));
		if (!jsonContent.isEmpty()) {
			return objectMapper.readValue(jsonContent, new TypeReference<CorporateNumberResponseDto>() {
			});
		} else {
			return new CorporateNumberResponseDto();
		}
	}
	
	

}
