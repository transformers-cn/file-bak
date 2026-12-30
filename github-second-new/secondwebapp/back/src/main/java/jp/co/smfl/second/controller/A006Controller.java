package jp.co.smfl.second.controller;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jp.co.smfl.base.common.LoggerUserInfoProvider;
import jp.co.smfl.base.common.LoggerUserInfoProvider.LoggerUserInfo;
import jp.co.smfl.base.common.SecondBizMonitor;
import jp.co.smfl.base.constant.MessageConstant;
import jp.co.smfl.base.constant.SystemConstant;
import jp.co.smfl.base.dto.CTSDto;
import jp.co.smfl.base.dto.LoginDto.BusinessMessage;
import jp.co.smfl.base.service.SystemInfoService;
import jp.co.smfl.base.util.AcosToPcUtility;
import jp.co.smfl.base.util.CsvExecutorFactory;
import jp.co.smfl.base.util.CsvWriterUtil;
import jp.co.smfl.base.util.DateUtil;
import jp.co.smfl.base.util.EnvPropertyUtil;
import jp.co.smfl.base.util.MessagePropertyUtil;
import jp.co.smfl.base.util.StringUtil;
import jp.co.smfl.base.util.SystemConstantPropertyUtil;
import jp.co.smfl.base.util.UtlElementConverterForNayose;
import jp.co.smfl.second.dto.A006Dto;
import jp.co.smfl.second.dto.A006RequestDto;
import jp.co.smfl.second.dto.A006ResponseDto;
import jp.co.smfl.second.dto.A006ResponseInfo;
import jp.co.smfl.second.dto.A027Dto01;
import jp.co.smfl.second.dto.CropListDto;
import jp.co.smfl.second.dto.LoginResponseDto;
import jp.co.smfl.second.dto.UpdateDateDto;
import jp.co.smfl.second.service.A006Service;
import jp.co.smfl.second.service.A027Service;
import jp.co.smfl.second.service.SecondService;
import jp.co.smfl.second.service.UpdateDateService;

/**
 * 概要： A006Controller.java (契約内容照会) 
 * 作成者： wd807033 
 * 作成日: 2026/12/08 
 * 変更履歴：
 *   2026/12/08 wd807033 新規作成
 * 
 */
@RestController
@RequestMapping("/api/a006")
public class A006Controller extends BaseController {
	
	/** Log4jの定義 */
	private final Logger logger = LoggerFactory.getLogger(getClass());

	@Autowired
	private A006Service a006Service;
	@Autowired
	private UpdateDateService updateDateservice;
	@Autowired
	private SystemInfoService systemInfoService;
	@Autowired
	private SecondService secondService;
	@Autowired
	private A027Service a027Service;
	@Autowired
	private LoggerUserInfoProvider loggerUserInfoProvider;
	@Autowired
	private SecondBizMonitor secondBizMonitor;
	
	
	/**テーブルフラグ変数
	 * tableFlag = 1	テーブル利用可能
	 * tableFlag = 0	テーブル利用不可能
	 */
	int tableFlag;	

	/**
	 * 初期処理（契約照会）
	 * 
	 * @param a006RequestDto
	 * @return
	 * @throws Exception
	 */
	@PostMapping("/init")
	public A006ResponseInfo init(@RequestBody A006RequestDto a006RequestDto, HttpServletRequest request,
			HttpServletResponse response) throws Exception {

		LoggerUserInfo loggerUserInfo = loggerUserInfoProvider.getLoggerUserInfo();
		String ipAddress = getIpAddress(request);

		A006ResponseDto a006ResponseDto = new A006ResponseDto();
		// ログイン情報
		LoginResponseDto loginInfo = a006RequestDto.getLoginInfo();
		// 参照範囲区分
		String ankRange = loginInfo.getAnkRange();

		// ユーザー権限チェック
		if (!permissionCheck(loginInfo, "keiyaku_SEL")) {
			// 権限なし、エラーとする。
			// 共通エラー画面へ遷移
			return new A006ResponseInfo("GlobalError", "ERR03", null, null);
		}
		// 画面のプルダウン項目はCTSにより設定され
		setCts(a006ResponseDto, loginInfo);
		// サプライヤ本社コード
		String ankSplHonhanCd = loginInfo.getAnkSplhonhancd();
		// サプライヤ営業所コード
		String ankSplbuegyCd = loginInfo.getAnkSplbuegycd();

		// 電子注文利用可否Flag
		boolean digitalOrderfileFlag = false;

		// UN1M057から電子注文利用可能サプライヤの件数
		int getDigitalOrderfileFlag_U57Cnt = 0;

		// アカウントの参照範囲区分＝00：グループ、自店のみ照会可能
		if ("00".equals(ankRange)) {
			// UN1M057から自店の電子注文利用可否を取得。
			getDigitalOrderfileFlag_U57Cnt = Integer
					.parseInt(a006Service.getOrderFileFlag(ankSplHonhanCd, ankSplbuegyCd));
		} else {
			// UN1M057から本社範囲内の電子注文利用可否を取得。
			getDigitalOrderfileFlag_U57Cnt = a006Service.getDigitalOrderfileFlag_Honsya(ankSplHonhanCd);
		}
		if (getDigitalOrderfileFlag_U57Cnt > 0) {
			digitalOrderfileFlag = true;
		} else {
			// SECOMを判断
			List<String> secomSplcdList = a006Service.getSecomOrderSplCode("SECOM_ORDER");
			if (secomSplcdList.contains(ankSplHonhanCd)) {
				digitalOrderfileFlag = true;
			}
		}
		logger.debug("init 電子注文flg=" + digitalOrderfileFlag);
		// 検索条件「メンテナンス業務手数料」の入力欄が表示要否フラグ（1：表示要、0：表示不要）
		a006ResponseDto.setSearchInputMf("0");
		// 検索条件「手数料等」の入力欄が表示要否フラグ（1：表示要、0：表示不要）
		a006ResponseDto.setSearchInputHdl("0");
		// 検索条件「他請求」の入力欄が表示要否フラグ（1：表示要、0：表示不要）
		a006ResponseDto.setSearchInputCxl("0");
		// 電子注文利用可の場合、保守料・手数料・他請求が有/無を取得
		if (digitalOrderfileFlag) {
			// 保守料ある契約データの件数を取得
			int getCnt_mf = a006Service.getCnt_mf(ankSplHonhanCd, ankSplbuegyCd, ankRange);
			logger.debug("保守料cnt=" + getCnt_mf);
			if (getCnt_mf > 0) {
				a006ResponseDto.setSearchInputMf("1");
			}

			// 手数料ある契約データの件数を取得
			int getCnt_hdl = a006Service.getCnt_hdl(ankSplHonhanCd, ankSplbuegyCd, ankRange);
			logger.debug("手数料cnt=" + getCnt_hdl);
			if (getCnt_hdl > 0) {
				a006ResponseDto.setSearchInputHdl("1");
			}

			// 他請求ある契約データの件数を取得
			int getCnt_cxl = a006Service.getCnt_cxl(ankSplHonhanCd, ankSplbuegyCd, ankRange);
			logger.debug("他請求cnt=" + getCnt_cxl);
			if (getCnt_cxl > 0) {
				a006ResponseDto.setSearchInputCxl("1");
			}
		}

		secondBizMonitor.loadSecondBizAccessInfo(ipAddress, null,
				loggerUserInfo == null ? null : loggerUserInfo.accountId(),
				loggerUserInfo == null ? null : loggerUserInfo.id(), null, "A006", "契約内容一覧照会", "初期化");

		return new A006ResponseInfo("A006", null, null, a006ResponseDto);

	}

	/**
	 * 検索処理（契約照会）
	 * 
	 * @param a006RequestDto
	 * @return
	 * @throws Exception
	 */
	@SuppressWarnings("unchecked")
	@PostMapping("/sel")
	public A006ResponseInfo sel(@RequestBody A006RequestDto a006RequestDto, HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		
		List<BusinessMessage> businessErrors = new ArrayList<>();

		LoggerUserInfo loggerUserInfo = loggerUserInfoProvider.getLoggerUserInfo();
		String ipAddress = getIpAddress(request);

		A006ResponseDto a006ResponseDto = a006RequestDto.getPreviousResponse();
		EnvPropertyUtil env = EnvPropertyUtil.getInstance();
		// 表示件数
		if (a006RequestDto.getMaxRows() == 0) {
			a006RequestDto.setMaxRows(SystemConstant.MAXROWS);
		}
		// レコード件数
		a006ResponseDto.setItemsCount(0);
		// ログイン情報
		LoginResponseDto loginInfo = a006RequestDto.getLoginInfo();
		// 参照範囲区分
		String ankRange = loginInfo.getAnkRange();

		// 「契約照会」の権限をチェック
		if (!permissionCheck(loginInfo, "keiyaku_SEL")) {
			// 権限なし、エラーとする。
			// 共通エラー画面へ遷移
			return new A006ResponseInfo("GlobalError", "ERR03", null, null);
		}

		// 検索条件の設定
		A006Dto a006Dto = a006RequestDto.getA006Dto();
		// 呼出元画面区分
		a006Dto.setIsContractFlg(a006RequestDto.getIsContractFlg());
		// サプライヤ本社コードを取得
		String anksplhonhancd = loginInfo.getAnkSplhonhancd();
		// サプライヤ営業所コード
		String anksplbuegycd = loginInfo.getAnkSplbuegycd();
		// 画面「サプライヤ検索」プルダウンに選択するCD
		// 例：002110000_SJ01,002110000_SJ02,002110000_SJ03
		String searchCD = a006RequestDto.getSelectedSplCd();
		logger.debug("***A006　selectedCD=" + searchCD);
		boolean checkSearchStoreCD = false;
		// 「すべて」を選択、権限あり。
		if ("ALL".equals(searchCD)) {
			checkSearchStoreCD = true;
		} else {
			// 「サプライヤ検索」の全てコードを取得
			Object storeList = a006ResponseDto.getStoreListCollectionSelect();
			if (null != storeList) {
				CTSDto[] storeListCTSVO = (CTSDto[]) storeList;
				List<String> allSplList = new ArrayList<String>();
				for (CTSDto ctsvo : storeListCTSVO) {
					allSplList.add(ctsvo.getElementID());
				}
				// 画面選択するサプライヤCD
				String[] searchCDArr = searchCD.split(",");
				for (String selectedCd : searchCDArr) {
					if (null != allSplList && allSplList.size() > 0) {
						if (allSplList.contains(selectedCd)) {
							checkSearchStoreCD = true;
						} else {
							// 選択するCDは権限範囲外、エラーとする。
							checkSearchStoreCD = false;
							break;
						}
					}
				}
			}
		}

		if (!checkSearchStoreCD) {
			logger.debug("セッションのSPLCD=" + anksplhonhancd + anksplbuegycd + ",selectedSplCd=" + searchCD);
			// 権限なし、エラーとする。
			// 共通エラー画面へ遷移
			return new A006ResponseInfo("GlobalError", "ERR03", null, null);
		}

		if ("00".equals(ankRange)) {
			// グループの場合、ログインする営業所のみを照会できる。
			// サプライヤ漢字名
			String knjstrnamn = loginInfo.getKnjstrnamn();

			List<CTSDto> list = new ArrayList<CTSDto>();
			CTSDto ctsvo = new CTSDto();
			ctsvo.setElementCode("");
			ctsvo.setElementID(anksplhonhancd + "_" + anksplbuegycd);
			// 部署CD+半角スペース+サプライヤ漢字名
			ctsvo.setElementName(anksplbuegycd + "　" + knjstrnamn);
			list.add(ctsvo);

			a006RequestDto.setStoreListCollectionSelect(systemInfoService.getCompanyStoresByStoreCode(list));

			// DB検索用9+4桁CD
			a006Dto.setSearchAnkSplCd13(anksplhonhancd + anksplbuegycd);
			List<String> searchAnkSplCd13List = Arrays.stream(a006Dto.getSearchAnkSplCd13().split(",")).map(String::trim).toList();
			a006Dto.setSearchAnkSplCd13List(searchAnkSplCd13List);
			
		} else {
			a006RequestDto
					.setStoreListCollectionSelect(systemInfoService.getAllCompanyStoresByStoreCode2(anksplhonhancd));
			// 「すべて」を選択
			if ("ALL".equals(searchCD)) {
				// 検索区分（searchAnkSplCd13）＝空の場合、すべてに検索
				a006Dto.setSearchAnkSplCd13("");
				a006Dto.setSearchAnkSplCd13List(new ArrayList<String>());
				// ログインする本社CDで検索
				a006Dto.setAnkSplhonhanCd(anksplhonhancd);

			} else {
				// 任意サプライヤ（複数も可能）で検索
				a006Dto.setSearchAnkSplCd13(a006Service.editSearchSplCdForDB(searchCD));
				List<String> searchAnkSplCd13List = Arrays.stream(a006Dto.getSearchAnkSplCd13().split(",")).map(String::trim).toList();
				a006Dto.setSearchAnkSplCd13List(searchAnkSplCd13List);
			}
		}
		a006ResponseDto.setStoreListCollectionSelect(a006RequestDto.getStoreListCollectionSelect());

		// 判定変更 契約者名 <br>(全角カナに変換)
		// 法人名 <br>(半角カナに変換)
		a006Dto.setKensakuKeiyakusyaName(AcosToPcUtility.acosToPc(a006Dto.getKensakuKeiyakusyaName()));

		a006Dto.setAnkKentelno(a006Dto.getAnkTelno1() + a006Dto.getAnkTelno2() + a006Dto.getAnkTelno3());
		if (a006Dto.getAnkKentelno() != null) {
			a006Dto.setAnkKentelno(a006Dto.getAnkKentelno().replaceAll(" ", ""));
		}
		// 電子注文日検索条件,形式：YYYY/MM/DD -> YYYYMMDD
		if (!StringUtil.isEmpty(a006Dto.getOrderfileIssueDateFrom())) {
			a006Dto.setOrderfileIssueDateFrom(a006Dto.getOrderfileIssueDateFrom().replaceAll("/", ""));
		}
		if (!StringUtil.isEmpty(a006Dto.getOrderfileIssueDateTo())) {
			a006Dto.setOrderfileIssueDateTo(a006Dto.getOrderfileIssueDateTo().replaceAll("/", ""));
		}
		// 電子注文金額検索条件,形式：ZZZ,ZZZ,ZZ9 -> ZZZZZZZZ9
		if (!StringUtil.isEmpty(a006Dto.getOrderfileAmountFrom())) {
			a006Dto.setOrderfileAmountFrom(a006Dto.getOrderfileAmountFrom().replaceAll(",", ""));
		}
		if (!StringUtil.isEmpty(a006Dto.getOrderfileAmountTo())) {
			a006Dto.setOrderfileAmountTo(a006Dto.getOrderfileAmountTo().replaceAll(",", ""));
		}
		String digitalorderfileFlag = a006Dto.getStoreDigitalorderfileFlag();

		// SQL検索条件に保守料の有無(1：有、0：無)
		a006Dto.setSearchExistsMf("0");
		// 保守料検索条件,形式：ZZZ,ZZZ,ZZ9 -> ZZZZZZZZ9
		if (!StringUtil.isEmpty(a006Dto.getMfSubtotalFrom())) {
			a006Dto.setMfSubtotalFrom(a006Dto.getMfSubtotalFrom().replaceAll(",", ""));
			a006Dto.setSearchExistsMf("1");
		}
		if (!StringUtil.isEmpty(a006Dto.getMfSubtotalTo())) {
			a006Dto.setMfSubtotalTo(a006Dto.getMfSubtotalTo().replaceAll(",", ""));
			a006Dto.setSearchExistsMf("1");
		}

		// SQL検索条件に手数料の有無(1：有、0：無)
		a006Dto.setSearchExistsHdl("0");
		// 手数料検索条件,形式：ZZZ,ZZZ,ZZ9 -> ZZZZZZZZ9
		if (!StringUtil.isEmpty(a006Dto.getHdlSubtotalFrom())) {
			a006Dto.setHdlSubtotalFrom(a006Dto.getHdlSubtotalFrom().replaceAll(",", ""));
			a006Dto.setSearchExistsHdl("1");
		}
		if (!StringUtil.isEmpty(a006Dto.getHdlSubtotalTo())) {
			a006Dto.setHdlSubtotalTo(a006Dto.getHdlSubtotalTo().replaceAll(",", ""));
			a006Dto.setSearchExistsHdl("1");
		}

		// SQL検索条件に他請求の有無(1：有、0：無)
		a006Dto.setSearchExistsCxl("0");
		// 手数料検索条件,形式：ZZZ,ZZZ,ZZ9 -> ZZZZZZZZ9
		if (!StringUtil.isEmpty(a006Dto.getCxlSubtotalFrom())) {
			a006Dto.setCxlSubtotalFrom(a006Dto.getCxlSubtotalFrom().replaceAll(",", ""));
			a006Dto.setSearchExistsCxl("1");
		}
		if (!StringUtil.isEmpty(a006Dto.getCxlSubtotalTo())) {
			a006Dto.setCxlSubtotalTo(a006Dto.getCxlSubtotalTo().replaceAll(",", ""));
			a006Dto.setSearchExistsCxl("1");
		}

		// チェック
		Map<String, Object> checkResult = new HashMap<>();
		String errFlag = "";
		checkResult = a006Service.checkErrorInput(a006Dto);
		errFlag = (String) checkResult.get("flag");
		// エラーになったら
		// エラーになったら
		if ("1".equals(errFlag)) {
			// 結果をクリア
			a006ResponseDto.setA006List(null);
			// 契約照会モード
			businessErrors = new ArrayList<>();
			Object obj = checkResult.get("businessMessages");
			if (obj instanceof List<?> businessMessagesList) {
				businessErrors = (List<BusinessMessage>) businessMessagesList;
			}
			return new A006ResponseInfo("ng", null, businessErrors, a006ResponseDto);
		}

		// テーブル名前のリスト
		List<String> tableNameList = new ArrayList<String>();
		tableNameList.add(SystemConstant.TB_KEIYAKUNAIYO);
		tableNameList.add(SystemConstant.TB_STREET_ADDRESS);
		tableFlag = secondService.IsDBEnale(tableNameList);

		// テーブル利用可能の場合
		List<A006Dto> items = null;
		if (tableFlag == 1) {
			// 検索実行
			a006Dto.setAnkTelno(a006Dto.getAnkTelno1() + a006Dto.getAnkTelno2() + a006Dto.getAnkTelno3());
			items = a006Service.getSerachList(a006Dto, "SEL");
		} // テーブル利用不可能能の場合
		else if (tableFlag == 0) {
			// 閉塞処理（WebServiceEnd）画面へ遷移
			return new A006ResponseInfo("dbUnable", null, null, null);
		}

		// 検索条件と一致なデータがある場合
		if ((items != null) && (items.size() > 0)) {
			// 画面左肩の日付「YYYY/MM/DD 現在」表示フラグ(true日次、false週次)
			boolean ankTblksnymdShowFlg = false;

			Iterator<A006Dto> iterator = items.iterator();

			String ankTblName = StringUtil.charRightPadding(SystemConstant.TB_KEIYAKUNAIYO, 8, " ");

			UpdateDateDto updateDateVO = updateDateservice.getAnkTblKsnymdList(ankTblName);

			while (iterator.hasNext()) {
				a006Dto = (A006Dto) iterator.next();
				// 契約年月日は西暦で表示する
				if (StringUtil.isBlank(a006Dto.getAnkKeiymd())) {
					a006Dto.setAnkKeiymd("");
				} else {
					a006Dto.setAnkKeiymd(DateUtil.formatDate(a006Dto.getAnkKeiymd(), DateUtil.getFormatString("0")));
				}
				a006Dto.setStoreDigitalorderfileFlag(digitalorderfileFlag);
				// 法人場合check
				if (StringUtil.equals(a006Dto.getAnkKohokbn(), "0")
						|| StringUtil.equals(a006Dto.getAnkKohokbn(), "1")) {
					List<CropListDto> corpList = secondService.getCropList(anksplhonhancd, anksplbuegycd);
					if (!UtlElementConverterForNayose.checkCorpNm(corpList, a006Dto.getKnjKeinam())) {
						a006Dto.setCropFlg("0");
					} else {
						a006Dto.setCropFlg("1");
					}
				} else {
					a006Dto.setCropFlg("0");
				}
				if (!"0".equals(a006Dto.getAnkSecondRkbn())) {
					// true日次、false週次
					ankTblksnymdShowFlg = true;
				}
			}
			
			// true日次、false週次
			logger.debug("ankTblksnymdShowFlg=" + ankTblksnymdShowFlg);
			/**
			 * A:SECOND利用先(SECOND利用区分!=0) B:SECOND非利用先(SECOND利用区分=0) true: 全てA or
			 * A,B混在の場合、日次date(UN2M203.ANKTBLKSNYMD)を表示。 false:
			 * 全てBの場合、週次date(UN2M203.ANKTBLKSNYMD_WEEK)を表示。
			 */
			if (ankTblksnymdShowFlg) {
				a006ResponseDto.setAnkTblksnymd(
						DateUtil.getDateString(updateDateVO.getAnkTblKsnymd(), "yyyy/MM/dd"));
			} else {
				a006ResponseDto.setAnkTblksnymd(
						DateUtil.getDateString(updateDateVO.getAnkTblKsnymdWeek(), "yyyy/MM/dd"));
			}

			// CSVファイル出力権限チェック
			if ("1".equals(loginInfo.getIsSpecialUser())) {
				a006ResponseDto.setCsvFlag("1");
			}

			// 検索結果レコード件数
			a006ResponseDto.setItemsCount(items.size());
			// 表示件数
			a006ResponseDto.setPageSize(a006RequestDto.getMaxRows());
			// 総ページ数
//				a006ResponseDto.setMaxPageCount(
//						(int) (((long) a006ResponseDto.getItemsCount() + a006ResponseDto.getPageSize() - 1)
//								/ a006ResponseDto.getPageSize()));
			if (a006RequestDto.getMaxRows() == 0) {
				if (items.size() % env.getPropertyInt("DEFAULT_PAGE_MAX_ROW") == 0) {
					a006ResponseDto.setMaxPageCount(items.size() / env.getPropertyInt("DEFAULT_PAGE_MAX_ROW"));
				} else {
					a006ResponseDto.setMaxPageCount(items.size() / env.getPropertyInt("DEFAULT_PAGE_MAX_ROW") + 1);
				}
			} else {
				if (items.size() % a006RequestDto.getMaxRows() == 0) {
					a006ResponseDto.setMaxPageCount(items.size() / a006RequestDto.getMaxRows());
				} else {
					a006ResponseDto.setMaxPageCount(items.size() / a006RequestDto.getMaxRows() + 1);
				}
			}
			// 検索ページ(表示)
			a006ResponseDto.setPageCountNum(a006ResponseDto.getMaxPageCount() == 0 ? 1
					: Math.min(a006RequestDto.getSearchPage(), a006ResponseDto.getMaxPageCount()));
			// 表示開始ページ
			int fromIndex = (int) ((long) (a006ResponseDto.getPageCountNum() - 1) * a006ResponseDto.getPageSize());
			// 検索リスト(表示)
			List<A006Dto> pageList;
			if (fromIndex >= a006ResponseDto.getItemsCount()) {
				pageList = Collections.emptyList();
			} else {
				int toIndex = Math.min(fromIndex + a006ResponseDto.getPageSize(), a006ResponseDto.getItemsCount());
				pageList = items.subList(fromIndex, toIndex);
			}
			a006ResponseDto.setA006List(pageList);

		} else {
			// 結果リストをnullに設定する
			a006ResponseDto.setA006List(null);
			// 引用契約照会モードの場合に、0件の時エラーを表示しない
			businessErrors = new ArrayList<>();
			businessErrors.add(new BusinessMessage("",MessageConstant.ERR065,
					MessagePropertyUtil.getInstance().getEncodeProperty(MessageConstant.ERR065)));
			return new A006ResponseInfo("ng", null, businessErrors, a006ResponseDto);
		}

		secondBizMonitor.loadSecondBizAccessInfo(ipAddress, null,
				loggerUserInfo == null ? null : loggerUserInfo.accountId(),
				loggerUserInfo == null ? null : loggerUserInfo.id(), null, "A006", "契約内容一覧照会", "検索");
		return new A006ResponseInfo("A006", null, null, a006ResponseDto);

	}
	
	@PostMapping("/doDwnCheck")
    public A006ResponseInfo doDwnCheck(@RequestBody A006RequestDto a006RequestDto, HttpServletRequest request,
			HttpServletResponse response) {
		LoggerUserInfo loggerUserInfo = loggerUserInfoProvider.getLoggerUserInfo();
		String ipAddress = getIpAddress(request);
		secondBizMonitor.loadSecondBizAccessInfo(ipAddress, null,
				loggerUserInfo == null ? null : loggerUserInfo.accountId(),
				loggerUserInfo == null ? null : loggerUserInfo.id(), null, "A006", "契約内容一覧照会", "CSVファイル出力のチェック");
		// ログイン情報
		LoginResponseDto loginInfo = a006RequestDto.getLoginInfo();
		A006ResponseDto a006ResponseDto = a006RequestDto.getPreviousResponse();
		
		// サプライヤ本社コードを取得
		String anksplhonhancd = loginInfo.getAnkSplhonhancd();
		// サプライヤ営業所コード
		String anksplbuegycd = loginInfo.getAnkSplbuegycd();
		// ログインユーザー
		String loginUser = loginInfo.getAnkAccountId();
		logger.info("A006契約照会のCSV押下、ユーザー,サプライヤCD＞＞" + loginUser + "," + anksplhonhancd + "," + anksplbuegycd);
		
		// 契約CSV権限をチェック
		if (!permissionCheck(loginInfo, "keiyaku_CSV")) {
			logger.debug("user:" + loginUser + "の契約CSV権限がない");
			// 権限なし、エラーとする。
			// 共通エラー画面へ遷移
			return new A006ResponseInfo("GlobalError", "ERR03", null, null);
		}
		String searchCD = a006RequestDto.getSelectedSplCd();
		logger.debug("***A006　csv selectedCD=" + searchCD);
		boolean checkSearchStoreCD = false;
		// 「すべて」を選択、権限あり。
		if ("ALL".equals(searchCD)) {
			checkSearchStoreCD = true;
		} else {
			// 「サプライヤ検索」の全てコードを取得
			Object storeList = a006ResponseDto.getStoreListCollectionSelect();
			if (null != storeList) {
				CTSDto[] storeListCTSVO = (CTSDto[]) storeList;
				List<String> allSplList = new ArrayList<String>();
				for (CTSDto ctsvo : storeListCTSVO) {
					allSplList.add(ctsvo.getElementID());
				}
				// 画面選択するサプライヤCD
				String[] searchCDArr = searchCD.split(",");
				for (String selectedCd : searchCDArr) {
					if (null != allSplList && allSplList.size() > 0) {
						if (allSplList.contains(selectedCd)) {
							checkSearchStoreCD = true;
						} else {
							// 選択するCDは権限範囲外、エラーとする。
							checkSearchStoreCD = false;
							break;
						}
					}
				}
			}
		}
 
		if (!checkSearchStoreCD) {
			logger.debug("A006 CSV,セッションのSPLCD=" + anksplhonhancd + anksplbuegycd + ",selectedSplCd=" + searchCD);
			// 権限なし、エラーとする。
			// 共通エラー画面へ遷移
			return new A006ResponseInfo("GlobalError", "ERR03", null, null);
		}
		
		// テーブル利用不可能能の場合
		if (tableFlag == 0) {
			// 閉塞処理（WebServiceEnd）画面へ遷移
			return new A006ResponseInfo("dbUnable", null, null, null);
		}
		
        return new A006ResponseInfo("A006", null, null, null);
    }

	/**
	 * CSVファイル出力（契約照会）
	 * 
	 * @param a006RequestDto
	 * @return
	 * @throws Exception
	 */
	@PostMapping("/doDwnCsv")
	public void doDwnCsv(@RequestBody A006RequestDto a006RequestDto, HttpServletRequest request,
			HttpServletResponse response) throws Exception {

		LoggerUserInfo loggerUserInfo = loggerUserInfoProvider.getLoggerUserInfo();
		String ipAddress = getIpAddress(request);

		// ログイン情報
		LoginResponseDto loginInfo = a006RequestDto.getLoginInfo();

		A006Dto a006Dto = new A006Dto();

		// 参照範囲区分
		String ankRange = loginInfo.getAnkRange();
		// ストアコードを取得
		String storeCode = loginInfo.getStoreCode();
		// サプライヤ本社コードを取得
		String anksplhonhancd = loginInfo.getAnkSplhonhancd();
		// サプライヤ営業所コード
		String anksplbuegycd = loginInfo.getAnkSplbuegycd();
		// ログインユーザー
		String loginUser = loginInfo.getAnkAccountId();
		logger.info("A006契約照会のCSV押下、ユーザー,サプライヤCD＞＞" + loginUser + "," + anksplhonhancd + "," + anksplbuegycd);

		String searchCD = a006RequestDto.getSelectedSplCd();
		logger.debug("***A006　csv selectedCD=" + searchCD);

		// 検索条件を取得
		// サプライヤ本社コード
		a006Dto.setAnkSplhonhanCd(anksplhonhancd);
		// サプライヤ営業所コード
		a006Dto.setAnkSplbuegyCd(anksplbuegycd);
		// 呼出元画面区分
		a006Dto.setIsContractFlg(a006RequestDto.getIsContractFlg());
		// モード
		a006Dto.setCSVFlg("DWN");
		// ストアコード
		a006Dto.setStoreCode(storeCode);
		// 完了予定月
		a006Dto.setKanryoNengetsu(a006RequestDto.getKanryoNengetsu());
		// 契約者名
		a006Dto.setKensakuKeiyakusyaName(a006RequestDto.getKensakuKeiyakusyaName());
		// 都道府県
		a006Dto.setKnjTdkanji(a006RequestDto.getKnjTdkanji());
		// 市区郡町村
		a006Dto.setKnjSkkanji(a006RequestDto.getKnjSkkanji());
		// 申込年月
		a006Dto.setAnkMouym(a006RequestDto.getAnkMouym());
		// 整理番号
		a006Dto.setAnkSeino(a006RequestDto.getAnkSeino());
		// 電話番号１
		a006Dto.setAnkTelno1(a006RequestDto.getAnkTelno1());
		// 電話番号２
		a006Dto.setAnkTelno2(a006RequestDto.getAnkTelno2());
		// 電話番号３
		a006Dto.setAnkTelno3(a006RequestDto.getAnkTelno3());
		// 注文番号
		a006Dto.setAnkTyumonNo(a006RequestDto.getAnkTyumonNo());
		// 電子注文日From
		a006Dto.setOrderfileIssueDateFrom(a006RequestDto.getOrderfileIssueDateFrom());
		// 電子注文日To
		a006Dto.setOrderfileIssueDateTo(a006RequestDto.getOrderfileIssueDateTo());
		// 電子注文金額From
		a006Dto.setOrderfileAmountFrom(a006RequestDto.getOrderfileAmountFrom());
		// 電子注文金額To
		a006Dto.setOrderfileAmountTo(a006RequestDto.getOrderfileAmountTo());
		// 電子契約区分
		a006Dto.setDigitalcontractFlag(a006RequestDto.getDigitalcontractFlag());
		// 電子注文区分
		a006Dto.setDigitalorderfileFlag(a006RequestDto.getDigitalorderfileFlag());
		// サプライヤの電子注文区分
		a006Dto.setStoreDigitalorderfileFlag(a006RequestDto.getStoreDigitalorderfileFlag());
		// メンテナンス業務手数料
		// メンテナンス業務手数料From
		a006Dto.setMfSubtotalFrom(a006RequestDto.getMfSubtotalFrom());
		// メンテナンス業務手数料To
		a006Dto.setMfSubtotalTo(a006RequestDto.getMfSubtotalTo());
		// 手数料
		// 手数料From
		a006Dto.setHdlSubtotalFrom(a006RequestDto.getHdlSubtotalFrom());
		// 手数料To
		a006Dto.setHdlSubtotalTo(a006RequestDto.getHdlSubtotalTo());
		// 他請求
		// 他請求From
		a006Dto.setCxlSubtotalFrom(a006RequestDto.getCxlSubtotalFrom());
		// 他請求To
		a006Dto.setCxlSubtotalTo(a006RequestDto.getCxlSubtotalTo());

		if (!"".equals(a006Dto.getAnkTelno1()) || !"".equals(a006Dto.getAnkTelno2())
				|| !"".equals(a006Dto.getAnkTelno3())) {
			if ("".equals(a006Dto.getAnkTelno1()) && "".equals(a006Dto.getAnkTelno2())
					&& !"".equals(a006Dto.getAnkTelno3())) {
				a006Dto.setAnkTelno(a006Dto.getAnkTelno3());
			} else if ("".equals(a006Dto.getAnkTelno1()) && !"".equals(a006Dto.getAnkTelno2())
					&& "".equals(a006Dto.getAnkTelno3())) {
				a006Dto.setAnkTelno(a006Dto.getAnkTelno2());
			} else if (!"".equals(a006Dto.getAnkTelno1()) && "".equals(a006Dto.getAnkTelno2())
					&& "".equals(a006Dto.getAnkTelno3())) {
				a006Dto.setAnkTelno(a006Dto.getAnkTelno1());
			} else if ("".equals(a006Dto.getAnkTelno1()) && !"".equals(a006Dto.getAnkTelno2())
					&& !"".equals(a006Dto.getAnkTelno3())) {
				a006Dto.setAnkTelno(a006Dto.getAnkTelno2() + "-" + a006Dto.getAnkTelno3());
			} else if (!"".equals(a006Dto.getAnkTelno1()) && "".equals(a006Dto.getAnkTelno2())
					&& !"".equals(a006Dto.getAnkTelno3())) {
				a006Dto.setAnkTelno(a006Dto.getAnkTelno1() + "-" + a006Dto.getAnkTelno3());
			} else if (!"".equals(a006Dto.getAnkTelno1()) && !"".equals(a006Dto.getAnkTelno2())
					&& "".equals(a006Dto.getAnkTelno3())) {
				a006Dto.setAnkTelno(a006Dto.getAnkTelno1() + "-" + a006Dto.getAnkTelno2());
			} else {
				a006Dto.setAnkTelno(
						a006Dto.getAnkTelno1() + "-" + a006Dto.getAnkTelno2() + "-" + a006Dto.getAnkTelno3());
			}
		} else {

		}

		// ステータス
		a006Dto.setContractState(a006RequestDto.getContractState());

		if ("00".equals(ankRange)) {
			a006Dto.setSearchAnkSplCd13(anksplhonhancd + anksplbuegycd);
			List<String> searchAnkSplCd13List = Arrays.stream(a006Dto.getSearchAnkSplCd13().split(",")).map(String::trim).toList();
			a006Dto.setSearchAnkSplCd13List(searchAnkSplCd13List);
		} else {
			// 「すべて」を選択
			if ("ALL".equals(searchCD)) {
				// 検索区分（searchAnkSplCd13）＝空の場合、すべてに検索
				a006Dto.setSearchAnkSplCd13("");
				a006Dto.setSearchAnkSplCd13List(new ArrayList<String>());
				// ログインする本社CDで検索
				a006Dto.setAnkSplhonhanCd(anksplhonhancd);

			} else {
				// 任意サプライヤ（複数も可能）で検索
				a006Dto.setSearchAnkSplCd13(a006Service.editSearchSplCdForDB(searchCD));
				List<String> searchAnkSplCd13List = Arrays.stream(a006Dto.getSearchAnkSplCd13().split(",")).map(String::trim).toList();
				a006Dto.setSearchAnkSplCd13List(searchAnkSplCd13List);
			}
		}
		Map<Integer, String> para = new HashMap<Integer, String>();
		// 現在時間編集
		String nowDate = DateUtil.getDateString(String.valueOf(DateUtil.getNowDate()), "yyyy/MM/dd HH:mm:ss");
		nowDate = nowDate.replace("/", ".");
		nowDate = DateUtil.chgSeirekiToWareki2(nowDate.substring(0, 4) + "0101").substring(0, 3) + nowDate.substring(4);
		// パラメータセット
		para.put(0, nowDate);
		para.put(1, a006Dto.getKensakuKeiyakusyaName());
		para.put(2, kanryoNengetsuHenkan(a006Dto.getKanryoNengetsu()));
		para.put(3, a006Dto.getAnkTelno());
		para.put(4, a006Dto.getAnkTyumonNo());
		para.put(5, a006Dto.getStoreDigitalorderfileFlag());

		// テーブル利用可能の場合
		List<A006Dto> items = null;
		// 検索実行
		items = a006Service.getSerachList(a006Dto, "DWN");

		if ((items != null) && (items.size() > 0)) {
			Iterator<A006Dto> iterator = items.iterator();
			String ankTblName = StringUtil.charRightPadding(SystemConstant.TB_KEIYAKUNAIYO, 8, " ");
			@SuppressWarnings("unused")
			UpdateDateDto updateDateVO = updateDateservice.getAnkTblKsnymdList(ankTblName);
			while (iterator.hasNext()) {
				a006Dto = (A006Dto) iterator.next();
				// 契約年月日は西暦で表示する
				if (StringUtil.isBlank(a006Dto.getAnkKeiymd())) {
					a006Dto.setAnkKeiymd("");
				} else {
					a006Dto.setAnkKeiymd(DateUtil.formatDate(a006Dto.getAnkKeiymd(), DateUtil.getFormatString("0")));
				}
				List<CropListDto> corpList = secondService.getCropList(anksplhonhancd, anksplbuegycd);
				if (!UtlElementConverterForNayose.checkCorpNm(corpList, a006Dto.getKnjKeinam())) {
					a006Dto.setCropFlg("0");
				} else {
					a006Dto.setCropFlg("1");
				}
			}
		}
		// ユーザー名称
		String StoreName = loginInfo.getKnjstrnamn();

		// ユーザー名称 + "様"
		StoreName = StoreName + "様";
		StoreName = " " + "(" + StoreName + ")";
		// 契約内容一覧照会
		StoreName = SystemConstant.APPNAME_A006 + StoreName;

		// 明細見出し(※想定残高については約定通り返済された場合としての残高です。)
		String meisaiTitle = MessagePropertyUtil.getInstance().getEncodeProperty(MessageConstant.MSG006); 

		CsvWriterUtil csvUtil = CsvExecutorFactory.createCsvWriter(0);
		csvUtil.setSystemInfoService(systemInfoService);
		csvUtil.executeKeiyaku("A006", items, response, StoreName, para, meisaiTitle);

		secondBizMonitor.loadSecondBizAccessInfo(ipAddress, null,
				loggerUserInfo == null ? null : loggerUserInfo.accountId(),
				loggerUserInfo == null ? null : loggerUserInfo.id(), null, "A006", "契約内容一覧照会", "CSVファイル出力");

		logger.debug("A006 CSV件数=" + items.size());

		// 社内・社外の区分
		String sanyoAgent = loginInfo.getSanyoAgent();

		// 社内且つCSV件数の閾値を超えた場合にアラートメールを送信する
		if (!"0".equals(sanyoAgent) && items.size() > Integer.parseInt(
				SystemConstantPropertyUtil.getInstance().getPropertyString(SystemConstant.CSV_MAXROWS_MAIL))) {

			HashMap<String, String> map = new HashMap<String, String>();

			// 利用者
			map.put("user", loginUser + "　" + loginInfo.getUserId());

			// ログインサプライヤ
			String splInfo = "\r\nサプライヤ：\r\n" + anksplhonhancd + "-" + anksplbuegycd + "　"
					+ loginInfo.getKnjstrnamn() + "\r\n";
			map.put("SPL", splInfo);

			// ダウンロード情報
			map.put("gamen", "契約照会画面");
			map.put("dataSize", String.valueOf(items.size()));

			this.sendMail(secondService.getAlertMailTo(), MessageConstant.ML000026, map, "alertMail_csv.ftl");

			logger.debug("A006 CSV alertMail:" + loginUser);
		}

	}
	
	/**
	 * 新規審査申込（契約照会）
	 * 
	 * @param a006RequestDto
	 * @return
	 * @throws Exception
	 */
	@PostMapping("/sinkiMosikomi")
	public A006ResponseInfo sinkiMosikomi(@RequestBody A006RequestDto a006RequestDto, HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		
		List<BusinessMessage> businessErrors = new ArrayList<>();
		
		LoggerUserInfo loggerUserInfo = loggerUserInfoProvider.getLoggerUserInfo();
		String ipAddress = getIpAddress(request);
		secondBizMonitor.loadSecondBizAccessInfo(ipAddress, null,
				loggerUserInfo == null ? null : loggerUserInfo.accountId(),
				loggerUserInfo == null ? null : loggerUserInfo.id(), null, "A006", "契約内容一覧照会", "新規審査申込");
		
		A006ResponseDto a006ResponseDto = a006RequestDto.getPreviousResponse();

		// CHKTIME 開始
		boolean timeflg = false;
		timeflg = DateUtil.isBelongRunTime(systemInfoService);
		a006ResponseDto.setState(true);
		a006ResponseDto.setMsgflg("");
		if (!timeflg) {
			a006ResponseDto.setState(false);
			businessErrors = new ArrayList<>();
			businessErrors.add(new BusinessMessage("",MessageConstant.ERR504,
					addAppMessage(MessageConstant.ERR504, new String[] { "" })));
			return new A006ResponseInfo("ng", null, businessErrors, a006ResponseDto);
		}
		// CHKTIME 終了

		// CHK 開始
		A027Dto01 checkVO = new A027Dto01();
		// 顧客取引先番号
		checkVO.setAcc_cd(a006RequestDto.getCuspayNo());
		// 顧客取引先部署番号
		checkVO.setDepartmentCode(a006RequestDto.getCuspayDepNo());
		// 個人法人区分
		checkVO.setMowuSikomiKbSelect(a006RequestDto.getMowuSikomiKbSelect());
		// WebServiceへデータ送信し、WebServiceから値を取得する。
		checkVO = a027Service.getDataFromWebService(checkVO);

		HashMap<String, Object> data = new HashMap<String, Object>();
		if (!StringUtil.equals("1", checkVO.getTimeFlg())) {
			data = a006Service.checkDataNotNull(checkVO);
			if (!(boolean) data.get("state")) {
				a006ResponseDto.setState(false);
				a006ResponseDto.setMsgflg("1");
				businessErrors = new ArrayList<>();
				businessErrors.add(new BusinessMessage("",String.valueOf(data.get("messageCode")),
						String.valueOf(data.get("message"))));
				return new A006ResponseInfo("ng", null, businessErrors, a006ResponseDto);
			}
		} else {
			a006ResponseDto.setState(false);
			a006ResponseDto.setMsgflg("2");
			businessErrors = new ArrayList<>();
			businessErrors.add(new BusinessMessage("",MessageConstant.ERR504,
					addAppMessage(MessageConstant.ERR504, new String[] { "" })));
			return new A006ResponseInfo("ng", null, businessErrors, a006ResponseDto);
		}
		
		// WEB申込DtoをレスポンスのA006ResponseDtoに設定
		a006ResponseDto.setA027Dto01(checkVO);
		// A026画面へ遷移
		return new A006ResponseInfo("A026", null, null, a006ResponseDto);
		// CHK 終了
	}
	
	
	/**
	 * 電子注文区分プルダウン制御（契約照会）
	 * 
	 * @param a006RequestDto
	 * @return
	 * @throws Exception
	 */
	@PostMapping("/getOrderFileFlag")
	public A006ResponseInfo getOrderFileFlag(@RequestBody A006RequestDto a006RequestDto, HttpServletRequest request,
			HttpServletResponse response) throws Exception {
		A006ResponseDto a006ResponseDto = a006RequestDto.getPreviousResponse();
		// 画面選択するサプライヤCD
		String SearchStoreCD = a006RequestDto.getSearchStoreCD();
		logger.debug("SearchStoreCD=" + SearchStoreCD);
		// DB検索用条件を編集。
		String searchCd_DB = a006Service.editSearchSplCdForDB(SearchStoreCD);
		List<String> searchSplCdList = Arrays.stream(searchCd_DB.split(",")).map(String::trim).toList();
		// 選択するCDにより、DB UN1M057から電子注文利用可否を取得。
		boolean digitalOrderfileFlagIsON = a006Service.getDigitalOrderfileFlagIsON(searchSplCdList);
		// 1：電子注文利用＝可、0：電子注文利用＝不可
		String orderFileFlag = "0";
		if (digitalOrderfileFlagIsON) {
			orderFileFlag = "1";
		} else {
			// DB UN1M999にSECOMの本社CDを取得。
			List<String> secomSplcdList = a006Service.getSecomOrderSplCode("SECOM_ORDER");
			// 「サプライヤ検索」の選択範囲は同一本社内のため、選択する本社CDは任意レコードの先頭9桁でOK。
			String searchCDRecordFirst = SearchStoreCD.split(",")[0];
			// 本社CD＝SECOMの本社CD場合、電子注文利用＝可。
			if (secomSplcdList.contains((searchCDRecordFirst.split("_"))[0])) {
				orderFileFlag = "1";
			}
		}
		a006ResponseDto.setOrderFileFlag(orderFileFlag);
		return new A006ResponseInfo("A006", null, null, a006ResponseDto);
	}
	
	/**
	 * 注文書出力（契約照会）
	 * 
	 * @param a006RequestDto
	 * @return
	 * @throws Exception
	 */
	@PostMapping("/getDigitalorderfileId")
	public A006ResponseInfo getDigitalorderfileId(@RequestBody A006RequestDto a006RequestDto,
			HttpServletRequest request, HttpServletResponse response) throws Exception {
		
		List<BusinessMessage> businessErrors = new ArrayList<>();
		
		A006ResponseDto a006ResponseDto = a006RequestDto.getPreviousResponse();
		String aplNo = a006RequestDto.getAplNo();
		String digitalorderfileId = a006Service.getDigitalorderfileId(aplNo);
		if (StringUtil.isBlank(digitalorderfileId)) {
			a006ResponseDto.setState(false);
			businessErrors = new ArrayList<>();
			businessErrors.add(new BusinessMessage("",MessageConstant.ERR579,
					addAppMessage(MessageConstant.ERR579, new String[] { "" })));
			return new A006ResponseInfo("ng", null, businessErrors, a006ResponseDto);
		}
		a006ResponseDto.setDigitalorderfileId(digitalorderfileId);
		a006ResponseDto.setState(true);
		return new A006ResponseInfo("A006", null, null, a006ResponseDto);
	}	
	
	private String kanryoNengetsuHenkan(String kanryoNengetsu){
		String kanryoNengetsuValue = null;
		if (kanryoNengetsu != null && !"".equals(kanryoNengetsu.trim())) {
			switch(Integer.parseInt(kanryoNengetsu)){
			case 1:
				kanryoNengetsuValue = "契約中";
				break;
			case 2:
				kanryoNengetsuValue = "当月完了予定";
				break;
			case 3:
				kanryoNengetsuValue = "２ヶ月以内";
				break;
			case 4:
				kanryoNengetsuValue = "３ヶ月以内";
				break;
			case 5:
				kanryoNengetsuValue = "半年以内";
				break;
			case 6:
				kanryoNengetsuValue = "１年以内";
				break;
			case 7:
				kanryoNengetsuValue = "２年以内";
				break;
			case 8:
				kanryoNengetsuValue = "完了分(最長７年分)";
				break;
			}
		}
		
		return kanryoNengetsuValue;
	}
	
	/**
	 * 画面のプルダウン項目はCTSにより設定され
	 * 
	 * @param a006ResponseDto
	 * @param loginInfo
	 */
	private void setCts(A006ResponseDto a006ResponseDto, LoginResponseDto loginInfo) {
		// 画面のプルダウン項目はCTSにより設定され
		// 完了予定月
		a006ResponseDto.setKanryoNengetsuCollectionSelect(a006Service.convertSelectCollection(systemInfoService.getALLElements(SystemConstant.LIST_KANRYONENGETSU)));
		// 都道府県
		a006ResponseDto.setKnjTdkanjiCollectionSelect(systemInfoService.getKnjtdkanjiList());
		// ステータス
		a006ResponseDto.setStateListCollectionSelect(systemInfoService.getStateListForContractSearch());
		// 電子契約区分
		a006ResponseDto.setDigitalcontractListCollectionSelect(a006Service.convertSelectCollection(systemInfoService.getALLElements(SystemConstant.LIST_DIGITALCONTRACT)));
		// 電子注文区分
		a006ResponseDto.setDigitalorderfileListCollectionSelect(a006Service.convertSelectCollection(systemInfoService.getALLElements(SystemConstant.LIST_DIGITALORDERFILE)));
		// 参照範囲区分
		String ankRange = loginInfo.getAnkRange();
		// サプライヤ本社コード
		String ankSplhonhancd = loginInfo.getAnkSplhonhancd();
		// サプライヤ営業所コード
		String ankSplbuegycd = loginInfo.getAnkSplbuegycd();

		// サプライヤ検索
		if ("00".equals(ankRange)) {
			// サプライヤ漢字名
			String knjstrnamn = loginInfo.getKnjstrnamn();
			List<CTSDto> list = new ArrayList<CTSDto>();
			CTSDto ctsvo = new CTSDto();
			ctsvo.setElementCode("");
			ctsvo.setElementID(ankSplhonhancd + "_" + ankSplbuegycd);
			// 部署CD+半角スペース+サプライヤ漢字名
			ctsvo.setElementName(ankSplbuegycd + "　" + knjstrnamn);
			list.add(ctsvo);
			a006ResponseDto.setStoreListCollectionSelect(systemInfoService.getCompanyStoresByStoreCode(list));

		} else {
			a006ResponseDto
					.setStoreListCollectionSelect(systemInfoService.getAllCompanyStoresByStoreCode2(ankSplhonhancd));
		}
		// ログインサプライヤCDは契約データがあるフラグ。1：契約ある、0：契約なし。
		String loginCD_hasKeiyaku = "0";
		CTSDto[] storeList = a006ResponseDto.getStoreListCollectionSelect();
		if (null != storeList) {
			for (CTSDto ctsvo : (CTSDto[]) storeList) {
				if (!"ALL".equals(ctsvo.getElementID())
						&& (ankSplhonhancd + "_" + ankSplbuegycd).equals(ctsvo.getElementID())) {
					loginCD_hasKeiyaku = "1";
				}
			}
		}
		logger.debug("Login契約有無(1:有)=" + loginCD_hasKeiyaku);
		logger.debug("storeList=" + storeList.length);
		a006ResponseDto.setLoginCD_hasKeiyaku(loginCD_hasKeiyaku);
		// 部署選択リストの件数
		a006ResponseDto.setStoreListSize(String.valueOf(storeList.length));

	}

}
