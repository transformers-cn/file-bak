package jp.co.smfl.second.controller;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jp.co.smfl.base.common.LoggerUserInfoProvider;
import jp.co.smfl.base.common.SecondBizMonitor;
import jp.co.smfl.base.common.LoggerUserInfoProvider.LoggerUserInfo;
import jp.co.smfl.base.constant.SystemConstant;
import jp.co.smfl.base.dto.LoginDto.BusinessMessage;
import jp.co.smfl.base.dto.LoginDto.Result;
import jp.co.smfl.base.util.AcosToPcUtility;
import jp.co.smfl.base.util.StringUtil;
import jp.co.smfl.second.dto.A02704ResponseInfo;
import jp.co.smfl.second.dto.A027RequestDto02;
import jp.co.smfl.second.dto.A027ResponseDto02;
import jp.co.smfl.second.dto.CorporateInfoResponseDto;
import jp.co.smfl.second.dto.CorporateInfoResquestDto;
import jp.co.smfl.second.dto.CorporateNumberResponseDto;
import jp.co.smfl.second.dto.LoginResponseDto;
import jp.co.smfl.second.dto.LoginResponseInfo;
import jp.co.smfl.second.dto.TsrNumberResponseDto;
import jp.co.smfl.second.opera.OperaConnectionException;
import jp.co.smfl.second.service.A02702Service;
import jp.co.smfl.second.service.A02704Service;
import jp.co.smfl.second.service.SecondService;

/**
 * 概要： A02704Controller.java (法人検索画面Controller) 
 * 作成者： wd802648 
 * 作成日: 2026/11/30
 */
@RestController
@RequestMapping("/api/a02704")
public class A02704Controller extends BaseController {

	/** Log4jの定義 */
	private final Logger logger = LoggerFactory.getLogger(getClass());
	@Autowired
	private SecondBizMonitor secondBizMonitor;
	@Autowired
	private LoggerUserInfoProvider loggerUserInfoProvider;
	@Autowired
	private A02702Service a02702Service;
	@Autowired
	private A02704Service a02704Service;
	@Autowired
	private SecondService secondService;
	
	@Value("${spring.profiles.active}")
	private String SPRING_PROFILES_ACTIVE;

	/**
	 * 法人情報取得処理
	 * 
	 * @param corporateInfoResquestDto 法人情報取得パラメータ
	 * @param page
	 * @param size
	 * @return 出力結果
	 * @throws IOException
	 * @throws OperaConnectionException 
	 */
	@GetMapping("/getExternalCorporate_A2704")
	public PageResult<CorporateInfoResponseDto> getCorporate(
			@ModelAttribute CorporateInfoResquestDto corporateInfoResquestDto, 
			@RequestParam(defaultValue = "1") int page, 
			@RequestParam(defaultValue = "10") int size)
			throws IOException, OperaConnectionException {
		logger.info(writeBizLog(" >>>>>>>>>>>>> A02704法人情報取得処理 開始"));
		List<CorporateInfoResponseDto> corporateInfoResponseList = new ArrayList<CorporateInfoResponseDto>();
		
		if ("Local".equals(SPRING_PROFILES_ACTIVE)) {
			corporateInfoResponseList = a02704Service.getExternalCorporateLocal(corporateInfoResquestDto);
		} else {
			corporateInfoResponseList = a02704Service.getExternalCorporate(corporateInfoResquestDto);
		}
		// 総件数
		int total = corporateInfoResponseList.size();
		// 総ページ数
		int totalPages = (int) (((long) total + size -1) / size);
		int actualPage = totalPages == 0 ? 1 : Math.min(page,  totalPages);
		int fromIndex = (int) ((long) (actualPage - 1) * size);
		List<CorporateInfoResponseDto> pageList;
		if (fromIndex >= total) {
			pageList = Collections.emptyList();
		} else {
			int toIndex = Math.min(fromIndex + size, total);
			pageList = corporateInfoResponseList.subList(fromIndex, toIndex);
		}
		logger.info(writeBizLog(" >>>>>>>>>>>>> A02704法人情報取得処理 終了"));
		return new PageResult<>(pageList, total, totalPages, actualPage, size);
	}

	/**
	 * TSR詳細情報取得処理
	 * 
	 * @param dunsNo 入力パラメータ
	 * @return 出力結果
	 * @throws IOException
	 * @throws OperaConnectionException 
	 */
	@GetMapping("/getTSRInfoByNumber_A2704")
	public TsrNumberResponseDto getTSRInfoByNumber(String dunsNo) throws IOException, OperaConnectionException {
		logger.info(writeBizLog(" >>>>>>>>>>>>> A02704TSR詳細情報取得処理 開始"));
		TsrNumberResponseDto tsrNumberResponse = new TsrNumberResponseDto();
		if ("Local".equals(SPRING_PROFILES_ACTIVE)) {
			tsrNumberResponse = a02704Service.getTSRInfoByNumberLocal(dunsNo);
		} else {
			tsrNumberResponse = a02704Service.getTSRInfoByNumber(dunsNo);
		}
		logger.info(writeBizLog(" >>>>>>>>>>>>> A02704TSR詳細情報取得処理 終了"));
		return tsrNumberResponse;
	}

	/**
	 * 国税庁法人番号詳細情報取得処理
	 * 
	 * @param corporateNumber 入力パラメータ
	 * @return 出力結果
	 * @throws IOException
	 * @throws OperaConnectionException 
	 */
	@GetMapping("/getCorporateDetailByCorporateNumber_A2704")
	public CorporateNumberResponseDto getCorporateDetailByCorporateNumber(String corporateNumber)
			throws IOException, OperaConnectionException {
		logger.info(writeBizLog(" >>>>>>>>>>>>> A02704国税庁法人番号詳細情報取得処理 開始"));
		CorporateNumberResponseDto corporateNumberResponse = new CorporateNumberResponseDto();
		if ("Local".equals(SPRING_PROFILES_ACTIVE)) {
			corporateNumberResponse = a02704Service.getCorporateDetailByCorporateNumberLocal(corporateNumber);
		} else {
			corporateNumberResponse = a02704Service.getCorporateDetailByCorporateNumber(corporateNumber);
		}
		logger.info(writeBizLog(" >>>>>>>>>>>>> A02704国税庁法人番号詳細情報取得処理 終了"));
		return corporateNumberResponse;
	}
	
	/**
	 * 都道府県情報取得処理
	 * 
	 * @param loginResponseDto 入力パラメータ
	 * @return 出力結果
	 */
	@GetMapping("/getKnjskk_A2704")
	public A02704ResponseInfo getKnjSkkanjiList01(@ModelAttribute LoginResponseDto loginResponseDto) {
		logger.info(writeBizLog(" >>>>>>>>>>>>> A02704都道府県情報取得処理 開始"));
		List<A027ResponseDto02> knjSkkanjiList01 = new ArrayList<A027ResponseDto02>();
		// 「審査申込」の権限をチェック
		if (!permissionCheck(loginResponseDto, "mousikomi_INS")) {
			// 共通エラー画面へ遷移
			return new A02704ResponseInfo("GlobalError", "ERR03", null, null);
		}
		// テーブル利用可能チェック
		int tableFlag = this.isDBEnale();
		if (tableFlag == 1) {
			// テーブル利用可能の場合
			knjSkkanjiList01 = a02702Service.getKnjSkkanjiList01();
		} else if (tableFlag == 0) {
			// テーブル利用不可能能の場合
			return new A02704ResponseInfo("dbUnable", null, null, null);
		}
		logger.info(writeBizLog(" >>>>>>>>>>>>> A02704都道府県情報取得処理 終了"));
		return new A02704ResponseInfo("success", null, null, knjSkkanjiList01);
	}

	/**
	 * 市区町村報取得処理
	 * 
	 * @param loginResponseDto 入力パラメータ
	 * @param inDto 入力パラメータ
	 * @return 出力結果
	 */
	@GetMapping("/selectKnjskk_A02704")
	public A02704ResponseInfo getKnjSkkanjiList02(@ModelAttribute LoginResponseDto loginResponseDto, @ModelAttribute A027RequestDto02 inDto) {
		logger.info(writeBizLog(" >>>>>>>>>>>>> A02704市区町村情報取得処理 開始"));
		List<A027ResponseDto02> knjSkkanjiList02 = new ArrayList<A027ResponseDto02>();
		// 「審査申込」の権限をチェック
		if (!permissionCheck(loginResponseDto, "mousikomi_INS")) {
			// 共通エラー画面へ遷移
			return new A02704ResponseInfo("GlobalError", "ERR03", null, null);
		}
		// テーブル利用可能チェック
		int tableFlag = this.isDBEnale();
		if (tableFlag == 1) {
			// テーブル利用可能の場合
			knjSkkanjiList02 = a02702Service.getKnjSkkanjiList02(inDto);
		} else if (tableFlag == 0) {
			// テーブル利用不可能能の場合
			return new A02704ResponseInfo("dbUnable", null, null, null);
		}
		logger.info(writeBizLog(" >>>>>>>>>>>>> A02704市区町村情報取得処理 終了"));
		return new A02704ResponseInfo("success", null, null, knjSkkanjiList02);
		
	}

	/**
	 * 大字通称情報取得処理
	 * 
	 * @param loginResponseDto 入力パラメータ
	 * @param inDto 入力パラメータ
	 * @return 出力結果
	 */
	@GetMapping("/getKazatuusyo_A2704")
	public A02704ResponseInfo getKnjSkkanjiList03(@ModelAttribute LoginResponseDto loginResponseDto, @ModelAttribute A027RequestDto02 inDto) {
		List<A027ResponseDto02> knjSkkanjiList03 = new ArrayList<A027ResponseDto02>();
		logger.info(writeBizLog(" >>>>>>>>>>>>> A02704大字通称情報取得処理 開始"));
		// 「審査申込」の権限をチェック
		if (!permissionCheck(loginResponseDto, "mousikomi_INS")) {
			// 共通エラー画面へ遷移
			return new A02704ResponseInfo("GlobalError", "ERR03", null, null);
		}
		// テーブル利用可能チェック
		int tableFlag = this.isDBEnale();
		if (tableFlag == 1) {
			// テーブル利用可能の場合
			knjSkkanjiList03 = a02702Service.getKnjSkkanjiList03(inDto);
		} else if (tableFlag == 0) {
			// テーブル利用不可能能の場合
			return new A02704ResponseInfo("dbUnable", null, null, null);
		}
		logger.info(writeBizLog(" >>>>>>>>>>>>> A02704大字通称情報取得処理 終了"));
		return new A02704ResponseInfo("success", null, null, knjSkkanjiList03);
		
	}

	/**
	 * 字丁目情報取得処理
	 * 
	 * @param loginResponseDto 入力パラメータ
	 * @param inDto 入力パラメータ
	 * @return 出力結果
	 */
	@GetMapping("/getKazacyome_A2704")
	public A02704ResponseInfo getKnjSkkanjiList04(@ModelAttribute LoginResponseDto loginResponseDto, @ModelAttribute A027RequestDto02 inDto) {
		logger.info(writeBizLog(" >>>>>>>>>>>>> A02704字丁目情報取得処理 開始"));
		List<A027ResponseDto02> knjSkkanjiList04 = new ArrayList<A027ResponseDto02>();
		// 「審査申込」の権限をチェック
		if (!permissionCheck(loginResponseDto, "mousikomi_INS")) {
			// 共通エラー画面へ遷移
			return new A02704ResponseInfo("GlobalError", "ERR03", null, null);
		}
		// テーブル利用可能チェック
		int tableFlag = this.isDBEnale();
		if (tableFlag == 1) {
			// テーブル利用可能の場合
			knjSkkanjiList04 = a02702Service.getKnjSkkanjiList04(inDto);
		} else if (tableFlag == 0) {
			// テーブル利用不可能能の場合
			return new A02704ResponseInfo("dbUnable", null, null, null);
		}
		logger.info(writeBizLog(" >>>>>>>>>>>>> A02704字丁目情報取得処理 終了"));
		return new A02704ResponseInfo("success", null, null, knjSkkanjiList04);
	}

	/**
	 * 住所情報取得処理
	 * 
	 * @param loginResponseDto 入力パラメータ
	 * @param zipNo opera取得した郵便番号
	 * @param addressNm opera取得した住所名漢字（都道府県＋市区町村＋大字通称＋字丁目＋番地以降）
	 * @param applicantKanaNm opera取得した法人名カナ
	 * @return　出力結果
	 */
	@GetMapping("/getAddressCdByZipnoAndAddressNm")
	public A02704ResponseInfo getAddressCdByZipnoAndAddressNm(@ModelAttribute LoginResponseDto loginResponseDto, 
			@RequestParam(required = false) String zipNo,
			@RequestParam(required = false) String addressNm, 
			@RequestParam(required = false) String applicantKanaNm) {
		logger.info(writeBizLog(" >>>>>>>>>>>>> A02704住所情報取得処理 開始"));
		List<A027ResponseDto02> addressInfoList = new ArrayList<A027ResponseDto02>();
		// 「審査申込」の権限をチェック
		if (!permissionCheck(loginResponseDto, "mousikomi_INS")) {
			// 共通エラー画面へ遷移
			return new A02704ResponseInfo("GlobalError", "ERR03", null, null);
		}
		// テーブル利用可能チェック
		int tableFlag = this.isDBEnale();
		if (tableFlag == 1) {
			// テーブル利用可能の場合
			A027RequestDto02 a027vo02 = new A027RequestDto02();
			//opera取得した郵便番号
			a027vo02.setAnkZip(zipNo);
			//opera取得した住所名漢字（都道府県＋市区町村＋大字通称＋字丁目＋番地以降）
			a027vo02.setAddressNm(java.net.URLDecoder.decode(java.net.URLDecoder.decode(addressNm, StandardCharsets.UTF_8), StandardCharsets.UTF_8));
			//住所解析処理を行う。
			A027ResponseDto02 a027vo02Data = a02702Service.getAddressCode(a027vo02);
			//opera取得した法人名カナ
			applicantKanaNm = java.net.URLDecoder.decode(java.net.URLDecoder.decode(applicantKanaNm, StandardCharsets.UTF_8), StandardCharsets.UTF_8);
			//法人名カナ
			if(!StringUtils.isBlank(applicantKanaNm)){
				//半角を全角に変換
				a027vo02Data.setApplicantKanaNm(AcosToPcUtility.acosToPc(applicantKanaNm));
			} else {
				a027vo02Data.setApplicantKanaNm("");
			}
			addressInfoList.add(a027vo02Data);
		} else if (tableFlag == 0) {
			// テーブル利用不可能能の場合
			return new A02704ResponseInfo("dbUnable", null, null, null);
		}
		logger.info(writeBizLog(" >>>>>>>>>>>>> A02704住所情報取得処理 終了"));
		return new A02704ResponseInfo("success", null, null, addressInfoList);
	}
	
	/**
	 * テーブル利用可能チェック
	 * @return
	 */
	private int isDBEnale() {
		List<String> tableNameList = new ArrayList<String>();
		tableNameList.add(SystemConstant.TB_STREET_ADDRESS);
		return secondService.IsDBEnale(tableNameList);
	}
	
	/**
	 * ログ出力 ビジネスログ出力
	 */
	private String writeBizLog(String msg) {
		LoggerUserInfo loggerUserInfo = loggerUserInfoProvider.getLoggerUserInfo();

		return secondBizMonitor.loadSecondBizAppInfo(null,
				loggerUserInfo == null ? null : loggerUserInfo.accountId(),
				loggerUserInfo == null ? null : loggerUserInfo.id(), msg);
	}
}
